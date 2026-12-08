package knitedev.TutorMatch.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import knitedev.TutorMatch.dto.TutorRegistrationRequest;
import knitedev.TutorMatch.dto.TutorResponse;
import knitedev.TutorMatch.dto.TutorUpdateRequest;
import knitedev.TutorMatch.entity.Tutor;
import knitedev.TutorMatch.repository.TutorRepository;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;


@Service 
@Transactional 
public class TutorProfileService {
    private final TutorRepository tutorRepository;
    private final PasswordEncoder passwordEncoder;
    
    public TutorProfileService(TutorRepository tutorRepository, PasswordEncoder passwordEncoder) {
        this.tutorRepository = tutorRepository;
        this.passwordEncoder = passwordEncoder;
    }

    private void ensureUsernameAvailable(String username) {
        if (tutorRepository.existsByUsernameIgnoreCase(username)) {
            throw new ConflictException("An account with that username already exists.");
        }
    }

    public Tutor findTutor(long tutorId) {
        return tutorRepository.findById(tutorId).orElseThrow(() -> new NotFoundException("Tutor " + tutorId + " was not found."));
    }

    public List<TutorResponse> findAllTutors() {
        List<Tutor> tutors = tutorRepository.findAll();
        return tutors.stream().map(TutorResponse::from).toList();
    }

    public TutorResponse register(TutorRegistrationRequest request) throws IOException {
        ensureUsernameAvailable(request.username());
        if (request.password().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new BadRequestException("Password must be no more than 72 UTF-8 bytes.");
        }
        MultipartFile image = request.profileImage();

        if (image == null || image.isEmpty()) {
            throw new BadRequestException("Profile image is required.");
        }
        Tutor tutor = new Tutor();
        tutor.setProfileImage(image.getBytes());
        tutor.setProfileImageType(image.getContentType());
        tutor.setName(request.name());
        tutor.setUsername(request.username());
        tutor.setPassword(passwordEncoder.encode(request.password()));
        tutor.setDayJoined(request.dayJoined());
        tutor.setEducationLevel(request.educationLevel());
        tutor.setBiography(request.biography());
        return TutorResponse.from(tutorRepository.save(tutor));
    }

    @Transactional(readOnly = true)
    public TutorResponse getProfile(long tutorId) {
        return TutorResponse.from(findTutor(tutorId));
    }

    public TutorResponse updateProfile(long tutorId, TutorUpdateRequest request) throws IOException {
        Tutor tutor = findTutor(tutorId);
        if (!tutor.getUsername().equalsIgnoreCase(request.username())
                && tutorRepository.existsByUsernameIgnoreCase(request.username())) {
            throw new ConflictException("An account with that username already exists.");
        }
        MultipartFile image = request.profileImage();

        if (image != null && !image.isEmpty()) {
            tutor.setProfileImage(image.getBytes());
            tutor.setProfileImageType(image.getContentType());
        }

        tutor.setName(request.name().trim());
        tutor.setUsername(request.username().trim());
        tutor.setBiography(request.biography());
        tutor.setEducationLevel(request.educationLevel());
        return TutorResponse.from(tutorRepository.save(tutor));
    }

    @Transactional(readOnly = true)
    public TutorResponse authenticate(String username, String password) {
        Tutor tutor = tutorRepository.findByUsernameIgnoreCase(username.trim()).orElseThrow(() -> new BadRequestException("Invalid username or password."));
        if (!passwordEncoder.matches(password, tutor.getPassword())) {
            throw new BadRequestException("Invalid username or password.");
        }
        return TutorResponse.from(tutor);
    }
}

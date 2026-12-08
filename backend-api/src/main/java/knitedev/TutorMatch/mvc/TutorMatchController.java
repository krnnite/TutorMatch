package knitedev.TutorMatch.mvc;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.io.IOException;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ResponseBody;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import knitedev.TutorMatch.dto.CourseRegistrationRequest;
import knitedev.TutorMatch.dto.StudentResponse;
import knitedev.TutorMatch.dto.TutorRegistrationRequest;
import knitedev.TutorMatch.dto.TutorResponse;
import knitedev.TutorMatch.dto.TutorUpdateRequest;
import knitedev.TutorMatch.entity.Course;
import knitedev.TutorMatch.entity.Tutor;
import knitedev.TutorMatch.service.BadRequestException;
import knitedev.TutorMatch.service.CourseService;
import knitedev.TutorMatch.service.StudentProfileService;
import knitedev.TutorMatch.service.TutorProfileService;

@Controller 
public class TutorMatchController {
    private final TutorProfileService tutorProfileService;
    private final StudentProfileService studentProfileService;
    private final CourseService courseService;

    public TutorMatchController(TutorProfileService tutorProfileService, StudentProfileService studentProfileService, CourseService courseService) {
        this.tutorProfileService = tutorProfileService;
        this.studentProfileService = studentProfileService;
        this.courseService = courseService;
    }

    @GetMapping ("/")
    public String home() {
        return "public/index";
    }

    @GetMapping("/login")
    public String login() {
        return "public/login";
    }

    @PostMapping("/login")
    public String authenticate(@RequestParam String role, @RequestParam String username, @RequestParam String password, HttpSession session) {
        if ("tutor".equalsIgnoreCase(role)) {
            TutorResponse tutor = tutorProfileService.authenticate(username, password);
            session.setAttribute("userId", tutor.id());
            session.setAttribute("userRole", "tutor");
            session.setAttribute("userName", tutor.name());
            return "redirect:/tutors/dashboard";
        }

        if (!"student".equalsIgnoreCase(role)) {
            throw new BadRequestException("Choose a valid account type.");
        }

        StudentResponse student = studentProfileService.authenticate(username, password);
        session.setAttribute("userId", student.id());
        session.setAttribute("userRole", "student");
        session.setAttribute("userName", student.name());
        return "redirect:/students/dashboard";
    }

    @GetMapping("/tutors/dashboard")
    public String tutorDashboard(HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }

        Tutor tutor = tutorProfileService.findTutor(userId);
        model.addAttribute("tutor", tutor);
        model.addAttribute("courses", courseService.findCoursesByTutor(userId));
        return "tutors/dashboard";
    }

    @GetMapping("/tutors/courses/create")
    public String createCourseForm(HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }
        model.addAttribute("tutorId", userId);
        return "tutors/create-course";
    }

    @PostMapping("/tutors/courses/create")
    public String createCourse(
            @RequestParam String courseName,
            @RequestParam String courseDescription,
            HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }

        CourseRegistrationRequest request = new CourseRegistrationRequest(courseName, courseDescription, userId);
        courseService.create(request);
        return "redirect:/tutors/dashboard";
    }

    @GetMapping("/tutors/courses/{courseId}")
    public String courseDetail(@PathVariable long courseId, HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }

        Course course = courseService.findCourse(courseId);
        model.addAttribute("course", course);
        model.addAttribute("reviews", course.getReviews());
        return "tutors/course-detail";
    }

    @GetMapping("/tutors/create-profile")
    public String registerTutor() {
        return "tutors/create-profile";
    }

    @PostMapping("/tutors/create-profile")
    public String createTutor(@Valid TutorRegistrationRequest request, HttpSession session) throws IOException {
        TutorResponse tutor = tutorProfileService.register(request);
        setSession(session, tutor.id(), "tutor", tutor.name());
        return "redirect:/tutors/dashboard";
    }

    @GetMapping("/tutors/edit-profile")
    public String editTutorForm(HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");
        String userRole = (String) session.getAttribute("userRole");

        if (userId == null) {
            return "redirect:/login";
        }
        if (!"tutor".equalsIgnoreCase(userRole)) {
            return "redirect:/students/dashboard";
        }

        Tutor tutor = tutorProfileService.findTutor(userId);
        model.addAttribute("tutor", tutor);
        return "tutors/edit-profile";
    }

    @PostMapping("/tutors/edit-profile")
    public String editTutor(@Valid TutorUpdateRequest request, HttpSession session) throws IOException {
        Long userId = (Long) session.getAttribute("userId");
        String userRole = (String) session.getAttribute("userRole");

        if (userId == null) {
            return "redirect:/login";
        }
        if (!"tutor".equalsIgnoreCase(userRole)) {
            return "redirect:/students/dashboard";
        }

        TutorResponse updated = tutorProfileService.updateProfile(userId, request);
        setSession(session, updated.id(), "tutor", updated.name());
        return "redirect:/tutors/dashboard";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    private void setSession(HttpSession session, Long id, String role, String name) {
        session.setAttribute("userId", id);
        session.setAttribute("userRole", role);
        session.setAttribute("userName", name);
    }

    @GetMapping("/tutors/{id}/image")
    @ResponseBody
    public ResponseEntity<byte[]> tutorImage(@PathVariable long id) {
        Tutor tutor = tutorProfileService.findTutor(id);
        return ResponseEntity.ok().contentType(MediaType.parseMediaType(tutor.getProfileImageType())).body(tutor.getProfileImage());
    }
}

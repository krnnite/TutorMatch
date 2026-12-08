<#assign pageTitle="Edit Profile - TutorMatch">
<#include "/tutors/tutors-layout.ftlh">
<!-- Main Page Content -->
<main class="container flex-grow-1 tm-create-account-form py-5">
    <div class="editProfileBox">
        <h1 class="mb-4">Edit Profile</h1>
        <form action="/tutors/edit-profile" method="post" enctype="multipart/form-data">
            <div class="inputBoxes">
                <div class="inputGroup mb-3">
                    <label for="editName" class="form-label">Name</label>
                    <input type="text"
                           id="editName"
                           name="name"
                           value="${(tutor.name)!''}"
                           class="editName form-control"
                           placeholder="Enter your first and last name"
                           required>
                </div>
                <div class="inputGroup mb-3">
                    <label for="profileImage" class="form-label">
                        Replace Profile Image
                    </label>
                    <input type="file"
                        id="profileImage"
                        name="profileImage"
                        class="form-control"
                        accept=".jpg,.jpeg,.png,.webp">
                </div>
                <div class="inputGroup mb-3">
                    <label for="editUsername" class="form-label">Username</label>
                    <input type="text"
                           id="editUsername"
                           name="username"
                           value="${(tutor.username)!''}"
                           class="editLevel form-control"
                           placeholder="Enter your Username"
                           required>
                </div>
                <#assign currentLevel = (tutor.educationLevel)!"" />
                <div class="inputGroup mb-3">
                    <label for="editEducationLevel" class="form-label">Education Level</label>
                    <select id="editEducationLevel" name="educationLevel" class="form-select editCourses" required>
                        <option value="" disabled <#if currentLevel == "">selected</#if>>Select your education level</option>
                        <option value="Highschool" <#if currentLevel == "Highschool">selected</#if>>Highschool</option>
                        <option value="Vocational/Trade" <#if currentLevel == "Vocational/Trade">selected</#if>>Vocational/Trade</option>
                        <option value="Undergraduate" <#if currentLevel == "Undergraduate">selected</#if>>Undergraduate</option>
                        <option value="Graduate" <#if currentLevel == "Graduate">selected</#if>>Graduate</option>
                        <option value="Post-Graduate" <#if currentLevel == "Post-Graduate">selected</#if>>Post-Graduate</option>
                        <option value="Professional" <#if currentLevel == "Professional">selected</#if>>Professional</option>
                    </select>
                </div>

                <div class="inputGroup mb-4">
                    <label for="editBiography" class="form-label">Biography</label>
                    <textarea id="editBiography"
                              name="biography"
                              class="editCourses form-control"
                              rows="4"
                              maxlength="1000"
                              placeholder="Tell us a little about yourself (up to 1000 characters)">${(tutor.biography)!''}</textarea>
                    <div class="form-text">Maximum 1000 characters.</div>
                </div>
            </div>

            <div class="editButtons d-flex gap-2">
                <button type="submit" class="confirmButton btn btn-primary">OK</button>
                <button type="reset" class="cancelButton btn btn-secondary">Clear</button>
            </div>
        </form>
    </div>
</main>
</body>
</html>
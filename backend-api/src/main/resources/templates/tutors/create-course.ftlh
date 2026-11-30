<#assign pageTitle="Create Course - TutorMatch">
<#include "/tutors/tutors-layout.ftlh">
<main class="container flex-grow-1 tm-create-account-form py-5">
    <div class="editProfileBox">
        <h1 class="mb-4">Create Course</h1>
        <form action="/tutors/courses/create" method="post">
            <div class="inputBoxes">
                <div class="inputGroup mb-3">
                    <label for="courseName" class="form-label">Course Name</label>
                    <input type="text"
                           id="courseName"
                           name="courseName"
                           class="form-control"
                           maxlength="50"
                           placeholder="Enter course name"
                           required>
                    <div class="form-text">Maximum 50 characters.</div>
                </div>

                <div class="inputGroup mb-4">
                    <label for="courseDescription" class="form-label">Description</label>
                    <textarea id="courseDescription"
                              name="courseDescription"
                              class="form-control"
                              rows="5"
                              maxlength="1000"
                              placeholder="Describe what this course covers"
                              required></textarea>
                    <div class="form-text">Maximum 1000 characters.</div>
                </div>
            </div>

            <div class="editButtons d-flex gap-2">
                <button type="submit" class="confirmButton btn btn-primary">Create Course</button>
                <a href="/tutors/dashboard" class="cancelButton btn btn-secondary">Cancel</a>
            </div>
        </form>
    </div>
</main>
</body>
</html>
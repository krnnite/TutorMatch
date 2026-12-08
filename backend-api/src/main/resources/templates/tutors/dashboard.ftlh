<#assign pageTitle="Dashboard - TutorMatch">
<#include "/tutors/tutors-layout.ftlh">

<main class="container flex-grow-1 py-5">
    <div class="profile-layout">
        <!-- Tutor Profile Sidebar -->
        <aside class="profile-sidebar">
            <div style="width:150px; height:150px; border-radius:50%; overflow:hidden; margin:0 auto 20px auto;">
                <img src="/tutors/${tutor.id}/image" alt="${tutor.name}" width="150" height="150"
                    style="width:150px; height:150px; object-fit:cover; border-radius:50%; display:block;">
            </div>
            <div class="profile-information">
                <h1>${(tutor.name)!'User Name'}</h1>
                <div class="profile-item">
                    <span class="profile-label">Education Level</span>
                    <span>${(tutor.educationLevel)!'N/A'}</span>
                </div>
                <div class="profile-item">
                    <span class="profile-label">Biography</span>
                    <span>${(tutor.biography)!'No biography provided yet.'}</span>
                </div>
                <div class="profile-item">
                    <span class="profile-label">Date Joined</span>
                    <span>${(tutor.dayJoined)!''}</span>
                </div>
            </div>
            <a href="/tutors/edit-profile" class="edit-button">Edit Profile</a>
        </aside>

        <section>
            <div>
                <h1>Courses</h1>
            </div>
            <div class="dashboard-grid">
                <#if courses?? && (courses?size > 0)>
                    <#list courses as course>
                        <#assign desc = (course.courseDescription)!"" />
                        <#assign snippet = (desc?length > 100)?then(desc?substring(0, 100) + "...", desc) />
                        <a href="/tutors/courses/${course.id?c}" class="course-square course-card-square">
                            <div class="course-card-title">${(course.courseName)!''}</div>
                            <p class="course-card-excerpt">${snippet}</p>
                        </a>
                    </#list>
                </#if>

                <a href="/tutors/courses/create"
                   class="course-square add-course-square"
                   aria-label="Add Course"
                   title="Add Course">+</a>
            </div>
        </section>
    </div>
</main>
</body>
</html>
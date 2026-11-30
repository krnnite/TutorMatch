<#assign pageTitle="${(course.courseName)!'Course'} - TutorMatch">
<#include "/tutors/tutors-layout.ftlh">
<main class="container flex-grow-1 py-5">
    <div class="mb-3">
        <a href="/tutors/dashboard" class="btn btn-outline-secondary btn-sm">Back to Dashboard</a>
    </div>

    <section class="card p-4 mb-4">
        <h1 class="mb-3">${(course.courseName)!''}</h1>
        <p class="mb-0">${(course.courseDescription)!''}</p>
    </section>

    <section class="card p-4">
        <h2 class="h4 mb-3">Reviews</h2>
        <#if reviews?? && (reviews?size > 0)>
            <div class="d-flex flex-column gap-3">
                <#list reviews as review>
                    <div class="border rounded p-3">
                        <div class="fw-bold">
                            ${(review.student.name)!'Student'} — Rating: ${(review.rating)!''}/5
                        </div>
                        <p class="mb-0 mt-1">${(review.description)!''}</p>
                    </div>
                </#list>
            </div>
        <#else>
            <p class="text-muted mb-0">No reviews of this course at this time</p>
        </#if>
    </section>
</main>
</body>
</html>
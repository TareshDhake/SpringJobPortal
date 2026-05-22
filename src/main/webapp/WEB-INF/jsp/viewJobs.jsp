<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<body>
    <h2>Current Job Vacancies</h2>
    <a href="jobform">Add New Job</a>
    <table border="1">
        <tr><th>ID</th><th>Title</th><th>Company</th><th>Description</th><th>Action</th></tr>
        <c:forEach var="job" items="${list}">
            <tr>
                <td>${job.id}</td>
                <td>${job.title}</td>
                <td>${job.company}</td>
                <td>${job.description}</td>
                <td><a href="deletejob/${job.id}">Delete</a></td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>

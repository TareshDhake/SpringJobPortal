<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<html>
<body>
    <h2>Add New Job Vacancy</h2>
    <form:form method="post" action="save">
        Title: <form:input path="title" /><br/>
        Company: <form:input path="company" /></br>
        Description: <form:textarea path="description" /></br>
        <input type="submit" value="Save Job" />
    </form:form>
</body>
</html>
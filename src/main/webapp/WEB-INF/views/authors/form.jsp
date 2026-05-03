<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"    uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${pageTitle} - LibraryMS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <a class="navbar-brand" href="${pageContext.request.contextPath}/">&#128218; LibraryMS</a>
    <ul class="navbar-nav">
        <li><a href="${pageContext.request.contextPath}/">Home</a></li>
        <li><a href="${pageContext.request.contextPath}/authors" class="active">Authors</a></li>
        <li><a href="${pageContext.request.contextPath}/books">Books</a></li>
    </ul>
</nav>

<div class="container">
    <div class="card" style="max-width:680px; margin:0 auto;">
        <div class="card-header">
            <h1>${pageTitle}</h1>
            <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">
                &larr; Back
            </a>
        </div>
        <div class="card-body">

            <c:if test="${not empty errorMessage}">
                <div class="alert alert-danger">&#9888; ${errorMessage}</div>
            </c:if>

            <%-- Determine action URL before opening form tag --%>
            <c:choose>
                <c:when test="${author.id != null}">
                    <c:set var="formAction" value="${pageContext.request.contextPath}/authors/${author.id}"/>
                </c:when>
                <c:otherwise>
                    <c:set var="formAction" value="${pageContext.request.contextPath}/authors"/>
                </c:otherwise>
            </c:choose>

            <form:form modelAttribute="author" action="${formAction}" method="post">

                <div class="form-row">
                    <div class="form-group">
                        <label class="form-label" for="name">
                            Full Name <span class="required">*</span>
                        </label>
                        <form:input path="name" id="name" cssClass="form-control"
                                    placeholder="e.g. Jane Austen"
                                    cssErrorClass="form-control is-invalid"/>
                        <form:errors path="name" cssClass="invalid-feedback"/>
                    </div>
                    <div class="form-group">
                        <label class="form-label" for="email">
                            Email <span class="required">*</span>
                        </label>
                        <form:input path="email" id="email" cssClass="form-control"
                                    type="email" placeholder="author@example.com"
                                    cssErrorClass="form-control is-invalid"/>
                        <form:errors path="email" cssClass="invalid-feedback"/>
                    </div>
                </div>

                <div class="form-row">
                    <div class="form-group">
                        <label class="form-label" for="nationality">
                            Nationality <span class="required">*</span>
                        </label>
                        <form:input path="nationality" id="nationality" cssClass="form-control"
                                    placeholder="e.g. British"
                                    cssErrorClass="form-control is-invalid"/>
                        <form:errors path="nationality" cssClass="invalid-feedback"/>
                    </div>
                    <div class="form-group">
                        <label class="form-label" for="birthYear">
                            Birth Year <span class="required">*</span>
                        </label>
                        <form:input path="birthYear" id="birthYear" cssClass="form-control"
                                    type="number" min="1000" max="2024"
                                    placeholder="e.g. 1775"
                                    cssErrorClass="form-control is-invalid"/>
                        <form:errors path="birthYear" cssClass="invalid-feedback"/>
                    </div>
                </div>

                <div class="form-actions">
                    <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">Cancel</a>
                    <button type="submit" class="btn btn-primary">
                        <c:choose>
                            <c:when test="${author.id != null}">&#10003; Update Author</c:when>
                            <c:otherwise>&#43; Add Author</c:otherwise>
                        </c:choose>
                    </button>
                </div>

            </form:form>
        </div>
    </div>
</div>

</body>
</html>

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
        <li><a href="${pageContext.request.contextPath}/authors">Authors</a></li>
        <li><a href="${pageContext.request.contextPath}/books" class="active">Books</a></li>
    </ul>
</nav>

<div class="container">
    <div class="card" style="max-width:680px; margin:0 auto;">
        <div class="card-header">
            <h1>${pageTitle}</h1>
            <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">&larr; Back</a>
        </div>
        <div class="card-body">

            <c:if test="${not empty errorMessage}">
                <div class="alert alert-danger">&#9888; ${errorMessage}</div>
            </c:if>

            <%-- Determine action URL before opening form tag --%>
            <c:choose>
                <c:when test="${book.id != null}">
                    <c:set var="formAction" value="${pageContext.request.contextPath}/books/${book.id}"/>
                </c:when>
                <c:otherwise>
                    <c:set var="formAction" value="${pageContext.request.contextPath}/books"/>
                </c:otherwise>
            </c:choose>

            <form:form modelAttribute="book" action="${formAction}" method="post">

                <div class="form-group">
                    <label class="form-label" for="title">
                        Book Title <span class="required">*</span>
                    </label>
                    <form:input path="title" id="title" cssClass="form-control"
                                placeholder="e.g. Pride and Prejudice"
                                cssErrorClass="form-control is-invalid"/>
                    <form:errors path="title" cssClass="invalid-feedback"/>
                </div>

                <div class="form-row">
                    <div class="form-group">
                        <label class="form-label" for="genre">
                            Genre <span class="required">*</span>
                        </label>
                        <form:input path="genre" id="genre" cssClass="form-control"
                                    placeholder="e.g. Fantasy"
                                    cssErrorClass="form-control is-invalid"/>
                        <form:errors path="genre" cssClass="invalid-feedback"/>
                    </div>
                    <div class="form-group">
                        <label class="form-label" for="publishedYear">
                            Published Year <span class="required">*</span>
                        </label>
                        <form:input path="publishedYear" id="publishedYear"
                                    cssClass="form-control" type="number"
                                    min="1000" max="2025" placeholder="e.g. 1997"
                                    cssErrorClass="form-control is-invalid"/>
                        <form:errors path="publishedYear" cssClass="invalid-feedback"/>
                    </div>
                </div>

                <div class="form-group">
                    <label class="form-label" for="isbn">
                        ISBN <span class="required">*</span>
                    </label>
                    <form:input path="isbn" id="isbn" cssClass="form-control"
                                placeholder="e.g. 978-0-439-70818-8"
                                cssErrorClass="form-control is-invalid"/>
                    <form:errors path="isbn" cssClass="invalid-feedback"/>
                </div>

                <div class="form-group">
                    <label class="form-label" for="authorId">
                        Author <span class="required">*</span>
                    </label>
                    <form:select path="author.id" id="authorId" cssClass="form-control"
                                 cssErrorClass="form-control is-invalid">
                        <form:option value="" label="-- Select Author --"/>
                        <c:forEach var="a" items="${authors}">
                            <form:option value="${a.id}" label="${a.name} (${a.nationality})"/>
                        </c:forEach>
                    </form:select>
                    <form:errors path="author" cssClass="invalid-feedback"/>
                </div>

                <div class="form-actions">
                    <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">Cancel</a>
                    <button type="submit" class="btn btn-primary">
                        <c:choose>
                            <c:when test="${book.id != null}">&#10003; Update Book</c:when>
                            <c:otherwise>&#43; Add Book</c:otherwise>
                        </c:choose>
                    </button>
                </div>

            </form:form>
        </div>
    </div>
</div>

</body>
</html>

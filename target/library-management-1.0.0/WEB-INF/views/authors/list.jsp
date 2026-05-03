<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Authors - LibraryMS</title>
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

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">&#10003; ${successMessage}</div>
    </c:if>

    <div class="card">
        <div class="card-header">
            <h1>Authors</h1>
            <a href="${pageContext.request.contextPath}/authors/new" class="btn btn-success">
                &#43; Add Author
            </a>
        </div>
        <div class="card-body">

            <!-- Search -->
            <form method="get" action="${pageContext.request.contextPath}/authors" class="search-bar">
                <input type="text" name="search" placeholder="Search by name..."
                       value="${search}" class="form-control">
                <button type="submit" class="btn btn-primary">Search</button>
                <c:if test="${not empty search}">
                    <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">Clear</a>
                </c:if>
            </form>

            <c:choose>
                <c:when test="${empty authors}">
                    <div class="empty-state">
                        <p>No authors found.</p>
                        <a href="${pageContext.request.contextPath}/authors/new" class="btn btn-primary">Add First Author</a>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="table-responsive">
                        <table>
                            <thead>
                                <tr>
                                    <th>#</th>
                                    <th>Name</th>
                                    <th>Email</th>
                                    <th>Nationality</th>
                                    <th>Birth Year</th>
                                    <th>Books</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="author" items="${authors}" varStatus="status">
                                    <tr>
                                        <td>${status.index + 1}</td>
                                        <td><strong>${author.name}</strong></td>
                                        <td>${author.email}</td>
                                        <td>
                                            <span class="badge badge-blue">${author.nationality}</span>
                                        </td>
                                        <td>${author.birthYear}</td>
                                        <td>
                                            <span class="badge badge-green">${author.books.size()} books</span>
                                        </td>
                                        <td>
                                            <div class="actions">
                                                <a href="${pageContext.request.contextPath}/authors/${author.id}"
                                                   class="btn btn-secondary btn-sm">View</a>
                                                <a href="${pageContext.request.contextPath}/authors/${author.id}/edit"
                                                   class="btn btn-warning btn-sm">Edit</a>
                                            </div>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                    <p style="margin-top:1rem; color:#718096; font-size:0.85rem;">
                        Showing ${authors.size()} author(s)
                    </p>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</div>

</body>
</html>

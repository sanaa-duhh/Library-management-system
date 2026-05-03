<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${author.name} - LibraryMS</title>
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
    <div class="card" style="max-width:760px; margin:0 auto;">
        <div class="card-header">
            <h1>${author.name}</h1>
            <div style="display:flex; gap:0.5rem;">
                <a href="${pageContext.request.contextPath}/authors/${author.id}/edit"
                   class="btn btn-warning">Edit</a>
                <a href="${pageContext.request.contextPath}/authors"
                   class="btn btn-secondary">&larr; Back</a>
            </div>
        </div>
        <div class="card-body">
            <div class="detail-grid" style="margin-bottom:2rem;">
                <div class="detail-item">
                    <label>Full Name</label>
                    <span>${author.name}</span>
                </div>
                <div class="detail-item">
                    <label>Email</label>
                    <span>${author.email}</span>
                </div>
                <div class="detail-item">
                    <label>Nationality</label>
                    <span><span class="badge badge-blue">${author.nationality}</span></span>
                </div>
                <div class="detail-item">
                    <label>Birth Year</label>
                    <span>${author.birthYear}</span>
                </div>
            </div>

            <h2 style="font-size:1.1rem; margin-bottom:1rem; color:#2d3748;">
                Books by ${author.name}
                <span class="badge badge-green" style="margin-left:0.5rem;">${author.books.size()}</span>
            </h2>

            <c:choose>
                <c:when test="${empty author.books}">
                    <div class="alert alert-info">No books linked to this author yet.</div>
                </c:when>
                <c:otherwise>
                    <div class="table-responsive">
                        <table>
                            <thead>
                                <tr>
                                    <th>#</th>
                                    <th>Title</th>
                                    <th>Genre</th>
                                    <th>Year</th>
                                    <th>ISBN</th>
                                    <th>Action</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="book" items="${author.books}" varStatus="s">
                                    <tr>
                                        <td>${s.index + 1}</td>
                                        <td><strong>${book.title}</strong></td>
                                        <td><span class="badge badge-purple">${book.genre}</span></td>
                                        <td>${book.publishedYear}</td>
                                        <td><code>${book.isbn}</code></td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/books/${book.id}/edit"
                                               class="btn btn-warning btn-sm">Edit</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</div>

</body>
</html>

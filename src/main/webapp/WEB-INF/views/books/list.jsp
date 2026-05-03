<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Books - LibraryMS</title>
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

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">&#10003; ${successMessage}</div>
    </c:if>

    <div class="card">
        <div class="card-header">
            <h1>Books Collection</h1>
            <a href="${pageContext.request.contextPath}/books/new" class="btn btn-success">
                &#43; Add Book
            </a>
        </div>
        <div class="card-body">

            <%-- Inner join result table (Book + Author details via custom JPQL query) --%>
            <p style="color:#718096; font-size:0.85rem; margin-bottom:1rem;">
                Results below are fetched using an <strong>INNER JOIN</strong> query
                between the Books and Authors tables.
            </p>

            <c:choose>
                <c:when test="${empty booksWithAuthors}">
                    <div class="empty-state">
                        <p>No books found in the collection.</p>
                        <a href="${pageContext.request.contextPath}/books/new" class="btn btn-primary">Add First Book</a>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="table-responsive">
                        <table>
                            <thead>
                                <tr>
                                    <th>#</th>
                                    <th>Title</th>
                                    <th>Author</th>
                                    <th>Nationality</th>
                                    <th>Genre</th>
                                    <th>Year</th>
                                    <th>ISBN</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="dto" items="${booksWithAuthors}" varStatus="status">
                                    <tr>
                                        <td>${status.index + 1}</td>
                                        <td><strong>${dto.bookTitle}</strong></td>
                                        <td>${dto.authorName}</td>
                                        <td><span class="badge badge-blue">${dto.authorNationality}</span></td>
                                        <td><span class="badge badge-purple">${dto.genre}</span></td>
                                        <td>${dto.publishedYear}</td>
                                        <td><code style="font-size:0.8rem;">${dto.isbn}</code></td>
                                        <td>
                                            <div class="actions">
                                                <a href="${pageContext.request.contextPath}/books/${dto.bookId}"
                                                   class="btn btn-secondary btn-sm">View</a>
                                                <a href="${pageContext.request.contextPath}/books/${dto.bookId}/edit"
                                                   class="btn btn-warning btn-sm">Edit</a>
                                            </div>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                    <p style="margin-top:1rem; color:#718096; font-size:0.85rem;">
                        Showing ${booksWithAuthors.size()} book(s)
                    </p>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</div>

</body>
</html>

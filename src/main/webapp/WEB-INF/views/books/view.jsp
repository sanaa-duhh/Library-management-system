<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${book.title} - LibraryMS</title>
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
            <h1>${book.title}</h1>
            <div style="display:flex; gap:0.5rem;">
                <a href="${pageContext.request.contextPath}/books/${book.id}/edit"
                   class="btn btn-warning">Edit</a>
                <a href="${pageContext.request.contextPath}/books"
                   class="btn btn-secondary">&larr; Back</a>
            </div>
        </div>
        <div class="card-body">
            <div class="detail-grid">
                <div class="detail-item">
                    <label>Title</label>
                    <span>${book.title}</span>
                </div>
                <div class="detail-item">
                    <label>Genre</label>
                    <span><span class="badge badge-purple">${book.genre}</span></span>
                </div>
                <div class="detail-item">
                    <label>Published Year</label>
                    <span>${book.publishedYear}</span>
                </div>
                <div class="detail-item">
                    <label>ISBN</label>
                    <span><code>${book.isbn}</code></span>
                </div>
                <div class="detail-item">
                    <label>Author</label>
                    <span>
                        <a href="${pageContext.request.contextPath}/authors/${book.author.id}"
                           style="color:#3182ce; text-decoration:none;">
                            ${book.author.name}
                        </a>
                    </span>
                </div>
                <div class="detail-item">
                    <label>Author Nationality</label>
                    <span><span class="badge badge-blue">${book.author.nationality}</span></span>
                </div>
            </div>
        </div>
    </div>
</div>

</body>
</html>

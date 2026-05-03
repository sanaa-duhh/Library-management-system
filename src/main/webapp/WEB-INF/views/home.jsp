<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Library Management System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <a class="navbar-brand" href="${pageContext.request.contextPath}/">
        &#128218; LibraryMS
    </a>
    <ul class="navbar-nav">
        <li><a href="${pageContext.request.contextPath}/" class="active">Home</a></li>
        <li><a href="${pageContext.request.contextPath}/authors">Authors</a></li>
        <li><a href="${pageContext.request.contextPath}/books">Books</a></li>
    </ul>
</nav>

<div class="container">
    <div class="hero">
        <h1>Library Management System</h1>
        <p>Manage your collection of books and authors with ease.</p>

        <div class="stat-grid">
            <div class="stat-card">
                <span class="stat-number">${totalAuthors}</span>
                <div class="stat-label">Authors Registered</div>
            </div>
            <div class="stat-card">
                <span class="stat-number">${totalBooks}</span>
                <div class="stat-label">Books in Collection</div>
            </div>
        </div>

        <div class="action-grid">
            <a href="${pageContext.request.contextPath}/authors" class="btn btn-primary btn-lg">
                &#128100; Manage Authors
            </a>
            <a href="${pageContext.request.contextPath}/books" class="btn btn-success btn-lg">
                &#128218; Manage Books
            </a>
            <a href="${pageContext.request.contextPath}/authors/new" class="btn btn-outline btn-lg">
                &#43; Add Author
            </a>
            <a href="${pageContext.request.contextPath}/books/new" class="btn btn-outline btn-lg">
                &#43; Add Book
            </a>
        </div>
    </div>
</div>

</body>
</html>

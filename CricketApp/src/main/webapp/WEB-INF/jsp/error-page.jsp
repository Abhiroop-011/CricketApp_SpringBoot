<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Error</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f8d7da; color: #721c24; padding: 40px; text-align: center; }
        .error-container { background: white; padding: 20px; border-radius: 8px; border: 1px solid #f5c6cb; display: inline-block; }
        a { display: inline-block; margin-top: 15px; padding: 10px 15px; background: #0056b3; color: white; text-decoration: none; border-radius: 4px; }
    </style>
</head>
<body>
    <div class="error-container">
        <h2>Oops! Something went wrong.</h2>
        <p><strong>Error Details:</strong> ${errorMessage}</p>
        <a href="/players">Return to Player List</a>
    </div>
</body>
</html>
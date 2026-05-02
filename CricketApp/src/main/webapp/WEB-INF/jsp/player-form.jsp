<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Save Player</title>
    <style>
        body { font-family: Arial; padding: 30px; }
        .form-group { margin-bottom: 15px; }
        input, select { width: 100%; padding: 8px; margin-top: 5px; }
        button { padding: 10px 15px; background: #0056b3; color: white; border: none; cursor: pointer; }
    </style>
</head>
<body>
    <h2>Save/Edit Player Details</h2>
    <form action="/players/save" method="post">
        <!-- Hidden ID field for updates -->
        <input type="hidden" name="id" value="${player.id}" />

        <div class="form-group">
            <label>Name:</label>
            <input type="text" name="name" value="${player.name}" required />
        </div>

        <div class="form-group">
            <label>Role:</label>
            <input type="text" name="role" value="${player.role}" placeholder="e.g. Right-arm medium" required />
        </div>

        <div class="form-group">
            <label>Team:</label>
            <select name="team" required>
                <c:forEach var="team" items="${teams}">
                    <option value="${team.id}" ${team.id == player.team.id ? 'selected' : ''}>
                        ${team.name}
                    </option>
                </c:forEach>
            </select>
        </div>

        <button type="submit">Save Player</button>
    </form>
</body>
</html>
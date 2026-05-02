<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Cricket Roster</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f4f9; padding: 20px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; background: white; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: left; }
        th { background-color: #0056b3; color: white; }
        .btn { padding: 8px 12px; background: #28a745; color: white; text-decoration: none; border-radius: 4px; }
        .edit-btn { background: #ffc107; color: black; }
    </style>
</head>
<body>
    <h2>Cricket Team Rosters (Custom Inner Join View)</h2>
    <a href="/players/new" class="btn">Add New Player</a>

    <table>
        <tr>
            <th>Player Name</th>
            <th>Role</th>
            <th>Team Name</th>
            <th>Actions</th>
        </tr>
        <c:forEach var="dto" items="${playersWithTeams}" varStatus="loop">
            <tr>
                <td>${dto.playerName}</td>
                <td>${dto.role}</td>
                <td>${dto.teamName}</td>
                <!-- Using allPlayers list to get the ID for the edit button -->
                <td><a href="/players/edit/${allPlayers[loop.index].id}" class="btn edit-btn">Edit</a></td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
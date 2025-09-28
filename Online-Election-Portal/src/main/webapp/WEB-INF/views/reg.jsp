<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration</title>
<script>
        function toggleCandidateFields() {
            var role = document.getElementById("role").value;
            var candidateFields = document.getElementById("candidateFields");
            candidateFields.style.display = role === "CANDIDATE" ? "block" : "none";
        }
    </script>
</head>
<body>
<h2>User Registration</h2>
    <form method="POST" action="register">
        <p>
            <label for="name">Name:</label>
            <input type="text" id="name" name="name" required>
        </p>
        <p>
            <label for="email">Email:</label>
            <input type="email" id="email" name="email" required>
        </p>
        <p>
            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required>
        </p>
        <p>
            <label for="dob">Date of Birth:</label>
            <input type="date" id="dob" name="dob" required>
        </p>
        <p>
            <label for="role">Role:</label>
            <select id="role" name="role" onchange="toggleCandidateFields()" required>
                <option value="">Select Role</option>
                <option value="VOTER">Voter</option>
                <option value="CANDIDATE">Candidate</option>
            </select>
        </p>
        <div id="candidateFields" style="display: none;">
            <p>
                <label for="party">Party Affiliation:</label>
                <input type="text" id="party" name="party">
            </p>
            <p>
                <label for="bio">Bio:</label>
                <textarea id="bio" name="bio" rows="4" cols="50"></textarea>
            </p>
        </div>
        <p>
            <input type="submit" value="Register">
        </p>
    </form>
</body>
</html>
# Work appointments: 
21/12: strucure of project is ready now keep working on it

### Task -2 
1. Delete the Appointment only if it exist, throw proper message if it doesn't -> done
2. Add validation for the response format, throw proper message if this doesn't match


### DTO
DTO Strategy (Simple & Clean)
For each resource, create 3 DTO types:
Purpose	DTO
Create / Update	Request DTO
Read / Response	Response DTO
Auth / Login	Auth DTO (later)

25th Dec: refactor endpoints and 

### Login procedure
High-level flow (Big Picture)
User (Angular)
↓ login (email + password)
Spring Boot
↓ validate credentials
↓ generate JWT token (contains userId)
Angular
↓ stores token
↓ sends token in every request
Spring Boot
↓ extracts userId from token
↓ fetches appointments for that user
### Decide authentication strategy

You have two options:

Option	Suitable for
Session-based auth	Simple MVC apps
JWT-based auth ✅	REST + Angular (YOUR CASE)
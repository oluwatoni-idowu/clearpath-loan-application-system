# Testing Checklist

## Environment
- [ ] MySQL Server is running.
- [ ] `loanapp` can connect to `loan_management_db`.
- [ ] Database password in `application.properties` is correct.
- [ ] Maven dependencies finish downloading.
- [ ] Spring Boot starts and reports Tomcat on port 8080.
- [ ] Home page opens at `http://localhost:8080`.

## Customer
- [ ] Customer can register.
- [ ] Duplicate email is rejected with a helpful message.
- [ ] Customer can sign in and sign out.
- [ ] Customer can submit a valid application.
- [ ] Invalid application values show validation messages.
- [ ] Customer sees only their own applications.
- [ ] Customer sees current status and officer note.

## Loan officer
- [ ] Demo officer can sign in.
- [ ] Officer sees the application dashboard and status counts.
- [ ] Officer can open an application and see customer/request details.
- [ ] Officer can set Under Review.
- [ ] Officer can set Approved and add a note.
- [ ] Officer can set Rejected and add a note.
- [ ] Customer sees the changed status and note after signing in again.

## Access checks
- [ ] A customer cannot open `/officer/dashboard`.
- [ ] An officer cannot open `/customer/dashboard`.
- [ ] A signed-out visitor is redirected to sign-in when opening a protected page.

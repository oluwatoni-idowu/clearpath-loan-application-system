# Project Overview

## Problem addressed
Loan requests handled entirely by messages, paper forms, or spreadsheets can be difficult for customers to track and for staff to review consistently. This prototype provides a central web-based workflow for submitting requests, viewing status, and recording officer decisions.

## Main users
- Customer: registers, signs in, submits a loan request, and tracks their own requests.
- Loan officer: reviews submitted requests, changes their status, and leaves a note.

## Main workflow
1. A customer creates an account.
2. The customer signs in and submits a loan application.
3. The application is stored with a Pending status.
4. An officer signs in and opens the application.
5. The officer changes the status to Under Review, Approved, or Rejected and may add a note.
6. The customer signs in again and sees the current status and note.

## Main data tables
- `web_users`: customer and officer accounts.
- `web_loan_applications`: each request, its customer, amount, stated income, repayment period, purpose, status, and officer note.

## Scope limits
This is a prototype for demonstrating Java web development, database integration, user roles, CRUD-style workflows, and a simple review process. It is not a credit scoring system and does not provide real financial services.

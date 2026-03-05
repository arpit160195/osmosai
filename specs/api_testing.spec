Leads API Automation
==========================
Tags: api

This specification covers the core API automation path: Login, Get Leads, Create Lead
It also includes negative login tests and role-based access verification.

Validating succesful login for Admin role
--------------------------------------------
* User tries to login successfully using the email "admin@company.com" and password "Admin@123" as a role of "Admin"

Validating succesful login for Manager role
--------------------------------------------
* User tries to login successfully using the email "qa@company.com" and password "password123" as a role of "Manager"

Validating succesful login for Viewer role
--------------------------------------------
* User tries to login successfully using the email "tester@company.com" and password "Test@456" as a role of "Viewer"

Validating login error for wrong credentials as email for Admin role
---------------------------------------------------------------------
* User tries to login with error credentials using email "admin123@company.com" and password "Admin@123" as a role of "Admin"

Validating login error for wrong credentials as password for Admin role
-------------------------------------------------------------------------------
* User tries to login with error credentials using email "admin@company.com" and password "Admin@1234" as a role of "Admin"

Validating login error for blank credentials as email for Manager role
------------------------------------------------------------------------------
* User tries to login with blank credentials using email "" and password "password123" as a role of "Manager"

Validating login error for blank credentials as password for Manager role
------------------------------------------------------------------------------
* User tries to login with blank credentials using email "qa@company.com" and password "" as a role of "Manager"

Validating login error for blank email and password for Viewer role
--------------------------------------------------------------------
* User tries to login with blank credentials using email "" and password "" as a role of "Viewer"

Validating login error for null credentials as email for Admin role
--------------------------------------------------------------------
* User tries to login with null credentials using email "" and password "Admin@123" as a role of "Admin"

Validating login error for null credentials as password for Admin role
-----------------------------------------------------------------------
* User tries to login with null credentials using email "admin@company.com" and password "" as a role of "Admin"

Validating login error for null credentials as both email and password for Manager role
----------------------------------------------------------------------------------------
* User tries to login with null credentials using email "" and password "" as a role of "Manager"

Validating login error for missing password using email for Admin role
-----------------------------------------------------------------------
* User tries to login with missing password using email "admin@company.com" as a role of "Admin"

Validating login error for missing password using email for Manager role
-------------------------------------------------------------------------
* User tries to login with missing password using email "qa@company.com" as a role of "Manager"

Validating login error for missing email using password for Admin role
-----------------------------------------------------------------------
* User tries to login with missing email using password "Admin@123" as a role of "Admin"

Validating login error for missing email using password for Manager role
-------------------------------------------------------------------------
* User tries to login with missing email using password "password123" as a role of "Manager"

Validating get Leads API with valid credentials and pagination
---------------------------------------------------------------
* User hits the api for fetching the leads with username: "admin@company.com" and password "Admin@123" and require the response page: "1" with pagesize of: "10"

Validating get Leads API with valid credentials and page 2
-----------------------------------------------------------
* User hits the api for fetching the leads with username: "admin@company.com" and password "Admin@123" and require the response page: "2" with pagesize of: "10"

Validating get Leads API with valid credentials and custom pageSize 20
-----------------------------------------------------------------------
* User hits the api for fetching the leads with username: "admin@company.com" and password "Admin@123" and require the response page: "1" with pagesize of: "20"

Validating get Leads API with valid credentials and custom pageSize 50
-----------------------------------------------------------------------
* User hits the api for fetching the leads with username: "admin@company.com" and password "Admin@123" and require the response page: "1" with pagesize of: "50"

Validating get Leads API for Manager role
------------------------------------------
* User hits the api for fetching the leads with username: "qa@company.com" and password "password123" and require the response page: "1" with pagesize of: "10"

Validating get Leads API for Viewer role
-----------------------------------------
* User hits the api for fetching the leads with username: "tester@company.com" and password "Test@456" and require the response page: "1" with pagesize of: "10"

Validating get Leads API without pagination parameters
-------------------------------------------------------
* User fetches leads with email "admin@company.com" and password "Admin@123" without pagination parameters

Validating get Leads API with custom page parameter
----------------------------------------------------
* User fetches leads with email "admin@company.com" and password "Admin@123" with page "3" and default pageSize

Validating get Leads API with custom pageSize parameter
--------------------------------------------------------
* User fetches leads with email "admin@company.com" and password "Admin@123" with default page and custom pageSize "15"

Validating lead creation with valid data by Admin
--------------------------------------------------
* User creates a lead with valid data using email "admin@company.com" and password "Admin@123" using below table data
| name | email | priority | status | isQualified | emailOptIn | notes |
|------|-------|----------|--------|-------------|------------|-------|
| John Wickabc | johnwick1@example.com | High | New | false | false | Success creation |

Validating lead creation with valid data by Manager
----------------------------------------------------
* User creates a lead with valid data using email "qa@company.com" and password "password123" using below table data
| name | email | priority | status | isQualified | emailOptIn | notes |
|------|-------|----------|--------|-------------|------------|-------|
| Adam Sandlerabc | adamsandler1@example.com | High | New | false | false | Success creation |

Validating lead creation with empty name field
-----------------------------------------------
* User creates a lead with empty name field as per given table
| name | email | priority | status | isQualified | emailOptIn | notes |
|------|-------|----------|--------|-------------|------------|-------|
|   | test1@example.com | Medium | New | false | false | Test |

Validating lead creation with empty email field
------------------------------------------------
* User creates a lead with empty email field as per given table
| name | email | priority | status | isQualified | emailOptIn | notes |
|------|-------|----------|--------|-------------|------------|-------|
| John Doeabc |   | Medium | New | false | false | Test |

Validating lead creation with invalid email format - missing @
--------------------------------------------------------------
* User creates a lead with invalid email format as per given table
| name | email | priority | status | isQualified | emailOptIn | notes |
|------|-------|----------|--------|-------------|------------|-------|
| John Doeabc | john.doeeample.com | Medium | New | false | false | Test |

Validating lead creation with invalid email format - missing domain
-------------------------------------------------------------------
* User creates a lead with invalid email format as per given table
| name | email | priority | status | isQualified | emailOptIn | notes |
|------|-------|----------|--------|-------------|------------|-------|
| John Doe | john.doe@ | Medium | New | false | false | Test |

Validating lead creation with invalid email format - only @
-----------------------------------------------------------
* User creates a lead with invalid email format as per given table
| name | email | priority | status | isQualified | emailOptIn | notes |
|------|-------|----------|--------|-------------|------------|-------|
| John Doe | @ | Medium | New | false | false | Test |

Validating lead creation with invalid priority - Urgent
-------------------------------------------------------
* User creates a lead with invalid priority as per given table
| name | email | priority | status | isQualified | emailOptIn | notes |
|------|-------|----------|--------|-------------|------------|-------|
| John Doedef | test146@example.com | Urgent | New | false | false | Test |

Validating lead creation with invalid priority - Top
----------------------------------------------------
* User creates a lead with invalid priority as per given table
| name | email | priority | status | isQualified | emailOptIn | notes |
|------|-------|----------|--------|-------------|------------|-------|
| John Doeuyt | test876@example.com | Top | New | false | false | Test |

Validating lead creation with invalid priority - empty string
-------------------------------------------------------------
* User creates a lead with invalid priority as per given table
| name | email | priority | status | isQualified | emailOptIn | notes |
|------|-------|----------|--------|-------------|------------|-------|
| John Doemnb | test654@example.com |   | New | false | false | Test |

Validating lead creation with invalid status - In Progress
-----------------------------------------------------------
* User creates a lead with invalid status as per given table
| name | email | priority | status | isQualified | emailOptIn | notes |
|------|-------|----------|--------|-------------|------------|-------|
| John Doeljk | test98@example.com | Medium | In Progress | false | false | Test |

Validating lead creation with invalid status - Closed
------------------------------------------------------
* User creates a lead with invalid status as per given table
| name | email | priority | status | isQualified | emailOptIn | notes |
|------|-------|----------|--------|-------------|------------|-------|
| John Doejib | test746@example.com | Medium | Closed | false | false | Test |

Validating lead creation with very long name
---------------------------------------------
* User creates a lead with very long name as per given table
| name | email | priority | status | isQualified | emailOptIn | notes |
|------|-------|----------|--------|-------------|------------|-------|
| AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA | test@example.com | Medium | New | false | false | Test |

Validating lead creation with special characters in name
--------------------------------------------------------
* User creates a lead with special characters in name as per given table
|           name        |           email            |  priority  |  status  | isQualified | emailOptIn | notes |
|------------------|---------------------|----------|---------|------------|-------------|-------|
| John@#$%^&*() | test@example.com | Medium |   New   |     false      |    false        |  Test |

Validating lead creation with all fields empty
-----------------------------------------------
* User creates a lead with all fields empty as per given table
| name | email | priority | status | isQualified | emailOptIn | notes |
|------|-------|----------|--------|-------------|------------|-------|
|   |   |   |   |   |   |   |

Validating lead creation as non-admin user with valid credentials
------------------------------------------------------------------
* User attempts to create a lead as non-admin user with email "tester@company.com" and password "Test@456" using below table data
| name | email | priority | status | isQualified | emailOptIn | notes |
|------|-------|----------|--------|-------------|------------|-------|
| Brad Pitthvu | brad.pitt345@example.com | High | New | true | true | cannot be created |

Validating lead creation as admin user with custom data and verifies the lead count is updated
------------------------------------------------------------------------------------
* User hits the api for fetching the leads with username: "admin@company.com" and password "Admin@123" and require the response page: "1" with pagesize of: "1000"
* User creates a lead with valid data using email "admin@company.com" and password "Admin@123" using below table data
| name | email | priority | status | isQualified | emailOptIn | notes |
|------|-------|----------|--------|-------------|------------|-------|
| Brad Pittsez | brad.pitt78@example.com | High | New | true | true | can be created |
* User updates the value of totalsize by incrementing it by 1 and stores it as "updatedTotalSize"
* User hits the api for fetching the leads with username: "admin@company.com" and password "Admin@123" and require the response page: "1" with pagesize of: "1000" and verifies totalsize: "updatedTotalSize"

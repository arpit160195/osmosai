Lead Management UI Automation
==============================
Tags: ui

This specification covers the core UI automation path: Login → Create Lead → List Lead.
It also includes negative login tests and role-based access verification.

## Scenario: Admin Login → Create Lead → Verify Lead in List

* User logs in with email "admin@company.com" and password "Admin@123"
* User should see the dashboard
* User should see leads in the list
* User navigates to create lead page
* User creates a new lead with name "UI Test Lead Admin" email "ui.test.admin@example.com" priority "High" status "New" and notes "Created via UI automation"
* User should see the dashboard
* User should see lead "UI Test Lead Admin" in the leads list

## Scenario: Manager Login → Create Lead → Verify Lead in List

* User logs in with email "qa@company.com" and password "password123"
* User should see the dashboard
* User should see leads in the list
* User navigates to create lead page
* User creates a new lead with name "UI Test Lead Manager" email "ui.test.mgr@example.com" priority "Medium" status "Contacted" and notes "Created by Manager via UI"
* User should see the dashboard
* User should see lead "UI Test Lead Manager" in the leads list

## Scenario: Viewer Login → Verify Dashboard and Leads List

* User logs in with email "tester@company.com" and password "Test@456"
* User should see the dashboard
* User should see leads in the list

## Scenario: Admin Login → Verify Dashboard Leads

* User logs in with email "admin@company.com" and password "Admin@123" as "Admin"
* User should see the dashboard
* User should see leads in the list

## Scenario: Login with wrong password shows error

* User tries to login with invalid email "admin@company.com" and password "wrongpass"

## Scenario: Login with unregistered email shows error

* User tries to login with invalid email "unknown@test.com" and password "password123"

## Scenario: Login with empty fields shows error

* User tries to login with invalid email "" and password ""


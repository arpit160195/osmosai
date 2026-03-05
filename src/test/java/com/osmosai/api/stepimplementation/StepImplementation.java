package com.osmosai.api.stepimplementation;

import com.osmosai.api.stepaction.StepAction;
import com.thoughtworks.gauge.Step;
import com.thoughtworks.gauge.Table;
import com.thoughtworks.gauge.datastore.ScenarioDataStore;
import org.testng.Assert;

public class StepImplementation {

    public StepAction action = new StepAction();

    // ============ LOGIN API TEST CASES ============

    @Step("User tries to login successfully using the email <email> and password <password> as a role of <role>")
    public void leadsSuccessfulLogin(String email, String password, String role) {
        action.leadsSuccessfulLogin(email, password, role);
    }

    @Step("User tries to login with error credentials using email <email> and password <password> as a role of <role>")
    public void leadsErrorLoginWithErrorCreds(String email, String password, String role) {
        action.leadsErrorLoginWithErrorCreds(email, password, role);
    }

    @Step("User tries to login with blank credentials using email <email> and password <password> as a role of <role>")
    public void leadsErrorLoginWithBlankCreds(String email, String password, String role) {
        action.leadsErrorLoginWithBlankCreds(email, password, role);
    }

    @Step("User tries to login with null credentials using email <email> and password <password> as a role of <role>")
    public void leadsErrorLoginWithNullCreds(String email, String password, String role) {
        password = null;
        action.leadsErrorLoginWithNullCreds(email, password, role);
    }

    @Step("User tries to login with missing password using email <email> as a role of <role>")
    public void leadsErrorLoginWithMissingPassword(String email, String role) {
        action.leadsErrorLoginWithMissingPassword(email, role);
    }

    @Step("User tries to login with missing email using password <password> as a role of <role>")
    public void leadsErrorLoginWithMissingEmail(String password, String role) {
        action.leadsErrorLoginWithMissingEmail(password, role);
    }

    // ============ GET LEADS API TEST CASES ============

    @Step("User hits the api for fetching the leads with username: <username> and password <password> and require the response page: <page> with pagesize of: <pageSize>")
    public void getLeads(String email, String password, int page, int pageSize) {
        action.getLeads(email, password, page, pageSize);
    }

    @Step("User fetches leads with email <email> and password <password> without pagination parameters")
    public void getLeadsWithoutPagination(String email, String password) {
        action.getLeads(email, password, 0, 0);
    }

    @Step("User fetches leads with email <email> and password <password> with page <page> and default pageSize")
    public void getLeadsWithCustomPage(String email, String password, int page) {
        action.getLeads(email, password, page, 10);
    }

    @Step("User fetches leads with email <email> and password <password> with default page and custom pageSize <pageSize>")
    public void getLeadsWithCustomPageSize(String email, String password, int pageSize) {
        action.getLeads(email, password, 1, pageSize);
    }

    // ============ CREATE LEAD API TEST CASES ============

    @Step("User creates a lead with valid data using email <email> and password <password> using below table data <table>")
    public void leadCreationWithValidData(String email, String password, Table table) {
        try {
            action.leadCreation(email, password, table);
        } catch (Exception e) {
            throw new RuntimeException("Lead creation failed: " + e.getMessage());
        }
    }

    @Step("User attempts to create a lead as non-admin user with email <email> and password <password> using below table data <table>")
    public void nonAdminLeadCreationWithValidData(String email, String password, Table table) {
        try {
            action.leadErrorCreation(email, password, table, 400, "Validation failed");
        } catch (Exception e) {
            throw new RuntimeException("Lead creation failed: " + e.getMessage());
        }
    }

    @Step("User creates a lead with empty name field as per given table <Table>")
    public void leadCreationWithEmptyName(Table table) {
        try {
            action.leadErrorCreation("admin@company.com", "Admin@123", table, 400, "Validation failed");
        } catch (Exception e) {
            throw new RuntimeException("Lead creation failed: " + e.getMessage());
        }
    }

    @Step("User creates a lead with empty email field as per given table <Table>")
    public void leadCreationWithEmptyEmail(Table table) {
        try {
            action.leadErrorCreation("admin@company.com", "Admin@123", table, 400, "Validation failed");
        } catch (Exception e) {
            throw new RuntimeException("Lead creation failed: " + e.getMessage());
        }
    }

    @Step("User creates a lead with invalid email format as per given table <Table>")
    public void leadCreationWithInvalidEmail(Table table) {
        try {
            action.leadErrorCreation("admin@company.com", "Admin@123", table, 400, "Validation failed");
        } catch (Exception e) {
            throw new RuntimeException("Lead creation failed: " + e.getMessage());
        }
    }

    @Step("User creates a lead with invalid priority as per given table <Table>")
    public void leadCreationWithInvalidPriority(Table table) {
        try {
            action.leadErrorCreation("admin@company.com", "Admin@123", table, 400, "Validation failed");
        } catch (Exception e) {
            throw new RuntimeException("Lead creation failed: " + e.getMessage());
        }
    }

    @Step("User creates a lead with invalid status as per given table <Table>")
    public void leadCreationWithInvalidStatus(Table table) {
        try {
            action.leadErrorCreation("admin@company.com", "Admin@123", table, 400, "Validation failed");
        } catch (Exception e) {
            throw new RuntimeException("Lead creation failed: " + e.getMessage());
        }
    }

    @Step("User creates a lead with very long name as per given table <Table>")
    public void leadCreationWithVeryLongName(Table table) {
        String longName = "A".repeat(500);
        try {
            action.leadErrorCreation("admin@company.com", "Admin@123", table, 400, "Validation failed");
        } catch (Exception e) {
            throw new RuntimeException("Lead creation failed: " + e.getMessage());
        }
    }

    @Step("User creates a lead with special characters in name as per given table <Table>")
    public void leadCreationWithSpecialCharactersInName(Table table) {
        try {
            action.leadErrorCreation("admin@company.com", "Admin@123", table, 400, "Validation failed");
        } catch (Exception e) {
            throw new RuntimeException("Lead creation failed: " + e.getMessage());
        }
    }

    @Step("User creates a lead with all fields empty as per given table <Table>")
    public void leadCreationWithAllEmptyFields(Table table) {
        try {
            action.leadErrorCreation("admin@company.com", "Admin@123", table, 400, "Validation failed");
        } catch (Exception e) {
            throw new RuntimeException("Lead creation failed: " + e.getMessage());
        }
    }

    @Step("User updates the value of totalsize by incrementing it by 1 and stores it as <updatedTotalSize>")
    public void setUpdatedPageSize(String updatedPageSize) {
        action.setUpdatedPageSize(updatedPageSize);
    }

    @Step("User hits the api for fetching the leads with username: <username> and password <password> and require the response page: <page> with pagesize of: <pageSize> and verifies totalsize: <updatedTotalSize>")
    public void getLeadsAndVerify(String email, String password, int page, int pageSize, String updatedTotalSize) {
        action.getLeads(email, password, page, pageSize);
        Assert.assertEquals(ScenarioDataStore.get("totalSize"),ScenarioDataStore.get(updatedTotalSize));
    }
}

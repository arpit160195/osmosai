package com.osmosai.api.stepaction;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.osmosai.api.factory.ServiceFactory;
import com.osmosai.api.modals.request.LeadCreateRequest;
import com.osmosai.api.modals.request.LeadLoginRequest;
import com.osmosai.api.modals.response.LeadCreateApiResponse;
import com.osmosai.api.modals.response.LeadGetResponse;
import com.osmosai.api.modals.response.LoginResponse;
import com.osmosai.api.services.AuthService;
import com.osmosai.api.services.LeadService;
import com.thoughtworks.gauge.Gauge;
import com.thoughtworks.gauge.Scenario;
import com.thoughtworks.gauge.Table;
import com.thoughtworks.gauge.TableCell;
import com.thoughtworks.gauge.datastore.ScenarioDataStore;
import org.testng.Assert;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StepAction {

    // AuthService doesn't need authentication - uses NoAuthStrategy for login
    AuthService authService = ServiceFactory.getAuthService(null);
    // LeadService will be initialized after login with the bearer token
    LeadService leadService;

    public void leadsSuccessfulLogin(String email, String password, String role) {
        LeadLoginRequest freshLoginBody = new LeadLoginRequest();
        freshLoginBody.setEmail(email);
        freshLoginBody.setPassword(password);
        LoginResponse response = authService.login(freshLoginBody);
        Assert.assertTrue(response.getSuccess());
        Assert.assertEquals(role.toLowerCase(), response.getRole().toLowerCase());
        Assert.assertEquals(email, response.getEmail());
        Gauge.writeMessage("Successfully logged in for the role: " + role);
    }

    public void leadsErrorLoginWithErrorCreds(String email, String password, String role) {
        LeadLoginRequest freshLoginBody = new LeadLoginRequest();
        freshLoginBody.setEmail(email);
        freshLoginBody.setPassword(password);
        LoginResponse response = authService.loginError(freshLoginBody, 401);
        Assert.assertFalse(response.getSuccess());
        Assert.assertEquals("Invalid credentials", response.getError());
        Gauge.writeMessage("Successfully errored out with wrong password while logging for the role: " + role);
    }

    public void leadsErrorLoginWithBlankCreds(String email, String password, String role) {
        LeadLoginRequest freshLoginBody = new LeadLoginRequest();
        freshLoginBody.setEmail(email);
        freshLoginBody.setPassword(password);
        LoginResponse response = authService.loginError(freshLoginBody, 400);
        Assert.assertFalse(response.getSuccess());
        Assert.assertEquals("Email and password are required", response.getError());
        Gauge.writeMessage("Successfully errored out with blank creds while logging for the role: " + role);
    }

    public void leadsErrorLoginWithNullCreds(String email, String password, String role) {
        LeadLoginRequest freshLoginBody = new LeadLoginRequest();
        freshLoginBody.setEmail(email);
        freshLoginBody.setPassword(password);
        LoginResponse response = authService.loginError(freshLoginBody, 400);
        Assert.assertFalse(response.getSuccess());
        Assert.assertEquals("Email and password are required", response.getError());
        Gauge.writeMessage("Successfully errored out with null creds while logging for the role: " + role);
    }

    public void leadsErrorLoginWithMissingPassword(String email, String role) {
        LeadLoginRequest freshLoginBody = new LeadLoginRequest();
        freshLoginBody.setEmail(email);
        LoginResponse response = authService.loginError(freshLoginBody, 400);
        Assert.assertFalse(response.getSuccess());
        Assert.assertNotNull(response.getError(), "Error message should not be null");
        Gauge.writeMessage("Successfully errored out with missing password while logging for the role: " + role);
    }

    public void leadsErrorLoginWithMissingEmail(String password, String role) {
        LeadLoginRequest freshLoginBody = new LeadLoginRequest();
        freshLoginBody.setPassword(password);
        LoginResponse response = authService.loginError(freshLoginBody, 400);
        Assert.assertFalse(response.getSuccess());
        Assert.assertNotNull(response.getError(), "Error message should not be null");
        Gauge.writeMessage("Successfully errored out with missing email while logging for the role: " + role);
    }

    public LoginResponse leadsLoginAndReturn(String email, String password) {
        System.out.println("in leadsLoginAndReturn func");
        Gauge.writeMessage("Attempting login with email: " + email);

        LeadLoginRequest freshLoginBody = new LeadLoginRequest();
        freshLoginBody.setEmail(email);
        freshLoginBody.setPassword(password);

        System.out.println("Calling authService.login()...");
        LoginResponse response = authService.login(freshLoginBody);

        System.out.println("Login response received");
        System.out.println("Token: " + response.getToken());
        System.out.println("Success: " + response.getSuccess());
        System.out.println("Role: " + response.getRole());

        Assert.assertTrue(response.getSuccess(), "Login should be successful");

        Gauge.writeMessage("Successfully logged in with token: " + response.getToken());
        return response;
    }

    public void leadCreation(String email, String password, Table table) throws JsonProcessingException {
        LoginResponse loginResponse = leadsLoginAndReturn(email, password);

        String responseRole = loginResponse.getRole();

        leadSuccessfullCreation(loginResponse, table, responseRole);
    }

    public void leadSuccessfullCreation(LoginResponse loginResponse, Table table, String role) throws JsonProcessingException {
        List<String> columnNames = table.getColumnNames();
        List<TableCell> valueList = table.getTableRows().get(0).getTableCells();

        Map<String, String> jsonMap = new HashMap<>();
        for (int i = 0; i < columnNames.size(); i++) {
            jsonMap.put(columnNames.get(i).trim(), valueList.get(i).getValue().trim());
        }

        LeadCreateRequest leadCreateRequest = buildLeadCreateRequest(jsonMap);

        // Use BearerTokenAuthStrategy with token from login
        String token = loginResponse.getToken();
        String bearerToken;
        if (token.startsWith("Bearer ")) {
            bearerToken = token;
        } else {
            bearerToken = "Bearer " + token;
        }
        leadService = ServiceFactory.getLeadService(bearerToken);
        LeadCreateApiResponse response = leadService.createLead(leadCreateRequest);

        System.out.println("response received is: " + response.isSuccess());
        Assert.assertTrue(response.isSuccess(), "Lead creation should be successful");
        if (jsonMap.get("name") != null && !jsonMap.get("name").isEmpty()) {
            Assert.assertEquals(response.getLead().getName(), jsonMap.get("name"));
        }
        if (jsonMap.get("email") != null && !jsonMap.get("email").isEmpty()) {
            Assert.assertEquals(response.getLead().getEmail(), jsonMap.get("email"));
        }
        Gauge.writeMessage("Successfully create the Leads with provided data by the role: " + role);
    }

    public void leadErrorCreation(String email, String password, Table table, int statusCode, String error) throws JsonProcessingException {
        LoginResponse loginResponse = leadsLoginAndReturn(email, password);

        String responseRole = loginResponse.getRole();
        leadFailedCreation(loginResponse, table, responseRole, statusCode, error);
    }

    public void leadFailedCreation(LoginResponse loginResponse, Table table, String role, int statusCode, String error) throws JsonProcessingException {
        List<String> columnNames = table.getColumnNames();
        List<TableCell> valueList = table.getTableRows().get(0).getTableCells();

        Map<String, String> jsonMap = new HashMap<>();
        for (int i = 0; i < columnNames.size(); i++) {
            jsonMap.put(columnNames.get(i).trim(), valueList.get(i).getValue().trim());
        }

        LeadCreateRequest leadCreateRequest = buildLeadCreateRequest(jsonMap);

        // Use BearerTokenAuthStrategy with token from login
        String token = loginResponse.getToken();
        String bearerToken;
        if (token.startsWith("Bearer ")) {
            bearerToken = token;
        } else {
            bearerToken = "Bearer " + token;
        }
        leadService = ServiceFactory.getLeadService(bearerToken);
        LeadCreateApiResponse response = leadService.createLeadError(leadCreateRequest, statusCode);

        Assert.assertEquals(error, response.getError());

        Assert.assertFalse(response.isSuccess());
        Gauge.writeMessage("Successfully validated the creation of leads for role: " + role + " is not allowed");
    }

    private LeadCreateRequest buildLeadCreateRequest(Map<String, String> jsonMap) {
        LeadCreateRequest request = new LeadCreateRequest();
        request.setName(jsonMap.getOrDefault("name", ""));
        request.setEmail(jsonMap.getOrDefault("email", ""));
        request.setPriority(jsonMap.getOrDefault("priority", ""));
        request.setStatus(jsonMap.getOrDefault("status", ""));
        request.setNotes(jsonMap.getOrDefault("notes", ""));

        String isQualifiedStr = jsonMap.getOrDefault("isQualified", "false");
        request.setQualified("true".equalsIgnoreCase(isQualifiedStr));

        String emailOptInStr = jsonMap.getOrDefault("emailOptIn", "false");
        request.setEmailOptIn("true".equalsIgnoreCase(emailOptInStr));

        return request;
    }

    public void getLeads(String email, String password, int page, int pageSize) {
        Map<String, LeadGetResponse> getLeadList = new HashMap<>();
        HashMap<String, Integer> queryParams = new HashMap<>();

        if(!(page == 0 && pageSize ==0)){
            queryParams.put("page", page);
            queryParams.put("pageSize", pageSize);
        }
        // Step 1: Login using NoAuthStrategy
        LoginResponse loginResponse = leadsLoginAndReturn(email, password);

        // Step 2: Create LeadService with Bearer Token from login response
        String token = loginResponse.getToken();
        System.out.println("Token from login: " + token);

        // Check if token already has Bearer prefix, if not add it
        String bearerToken;
        if (token.startsWith("Bearer ")) {
            bearerToken = token;
        } else {
            bearerToken = "Bearer " + token;
        }

        System.out.println("Bearer token to use: " + bearerToken);
        leadService = ServiceFactory.getLeadService(bearerToken);

        if(queryParams.isEmpty()){
            getLeadList = leadService.getLead();
            page = 1;
            pageSize = 10 ; //default value
        } else{
            getLeadList = leadService.getLeadWithParam(queryParams);
        }

        // Validate that we received leads
        Assert.assertNotNull(getLeadList, "Lead list should not be null");
        if (!getLeadList.isEmpty()) {
            getLeadList.forEach((leadId, leadResponse) -> {
                Assert.assertNotNull(leadId, "Lead ID should not be null");
                Assert.assertNotNull(leadResponse, "Lead response should not be null");
                Assert.assertNotNull(leadResponse.getName(), "Lead name should not be null");
                Assert.assertNotNull(leadResponse.getEmail(), "Lead email should not be null");
            });
        }
        ScenarioDataStore.put("totalSize",getLeadList.size());
        Gauge.writeMessage("Successfully validated the get lead response with " + getLeadList.size() + " leads");
    }


    public void setUpdatedPageSize(String updatedPageSize){
        int size = Integer.parseInt(ScenarioDataStore.get("totalSize").toString());
        ScenarioDataStore.put(updatedPageSize,size+1);
    }
}

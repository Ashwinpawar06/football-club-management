package com.footballmanager.controller;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.json.JSONObject;

public class AuthController {

    private String API_KEY = "AIzaSyC9ToDU3O0j3FiIkBMOw8jdL2_QNrDVnb0";

    private static String idToken;
    private static String localId;
    private static String email;
    private static String lastErrorMessage;

    public boolean signUp(String email, String password) {

        JSONObject payload = new JSONObject()
                .put("email", email)
                .put("password", password)
                .put("returnSecureToken", true);

        try {

            HttpClient client = HttpClient.newHttpClient();

            URI uri = URI.create(
                    "https://identitytoolkit.googleapis.com/v1/accounts:signUp?key="
                            + API_KEY);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(payload.toString()))
                    .build();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString());

            System.out.println(response.statusCode());
            System.out.println(response.body());

            if (response.statusCode() == 200) {
                JSONObject result = new JSONObject(response.body());
                idToken = result.getString("idToken");
                localId = result.getString("localId");
                AuthController.email = result.getString("email");
                lastErrorMessage = null;
                return true;
            }

            lastErrorMessage = extractFirebaseError(response.body());
            return false;

        } catch (Exception e) {
            e.printStackTrace();
            lastErrorMessage = e.getMessage();
        }

        return false;
    }

    public boolean signIn(String email, String password) {

        JSONObject payload = new JSONObject()
                .put("email", email)
                .put("password", password)
                .put("returnSecureToken", true);

        try {

            HttpClient client = HttpClient.newHttpClient();

            URI uri = URI.create(
                    "https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key="
                            + API_KEY);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(payload.toString()))
                    .build();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString());

            System.out.println(response.statusCode());
            System.out.println(response.body());

            if (response.statusCode() == 200) {
                JSONObject result = new JSONObject(response.body());
                idToken = result.getString("idToken");
                localId = result.getString("localId");
                AuthController.email = result.getString("email");
                lastErrorMessage = null;
                return true;
            }

            lastErrorMessage = extractFirebaseError(response.body());
            return false;

        } catch (Exception e) {
            e.printStackTrace();
            lastErrorMessage = e.getMessage();
        }

        return false;
    }

    private String extractFirebaseError(String responseBody) {
        try {
            JSONObject result = new JSONObject(responseBody);
            if (result.has("error") && !result.isNull("error")) {
                JSONObject error = result.getJSONObject("error");
                if (error.has("message") && !error.isNull("message")) {
                    return error.getString("message");
                }
            }
        } catch (Exception ignored) {
            // ignore invalid JSON payloads and fall back to raw response
        }

        return responseBody == null || responseBody.trim().isEmpty() ? "Firebase authentication failed." : responseBody;
    }

    public static String getIdToken() {
        return idToken;
    }

    public static String getLocalId() {
        return localId;
    }

    public static String getEmail() {
        return email;
    }

    public static String getLastErrorMessage() {
        return lastErrorMessage;
    }
}
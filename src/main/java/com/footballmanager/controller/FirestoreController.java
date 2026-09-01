package com.footballmanager.controller;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.json.JSONObject;

public class FirestoreController {

    private String PROJECT_ID =
            "football-club-management-d22f6";
///////////////////////////////////////////////
/// SAVE USER
    public boolean saveUser(
            String localId,
            String name,
            String email,
            String role,
            String idToken) {

        JSONObject fields = new JSONObject()

                .put("name",
                        new JSONObject()
                                .put("stringValue", name))

                .put("email",
                        new JSONObject()
                                .put("stringValue", email))

                .put("role",
                        new JSONObject()
                                .put("stringValue", role));

        JSONObject payload = new JSONObject()
                .put("fields", fields);

        try {

            HttpClient client =
                    HttpClient.newHttpClient();

            URI uri = URI.create(
                    "https://firestore.googleapis.com/v1/projects/"
                            + PROJECT_ID
                            + "/databases/(default)/documents/users/"
                            + localId
            );

            HttpRequest request =
                    HttpRequest.newBuilder()
                            .uri(uri)
                            .header(
                                    "Content-Type",
                                    "application/json"
                            )
                            .header(
                                    "Authorization",
                                    "Bearer " + idToken
                            )
                            .method(
                                    "PATCH",
                                    HttpRequest.BodyPublishers
                                            .ofString(
                                                    payload.toString()
                                            )
                            )
                            .build();

            HttpResponse<String> response =
                    client.send(
                            request,
                            HttpResponse.BodyHandlers
                                    .ofString()
                    );

            System.out.println(
                    "Firestore Save Status: "
                            + response.statusCode()
            );

            System.out.println(
                    "Firestore Save Response: "
                            + response.body()
            );

            if (response.statusCode() == 200) {

                return true;

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }

    public String getUserRole(
            String localId,
            String idToken) {

        try {

            HttpClient client =
                    HttpClient.newHttpClient();

            URI uri = URI.create(
                    "https://firestore.googleapis.com/v1/projects/"
                            + PROJECT_ID
                            + "/databases/(default)/documents/users/"
                            + localId
            );

            HttpRequest request =
                    HttpRequest.newBuilder()
                            .uri(uri)
                            .header(
                                    "Authorization",
                                    "Bearer " + idToken
                            )
                            .GET()
                            .build();

            HttpResponse<String> response =
                    client.send(
                            request,
                            HttpResponse.BodyHandlers
                                    .ofString()
                    );

            System.out.println(
                    "Firestore Get Status: "
                            + response.statusCode()
            );

            System.out.println(
                    "Firestore Get Response: "
                            + response.body()
            );

            if (response.statusCode() == 200) {
                JSONObject result = new JSONObject(response.body());
                if (!result.has("fields") || result.isNull("fields")) {
                    return "USER_PROFILE_NOT_FOUND";
                }

                JSONObject fields = result.getJSONObject("fields");
                if (!fields.has("role") || fields.isNull("role")) {
                    return "USER_PROFILE_NOT_FOUND";
                }

                JSONObject roleField = fields.getJSONObject("role");
                if (roleField.has("stringValue") && !roleField.isNull("stringValue")) {
                    return roleField.getString("stringValue");
                }

                return "USER_PROFILE_NOT_FOUND";
            }

            if (response.statusCode() == 404) {
                return "USER_PROFILE_NOT_FOUND";
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public Object collection(String string) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'collection'");
    }
}


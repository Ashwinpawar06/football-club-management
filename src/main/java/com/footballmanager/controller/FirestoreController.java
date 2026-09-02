package com.footballmanager.controller;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class FirestoreController {

    private static final String PROJECT_ID =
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

        Map<String, String> profile = getUserProfile(localId, idToken);
        return profile.get("role");
    }

    public Map<String, String> getUserProfile(
            String localId,
            String idToken) {

        if (localId == null || localId.isBlank() || idToken == null || idToken.isBlank()) {
            return Collections.emptyMap();
        }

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

            if (response.statusCode() == 200) {
                JSONObject result = new JSONObject(response.body());
                if (!result.has("fields") || result.isNull("fields")) {
                    return Collections.emptyMap();
                }

                JSONObject fields = result.getJSONObject("fields");
                Map<String, String> profile = new HashMap<>();
                for (String field : new String[] {"name", "email", "role", "clubId", "playerId", "coachId"}) {
                    String value = readFirestoreString(fields, field);
                    if (value != null) {
                        profile.put(field, value);
                    }
                }
                return profile;
            }

            if (response.statusCode() == 404) {
                return Collections.emptyMap();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return Collections.emptyMap();
    }

    private String readFirestoreString(JSONObject fields, String fieldName) {
        if (!fields.has(fieldName) || fields.isNull(fieldName)) {
            return null;
        }
        JSONObject value = fields.optJSONObject(fieldName);
        if (value == null) {
            return null;
        }
        if (value.has("stringValue")) {
            return value.optString("stringValue", null);
        }
        if (value.has("integerValue")) {
            return value.optString("integerValue", null);
        }
        return null;
    }
}


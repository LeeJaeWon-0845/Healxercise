package com.example.healxercise;

import com.android.volley.AuthFailureError;
import com.android.volley.Response;
import com.android.volley.toolbox.StringRequest;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class ValidityRequest extends StringRequest {
    final static private String URL = "http://210.89.190.112:8080/healxercise/ValidityRequest.jsp";
    private Map<String, String> parameters;

    public ValidityRequest(String userEmail, Response.Listener<String> listener) {
        super(Method.POST, URL, listener, null);

        parameters = new HashMap<>();
        parameters.put("userEmail", userEmail);
    }

    protected Map<String, String> getParams() throws AuthFailureError {
        return parameters;
    }
}

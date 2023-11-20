package com.example.healxercise;

import com.android.volley.AuthFailureError;
import com.android.volley.Response;
import com.android.volley.toolbox.StringRequest;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class ValidityRequest extends StringRequest {
    final static private String URL = "http://101.101.211.66:8080/2019081021/ValidityRequest.jsp";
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

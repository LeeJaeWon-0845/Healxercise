package com.example.healxercise;

import com.android.volley.AuthFailureError;
import com.android.volley.Response;
import com.android.volley.toolbox.StringRequest;

import java.util.HashMap;
import java.util.Map;

public class KakaoRegisterRequest extends StringRequest {
    final static private String URL = "http://210.89.190.112:8080/healxercise/KakaoRegisterRequest.jsp";
    private Map<String, String> parameters;

    public KakaoRegisterRequest(String userEmail, String userNickname, String image, Response.Listener<String> listener) {
        super(Method.POST, URL, listener, null);
        parameters = new HashMap<>();
        parameters.put("userEmail", userEmail);
        parameters.put("userNickname", userNickname);
        parameters.put("image", image);
    }

    @Override
    protected Map<String, String> getParams() throws AuthFailureError {
        return parameters;
    }
}

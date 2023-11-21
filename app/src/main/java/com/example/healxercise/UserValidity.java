package com.example.healxercise;

import com.android.volley.AuthFailureError;
import com.android.volley.Response;
import com.android.volley.toolbox.StringRequest;

import java.util.HashMap;
import java.util.Map;

public class UserValidity extends StringRequest {
    final static private String URL = "http://210.89.190.112:8080/healxercise/dbtest.jsp";
    private Map<String, String> parameters;

    public UserValidity(String userID, String userPW, Response .Listener<String> listener){
        super(Method.POST, URL, listener, null);
        parameters = new HashMap<>();
        parameters.put("userID",userID);
        parameters.put("userPW",userPW);
    }

    @Override
    protected Map<String, String> getParams() throws AuthFailureError{
        return parameters;
    }
}

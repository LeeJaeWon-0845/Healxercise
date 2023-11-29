package com.example.healxercise;

import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.ViewGroup;
import android.widget.ProgressBar;

import androidx.core.content.ContextCompat;

public class DeepFineIndicator {
    private static Dialog dialog = null;


    public void showDialog(Context context) {
        ProgressBar progressBar = new ProgressBar(context);

        progressBar.setIndeterminate(true);
        progressBar.getIndeterminateDrawable()
                .setColorFilter(ContextCompat.getColor(context, R.color.blue_0089ff), PorterDuff.Mode.MULTIPLY);

        dialog = new Dialog(context, R.style.CustomIndicator);
        dialog.setCancelable(false);

        dialog.addContentView(progressBar,
                new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));


        try {
            dialog.show();
        } catch (Exception e) {
            dialog = null;
        }
    }
    public void hideLoading() {
        try {
            dialog.dismiss();
        } catch (Exception e) {
            dialog = null;
        }
    }
}
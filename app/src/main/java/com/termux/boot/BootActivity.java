package com.termux.boot;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.webkit.WebView;

import androidx.annotation.Nullable;

public class BootActivity extends Activity {

    private static final int REQUEST_RUN_COMMAND_PERMISSION = 1;
    private static final String RUN_COMMAND_PERMISSION = "com.termux.permission.RUN_COMMAND";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WebView webView = new WebView(this);
        webView.loadUrl("file:///android_asset/overview.html");
        setContentView(webView);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M &&
            checkSelfPermission(RUN_COMMAND_PERMISSION) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{RUN_COMMAND_PERMISSION}, REQUEST_RUN_COMMAND_PERMISSION);
        }
    }
}

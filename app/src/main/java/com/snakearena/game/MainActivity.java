package com.snakearena.game;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.view.View;

public class MainActivity extends Activity {
    private WebView game;
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        game = new WebView(this);
        WebSettings settings = game.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        game.setBackgroundColor(0xFF17243A);
        game.loadUrl("file:///android_asset/index.html");
        setContentView(game);
    }
    @Override public void onBackPressed() {
        if (game != null) game.evaluateJavascript("window.pauseGame && window.pauseGame()", null);
        else super.onBackPressed();
    }
}

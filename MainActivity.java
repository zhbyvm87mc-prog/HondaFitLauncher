package com.hondafit.launcher;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {
    private TextView topClock, bottomClock, bottomDate, bottomDay;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Locale ptBR = new Locale("pt", "BR");
    private final Runnable clockUpdater = new Runnable() {
        @Override public void run() {
            Date now = new Date();
            String t = new SimpleDateFormat("HH:mm", ptBR).format(now);
            String d = new SimpleDateFormat("dd/MM/yyyy", ptBR).format(now);
            String w = new SimpleDateFormat("EEEE", ptBR).format(now);
            if (!w.isEmpty()) w = w.substring(0, 1).toUpperCase(ptBR) + w.substring(1);
            if (topClock != null) topClock.setText(t);
            if (bottomClock != null) bottomClock.setText(t);
            if (bottomDate != null) bottomDate.setText(d);
            if (bottomDay != null) bottomDay.setText(w);
            handler.postDelayed(this, 1000);
        }
    };
    private int dp(float v) { return (int) (v * getResources().getDisplayMetrics().density + 0.5f); }
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.rgb(5, 34, 78));
        root.setBackground(bg);

        LinearLayout topBar = new LinearLayout(this);
        topBar.setGravity(Gravity.CENTER_VERTICAL);
        topBar.setPadding(dp(22), dp(8), dp(22), dp(4));
        topBar.addView(text("⌂", 24, true, Color.WHITE));
        topBar.addView(new View(this), new LinearLayout.LayoutParams(0, 1, 1));
        topBar.addView(text("ᛒ   Wi-Fi   ", 15, true, Color.rgb(215, 230, 250)));
        topClock = text("07:56", 18, true, Color.WHITE);
        topBar.addView(topClock);
        TextView back = text("   |   ↩", 18, true, Color.WHITE);
        back.setOnClickListener(v -> onBackPressed());
        topBar.addView(back);
        root.addView(topBar);

        LinearLayout banner = new LinearLayout(this);
        banner.setGravity(Gravity.CENTER_VERTICAL);
        banner.setPadding(dp(28), dp(2), dp(36), dp(6));
        banner.addView(new FitCarView(this), new LinearLayout.LayoutParams(0, -1, 1.25f));

        LinearLayout logo = new LinearLayout(this);
        logo.setOrientation(LinearLayout.VERTICAL);
        logo.setGravity(Gravity.CENTER);
        TextView h = text("H O N D A", 21, true, Color.rgb(230, 32, 32));
        h.setLetterSpacing(0.18f);
        logo.addView(h);
        TextView f = text("Fit", 56, true, Color.WHITE);
        f.setTypeface(Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD_ITALIC));
        f.setPadding(0, -dp(10), 0, 0);
        logo.addView(f);
        banner.addView(logo, new LinearLayout.LayoutParams(0, -1, 1f));
        root.addView(banner, new LinearLayout.LayoutParams(-1, 0, 1.1f));

        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER);
        row.setPadding(dp(16), dp(4), dp(16), dp(12));
        addCard(row, "📻", "Rádio", "radio", Color.rgb(14, 112, 206));
        addCard(row, "ᛒ", "Bluetooth", "bluetooth", Color.rgb(18, 128, 224));
        addCard(row, "♫", "Música", "music", Color.rgb(136, 42, 196));
        addCard(row, "📍", "Maps", "maps", Color.rgb(18, 148, 122));
        addCard(row, "⚙", "Configurações", "settings", Color.rgb(212, 122, 12));
        root.addView(row, new LinearLayout.LayoutParams(-1, 0, 1.35f));

        LinearLayout dock = new LinearLayout(this);
        dock.setGravity(Gravity.CENTER_VERTICAL);
        dock.setPadding(dp(16), dp(6), dp(16), dp(6));
        dock.setBackgroundColor(Color.argb(195, 3, 9, 20));
        LinearLayout dateBox = new LinearLayout(this);
        dateBox.setOrientation(LinearLayout.VERTICAL);
        dateBox.setGravity(Gravity.CENTER);
        dateBox.setPadding(dp(8), 0, dp(16), 0);
        bottomClock = text("07:56", 24, true, Color.WHITE);
        bottomDate = text("29/12/2026", 12, false, Color.rgb(210, 220, 235));
        bottomDay = text("Terça-feira", 12, false, Color.rgb(180, 195, 215));
        dateBox.addView(bottomClock);
        dateBox.addView(bottomDate);
        dateBox.addView(bottomDay);
        dock.addView(dateBox);
        View div = new View(this);
        div.setBackgroundColor(Color.argb(90, 255, 255, 255));
        dock.addView(div, new LinearLayout.LayoutParams(dp(1), dp(46)));
        addDock(dock, "⊞", "Apps", "apps");
        addDock(dock, "🎬", "Vídeo", "video");
        addDock(dock, "🖼", "Galeria", "gallery");
        addDock(dock, "🚗", "Info Veículo", "car");
        addDock(dock, "🤖", "Android " + Build.VERSION.RELEASE, "android");
        root.addView(dock, new LinearLayout.LayoutParams(-1, dp(76)));
        setContentView(root);
    }
    private void addCard(LinearLayout p, String ico, String lbl, String key, int col) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER);
        GradientDrawable g = new GradientDrawable();
        g.setColor(col);
        g.setCornerRadius(dp(16));
        g.setStroke(dp(2), Color.argb(150, 255, 255, 255));
        card.setBackground(g);
        TextView i = text(ico, 42, true, Color.WHITE);
        i.setGravity(Gravity.CENTER);
        card.addView(i);
        TextView l = text(lbl, 16, true, Color.WHITE);
        l.setGravity(Gravity.CENTER);
        l.setPadding(dp(4), dp(10), dp(4), 0);
        card.addView(l);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, -1, 1);
        lp.setMargins(dp(6), dp(2), dp(6), dp(2));
        p.addView(card, lp);
        card.setOnClickListener(v -> open(key));
    }
    private void addDock(LinearLayout p, String ico, String lbl, String key) {
        LinearLayout b = new LinearLayout(this);
        b.setOrientation(LinearLayout.VERTICAL);
        b.setGravity(Gravity.CENTER);
        b.addView(text(ico, 22, true, Color.WHITE));
        TextView l = text(lbl, 12, true, Color.rgb(225, 235, 245));
        l.setPadding(0, dp(3), 0, 0);
        b.addView(l);
        p.addView(b, new LinearLayout.LayoutParams(0, -1, 1));
        b.setOnClickListener(v -> open(key));
    }
    @Override protected void onResume() { super.onResume(); handler.post(clockUpdater); }
    @Override protected void onPause() { super.onPause(); handler.removeCallbacks(clockUpdater); }
    private TextView text(String s, int sz, boolean b, int c) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(sz);
        t.setTextColor(c);
        if (b) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }
    private void open(String key) {
        Intent i = null;
        switch (key) {
            case "music": i = new Intent("android.intent.action.MUSIC_PLAYER"); break;
            case "maps":
                i = getPackageManager().getLaunchIntentForPackage("com.google.android.apps.maps");
                if (i == null) i = getPackageManager().getLaunchIntentForPackage("com.waze");
                break;
            case "bluetooth": i = new Intent(Settings.ACTION_BLUETOOTH_SETTINGS); break;
            case "settings": i = new Intent(Settings.ACTION_SETTINGS); break;
            case "apps": i = new Intent(Settings.ACTION_MANAGE_ALL_APPLICATIONS_SETTINGS); break;
            case "gallery": i = new Intent(Intent.ACTION_VIEW); i.setType("image/*"); break;
            case "video": i = new Intent(Intent.ACTION_VIEW); i.setType("video/*"); break;
            case "radio": Toast.makeText(this, "Abrindo Rádio FM...", Toast.LENGTH_SHORT).show(); return;
            case "car": Toast.makeText(this, "Honda Fit • Sistema Conectado", Toast.LENGTH_SHORT).show(); return;
            case "android": i = new Intent(Settings.ACTION_DEVICE_INFO_SETTINGS); break;
        }
        if (i != null) {
            try { startActivity(i); } catch (Exception e) { Toast.makeText(this, "App não encontrado.", Toast.LENGTH_SHORT).show(); }
        } else {
            Toast.makeText(this, "App não instalado.", Toast.LENGTH_SHORT).show();
        }
    }
    static class FitCarView extends View {
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        public FitCarView(Context c) { super(c); }
        @Override protected void onDraw(Canvas c) {
            float w = getWidth(), h = getHeight();
            p.setColor(Color.argb(90, 0, 180, 255));
            c.drawOval(w*0.05f, h*0.72f, w*0.92f, h*0.92f, p);
            Path body = new Path();
            body.moveTo(w*0.08f, h*0.66f);
            body.lineTo(w*0.11f, h*0.38f);
            body.quadTo(w*0.28f, h*0.16f, w*0.54f, h*0.20f);
            body.lineTo(w*0.76f, h*0.44f);
            body.quadTo(w*0.90f, h*0.48f, w*0.91f, h*0.68f);
            body.lineTo(w*0.08f, h*0.68f);
            body.close();


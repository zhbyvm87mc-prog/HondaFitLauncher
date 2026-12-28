package com.hondafit.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
        LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(dp(28),dp(18),dp(28),dp(18)); root.setBackgroundColor(Color.rgb(9,13,19));
        LinearLayout header = new LinearLayout(this); header.setGravity(Gravity.CENTER_VERTICAL); header.setOrientation(LinearLayout.HORIZONTAL);
        TextView brand = text("HONDA FIT", 24, true, Color.WHITE); header.addView(brand, new LinearLayout.LayoutParams(0,dp(48),1));
        TextView clock = text(new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date()), 27, true, Color.WHITE); header.addView(clock);
        root.addView(header);
        TextView sub = text("CENTRAL MULTIMÍDIA  •  2007", 12, true, Color.rgb(160,170,183)); sub.setPadding(0,0,0,dp(20)); root.addView(sub);
        LinearLayout content = new LinearLayout(this); content.setOrientation(LinearLayout.HORIZONTAL); content.setGravity(Gravity.CENTER); root.addView(content,new LinearLayout.LayoutParams(-1,0,1));
        LinearLayout left = new LinearLayout(this); left.setOrientation(LinearLayout.VERTICAL); left.setGravity(Gravity.CENTER_VERTICAL); left.setPadding(0,0,dp(24),0); content.addView(left,new LinearLayout.LayoutParams(0,-1,1.1f));
        TextView welcome = text("BEM-VINDO",14,true,Color.rgb(190,198,208)); left.addView(welcome);
        TextView model = text("Seu Fit.\nSua estrada.",38,true,Color.WHITE); left.addView(model);
        TextView hint = text("Toque em um atalho para abrir o aplicativo",13,false,Color.rgb(140,151,166)); hint.setPadding(0,dp(12),0,0); left.addView(hint);
        LinearLayout grid = new LinearLayout(this); grid.setOrientation(LinearLayout.VERTICAL); content.addView(grid,new LinearLayout.LayoutParams(0,-1,2));
        String[][] items = {{"♫  Música","music"},{"◉  Bluetooth","bluetooth"},{"⌖  Navegação","maps"},{"▣  Rádio","radio"},{"▤  Aplicativos","apps"},{"⚙  Ajustes","settings"}};
        for(int r=0;r<2;r++){ LinearLayout row = new LinearLayout(this); row.setGravity(Gravity.CENTER); grid.addView(row,new LinearLayout.LayoutParams(-1,0,1)); for(int c=0;c<3;c++){ String[] item=items[r*3+c]; Button btn=new Button(this); btn.setText(item[0]); btn.setTextColor(Color.WHITE); btn.setTextSize(16); btn.setAllCaps(false); btn.setTypeface(Typeface.DEFAULT,Typeface.BOLD); btn.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(28,38,51))); LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,-1,1); p.setMargins(dp(6),dp(6),dp(6),dp(6)); row.addView(btn,p); btn.setOnClickListener(v->open(item[1])); }}
        TextView footer=text("HONDA FIT  •  LAUNCHER PERSONALIZADO",10,true,Color.rgb(100,112,128)); footer.setGravity(Gravity.CENTER); footer.setPadding(0,dp(12),0,0); root.addView(footer);
        setContentView(root);
    }
    private TextView text(String s,int size,boolean bold,int color){ TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color); if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD); return t; }
    private void open(String key){
        Intent i=null;
        if(key.equals("music")) i=new Intent("android.intent.action.MUSIC_PLAYER");
        else if(key.equals("maps")) { i=getPackageManager().getLaunchIntentForPackage("com.google.android.apps.maps"); }
        else if(key.equals("bluetooth")) i=new Intent(android.provider.Settings.ACTION_BLUETOOTH_SETTINGS);
        else if(key.equals("settings")) i=new Intent(android.provider.Settings.ACTION_SETTINGS);
        else if(key.equals("apps")) { Intent home=new Intent(Intent.ACTION_MAIN); home.addCategory(Intent.CATEGORY_APP_MUSIC); i=home; }
        else if(key.equals("radio")) { Toast.makeText(this,"Abra o aplicativo de Rádio FM instalado na multimídia.",Toast.LENGTH_LONG).show(); return; }
        if(i!=null){ try{ startActivity(i); }catch(Exception e){ Toast.makeText(this,"Aplicativo não encontrado nesta multimídia.",Toast.LENGTH_SHORT).show(); } }
    }
}

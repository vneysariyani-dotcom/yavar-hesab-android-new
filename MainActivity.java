package com.yavarhesab.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private final int navy = Color.rgb(16,38,74), blue = Color.rgb(22,119,210), pale = Color.rgb(240,246,252);
    @Override public void onCreate(Bundle b) { super.onCreate(b); showHome(); }
    private TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        t.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL); if(bold)t.setTypeface(null, Typeface.BOLD);
        t.setPadding(18,14,18,14); return t;
    }
    private GradientDrawable bg(int color, int radius) { GradientDrawable d=new GradientDrawable(); d.setColor(color); d.setCornerRadius(radius); return d; }
    private void showHome() {
        ScrollView scroll=new ScrollView(this); scroll.setBackgroundColor(pale);
        LinearLayout root=new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(16,18,16,24); scroll.addView(root);
        TextView header=text("یاور حساب\nسامانه حقوق و دستمزد",23,Color.WHITE,true); header.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL); header.setBackground(bg(navy,28)); header.setPadding(24,28,24,28); root.addView(header);
        TextView summary=text("داشبورد مدیریت\n\nبرای اتصال به اطلاعات حساب و ورود کاربران، نسخه سرویس Apps Script باید از داخل تنظیمات برنامه متصل شود.",16,navy,true); summary.setBackground(bg(Color.WHITE,24)); summary.setPadding(22,24,22,24); LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,-2);sp.topMargin=18;root.addView(summary,sp);
        String[] items={"کارگران","حضور و غیاب","حقوق و دستمزد","پرداخت‌ها","فیش حقوقی","صورتحساب","مدیریت کاربران","تنظیمات"};
        for(int i=0;i<items.length;i+=2){ LinearLayout row=new LinearLayout(this); row.setOrientation(LinearLayout.HORIZONTAL); for(int j=i;j<Math.min(i+2,items.length);j++){ TextView tile=text("▦  "+items[j],16,navy,true); tile.setGravity(Gravity.CENTER); tile.setBackground(bg(Color.WHITE,20)); LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,125,1);p.setMargins(5,8,5,8);row.addView(tile,p);} root.addView(row); }
        TextView foot=text("نسخه پایه اندروید • یاور حساب",12,blue,false); foot.setGravity(Gravity.CENTER); root.addView(foot);
        setContentView(scroll);
    }
}

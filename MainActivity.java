package com.sakura.menu;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Switch;
import android.widget.Toast;

public class MainActivity extends Activity {
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color); d.setCornerRadius(dp(radius));
        d.setStroke(dp(1), Color.rgb(115, 65, 145));
        return d;
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(25, 12, 39));
        getWindow().setNavigationBarColor(Color.rgb(25, 12, 39));

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Color.rgb(22, 12, 35));
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(20), dp(24), dp(20), dp(24));
        scroll.addView(page);

        TextView title = new TextView(this);
        title.setText("🌸 SAKURA MENU");
        title.setTextColor(Color.rgb(255, 128, 213));
        title.setTextSize(27); title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER); title.setPadding(0, dp(14), 0, dp(8));
        page.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("STANDOFF 2  •  VISUAL COMPANION");
        subtitle.setTextColor(Color.rgb(205, 166, 255));
        subtitle.setTextSize(12); subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 0, 0, dp(22)); page.addView(subtitle);

        addSection(page, "ВИЗУАЛЬНЫЕ ЭФФЕКТЫ");
        addToggle(page, "Sakura petals", "Декоративный эффект лепестков");
        addToggle(page, "Purple glow", "Фиолетовое свечение интерфейса");
        addToggle(page, "Pink interface", "Розовая цветовая тема");
        addToggle(page, "Soft animations", "Плавные анимации меню");

        addSection(page, "ИНФОРМАЦИЯ");
        TextView info = new TextView(this);
        info.setText("Это самостоятельный визуальный интерфейс. Он не подключается к Standoff 2 и не меняет игровой процесс.");
        info.setTextColor(Color.rgb(225, 210, 238));
        info.setTextSize(14); info.setPadding(dp(15), dp(14), dp(15), dp(14));
        info.setBackground(shape(Color.rgb(43, 27, 59), 16));
        page.addView(info, matchWrap());

        TextView footer = new TextView(this);
        footer.setText("SAKURA  •  VERSION 1.0");
        footer.setTextColor(Color.rgb(160, 130, 180));
        footer.setGravity(Gravity.CENTER); footer.setPadding(0, dp(24), 0, dp(8));
        page.addView(footer);

        setContentView(scroll);
    }

    private LinearLayout.LayoutParams matchWrap() {
        return new LinearLayout.LayoutParams(-1, -2);
    }

    private void addSection(LinearLayout page, String text) {
        TextView h = new TextView(this);
        h.setText(text); h.setTextColor(Color.rgb(255, 155, 220));
        h.setTextSize(13); h.setTypeface(null, Typeface.BOLD);
        h.setPadding(dp(4), dp(20), 0, dp(8)); page.addView(h);
    }

    private void addToggle(LinearLayout page, String name, String detail) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(15), dp(10), dp(15), dp(10));
        card.setBackground(shape(Color.rgb(43, 27, 59), 16));
        LinearLayout.LayoutParams cp = matchWrap();
        cp.bottomMargin = dp(10); page.addView(card, cp);

        Switch sw = new Switch(this);
        sw.setText(name); sw.setTextColor(Color.WHITE); sw.setTextSize(16);
        sw.setChecked(false);
        card.addView(sw, matchWrap());

        TextView desc = new TextView(this);
        desc.setText(detail); desc.setTextColor(Color.rgb(190, 170, 205));
        desc.setTextSize(12); desc.setPadding(0, dp(2), 0, dp(2));
        card.addView(desc);
        sw.setOnCheckedChangeListener((button, checked) ->
            Toast.makeText(this, name + (checked ? " включён" : " выключен"), Toast.LENGTH_SHORT).show());
    }
}

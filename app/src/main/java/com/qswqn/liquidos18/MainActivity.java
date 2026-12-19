package com.qswqn.liquidos18;

import android.app.Activity;
import android.os.Bundle;
import android.os.Build;
import android.graphics.Color;
import android.content.Context;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.view.View;
import android.widget.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class MainActivity extends Activity {
    private LinearLayout root;
    private LiquidGlassView glassView;
    private TextView deviceStatus;
    private String rootStatus = "Belum diperiksa";

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(10, 16, 29));
        getWindow().setNavigationBarColor(Color.rgb(10, 16, 29));
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 28, 22, 28);
        root.setBackgroundColor(Color.rgb(10, 16, 29));

        addText("LiquidOS 18", 30, Color.WHITE, true);
        addText("REALME UI EDITION • DEVICE CONTROL CENTER", 11, 0xff8ce7ff, true);
        addCardTitle("PERANGKAT");
        addText("Model: " + Build.MODEL + " (" + Build.DEVICE + ")", 14, Color.WHITE, false);
        addText("Android " + Build.VERSION.RELEASE + " • SDK " + Build.VERSION.SDK_INT, 14, 0xffc2cee0, false);
        deviceStatus = addText("Root: sedang diperiksa…", 14, 0xffffd18a, false);

        Button check = button("PERIKSA ROOT & SYSTEMUI");
        check.setOnClickListener(v -> checkDevice());
        root.addView(check);

        addCardTitle("LIQUID GLASS ENGINE");
        addText("Preview GPU berjalan di aplikasi ini. Pengaturan di bawah hanya mengatur preview; belum mengubah SystemUI.", 13, 0xffb9c8dc, false);
        glassView = new LiquidGlassView(this);
        LinearLayout.LayoutParams gp = new LinearLayout.LayoutParams(-1, 270);
        gp.topMargin = 10;
        gp.bottomMargin = 8;
        root.addView(glassView, gp);

        android.content.SharedPreferences prefs = getSharedPreferences("liquid_settings", MODE_PRIVATE);
        CheckBox preview = checkBox("Aktifkan preview animasi", prefs.getBoolean("preview", true));
        preview.setOnCheckedChangeListener((b, checked) -> {
            prefs.edit().putBoolean("preview", checked).apply();
            glassView.setVisibility(checked ? View.VISIBLE : View.GONE);
            if (checked) glassView.onResume(); else glassView.onPause();
        });
        root.addView(preview);

        CheckBox lowPower = checkBox("Mode hemat daya (matikan preview otomatis)", prefs.getBoolean("low_power", false));
        lowPower.setOnCheckedChangeListener((b, checked) -> {
            prefs.edit().putBoolean("low_power", checked).apply();
            if (checked) {
                preview.setChecked(false);
                glassView.setVisibility(View.GONE);
                glassView.onPause();
            }
        });
        root.addView(lowPower);
        glassView.setVisibility(prefs.getBoolean("preview", true) && !prefs.getBoolean("low_power", false) ? View.VISIBLE : View.GONE);
        if (glassView.getVisibility() != View.VISIBLE) glassView.onPause();

        addCardTitle("SYSTEMUI BRIDGE");
        addText("Status: menunggu data class dan method dari firmware RMX3834. Belum ada efek sistem yang diaktifkan. Kami tidak akan memasang hook tebakan yang berisiko membuat SystemUI crash.", 13, 0xffffd18a, false);

        Button report = button("SALIN LAPORAN PERANGKAT");
        report.setOnClickListener(v -> copyReport());
        root.addView(report);

        Button logs = button("PETUNJUK AMBIL LOG LSPOSED");
        logs.setOnClickListener(v -> new android.app.AlertDialog.Builder(this)
            .setTitle("Ambil log SystemUI")
            .setMessage("Setelah modul aktif dan System UI dicentang di Scope, buka Quick Settings, notifikasi, dan volume. Lalu di Termux jalankan:\n\nsu -c 'logcat -d -v time | grep -E \"LiquidOS18_CLASS|LiquidOS18:\" | tail -n 100'\n\nKirim hasilnya untuk mencocokkan hook dengan firmware.")
            .setPositiveButton("OK", null).show());
        root.addView(logs);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.addView(root);
        setContentView(scroll);
        checkDevice();
    }

    private TextView addText(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(null, 1);
        t.setPadding(0, 7, 0, 7);
        root.addView(t);
        return t;
    }

    private void addCardTitle(String value) {
        TextView t = addText(value, 12, 0xff8ce7ff, true);
        t.setPadding(0, 22, 0, 8);
    }

    private Button button(String label) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextSize(12);
        return b;
    }

    private CheckBox checkBox(String label, boolean checked) {
        CheckBox c = new CheckBox(this);
        c.setText(label); c.setTextColor(Color.WHITE); c.setTextSize(14); c.setChecked(checked);
        return c;
    }

    private void checkDevice() {
        deviceStatus.setText("Root: sedang diperiksa…");
        new Thread(() -> {
            String result = "tidak terdeteksi / izin belum diberikan";
            try {
                Process p = Runtime.getRuntime().exec(new String[]{"su", "-c", "id"});
                BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream()));
                String line = r.readLine();
                int code = p.waitFor();
                if (code == 0 && line != null && line.contains("uid=0")) result = "AKTIF (uid=0)";
            } catch (Throwable ignored) { }
            final String found = result;
            runOnUiThread(() -> {
                rootStatus = found;
                deviceStatus.setText("Root: " + found);
                deviceStatus.setTextColor(found.startsWith("AKTIF") ? 0xff8ee6ad : 0xffffd18a);
            });
        }).start();
    }

    private void copyReport() {
        String report = "LiquidOS 18 device report\nModel: " + Build.MODEL + " (" + Build.DEVICE + ")\nAndroid: " + Build.VERSION.RELEASE + "\nSDK: " + Build.VERSION.SDK_INT + "\nRoot: " + rootStatus + "\nSystemUI integration: not enabled; awaiting firmware-specific class/method diagnostics.";
        ClipboardManager cm = (ClipboardManager)getSystemService(Context.CLIPBOARD_SERVICE);
        cm.setPrimaryClip(ClipData.newPlainText("LiquidOS report", report));
        Toast.makeText(this, "Laporan disalin. Tempelkan di chat.", Toast.LENGTH_LONG).show();
    }

    @Override protected void onPause() {
        super.onPause();
        if (glassView != null) glassView.onPause();
    }

    @Override protected void onResume() {
        super.onResume();
        if (glassView != null && getSharedPreferences("liquid_settings", MODE_PRIVATE).getBoolean("preview", true)
            && !getSharedPreferences("liquid_settings", MODE_PRIVATE).getBoolean("low_power", false)) glassView.onResume();
    }
}

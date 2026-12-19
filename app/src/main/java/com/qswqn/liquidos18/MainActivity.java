package com.qswqn.liquidos18;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    private LinearLayout root;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(13, 18, 32));
        getWindow().setNavigationBarColor(Color.rgb(13, 18, 32));
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(26, 30, 26, 24);
        root.setBackgroundColor(Color.rgb(13, 18, 32));

        TextView title = new TextView(this);
        title.setText("LiquidOS 18");
        title.setTextColor(Color.WHITE);
        title.setTextSize(30);
        title.setTypeface(null, 1);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("iOS Liquid Glass • 0.3.0 Alpha");
        subtitle.setTextColor(0xff9fb8d8);
        subtitle.setTextSize(14);
        root.addView(subtitle);

        TextView status = new TextView(this);
        status.setText("SYSTEMUI DISCOVERY BUILD");
        status.setTextColor(0xff8ce7ff);
        status.setTextSize(12);
        status.setTypeface(null, 1);
        status.setPadding(0, 28, 0, 12);
        root.addView(status);

        TextView body = new TextView(this);
        body.setText("This version identifies the real SystemUI classes used by your Realme Note 50. It does not apply the glass effect yet. We need these names before safely hooking Quick Settings, notifications and volume controls.");
        body.setTextColor(0xffe1e8f2);
        body.setTextSize(15);
        body.setLineSpacing(5, 1);
        root.addView(body);

        TextView steps = new TextView(this);
        steps.setText("\nTEST STEPS\n1. Enable LiquidOS 18 in LSPosed.\n2. Add System UI (com.android.systemui) to Scope.\n3. Reboot.\n4. Open Quick Settings, notifications and volume once.\n5. Open LSPosed → Logs and find: LiquidOS18_CLASS:\n6. Send those log lines for the next build.");
        steps.setTextColor(0xffb9c8dc);
        steps.setTextSize(14);
        steps.setLineSpacing(6, 1);
        root.addView(steps);

        TextView warning = new TextView(this);
        warning.setText("\nSafety: no visual SystemUI hooks are active in this diagnostic version. Disable the module in LSPosed if anything behaves unexpectedly.");
        warning.setTextColor(0xffffcf8a);
        warning.setTextSize(12);
        root.addView(warning);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(root);
        setContentView(scroll);
    }
}

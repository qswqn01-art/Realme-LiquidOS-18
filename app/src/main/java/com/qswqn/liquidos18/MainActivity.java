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

        TextView previewLabel = new TextView(this);
        previewLabel.setText("\nLIVE GPU LIQUID GLASS ENGINE");
        previewLabel.setTextColor(0xff8ce7ff);
        previewLabel.setTextSize(12);
        previewLabel.setTypeface(null, 1);
        root.addView(previewLabel);

        LiquidGlassView glassView = new LiquidGlassView(this);
        LinearLayout.LayoutParams glassParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 360);
        glassParams.topMargin = 12;
        glassParams.bottomMargin = 18;
        root.addView(glassView, glassParams);

        TextView status = new TextView(this);
        status.setText("GPU LIQUID GLASS PREVIEW + SYSTEMUI DISCOVERY");
        status.setTextColor(0xff8ce7ff);
        status.setTextSize(12);
        status.setTypeface(null, 1);
        status.setPadding(0, 28, 0, 12);
        root.addView(status);

        TextView body = new TextView(this);
        body.setText("The live GPU preview uses an animated OpenGL ES fragment shader. It demonstrates moving liquid-glass forms and highlights inside this app. SystemUI effects are not enabled yet; firmware-specific hooks still require class discovery.");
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
        warning.setText("\nSafety: the shader runs only inside this app. No SurfaceFlinger or SystemUI rendering is modified in this build.");
        warning.setTextColor(0xffffcf8a);
        warning.setTextSize(12);
        root.addView(warning);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(root);
        setContentView(scroll);
    }
}

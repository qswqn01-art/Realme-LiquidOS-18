package com.qswqn.liquidos18;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.*;
import android.view.*;
import android.widget.*;
import android.content.*;

public class MainActivity extends Activity {
  LinearLayout root; GlassPreview preview; android.content.SharedPreferences prefs;
  int bg=Color.rgb(14,22,38);
  @Override public void onCreate(Bundle b){ super.onCreate(b); prefs=getSharedPreferences("liquid",0); build(); }
  void build(){
    root=new LinearLayout(this); root.setOrientation(1); root.setPadding(28,32,28,24); root.setBackgroundColor(bg);
    TextView title=new TextView(this); title.setText("LiquidOS 18"); title.setTextColor(Color.WHITE); title.setTextSize(28); title.setTypeface(null,1); root.addView(title);
    TextView sub=new TextView(this); sub.setText("Living Liquid Glass • 0.2.0 Alpha"); sub.setTextColor(0xffb8c8df); sub.setTextSize(13); root.addView(sub);
    preview=new GlassPreview(this); LinearLayout.LayoutParams pp=new LinearLayout.LayoutParams(-1,300); pp.topMargin=24; root.addView(preview,pp);
    addToggle("Liquid Glass preview", "enabled", true);
    addToggle("Elastic / morph animation", "motion", true);
    addToggle("Refraction-style highlight", "refraction", true);
    addToggle("SystemUI integration (experimental)", "systemui", false);
    TextView note=new TextView(this); note.setText("Preview controls are local to this app. SystemUI effects are not active yet; enabling this switch does not install hooks. Device-specific hooks need separate compatibility testing."); note.setTextColor(0xffaab8ca); note.setTextSize(12); note.setPadding(0,20,0,0); root.addView(note);
    ScrollView scroll=new ScrollView(this); scroll.addView(root); setContentView(scroll);
  }
  void addToggle(String label,String key,boolean def){ Switch s=new Switch(this); s.setText(label); s.setTextColor(Color.WHITE); s.setTextSize(15); s.setPadding(0,18,0,8); s.setChecked(prefs.getBoolean(key,def)); s.setOnCheckedChangeListener((v,on)->{prefs.edit().putBoolean(key,on).apply(); preview.invalidate();}); root.addView(s); }
  class GlassPreview extends View {
    Paint p=new Paint(3); long start=System.currentTimeMillis(); GlassPreview(Context c){super(c);setLayerType(View.LAYER_TYPE_SOFTWARE,null);}
    @Override protected void onDraw(Canvas c){ super.onDraw(c); float w=getWidth(),h=getHeight(); p.setShader(new LinearGradient(0,0,w,h,0xff233e63,0xff6b4b83,Shader.TileMode.CLAMP)); c.drawRoundRect(0,0,w,h,30,30,p); p.setShader(null);
      for(int i=0;i<8;i++){p.setColor(0x183de5ff); c.drawCircle((i*97+45)%Math.max(1,(int)w), (i*61+30)%Math.max(1,(int)h),28+i%3*9,p);}
      float t=(System.currentTimeMillis()-start)/1000f; float x=w*.5f+(float)Math.sin(t)*w*.12f; float y=h*.48f+(float)Math.cos(t*1.3f)*14;
      p.setColor(0x55ffffff); c.drawRoundRect(x-85,y-42,x+85,y+42,42,42,p);
      p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(2); p.setColor(0xaaffffff); c.drawRoundRect(x-85,y-42,x+85,y+42,42,42,p); p.setStyle(Paint.Style.FILL);
      p.setShader(new LinearGradient(x-70,y-40,x+50,y+35,0x66ffffff,0x08ffffff,Shader.TileMode.CLAMP)); c.drawRoundRect(x-82,y-39,x+82,y+39,40,40,p); p.setShader(null);
      p.setColor(Color.WHITE); p.setTextSize(15); c.drawText("LIQUID GLASS",x-55,y+6,p); postInvalidateDelayed(32);
    }
  }
}

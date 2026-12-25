package dev.orbit.lab;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.*;
import android.widget.*;

public class MainActivity extends Activity {
    static final int INK=0xff0b1221, WHITE=0xfff4f7ff, MUTED=0xffb1bed7,
            MINT=0xff78f1d2, LILAC=0xffb6adff, PANEL=0xff17243b;
    Profiles model;
    SharedPreferences storage;
    TextView[] active, pending;
    TextView status;
    Button apply, restore;

    int dp(int n) {return Math.round(n*getResources().getDisplayMetrics().density);}
    GradientDrawable box(int color,int radius) {
        GradientDrawable d=new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        return d;
    }
    LinearLayout group(boolean row) {
        LinearLayout layout=new LinearLayout(this);
        layout.setOrientation(row?LinearLayout.HORIZONTAL:LinearLayout.VERTICAL);
        return layout;
    }
    void add(LinearLayout parent, View child, int gap) {
        boolean row=parent.getOrientation()==LinearLayout.HORIZONTAL;
        LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(row?0:-1,-2,row?1:0);
        lp.setMargins(row?dp(gap):0,row?0:dp(gap),0,0);
        parent.addView(child,lp);
    }
    TextView label(String s,int size,int color,boolean bold) {
        TextView t=new TextView(this);
        t.setText(s);
        t.setTextColor(color);
        t.setTextSize(size);
        if(bold)t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }
    TextView[] card(LinearLayout parent,String title,int accent,int gap) {
        LinearLayout panel=group(false);
        panel.setBackground(box(PANEL,20));
        int pad=dp(18);
        panel.setPadding(pad,pad,pad,pad);
        add(panel,label(title,18,accent,true),0);
        TextView[] fields=new TextView[3];
        String[] names={"Android ID","Serial number","Build fingerprint"};
        for(int i=0;i<3;i++) {
            add(panel,label(names[i],14,MUTED,false),12);
            fields[i]=label("",16,WHITE,false);
            fields[i].setTypeface(Typeface.MONOSPACE);
            add(panel,fields[i],2);
        }
        add(parent,panel,gap);
        return fields;
    }
    Button action(LinearLayout parent,String title,int color,int gap,Runnable run) {
        Button b=new Button(this);
        b.setAllCaps(false);
        b.setText(title);
        b.setTextSize(17);
        b.setTypeface(Typeface.DEFAULT_BOLD);
        b.setMinHeight(dp(58));
        b.setBackground(new android.graphics.drawable.RippleDrawable(
            android.content.res.ColorStateList.valueOf(0x446e82cc),box(color,16),null));
        b.setTextColor(color==PANEL?WHITE:INK);
        b.setOnClickListener(v->run.run());
        add(parent,b,gap);
        return b;
    }
    void render(String message) {
        storage.edit().putString("current",model.active).putString("next",model.preview).apply();
        String[] a=Profiles.values(model.active), p=Profiles.values(model.preview);
        for(int i=0;i<3;i++) {
            active[i].setText(a[i]);
            pending[i].setText(p[i]);
        }
        apply.setEnabled(!model.preview.isEmpty());
        restore.setEnabled(apply.isEnabled()||!Profiles.ORIGINAL.equals(model.active));
        for(Button b:new Button[]{apply,restore}) b.setAlpha(b.isEnabled()?1f:0.45f);
        status.setText(message);
    }
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        storage=getSharedPreferences("simulation",MODE_PRIVATE);
        model=new Profiles(storage.getString("current",Profiles.ORIGINAL),storage.getString("next",""));
        boolean wide=getResources().getConfiguration().screenWidthDp>=620;
        ScrollView scroll=new ScrollView(this);
        scroll.setBackgroundColor(INK);
        scroll.setOnApplyWindowInsetsListener((v,insets)->{
            v.setPadding(insets.getSystemWindowInsetLeft(),insets.getSystemWindowInsetTop(),
                insets.getSystemWindowInsetRight(),insets.getSystemWindowInsetBottom());
            return insets;
        });
        LinearLayout body=group(false);
        int pad=dp(wide?28:16);
        body.setPadding(pad,pad,pad,pad);
        scroll.addView(body);
        LinearLayout header=group(true);
        header.setGravity(Gravity.CENTER_VERTICAL);
        ImageView logo=new ImageView(this);
        logo.setImageResource(R.drawable.orbit);
        header.addView(logo,dp(54),dp(54));
        add(header,label("Orbit Lab",28,WHITE,true),12);
        add(body,header,0);
        add(body,label("Identity simulator  •  Only fictional values change. Your headset stays untouched.",16,MUTED,false),10);
        LinearLayout cards=group(wide);
        active=card(cards,"Active simulation",MINT,0);
        pending=card(cards,"Preview",LILAC,14);
        add(body,cards,20);
        status=label("",16,MINT,false);
        status.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE);
        add(body,status,16);
        LinearLayout buttons=group(wide);
        action(buttons,"Generate",LILAC,0,()->{
            model.generate();
            render("Preview ready. Apply it or generate another.");
        });
        apply=action(buttons,"Apply",MINT,12,()->{
            model.apply();
            render("Preview applied inside Orbit Lab.");
        });
        restore=action(buttons,"Restore",PANEL,12,()->{
            model.restore();
            render("Original simulation restored. Preview cleared.");
        });
        add(body,buttons,14);
        setContentView(scroll);
        render(model.preview.isEmpty()?"Generate a profile to preview its identifiers.":"Saved preview ready to apply.");
    }
}


package com.example.yakeendemo;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    final int bg = Color.rgb(9,13,24), panel = Color.rgb(22,29,45), muted = Color.rgb(157,169,190);
    LinearLayout root, body;
    String current = "Study";

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        showDashboard();
    }

    GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    LinearLayout column() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(1);
        return l;
    }

    LinearLayout row() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(0);
        l.setGravity(Gravity.CENTER_VERTICAL);
        return l;
    }

    void pad(View v, int a) {
        v.setPadding(a,a,a,a);
    }

    TextView action(String s, Runnable r) {
        TextView t = text(s,14,Color.WHITE,true);
        t.setGravity(Gravity.CENTER);
        t.setPadding(14,13,14,13);
        t.setBackground(shape(Color.rgb(37,48,69),18));
        t.setOnClickListener(v -> r.run());
        return t;
    }

    void base(String title) {
        root = column();
        root.setBackgroundColor(bg);
        ScrollView scroll = new ScrollView(this);
        body = column();
        body.setPadding(18,18,18,20);
        scroll.addView(body);
        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));

        TextView head = text(title,22,Color.WHITE,true);
        head.setPadding(18,15,18,15);
        root.addView(head,new LinearLayout.LayoutParams(-1,-2));

        LinearLayout nav = row();
        nav.setPadding(6,10,6,10);
        nav.setBackgroundColor(Color.rgb(14,20,33));

        String[] tabs = {"Study","Offline","Batches","PW Store"};
        for (String tab: tabs) {
            TextView item = text(tab,11,
                tab.equals(current)?0xFFFFB547:muted,true);
            item.setGravity(Gravity.CENTER);
            item.setPadding(5,8,5,8);
            nav.addView(item,new LinearLayout.LayoutParams(0,-2,1));
            item.setOnClickListener(v -> {
                current=tab;
                showSection(tab);
            });
        }
        root.addView(nav);
        setContentView(root);
    }

    void section(String title, String desc) {
        base(title);
        TextView t=text(desc,15,muted,false);
        t.setPadding(0,8,0,18);
        body.addView(t);
        body.addView(action("← Back to Study dashboard",()->showDashboard()));
    }

    void card(String title, String subtitle) {
        LinearLayout c=column();
        c.setPadding(15,14,15,14);
        c.setBackground(shape(panel,18));
        TextView a=text(title,16,Color.WHITE,true);
        TextView b=text(subtitle,12,muted,false);
        c.addView(a);
        b.setPadding(0,5,0,0);
        c.addView(b);
        LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);
        lp.bottomMargin=11;
        body.addView(c,lp);
    }

    void tile(String title, String subtitle, Runnable click) {
        TextView v=text(title+"\n"+subtitle,14,Color.WHITE,true);
        v.setGravity(Gravity.CENTER);
        v.setPadding(8,15,8,15);
        v.setBackground(shape(panel,16));
        v.setOnClickListener(x->click.run());
        body.addView(v,new LinearLayout.LayoutParams(0,-2,1));
    }

    void showDashboard() {
        current="Study";
        base("Yakeen 2.0 2027");

        TextView welcome=text(
            "Good morning!  Keep learning, keep growing.",
            14,muted,false);
        welcome.setPadding(0,0,0,15);
        body.addView(welcome);

        LinearLayout streak=row();
        streak.setBackground(shape(Color.rgb(49,36,27),16));
        streak.setPadding(15,14,15,14);
        TextView flame=text("🔥  176",22,0xFFFFB547,true);
        streak.addView(flame);
        TextView streakLabel=text(" day learning streak",13,Color.WHITE,false);
        streak.addView(streakLabel);
        body.addView(streak,new LinearLayout.LayoutParams(-1,-2));

        TextView quick=text("Quick access",18,Color.WHITE,true);
        quick.setPadding(0,20,0,10);
        body.addView(quick);

        String[][] items={
            {"All Classes","Continue learning"},
            {"All Tests","Practice & evaluate"},
            {"My Doubts","Ask your doubts"},
            {"Digital Books","Study material"},
            {"Catchup","Missed classes"},
            {"Pi","Your AI study buddy"},
            {"Preparation Meter","Track preparation"},
            {"Community","Learn together"}
        };

        for(int i=0;i<items.length;i+=2) {
            LinearLayout rr=row();
            for(int j=i;j<Math.min(i+2,items.length);j++) {
                final String name=items[j][0];
                TextView v=text(items[j][0]+"\n"+items[j][1],14,Color.WHITE,true);
                v.setGravity(Gravity.CENTER);
                v.setPadding(8,16,8,16);
                v.setBackground(shape(panel,16));
                LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,-2,1);
                p.setMargins(0,0,8,8);
                rr.addView(v,p);
                v.setOnClickListener(x->open(name));
            }
            body.addView(rr);
        }

        TextView up=text("Upcoming Events",18,Color.WHITE,true);
        up.setPadding(0,15,0,10);
        body.addView(up);
        card("Your upcoming schedule","Stay on track with your weekly plan.");
        TextView weekly=action("View Weekly Schedule",()->open("Weekly Schedule"));
        body.addView(weekly);

        TextView zone=text("My Study Zone",18,Color.WHITE,true);
        zone.setPadding(0,20,0,10);
        body.addView(zone);
        card("Preparation Meter","Review your progress and study goals.");
        card("Recent activity","Pick up where you left off.");
    }

    void open(String name) {
        if(name.equals("All Tests")) {
            base("All Tests");
            body.addView(text("Your tests",18,Color.WHITE,true));
            card("Chapter-wise Test","Practice topic by topic");
            card("DPP Test","Daily practice problems");
            card("Full Syllabus Test","Check your preparation");
            body.addView(action("← Back to dashboard",()->showDashboard()));
        } else if(name.equals("All Classes")) {
            section("All Classes",
                "Your Yakeen 2.0 2027 classes will appear here in this demo.");
            card("Physics","Lecture list demo");
            card("Chemistry","Lecture list demo");
            card("Biology","Lecture list demo");
        } else {
            section(name,
                "This is a demo screen. Content and real class/video playback are not connected yet.");
            card(name+" overview","Demo content");
        }
    }

    void showSection(String tab) {
        if(tab.equals("Study")) {
            showDashboard();
        } else {
            section(tab,"Demo section for "+tab+".");
            card("Yakeen 2.0 2027","Demo navigation only");
        }
    }
}

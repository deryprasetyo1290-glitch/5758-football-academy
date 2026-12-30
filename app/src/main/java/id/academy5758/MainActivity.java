
package id.academy5758;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout root;
    int navy = Color.rgb(13, 31, 55);
    int green = Color.rgb(35, 190, 110);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showDashboard();
    }

    TextView text(String value, int size) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(Color.WHITE);
        t.setPadding(12, 12, 12, 12);
        return t;
    }

    void setup(String title) {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20, 24, 20, 20);
        root.setBackgroundColor(navy);
        setContentView(root);
        root.addView(text("5758 FOOTBALL ACADEMY", 23));
        root.addView(text(title, 17));
    }

    void addButton(String label, Runnable action) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(green)
        );
        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 10, 0, 10);
        root.addView(b, p);
        b.setOnClickListener(v -> action.run());
    }

    void showDashboard() {
        setup("PLAYER DEVELOPMENT SYSTEM");
        root.addView(text("Welcome to 5758 Academy", 20));
        root.addView(text("Kelompok usia U-8 sampai U-20", 15));

        addButton("DATA PEMAIN", () -> showModule("Data Pemain"));
        addButton("ABSENSI LATIHAN", () -> showModule("Absensi Latihan"));
        addButton("SCOUTING PEMAIN", () -> showModule("Scouting Pemain"));
        addButton("KEMBALI KE DASHBOARD", () -> showDashboard());
    }

    void showModule(String name) {
        setup(name);
        root.addView(text("Modul " + name, 20));
        root.addView(text(
            "Menu ini akan dikembangkan dengan database offline.",
            15
        ));
        addButton("KEMBALI", () -> showDashboard());
    }
}

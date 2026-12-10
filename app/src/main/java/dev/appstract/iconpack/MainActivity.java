package dev.appstract.iconpack;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import candybar.lib.utils.Extras;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (openLauncherIntegration(getIntent())) {
            return;
        }

        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.para_home);
        var root = findViewById(R.id.para_root);
        root.setBackground(new ParaWallpaper(getResources(), 0x66080F29));
        ViewCompat.setOnApplyWindowInsetsListener(root, (view, insets) -> {
            var safeArea = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            view.setPadding(safeArea.left, safeArea.top, safeArea.right, safeArea.bottom);
            return insets;
        });

        var content = findViewById(R.id.para_content);
        content.addOnLayoutChangeListener((view, left, top, right, bottom,
                oldLeft, oldTop, oldRight, oldBottom) -> {
            int maxWidth = Math.round(480 * getResources().getDisplayMetrics().density);
            if (right - left > maxWidth) {
                var size = view.getLayoutParams();
                size.width = maxWidth;
                view.setLayoutParams(size);
            }
        });

        findViewById(R.id.para_apply).setOnClickListener(view -> openDashboard(Extras.Tag.APPLY));
        findViewById(R.id.para_browse).setOnClickListener(view -> openDashboard(Extras.Tag.ICONS));
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        openLauncherIntegration(intent);
    }

    private boolean openLauncherIntegration(Intent intent) {
        if (Intent.ACTION_MAIN.equals(intent.getAction()) && intent.hasCategory(Intent.CATEGORY_LAUNCHER)) {
            return false;
        }

        Intent dashboard = new Intent(intent).setClass(this, DashboardActivity.class);
        dashboard.setFlags(Intent.FLAG_ACTIVITY_FORWARD_RESULT);
        startActivity(dashboard);
        finish();
        return true;
    }

    private void openDashboard(Extras.Tag screen) {
        startActivity(new Intent(this, DashboardActivity.class)
                .setAction(Intent.ACTION_VIEW)
                .putExtra("position", screen.idx));
    }
}

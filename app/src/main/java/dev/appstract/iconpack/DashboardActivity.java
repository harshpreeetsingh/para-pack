package dev.appstract.iconpack;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDelegate;

import candybar.lib.preferences.Preferences;

import candybar.lib.activities.CandyBarMainActivity;

public class DashboardActivity extends CandyBarMainActivity {

    @Override
    protected void onCreate(Bundle state) {
        getDelegate().setLocalNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        // Record this version before CandyBar checks whether to show its welcome flow.
        Preferences preferences = Preferences.get(this);
        preferences.isNewVersion();
        preferences.setFirstRun(false);
        super.onCreate(state);
        findViewById(candybar.lib.R.id.drawer_layout)
                .setBackground(new ParaWallpaper(getResources(), 0x99080F29));
        findViewById(candybar.lib.R.id.toolbar).setBackgroundResource(R.drawable.para_toolbar_background);
        findViewById(candybar.lib.R.id.inset_padding).setBackgroundResource(R.drawable.para_toolbar_background);
    }

    @NonNull
    @Override
    public ActivityConfiguration onInit() {
        return new ActivityConfiguration();
    }
}

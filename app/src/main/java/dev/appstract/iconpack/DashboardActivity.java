package dev.appstract.iconpack;

import android.os.Bundle;

import androidx.annotation.NonNull;

import candybar.lib.preferences.Preferences;

import candybar.lib.activities.CandyBarMainActivity;

public class DashboardActivity extends CandyBarMainActivity {

    @Override
    protected void onCreate(Bundle state) {
        // Record this version before CandyBar checks whether to show its welcome flow.
        Preferences preferences = Preferences.get(this);
        preferences.isNewVersion();
        preferences.setFirstRun(false);
        super.onCreate(state);
    }

    @NonNull
    @Override
    public ActivityConfiguration onInit() {
        return new ActivityConfiguration();
    }
}

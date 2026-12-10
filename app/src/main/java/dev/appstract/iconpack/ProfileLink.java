package dev.appstract.iconpack;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.Toast;

import androidx.appcompat.widget.AppCompatButton;

public final class ProfileLink extends AppCompatButton {
    public ProfileLink(Context context, AttributeSet attributes) {
        super(context, attributes);
        setOnClickListener(view -> openProfile());
    }

    private void openProfile() {
        String url;
        String app;
        if (getId() == R.id.para_github) {
            url = "https://github.com/harshpreeetsingh";
            app = "com.github.android";
        } else if (getId() == R.id.para_instagram) {
            url = "https://www.instagram.com/haxrshz/";
            app = "com.instagram.android";
        } else {
            url = "https://www.linkedin.com/in/harshpreeetsingh";
            app = "com.linkedin.android";
        }

        Intent link = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        try {
            getContext().startActivity(new Intent(link).setPackage(app));
        } catch (ActivityNotFoundException | SecurityException unavailable) {
            try {
                getContext().startActivity(link);
            } catch (ActivityNotFoundException | SecurityException noBrowser) {
                Toast.makeText(getContext(), R.string.para_profile_unavailable, Toast.LENGTH_SHORT).show();
            }
        }
    }
}

package com.example.androidproject;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextView tvWelcome;
    private TextView tvDescription;
    private TextView tvScreenInfo;
    private Spinner spinnerLanguage;

    // Language codes for each option
    private final String[] languageCodes = {"es", "en", "fr", "de"};
    private boolean isInitializing = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        tvWelcome = findViewById(R.id.tv_welcome);
        tvDescription = findViewById(R.id.tv_description);
        tvScreenInfo = findViewById(R.id.tv_screen_info);
        spinnerLanguage = findViewById(R.id.spinner_language);

        // Display current screen information
        updateScreenInfo();

        // Setup language spinner
        setupLanguageSpinner();
    }

    private void setupLanguageSpinner() {
        // Language display names (always shown in their native language)
        String[] languages = {
                "Español",
                "English",
                "Français",
                "Deutsch"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                languages
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerLanguage.setAdapter(adapter);

        // Set default selection to Spanish (index 0)
        spinnerLanguage.setSelection(0);

        spinnerLanguage.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (isInitializing) {
                    isInitializing = false;
                    return;
                }
                changeLanguage(languageCodes[position]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    /**
     * Changes the app language dynamically without restarting the Activity.
     * Updates all UI text elements with the new locale's strings.
     */
    private void changeLanguage(String languageCode) {
        Locale newLocale = new Locale(languageCode);
        Locale.setDefault(newLocale);

        Configuration config = new Configuration(getResources().getConfiguration());
        config.setLocale(newLocale);

        // Update the configuration
        getResources().updateConfiguration(config, getResources().getDisplayMetrics());

        // Update all text views with new locale strings
        tvWelcome.setText(R.string.welcome_message);
        tvDescription.setText(R.string.app_description);

        // Show feedback toast
        Toast.makeText(this,
                getString(R.string.language_changed),
                Toast.LENGTH_SHORT).show();

        // Update screen info (which might use localized strings)
        updateScreenInfo();
    }

    /**
     * Displays information about the current screen configuration.
     * This demonstrates multi-screen support awareness.
     */
    private void updateScreenInfo() {
        Configuration config = getResources().getConfiguration();

        // Get screen size category
        String screenSize;
        int screenLayout = config.screenLayout & Configuration.SCREENLAYOUT_SIZE_MASK;
        switch (screenLayout) {
            case Configuration.SCREENLAYOUT_SIZE_SMALL:
                screenSize = getString(R.string.screen_small);
                break;
            case Configuration.SCREENLAYOUT_SIZE_NORMAL:
                screenSize = getString(R.string.screen_normal);
                break;
            case Configuration.SCREENLAYOUT_SIZE_LARGE:
                screenSize = getString(R.string.screen_large);
                break;
            case Configuration.SCREENLAYOUT_SIZE_XLARGE:
                screenSize = getString(R.string.screen_xlarge);
                break;
            default:
                screenSize = getString(R.string.screen_unknown);
        }

        // Get orientation
        String orientation;
        if (config.orientation == Configuration.ORIENTATION_LANDSCAPE) {
            orientation = getString(R.string.orientation_landscape);
        } else {
            orientation = getString(R.string.orientation_portrait);
        }

        // Get density
        int densityDpi = getResources().getDisplayMetrics().densityDpi;
        String density;
        if (densityDpi <= 120) density = "ldpi";
        else if (densityDpi <= 160) density = "mdpi";
        else if (densityDpi <= 240) density = "hdpi";
        else if (densityDpi <= 320) density = "xhdpi";
        else if (densityDpi <= 480) density = "xxhdpi";
        else density = "xxxhdpi";

        // Display the screen info
        String info = getString(R.string.screen_info_format, screenSize, orientation, density, densityDpi);
        tvScreenInfo.setText(info);
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        // Update screen info when orientation changes
        updateScreenInfo();
    }
}

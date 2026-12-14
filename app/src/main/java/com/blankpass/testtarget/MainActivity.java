package com.blankpass.testtarget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.res.Configuration;
import android.database.Cursor;
import android.database.CharArrayBuffer;
import android.net.Uri;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import com.bun.miitmdid.core.MdidSdkHelper;
import com.bun.miitmdid.interfaces.IIdentifier;
import com.bun.miitmdid.interfaces.IIdentifierListener;

import java.lang.reflect.Method;
import java.util.Locale;
import java.util.UUID;
import java.util.HashSet;
import java.util.Set;

public final class MainActivity extends Activity {
    private TextView output;
    private IIdentifier previousIdentifier;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String localeTag = getIntent().getStringExtra("locale");
        if (localeTag != null) {
            Locale locale = Locale.forLanguageTag(localeTag);
            Locale.setDefault(locale);
            Configuration configuration = new Configuration(getResources().getConfiguration());
            configuration.setLocale(locale);
            getResources().updateConfiguration(configuration, getResources().getDisplayMetrics());
        }

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(20), dp(20), dp(20));
        root.setBackgroundColor(Color.WHITE);
        root.setOnApplyWindowInsetsListener((view, insets) -> {
            view.setPadding(dp(20), dp(20) + insets.getSystemWindowInsetTop(),
                    dp(20), dp(20) + insets.getSystemWindowInsetBottom());
            return insets;
        });

        TextView title = new TextView(this);
        title.setText(R.string.app_name);
        title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 24);
        title.setTextColor(Color.rgb(18, 100, 78));
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        root.addView(title, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView hint = new TextView(this);
        hint.setText(R.string.report_hint);
        hint.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        hint.setTextColor(Color.rgb(74, 91, 88));
        hint.setPadding(0, dp(8), 0, dp(12));
        root.addView(hint, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        LinearLayout actions = new LinearLayout(this);
        actions.setOrientation(LinearLayout.HORIZONTAL);
        actions.setGravity(Gravity.CENTER_VERTICAL);

        Button refresh = new Button(this);
        refresh.setText(R.string.action_refresh);
        refresh.setAllCaps(false);
        refresh.setOnClickListener(v -> refreshValues());
        actions.addView(refresh, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        Button copy = new Button(this);
        copy.setText(R.string.action_copy);
        copy.setAllCaps(false);
        copy.setOnClickListener(v -> copyReport());
        actions.addView(copy, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        root.addView(actions, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        output = new TextView(this);
        output.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        output.setTextColor(Color.BLACK);
        output.setTypeface(Typeface.MONOSPACE);
        output.setTextIsSelectable(true);
        output.setPadding(0, dp(16), 0, dp(16));

        ScrollView scroll = new ScrollView(this);
        scroll.addView(output, new ScrollView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        root.addView(scroll, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        setContentView(root);
        refreshValues();
    }

    private void copyReport() {
        CharSequence text = output == null ? "" : output.getText();
        ClipboardManager clipboard = getSystemService(ClipboardManager.class);
        if (clipboard != null && text.length() > 0) {
            clipboard.setPrimaryClip(ClipData.newPlainText(getString(R.string.report_clip_label), text));
            Toast.makeText(this, R.string.copied, Toast.LENGTH_SHORT).show();
        }
    }

    private void refreshValues() {
        if (getIntent().getBooleanExtra("force_gc", false)) System.gc();
        StringBuilder text = new StringBuilder();
        text.append("Android ID: ").append(safe(() ->
                Settings.Secure.getString(getContentResolver(), Settings.Secure.ANDROID_ID))).append("\n\n");
        text.append("Android ID Cursor (string/buffer/blob): ").append(safe(() -> cursorAndroidId(false))).append("\n");
        text.append("Android ID Cursor (Bundle): ").append(safe(() -> cursorAndroidId(true))).append("\n\n");

        text.append("Manufacturer: ").append(Build.MANUFACTURER).append("\n");
        text.append("Brand: ").append(Build.BRAND).append("\n");
        text.append("Model: ").append(Build.MODEL).append("\n");
        text.append("Device: ").append(Build.DEVICE).append("\n");
        text.append("Product: ").append(Build.PRODUCT).append("\n");
        text.append("Board: ").append(Build.BOARD).append("\n");
        text.append("Hardware: ").append(Build.HARDWARE).append("\n\n");

        text.append("OS: Android ").append(Build.VERSION.RELEASE)
                .append(" / API ").append(Build.VERSION.SDK_INT).append("\n");
        text.append("Security patch: ").append(Build.VERSION.SECURITY_PATCH).append("\n");
        text.append("SDK string: ").append(Build.VERSION.SDK).append("\n");
        text.append("SDK_INT_FULL: ").append(safe(() -> String.valueOf(Build.VERSION.class.getField("SDK_INT_FULL").get(null)))).append("\n");
        text.append("Preview display: ").append(safe(() -> String.valueOf(Build.VERSION.class.getField("RELEASE_OR_PREVIEW_DISPLAY").get(null)))).append("\n");
        text.append("Build.ID: ").append(Build.ID).append("\n");
        text.append("Display: ").append(Build.DISPLAY).append("\n");
        text.append("Fingerprint:\n").append(Build.FINGERPRINT).append("\n\n");

        text.append("UUID.randomUUID(): ").append(UUID.randomUUID()).append("\n");
        text.append("Identity accessor UUID #1: ").append(getInstallationUuid()).append("\n");
        text.append("Identity accessor UUID #2: ").append(getInstallationUuid()).append("\n");
        Set<UUID> taskIds = new HashSet<>();
        for (int i = 0; i < 100; i++) taskIds.add(UUID.randomUUID());
        text.append("Ordinary UUID uniqueness: ").append(taskIds.size()).append("/100\n");
        text.append("Build.SERIAL: ").append(Build.SERIAL).append("\n");
        text.append("Build.getSerial(): ").append(safe(Build::getSerial)).append("\n");
        text.append("Advertising ID test stub: ").append(new com.google.android.gms.ads.identifier.AdvertisingIdClient.Info().getId()).append("\n");
        if (previousIdentifier != null) {
            text.append("Previous OAID supplier: ").append(safe(previousIdentifier::getOAID)).append("\n");
        }

        TelephonyManager telephony = (TelephonyManager) getSystemService(TELEPHONY_SERVICE);
        text.append("Telephony.getImei(): ").append(safe(telephony::getImei)).append("\n");
        text.append("Telephony.getMeid(): ").append(safe(telephony::getMeid)).append("\n");
        text.append("Telephony.getDeviceId(): ").append(safe(telephony::getDeviceId)).append("\n\n");

        text.append("SystemProperties(ro.product.model): ").append(systemProperty("ro.product.model")).append("\n");
        text.append("SystemProperties(ro.product.brand): ").append(systemProperty("ro.product.brand")).append("\n");
        text.append("SystemProperties(ro.product.device): ").append(systemProperty("ro.product.device")).append("\n");
        text.append("SystemProperties(ro.product.board): ").append(systemProperty("ro.product.board")).append("\n");
        text.append("SystemProperties(ro.build.version.release): ").append(systemProperty("ro.build.version.release")).append("\n");
        text.append("SystemProperties(ro.build.version.sdk): ").append(systemProperty("ro.build.version.sdk")).append("\n");
        text.append("SystemProperties(ro.build.version.sdk_full): ").append(systemProperty("ro.build.version.sdk_full")).append("\n");
        text.append("SystemProperties.getInt(sdk): ").append(numericSystemProperty("getInt", int.class, "ro.build.version.sdk", -1)).append("\n");
        text.append("SystemProperties.getLong(sdk): ").append(numericSystemProperty("getLong", long.class, "ro.build.version.sdk", -1L)).append("\n");
        text.append("SystemProperties.getInt(missing): ").append(numericSystemProperty("getInt", int.class, "blankpass.missing.property", -123)).append("\n");
        text.append("SystemProperties(ro.build.fingerprint): ").append(systemProperty("ro.build.fingerprint")).append("\n\n");

        text.append("OAID: waiting...\nVAID: waiting...\nAAID: waiting...\nUDID: waiting...");
        output.setText(text.toString());

        try {
            MdidSdkHelper.InitSdk(getApplicationContext(), true, new IIdentifierListener() {
                @Override
                public void OnSupport(boolean isSupport, IIdentifier idSupplier) {
                    if (idSupplier == null) {
                        runOnUiThread(() -> output.append("\n\nOAID SDK returned null"));
                        return;
                    }
                    String values = "\n\nOAID: " + idSupplier.getOAID()
                            + "\nVAID: " + idSupplier.getVAID()
                            + "\nAAID: " + idSupplier.getAAID()
                            + "\nUDID: " + idSupplier.getUDID()
                            + "\nOAID supported: " + idSupplier.isSupported();
                    previousIdentifier = idSupplier;
                    runOnUiThread(() -> output.setText(
                            output.getText().toString().replace(
                                    "OAID: waiting...\nVAID: waiting...\nAAID: waiting...\nUDID: waiting...",
                                    values.substring(2))));
                }
            });
        } catch (Throwable error) {
            output.append("\nOAID SDK error: " + describe(error));
        }
    }

    private String cursorAndroidId(boolean bundleQuery) throws Throwable {
        Cursor cursor;
        if (bundleQuery) {
            Bundle query = new Bundle();
            query.putString(android.content.ContentResolver.QUERY_ARG_SQL_SELECTION, "name=?");
            query.putStringArray(android.content.ContentResolver.QUERY_ARG_SQL_SELECTION_ARGS,
                    new String[]{Settings.Secure.ANDROID_ID});
            cursor = getContentResolver().query(Settings.Secure.CONTENT_URI, new String[]{"value"}, query, null);
        } else {
            cursor = getContentResolver().query(Uri.withAppendedPath(Settings.Secure.CONTENT_URI,
                    Settings.Secure.ANDROID_ID), new String[]{"value"}, null, null, null);
        }
        if (cursor == null) return "null cursor";
        try (Cursor result = cursor) {
            if (!result.moveToFirst()) return "empty cursor";
            int column = result.getColumnIndexOrThrow("value");
            CharArrayBuffer buffer = new CharArrayBuffer(1);
            result.copyStringToBuffer(column, buffer);
            return result.getString(column) + " / " + new String(buffer.data, 0, buffer.sizeCopied)
                    + " / " + new String(result.getBlob(column), java.nio.charset.StandardCharsets.UTF_8);
        }
    }

    // Deliberately named identity-generation probe; this does not emulate an obfuscated SDK.
    private String getInstallationUuid() {
        return UUID.randomUUID().toString();
    }

    private String numericSystemProperty(String name, Class<?> valueType, String key, Object fallback) {
        return safe(() -> {
            Class<?> type = Class.forName("android.os.SystemProperties");
            Method get = type.getDeclaredMethod(name, String.class, valueType);
            get.setAccessible(true);
            return String.valueOf(get.invoke(null, key, fallback));
        });
    }

    private String systemProperty(String key) {
        return safe(() -> {
            Class<?> type = Class.forName("android.os.SystemProperties");
            Method get = type.getDeclaredMethod("get", String.class);
            get.setAccessible(true);
            return String.valueOf(get.invoke(null, key));
        });
    }

    private interface ValueSupplier {
        String get() throws Throwable;
    }

    private String safe(ValueSupplier supplier) {
        try {
            String value = supplier.get();
            return value == null ? "null" : value;
        } catch (Throwable error) {
            return "ERROR: " + describe(error);
        }
    }

    private String describe(Throwable error) {
        return error.getClass().getSimpleName() + (error.getMessage() == null ? "" : ": " + error.getMessage());
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}

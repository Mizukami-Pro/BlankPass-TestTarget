package com.google.android.gms.ads.identifier;

/** A local API-shape probe, not the Google Play Services SDK. */
public final class AdvertisingIdClient {
    public static final class Info {
        public String getId() { return "00000000-0000-4000-8000-000000000000"; }
        public boolean isLimitAdTrackingEnabled() { return false; }
    }
}

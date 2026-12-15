package androidx.core.location;

import android.location.Location;
import android.os.Bundle;

/** LocationCompat.java */
class LocationCompat$Api28Impl {
    private LocationCompat$Api28Impl() {
    }

    public static void removeBearingAccuracy(Location location) {
        if (location.hasBearingAccuracy()) {
            String provider = location.getProvider();
            long time = location.getTime();
            long elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
            double latitude = location.getLatitude();
            double longitude = location.getLongitude();
            boolean flag = location.hasAltitude();
            double altitude = location.getAltitude();
            boolean flag2 = location.hasSpeed();
            float speed = location.getSpeed();
            boolean flag3 = location.hasBearing();
            float bearing = location.getBearing();
            boolean flag4 = location.hasAccuracy();
            float accuracy = location.getAccuracy();
            boolean flag5 = location.hasVerticalAccuracy();
            float verticalAccuracyMeters = location.getVerticalAccuracyMeters();
            boolean flag6 = location.hasSpeedAccuracy();
            float speedAccuracyMetersPerSecond = location.getSpeedAccuracyMetersPerSecond();
            Bundle extras = location.getExtras();
            location.reset();
            location.setProvider(provider);
            location.setTime(time);
            location.setElapsedRealtimeNanos(elapsedRealtimeNanos);
            location.setLatitude(latitude);
            location.setLongitude(longitude);
            if (flag) {
                location.setAltitude(altitude);
            }

            if (flag2) {
                location.setSpeed(speed);
            }

            if (flag3) {
                location.setBearing(bearing);
            }

            if (flag4) {
                location.setAccuracy(accuracy);
            }

            if (flag5) {
                location.setVerticalAccuracyMeters(verticalAccuracyMeters);
            }

            if (flag6) {
                location.setBearingAccuracyDegrees(speedAccuracyMetersPerSecond);
            }

            if (extras != null) {
                location.setExtras(extras);
            }
        }
    }

    public static void removeSpeedAccuracy(Location location) {
        if (location.hasSpeedAccuracy()) {
            String provider = location.getProvider();
            long time = location.getTime();
            long elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
            double latitude = location.getLatitude();
            double longitude = location.getLongitude();
            boolean flag = location.hasAltitude();
            double altitude = location.getAltitude();
            boolean flag2 = location.hasSpeed();
            float speed = location.getSpeed();
            boolean flag3 = location.hasBearing();
            float bearing = location.getBearing();
            boolean flag4 = location.hasAccuracy();
            float accuracy = location.getAccuracy();
            boolean flag5 = location.hasVerticalAccuracy();
            float verticalAccuracyMeters = location.getVerticalAccuracyMeters();
            boolean flag6 = location.hasBearingAccuracy();
            float bearingAccuracyDegrees = location.getBearingAccuracyDegrees();
            Bundle extras = location.getExtras();
            location.reset();
            location.setProvider(provider);
            location.setTime(time);
            location.setElapsedRealtimeNanos(elapsedRealtimeNanos);
            location.setLatitude(latitude);
            location.setLongitude(longitude);
            if (flag) {
                location.setAltitude(altitude);
            }

            if (flag2) {
                location.setSpeed(speed);
            }

            if (flag3) {
                location.setBearing(bearing);
            }

            if (flag4) {
                location.setAccuracy(accuracy);
            }

            if (flag5) {
                location.setVerticalAccuracyMeters(verticalAccuracyMeters);
            }

            if (flag6) {
                location.setBearingAccuracyDegrees(bearingAccuracyDegrees);
            }

            if (extras != null) {
                location.setExtras(extras);
            }
        }
    }

    public static void removeVerticalAccuracy(Location location) {
        if (location.hasVerticalAccuracy()) {
            String provider = location.getProvider();
            long time = location.getTime();
            long elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
            double latitude = location.getLatitude();
            double longitude = location.getLongitude();
            boolean flag = location.hasAltitude();
            double altitude = location.getAltitude();
            boolean flag2 = location.hasSpeed();
            float speed = location.getSpeed();
            boolean flag3 = location.hasBearing();
            float bearing = location.getBearing();
            boolean flag4 = location.hasAccuracy();
            float accuracy = location.getAccuracy();
            boolean flag5 = location.hasSpeedAccuracy();
            float speedAccuracyMetersPerSecond = location.getSpeedAccuracyMetersPerSecond();
            boolean flag6 = location.hasBearingAccuracy();
            float bearingAccuracyDegrees = location.getBearingAccuracyDegrees();
            Bundle extras = location.getExtras();
            location.reset();
            location.setProvider(provider);
            location.setTime(time);
            location.setElapsedRealtimeNanos(elapsedRealtimeNanos);
            location.setLatitude(latitude);
            location.setLongitude(longitude);
            if (flag) {
                location.setAltitude(altitude);
            }

            if (flag2) {
                location.setSpeed(speed);
            }

            if (flag3) {
                location.setBearing(bearing);
            }

            if (flag4) {
                location.setAccuracy(accuracy);
            }

            if (flag5) {
                location.setSpeedAccuracyMetersPerSecond(speedAccuracyMetersPerSecond);
            }

            if (flag6) {
                location.setBearingAccuracyDegrees(bearingAccuracyDegrees);
            }

            if (extras != null) {
                location.setExtras(extras);
            }
        }
    }
}

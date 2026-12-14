package androidx.core.location;

/** LocationRequestCompat.java */
public final class LocationRequestCompat$Builder {
    private long mDurationMillis;
    private long mIntervalMillis;
    private long mMaxUpdateDelayMillis;
    private int mMaxUpdates;
    private float mMinUpdateDistanceMeters;
    private long mMinUpdateIntervalMillis;
    private int mQuality;

    public LocationRequestCompat$Builder(long value) {
        this.setIntervalMillis(value);
        this.mQuality = 102;
        this.mDurationMillis = 9223372036854775807L;
        this.mMaxUpdates = 0x7fffffff;
        this.mMinUpdateIntervalMillis = -1L;
        this.mMinUpdateDistanceMeters = 0.0f;
        this.mMaxUpdateDelayMillis = 0L;
    }

    public LocationRequestCompat$Builder(androidx.core.location.LocationRequestCompat locationRequestCompat) {
        long value = locationRequestCompat.mIntervalMillis;
        this.mIntervalMillis = value;
        int value2 = locationRequestCompat.mQuality;
        this.mQuality = value2;
        long value3 = locationRequestCompat.mDurationMillis;
        this.mDurationMillis = value3;
        int value4 = locationRequestCompat.mMaxUpdates;
        this.mMaxUpdates = value4;
        long value5 = locationRequestCompat.mMinUpdateIntervalMillis;
        this.mMinUpdateIntervalMillis = value5;
        float value6 = locationRequestCompat.mMinUpdateDistanceMeters;
        this.mMinUpdateDistanceMeters = value6;
        long value7 = locationRequestCompat.mMaxUpdateDelayMillis;
        this.mMaxUpdateDelayMillis = value7;
    }

    public androidx.core.location.LocationRequestCompat build() {
        long value = this.mIntervalMillis;
        int value2 = Long.compare(value, 9223372036854775807L);
        if (value2 != 0) {
            androidx.core.util.Preconditions.checkState(true, "passive location requests must have an explicit minimum update interval");
            long value3 = this.mIntervalMillis;
            int value4 = this.mQuality;
            long value5 = this.mDurationMillis;
            int value6 = this.mMaxUpdates;
            long value7 = this.mMinUpdateIntervalMillis;
            long value8 = Math.min(value7, value3);
            float value9 = this.mMinUpdateDistanceMeters;
            long value10 = this.mMaxUpdateDelayMillis;
            androidx.core.location.LocationRequestCompat locationRequestCompat = new androidx.core.location.LocationRequestCompat(value3, value4, value5, value6, value8, value9, value10);
            return locationRequestCompat;
        }
        long value11 = this.mMinUpdateIntervalMillis;
        int value12 = Long.compare(value11, -1L);
        if (value12 == 0) {
            androidx.core.util.Preconditions.checkState(false, "passive location requests must have an explicit minimum update interval");
            long value13 = this.mIntervalMillis;
            int value14 = this.mQuality;
            long value15 = this.mDurationMillis;
            int value16 = this.mMaxUpdates;
            long value17 = this.mMinUpdateIntervalMillis;
            long value18 = Math.min(value17, value13);
            float value19 = this.mMinUpdateDistanceMeters;
            long value20 = this.mMaxUpdateDelayMillis;
            androidx.core.location.LocationRequestCompat locationRequestCompat2 = new androidx.core.location.LocationRequestCompat(value13, value14, value15, value16, value18, value19, value20);
            return locationRequestCompat2;
        }
        androidx.core.util.Preconditions.checkState(true, "passive location requests must have an explicit minimum update interval");
        long value21 = this.mIntervalMillis;
        int value22 = this.mQuality;
        long value23 = this.mDurationMillis;
        int value24 = this.mMaxUpdates;
        long value25 = this.mMinUpdateIntervalMillis;
        long value26 = Math.min(value25, value21);
        float value27 = this.mMinUpdateDistanceMeters;
        long value28 = this.mMaxUpdateDelayMillis;
        androidx.core.location.LocationRequestCompat locationRequestCompat3 = new androidx.core.location.LocationRequestCompat(value21, value22, value23, value24, value26, value27, value28);
        return locationRequestCompat3;
    }

    public androidx.core.location.LocationRequestCompat$Builder clearMinUpdateIntervalMillis() {
        this.mMinUpdateIntervalMillis = -1L;
        return this;
    }

    public androidx.core.location.LocationRequestCompat$Builder setDurationMillis(long value) {
        long value2 = androidx.core.util.Preconditions.checkArgumentInRange(value, 1L, 9223372036854775807L, "durationMillis");
        this.mDurationMillis = value2;
        return this;
    }

    public androidx.core.location.LocationRequestCompat$Builder setIntervalMillis(long value) {
        long value2 = androidx.core.util.Preconditions.checkArgumentInRange(value, 0L, 9223372036854775807L, "intervalMillis");
        this.mIntervalMillis = value2;
        return this;
    }

    public androidx.core.location.LocationRequestCompat$Builder setMaxUpdateDelayMillis(long value) {
        this.mMaxUpdateDelayMillis = value;
        long value2 = androidx.core.util.Preconditions.checkArgumentInRange(value, 0L, 9223372036854775807L, "maxUpdateDelayMillis");
        this.mMaxUpdateDelayMillis = value2;
        return this;
    }

    public androidx.core.location.LocationRequestCompat$Builder setMaxUpdates(int value) {
        int value2 = androidx.core.util.Preconditions.checkArgumentInRange(value, 1, 0x7fffffff, "maxUpdates");
        this.mMaxUpdates = value2;
        return this;
    }

    public androidx.core.location.LocationRequestCompat$Builder setMinUpdateDistanceMeters(float value) {
        this.mMinUpdateDistanceMeters = value;
        float value2 = androidx.core.util.Preconditions.checkArgumentInRange(value, 0.0f, 3.4028234663852886e+38f, "minUpdateDistanceMeters");
        this.mMinUpdateDistanceMeters = value2;
        return this;
    }

    public androidx.core.location.LocationRequestCompat$Builder setMinUpdateIntervalMillis(long value) {
        long value2 = androidx.core.util.Preconditions.checkArgumentInRange(value, 0L, 9223372036854775807L, "minUpdateIntervalMillis");
        this.mMinUpdateIntervalMillis = value2;
        return this;
    }

    public androidx.core.location.LocationRequestCompat$Builder setQuality(int value) {
        if (value == 104) {
            Integer integer = Integer.valueOf(value);
            Object[] array = new Object[] {integer};
            androidx.core.util.Preconditions.checkArgument(true, "quality must be a defined QUALITY constant, not %d", array);
            this.mQuality = value;
            return this;
        }
        if (value == 102) {
            Integer integer2 = Integer.valueOf(value);
            Object[] array2 = new Object[] {integer2};
            androidx.core.util.Preconditions.checkArgument(true, "quality must be a defined QUALITY constant, not %d", array2);
            this.mQuality = value;
            return this;
        }
        if (value != 100) {
            Integer integer3 = Integer.valueOf(value);
            Object[] array3 = new Object[] {integer3};
            androidx.core.util.Preconditions.checkArgument(false, "quality must be a defined QUALITY constant, not %d", array3);
            this.mQuality = value;
            return this;
        }
        Integer integer4 = Integer.valueOf(value);
        Object[] array4 = new Object[] {integer4};
        androidx.core.util.Preconditions.checkArgument(true, "quality must be a defined QUALITY constant, not %d", array4);
        this.mQuality = value;
        return this;
    }
}

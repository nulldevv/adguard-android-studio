package androidx.media;

/** AudioAttributesImplBase.java */
class AudioAttributesImplBase$Builder implements androidx.media.AudioAttributesImpl$Builder {
    private int mContentType;
    private int mFlags;
    private int mLegacyStream;
    private int mUsage;

    public AudioAttributesImplBase$Builder() {
        this.mUsage = 0;
        this.mContentType = 0;
        this.mFlags = 0;
        this.mLegacyStream = -1;
    }

    public AudioAttributesImplBase$Builder(androidx.media.AudioAttributesCompat audioAttributesCompat) {
        this.mUsage = 0;
        this.mContentType = 0;
        this.mFlags = 0;
        this.mLegacyStream = -1;
        int value = audioAttributesCompat.getUsage();
        this.mUsage = value;
        int value2 = audioAttributesCompat.getContentType();
        this.mContentType = value2;
        int value3 = audioAttributesCompat.getFlags();
        this.mFlags = value3;
        int value4 = audioAttributesCompat.getRawLegacyStreamType();
        this.mLegacyStream = value4;
    }

    private androidx.media.AudioAttributesImplBase$Builder setInternalLegacyStreamType(int value) {
        switch (value) {
            case 0:
            {
                this.mContentType = 1;
                int value2 = androidx.media.AudioAttributesImplBase.usageForStreamType(value);
                this.mUsage = value2;
                return this;
            }
            case 1:
            {
                this.mContentType = 4;
                int value3 = androidx.media.AudioAttributesImplBase.usageForStreamType(value);
                this.mUsage = value3;
                return this;
            }
            case 2:
            {
                this.mContentType = 4;
                int value4 = androidx.media.AudioAttributesImplBase.usageForStreamType(value);
                this.mUsage = value4;
                return this;
            }
            case 3:
            {
                this.mContentType = 2;
                int value5 = androidx.media.AudioAttributesImplBase.usageForStreamType(value);
                this.mUsage = value5;
                return this;
            }
            case 4:
            {
                this.mContentType = 4;
                int value6 = androidx.media.AudioAttributesImplBase.usageForStreamType(value);
                this.mUsage = value6;
                return this;
            }
            case 5:
            {
                this.mContentType = 4;
                int value7 = androidx.media.AudioAttributesImplBase.usageForStreamType(value);
                this.mUsage = value7;
                return this;
            }
            case 6:
            {
                this.mContentType = 1;
                int value8 = this.mFlags;
                int value9 = (value8 | 4);
                this.mFlags = value9;
                int value10 = androidx.media.AudioAttributesImplBase.usageForStreamType(value);
                this.mUsage = value10;
                return this;
            }
            case 7:
            {
                int value11 = this.mFlags;
                int value12 = (1 | value11);
                this.mFlags = value12;
                this.mContentType = 4;
                int value13 = androidx.media.AudioAttributesImplBase.usageForStreamType(value);
                this.mUsage = value13;
                return this;
            }
            case 8:
            {
                this.mContentType = 4;
                int value14 = androidx.media.AudioAttributesImplBase.usageForStreamType(value);
                this.mUsage = value14;
                return this;
            }
            case 9:
            {
                this.mContentType = 4;
                int value15 = androidx.media.AudioAttributesImplBase.usageForStreamType(value);
                this.mUsage = value15;
                return this;
            }
            case 10:
            {
                this.mContentType = 1;
                int value16 = androidx.media.AudioAttributesImplBase.usageForStreamType(value);
                this.mUsage = value16;
                return this;
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid stream type ");
        stringBuilder.append(value);
        stringBuilder.append(" for AudioAttributesCompat");
        String text = stringBuilder.toString();
        io.sentry.android.core.w0.d("AudioAttributesCompat", text);
        int value17 = androidx.media.AudioAttributesImplBase.usageForStreamType(value);
        this.mUsage = value17;
        return this;
    }

    public androidx.media.AudioAttributesImpl build() {
        int value = this.mContentType;
        int value2 = this.mFlags;
        int value3 = this.mUsage;
        int value4 = this.mLegacyStream;
        androidx.media.AudioAttributesImplBase audioAttributesImplBase = new androidx.media.AudioAttributesImplBase(value, value2, value3, value4);
        return audioAttributesImplBase;
    }

    public androidx.media.AudioAttributesImpl$Builder setContentType(int value) {
        androidx.media.AudioAttributesImplBase$Builder builder = this.setContentTypeTyped(value);
        return builder;
    }

    public androidx.media.AudioAttributesImplBase$Builder setContentTypeTyped(int value) {
        if (value == 0) {
            this.mContentType = value;
            return this;
        }
        if (value == 1) {
            this.mContentType = value;
            return this;
        }
        if (value == 2) {
            this.mContentType = value;
            return this;
        }
        if (value == 3) {
            this.mContentType = value;
            return this;
        }
        if (value == 4) {
            this.mContentType = value;
            return this;
        }
        this.mContentType = 0;
        return this;
    }

    public androidx.media.AudioAttributesImpl$Builder setFlags(int value) {
        androidx.media.AudioAttributesImplBase$Builder builder = this.setFlagsTyped(value);
        return builder;
    }

    public androidx.media.AudioAttributesImplBase$Builder setFlagsTyped(int value) {
        int value2 = (value & 1023);
        int value3 = this.mFlags;
        int value4 = (value2 | value3);
        this.mFlags = value4;
        return this;
    }

    public androidx.media.AudioAttributesImpl$Builder setLegacyStreamType(int value) {
        androidx.media.AudioAttributesImplBase$Builder builder = this.setLegacyStreamTypeTyped(value);
        return builder;
    }

    public androidx.media.AudioAttributesImplBase$Builder setLegacyStreamTypeTyped(int value) {
        if (value == 10) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
            throw illegalArgumentException;
        }
        this.mLegacyStream = value;
        return this.setInternalLegacyStreamType(value);
    }

    public androidx.media.AudioAttributesImpl$Builder setUsage(int value) {
        androidx.media.AudioAttributesImplBase$Builder builder = this.setUsageTyped(value);
        return builder;
    }

    public androidx.media.AudioAttributesImplBase$Builder setUsageTyped(int value) {
        switch (value) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            {
                this.mUsage = value;
                return this;
            }
            case 16:
            {
                this.mUsage = 12;
                return this;
            }
        }
        this.mUsage = 0;
        return this;
    }
}

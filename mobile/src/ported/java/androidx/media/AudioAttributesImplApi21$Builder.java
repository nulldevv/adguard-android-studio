package androidx.media;

/** AudioAttributesImplApi21.java */
class AudioAttributesImplApi21$Builder implements androidx.media.AudioAttributesImpl$Builder {
    final android.media.AudioAttributes.Builder mFwkBuilder;

    public AudioAttributesImplApi21$Builder() {
        android.media.AudioAttributes.Builder builder = new android.media.AudioAttributes.Builder();
        this.mFwkBuilder = builder;
    }

    public AudioAttributesImplApi21$Builder(Object object) {
        android.media.AudioAttributes audioAttributes = (android.media.AudioAttributes) object;
        android.media.AudioAttributes.Builder builder = new android.media.AudioAttributes.Builder(audioAttributes);
        this.mFwkBuilder = builder;
    }

    public androidx.media.AudioAttributesImpl build() {
        android.media.AudioAttributes.Builder builder = this.mFwkBuilder;
        android.media.AudioAttributes audioAttributes = builder.build();
        androidx.media.AudioAttributesImplApi21 audioAttributesImplApi21 = new androidx.media.AudioAttributesImplApi21(audioAttributes);
        return audioAttributesImplApi21;
    }

    public androidx.media.AudioAttributesImpl$Builder setContentType(int value) {
        androidx.media.AudioAttributesImplApi21$Builder builder = this.setContentTypeTyped(value);
        return builder;
    }

    public androidx.media.AudioAttributesImplApi21$Builder setContentTypeTyped(int value) {
        android.media.AudioAttributes.Builder builder = this.mFwkBuilder;
        builder.setContentType(value);
        return this;
    }

    public androidx.media.AudioAttributesImpl$Builder setFlags(int value) {
        androidx.media.AudioAttributesImplApi21$Builder builder = this.setFlagsTyped(value);
        return builder;
    }

    public androidx.media.AudioAttributesImplApi21$Builder setFlagsTyped(int value) {
        android.media.AudioAttributes.Builder builder = this.mFwkBuilder;
        builder.setFlags(value);
        return this;
    }

    public androidx.media.AudioAttributesImpl$Builder setLegacyStreamType(int value) {
        androidx.media.AudioAttributesImplApi21$Builder builder = this.setLegacyStreamTypeTyped(value);
        return builder;
    }

    public androidx.media.AudioAttributesImplApi21$Builder setLegacyStreamTypeTyped(int value) {
        android.media.AudioAttributes.Builder builder = this.mFwkBuilder;
        builder.setLegacyStreamType(value);
        return this;
    }

    public androidx.media.AudioAttributesImpl$Builder setUsage(int value) {
        androidx.media.AudioAttributesImplApi21$Builder builder = this.setUsageTyped(value);
        return builder;
    }

    public androidx.media.AudioAttributesImplApi21$Builder setUsageTyped(int value) {
        if (value != 16) {
            android.media.AudioAttributes.Builder builder = this.mFwkBuilder;
            builder.setUsage(value);
            return this;
        }
        android.media.AudioAttributes.Builder builder2 = this.mFwkBuilder;
        builder2.setUsage(12);
        return this;
    }
}

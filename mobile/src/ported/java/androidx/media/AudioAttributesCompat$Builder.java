package androidx.media;

/** AudioAttributesCompat.java */
public class AudioAttributesCompat$Builder {
    final androidx.media.AudioAttributesImpl$Builder mBuilderImpl;

    public AudioAttributesCompat$Builder() {
        boolean flag = androidx.media.AudioAttributesCompat.sForceLegacyBehavior;
        if (!flag) {
            androidx.media.AudioAttributesImplApi26$Builder builder = new androidx.media.AudioAttributesImplApi26$Builder();
            this.mBuilderImpl = builder;
            return;
        }
        androidx.media.AudioAttributesImplBase$Builder builder2 = new androidx.media.AudioAttributesImplBase$Builder();
        this.mBuilderImpl = builder2;
    }

    public AudioAttributesCompat$Builder(androidx.media.AudioAttributesCompat audioAttributesCompat) {
        boolean flag = androidx.media.AudioAttributesCompat.sForceLegacyBehavior;
        if (!flag) {
            Object object = audioAttributesCompat.unwrap();
            androidx.media.AudioAttributesImplApi26$Builder builder = new androidx.media.AudioAttributesImplApi26$Builder(object);
            this.mBuilderImpl = builder;
            return;
        }
        androidx.media.AudioAttributesImplBase$Builder builder2 = new androidx.media.AudioAttributesImplBase$Builder(audioAttributesCompat);
        this.mBuilderImpl = builder2;
    }

    public androidx.media.AudioAttributesCompat build() {
        androidx.media.AudioAttributesImpl$Builder builder = this.mBuilderImpl;
        androidx.media.AudioAttributesImpl audioAttributesImpl = builder.build();
        return new androidx.media.AudioAttributesCompat(audioAttributesImpl);
    }

    public androidx.media.AudioAttributesCompat$Builder setContentType(int value) {
        androidx.media.AudioAttributesImpl$Builder builder = this.mBuilderImpl;
        builder.setContentType(value);
        return this;
    }

    public androidx.media.AudioAttributesCompat$Builder setFlags(int value) {
        androidx.media.AudioAttributesImpl$Builder builder = this.mBuilderImpl;
        builder.setFlags(value);
        return this;
    }

    public androidx.media.AudioAttributesCompat$Builder setLegacyStreamType(int value) {
        androidx.media.AudioAttributesImpl$Builder builder = this.mBuilderImpl;
        builder.setLegacyStreamType(value);
        return this;
    }

    public androidx.media.AudioAttributesCompat$Builder setUsage(int value) {
        androidx.media.AudioAttributesImpl$Builder builder = this.mBuilderImpl;
        builder.setUsage(value);
        return this;
    }
}

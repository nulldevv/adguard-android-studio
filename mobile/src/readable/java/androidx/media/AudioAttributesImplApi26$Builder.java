package androidx.media;

import androidx.media.AudioAttributesImplApi21$Builder;

/** AudioAttributesImplApi26.java */
class AudioAttributesImplApi26$Builder extends AudioAttributesImplApi21$Builder {
    public AudioAttributesImplApi26$Builder() {
    }

    public AudioAttributesImplApi26$Builder(Object value) {
        super(value);
    }

    public AudioAttributesImpl build() {
        return new AudioAttributesImplApi26(super.mFwkBuilder.build());
    }

    public AudioAttributesImplApi26$Builder setUsage(int number) {
        super.mFwkBuilder.setUsage(number);
        return this;
    }
}

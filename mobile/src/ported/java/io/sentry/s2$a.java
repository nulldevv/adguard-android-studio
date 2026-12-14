package io.sentry;

/** SentryReplayOptions.java */
public enum s2$a {
    LOW(0.800000011920929f, 50000),
    MEDIUM(1.0f, 0x124f8),
    HIGH(1.0f, 0x186a0);

    public final int bitRate;
    public final float sizeScale;

    s2$a(float sizeScale, int bitRate) {
        this.sizeScale = sizeScale;
        this.bitRate = bitRate;
    }
}

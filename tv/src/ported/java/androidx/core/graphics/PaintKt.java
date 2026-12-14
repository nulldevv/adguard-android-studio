package androidx.core.graphics;

/** Paint.kt */
public final class PaintKt {
    private PaintKt() {}

    public static final boolean setBlendMode(android.graphics.Paint paint, androidx.core.graphics.BlendModeCompat blendModeCompat) {
        return androidx.core.graphics.PaintCompat.setBlendMode(paint, blendModeCompat);
    }
}

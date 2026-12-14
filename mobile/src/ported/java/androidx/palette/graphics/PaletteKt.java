package androidx.palette.graphics;

/** Palette.kt */
public final class PaletteKt {
    private PaletteKt() {}

    public static final androidx.palette.graphics.Palette$Swatch get(androidx.palette.graphics.Palette palette, androidx.palette.graphics.Target target) {
        kotlin.jvm.internal.p.h((Object) palette, "$receiver");
        kotlin.jvm.internal.p.h((Object) target, "target");
        return palette.getSwatchForTarget(target);
    }
}

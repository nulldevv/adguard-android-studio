package androidx.palette.graphics;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.palette.graphics.PaletteKt, reason: use source file name */
/* JADX INFO: compiled from: Palette.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34207bv = {1, 0, 2}, m34208d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\n¨\u0006\u0005"}, m34209d2 = {"get", "Landroidx/palette/graphics/Palette$Swatch;", "Landroidx/palette/graphics/Palette;", TypedValues.Attributes.S_TARGET, "Landroidx/palette/graphics/Target;", "palette-ktx_release"}, m34210k = 2, m34211mv = {1, 1, 10})
public final class Palette2 {
    public static final Palette.Swatch get(Palette receiver, Target target) {
        Intrinsics3.m34268h(receiver, "$receiver");
        Intrinsics3.m34268h(target, "target");
        return receiver.getSwatchForTarget(target);
    }
}

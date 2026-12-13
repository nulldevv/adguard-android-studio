package p127M6;

import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.core.view.ViewCompat;

/* JADX INFO: renamed from: M6.a, reason: use source file name */
/* JADX INFO: compiled from: ColorUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ColorUtils2 {
    @ColorInt
    /* JADX INFO: renamed from: a */
    public static int m7889a(@ColorInt int i10, @IntRange(from = 0, m14825to = 255) int i11) {
        return (i10 & ViewCompat.MEASURED_SIZE_MASK) | (i11 << 24);
    }
}

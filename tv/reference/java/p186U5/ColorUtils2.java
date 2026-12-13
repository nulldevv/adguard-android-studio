package p186U5;

import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.core.view.ViewCompat;

/* JADX INFO: renamed from: U5.a, reason: use source file name */
/* JADX INFO: compiled from: ColorUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ColorUtils2 {
    @ColorInt
    /* JADX INFO: renamed from: a */
    public static int m6588a(@ColorInt int i9, @IntRange(from = 0, m9175to = 255) int i10) {
        return (i9 & ViewCompat.MEASURED_SIZE_MASK) | (i10 << 24);
    }
}

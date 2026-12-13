package p465v5;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.material.card.MaterialCardViewHelper;

/* JADX INFO: renamed from: v5.g, reason: use source file name */
/* JADX INFO: compiled from: Code93Reader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Code93Reader extends OneDReader {

    /* JADX INFO: renamed from: c */
    public static final char[] f21121c = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();

    /* JADX INFO: renamed from: d */
    public static final int[] f21122d;

    /* JADX INFO: renamed from: e */
    public static final int f21123e;

    /* JADX INFO: renamed from: a */
    public final StringBuilder f21124a = new StringBuilder(20);

    /* JADX INFO: renamed from: b */
    public final int[] f21125b = new int[6];

    static {
        int[] iArr = {276, 328, 324, 322, 296, 292, 290, 336, 274, 266, TypedValues.Cycle.TYPE_WAVE_OFFSET, TypedValues.Cycle.TYPE_EASING, 418, 404, TypedValues.Cycle.TYPE_VISIBILITY, 394, 360, 356, 354, 308, 282, 344, 332, 326, MaterialCardViewHelper.DEFAULT_FADE_ANIM_DURATION, 278, 436, 434, 428, TypedValues.Cycle.TYPE_CUSTOM_WAVE_SHAPE, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, 350};
        f21122d = iArr;
        f21123e = iArr[47];
    }
}

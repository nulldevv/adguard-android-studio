package p012B2;

import android.content.Context;
import android.util.TypedValue;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import p003A2.NumberExtensions;
import p197V7.Strings2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B2.c, reason: use source file name */
/* JADX INFO: compiled from: ColorExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0004\u001a!\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"Landroid/content/Context;", "", "attr", "a", "(Landroid/content/Context;I)I", "res", "b", "colorInt", "", "withAlpha", "", "c", "(IZ)Ljava/lang/String;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ColorExtensions {
    @ColorInt
    /* JADX INFO: renamed from: a */
    public static final int m275a(Context context, @AttrRes int i9) {
        Intrinsics.m19859f(context, "<this>");
        try {
            TypedValue typedValue = new TypedValue();
            if (context.getTheme().resolveAttribute(i9, typedValue, true)) {
                return ContextCompat.getColor(context, typedValue.resourceId);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    @ColorInt
    /* JADX INFO: renamed from: b */
    public static final int m276b(Context context, @ColorRes int i9) {
        Intrinsics.m19859f(context, "<this>");
        try {
            return ContextCompat.getColor(context, i9);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m277c(@ColorInt int i9, boolean z9) {
        if (i9 == 0) {
            return z9 ? "#00000000" : "#000000";
        }
        String strM7205m0 = Strings2.m7205m0(NumberExtensions.m100a(i9), 8, '0');
        if (z9) {
            return "#" + strM7205m0;
        }
        return "#" + ((Object) strM7205m0.subSequence(strM7205m0.length() - 6, strM7205m0.length()));
    }
}

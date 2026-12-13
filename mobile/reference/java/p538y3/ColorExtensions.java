package p538y3;

import android.content.Context;
import android.util.TypedValue;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import p139N8.Strings2;
import p528x3.NumberExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y3.c, reason: use source file name */
/* JADX INFO: compiled from: ColorExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0004\u001a!\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Landroid/content/Context;", "", "attr", "a", "(Landroid/content/Context;I)I", "res", "b", "colorInt", "", "withAlpha", "", "c", "(IZ)Ljava/lang/String;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ColorExtensions {
    @ColorInt
    /* JADX INFO: renamed from: a */
    public static final int m40365a(Context context, @AttrRes int i10) {
        Intrinsics3.m34267g(context, "<this>");
        try {
            TypedValue typedValue = new TypedValue();
            if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
                return ContextCompat.getColor(context, typedValue.resourceId);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    @ColorInt
    /* JADX INFO: renamed from: b */
    public static final int m40366b(Context context, @ColorRes int i10) {
        Intrinsics3.m34267g(context, "<this>");
        try {
            return ContextCompat.getColor(context, i10);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m40367c(@ColorInt int i10, boolean z9) {
        if (i10 == 0) {
            return z9 ? "#00000000" : "#000000";
        }
        String strM9059m0 = Strings2.m9059m0(NumberExtensions.m39831a(i10), 8, '0');
        if (z9) {
            return "#" + strM9059m0;
        }
        return "#" + ((Object) strM9059m0.subSequence(strM9059m0.length() - 6, strM9059m0.length()));
    }
}

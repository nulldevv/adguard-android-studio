package p538y3;

import android.content.Context;
import android.util.TypedValue;
import androidx.annotation.AttrRes;
import p334f7._Arrays;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y3.h, reason: use source file name */
/* JADX INFO: compiled from: IntegerExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u001a#\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, m34209d2 = {"Landroid/content/Context;", "", "resourceId", "defaultValue", "a", "(Landroid/content/Context;II)I", "b", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class IntegerExtensions {
    /* JADX INFO: renamed from: a */
    public static final int m40379a(Context context, @AttrRes int i10, int i11) {
        Intrinsics3.m34267g(context, "<this>");
        if (i10 == 0) {
            return i11;
        }
        TypedValue typedValue = new TypedValue();
        return (context.getTheme().resolveAttribute(i10, typedValue, true) && typedValue.type == 17) ? typedValue.data : i11;
    }

    /* JADX INFO: renamed from: b */
    public static final int m40380b(Context context, @AttrRes int i10, int i11) {
        Intrinsics3.m34267g(context, "<this>");
        if (i10 == 0) {
            return i11;
        }
        TypedValue typedValue = new TypedValue();
        return (context.getTheme().resolveAttribute(i10, typedValue, true) && _Arrays.m28458D(new Integer[]{16, 17}, Integer.valueOf(typedValue.type))) ? typedValue.data : i11;
    }
}

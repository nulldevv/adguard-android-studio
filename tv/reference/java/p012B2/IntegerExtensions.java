package p012B2;

import android.content.Context;
import android.util.TypedValue;
import androidx.annotation.AttrRes;
import p386n6._Arrays;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B2.h, reason: use source file name */
/* JADX INFO: compiled from: IntegerExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u001a#\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, m19802d2 = {"Landroid/content/Context;", "", "resourceId", "defaultValue", "a", "(Landroid/content/Context;II)I", "b", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class IntegerExtensions {
    /* JADX INFO: renamed from: a */
    public static final int m285a(Context context, @AttrRes int i9, int i10) {
        Intrinsics.m19859f(context, "<this>");
        if (i9 == 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        return (context.getTheme().resolveAttribute(i9, typedValue, true) && typedValue.type == 17) ? typedValue.data : i10;
    }

    /* JADX INFO: renamed from: b */
    public static final int m286b(Context context, @AttrRes int i9, int i10) {
        Intrinsics.m19859f(context, "<this>");
        if (i9 == 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        return (context.getTheme().resolveAttribute(i9, typedValue, true) && _Arrays.m22164D(new Integer[]{16, 17}, Integer.valueOf(typedValue.type))) ? typedValue.data : i10;
    }
}

package p538y3;

import android.content.Context;
import android.util.TypedValue;
import androidx.annotation.AttrRes;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y3.b, reason: use source file name */
/* JADX INFO: compiled from: BooleanExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Landroid/content/Context;", "", "resourceId", "", "defaultValue", "a", "(Landroid/content/Context;IZ)Z", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class BooleanExtensions2 {
    /* JADX INFO: renamed from: a */
    public static final boolean m40363a(Context context, @AttrRes int i10, boolean z9) {
        Intrinsics3.m34267g(context, "<this>");
        if (i10 == 0) {
            return z9;
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true) && typedValue.type == 18) {
            return typedValue.data != 0;
        }
        return z9;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m40364b(Context context, int i10, boolean z9, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z9 = false;
        }
        return m40363a(context, i10, z9);
    }
}

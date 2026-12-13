package p012B2;

import android.content.Context;
import android.util.TypedValue;
import androidx.annotation.AttrRes;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B2.b, reason: use source file name */
/* JADX INFO: compiled from: BooleanExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"Landroid/content/Context;", "", "resourceId", "", "defaultValue", "a", "(Landroid/content/Context;IZ)Z", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class BooleanExtensions2 {
    /* JADX INFO: renamed from: a */
    public static final boolean m273a(Context context, @AttrRes int i9, boolean z9) {
        Intrinsics.m19859f(context, "<this>");
        if (i9 == 0) {
            return z9;
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i9, typedValue, true) && typedValue.type == 18) {
            return typedValue.data != 0;
        }
        return z9;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m274b(Context context, int i9, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        return m273a(context, i9, z9);
    }
}

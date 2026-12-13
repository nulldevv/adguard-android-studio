package p538y3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.TypedValue;
import androidx.annotation.AttrRes;
import androidx.core.content.ContextCompat;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y3.d, reason: use source file name */
/* JADX INFO: compiled from: ColorStateListExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Landroid/content/Context;", "", "attr", "Landroid/content/res/ColorStateList;", "a", "(Landroid/content/Context;I)Landroid/content/res/ColorStateList;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ColorStateListExtensions {
    /* JADX INFO: renamed from: a */
    public static final ColorStateList m40368a(Context context, @AttrRes int i10) {
        Intrinsics3.m34267g(context, "<this>");
        try {
            TypedValue typedValue = new TypedValue();
            if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
                return ContextCompat.getColorStateList(context, typedValue.resourceId);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}

package p538y3;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import com.adguard.mobile.multikit.common.p300ui.extension.Commons;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y3.g, reason: use source file name */
/* JADX INFO: compiled from: DrawableExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Landroid/content/Context;", "", "prefix", "value", "", "defaultId", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)I", "resId", "Landroid/graphics/drawable/Drawable;", "c", "(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DrawableExtensions2 {
    /* JADX INFO: renamed from: a */
    public static final int m40376a(Context context, String str, String value, int i10) {
        Intrinsics3.m34267g(context, "<this>");
        Intrinsics3.m34267g(value, "value");
        return ResourceExtensions.m40383b(context, Commons5.m40370b(str, value), "drawable", i10);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m40377b(Context context, String str, String str2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        return m40376a(context, str, str2, i10);
    }

    /* JADX INFO: renamed from: c */
    public static final Drawable m40378c(Context context, @DrawableRes int i10) {
        Intrinsics3.m34267g(context, "<this>");
        try {
            return ContextCompat.getDrawable(context, i10);
        } catch (Throwable th) {
            Commons.m23975a().error("The error occurred while getting a drawable with id: " + i10, th);
            return null;
        }
    }
}

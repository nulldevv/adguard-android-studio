package p012B2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import com.adguard.mobile.multikit.common.p274ui.extension.Commons3;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B2.g, reason: use source file name */
/* JADX INFO: compiled from: DrawableExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Landroid/content/Context;", "", "resId", "Landroid/graphics/drawable/Drawable;", "a", "(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class DrawableExtensions {
    /* JADX INFO: renamed from: a */
    public static final Drawable m284a(Context context, @DrawableRes int i9) {
        Intrinsics.m19859f(context, "<this>");
        try {
            return ContextCompat.getDrawable(context, i9);
        } catch (Throwable th) {
            Commons3.m12037a().error("The error occurred while getting a drawable with id: " + i9, th);
            return null;
        }
    }
}

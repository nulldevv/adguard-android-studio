package p017B6;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import androidx.annotation.DimenRes;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: B6.a, reason: use source file name */
/* JADX INFO: compiled from: ContextExtension.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\n\u001a\u00020\u0004*\u00020\u00002\b\b\u0001\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Landroid/content/Context;", "Landroid/graphics/Point;", "b", "(Landroid/content/Context;)Landroid/graphics/Point;", "", "px", DateTokenConverter.CONVERTER_KEY, "(Landroid/content/Context;F)F", "", "dimenRes", "a", "(Landroid/content/Context;I)F", "", "c", "(Landroid/content/Context;)Z", "balloon_release"}, m34210k = 2, m34211mv = {1, 4, 2})
public final class ContextExtension {
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ float m745a(Context dimen, @DimenRes int i10) {
        Intrinsics3.m34267g(dimen, "$this$dimen");
        return dimen.getResources().getDimension(i10);
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ Point m746b(Context displaySize) {
        Intrinsics3.m34267g(displaySize, "$this$displaySize");
        Resources resources = displaySize.getResources();
        Intrinsics3.m34266f(resources, "resources");
        int i10 = resources.getDisplayMetrics().widthPixels;
        Resources resources2 = displaySize.getResources();
        Intrinsics3.m34266f(resources2, "resources");
        return new Point(i10, resources2.getDisplayMetrics().heightPixels);
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ boolean m747c(Context isFinishing) {
        Intrinsics3.m34267g(isFinishing, "$this$isFinishing");
        return (isFinishing instanceof Activity) && ((Activity) isFinishing).isFinishing();
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ float m748d(Context px2Sp, float f10) {
        Intrinsics3.m34267g(px2Sp, "$this$px2Sp");
        Resources resources = px2Sp.getResources();
        Intrinsics3.m34266f(resources, "resources");
        return f10 / resources.getDisplayMetrics().scaledDensity;
    }
}

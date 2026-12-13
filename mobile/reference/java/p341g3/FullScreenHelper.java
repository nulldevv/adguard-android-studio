package p341g3;

import android.app.Activity;
import android.view.View;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p225W4.VisibilityExtensions;
import p334f7._Arrays;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g3.e, reason: use source file name */
/* JADX INFO: compiled from: FullScreenHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014¨\u0006\u0016"}, m34209d2 = {"Lg3/e;", "", "Landroid/app/Activity;", "activity", "", "Landroid/view/View;", "views", "<init>", "(Landroid/app/Activity;[Landroid/view/View;)V", "Le7/E;", "a", "()V", "b", "decorView", "c", "(Landroid/view/View;)V", DateTokenConverter.CONVERTER_KEY, "Landroid/app/Activity;", "[Landroid/view/View;", "", "I", "previousFlags", "adguard_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FullScreenHelper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Activity activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final View[] views;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int previousFlags;

    public FullScreenHelper(Activity activity, View... views) {
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(views, "views");
        this.activity = activity;
        this.views = (View[]) _Arrays.m28519y0(views).toArray(new View[0]);
    }

    /* JADX INFO: renamed from: a */
    public final void m28958a() {
        View decorView = this.activity.getWindow().getDecorView();
        Intrinsics3.m34266f(decorView, "getDecorView(...)");
        m28960c(decorView);
        for (View view : this.views) {
            VisibilityExtensions.m13035b(view, false, 1, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m28959b() {
        View decorView = this.activity.getWindow().getDecorView();
        Intrinsics3.m34266f(decorView, "getDecorView(...)");
        m28961d(decorView);
        for (View view : this.views) {
            VisibilityExtensions.m13036c(view);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m28960c(View decorView) {
        this.previousFlags = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(5894);
    }

    /* JADX INFO: renamed from: d */
    public final void m28961d(View decorView) {
        decorView.setSystemUiVisibility(this.previousFlags);
    }
}

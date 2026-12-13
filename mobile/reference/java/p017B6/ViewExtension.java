package p017B6;

import android.animation.Animator;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.Window;
import androidx.annotation.MainThread;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: B6.e, reason: use source file name */
/* JADX INFO: compiled from: ViewExtension.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\t\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\u000f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Landroid/view/View;", "", "shouldVisible", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "(Landroid/view/View;Z)V", "Landroid/graphics/Point;", "c", "(Landroid/view/View;)Landroid/graphics/Point;", "isStatusBarVisible", "", "b", "(Landroid/view/View;Z)I", "", "circularDuration", "a", "(Landroid/view/View;J)V", "balloon_release"}, m34210k = 2, m34211mv = {1, 4, 2})
public final class ViewExtension {

    /* JADX INFO: renamed from: B6.e$a */
    /* JADX INFO: compiled from: ViewExtension.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m34209d2 = {"Le7/E;", "run", "()V", "com/skydoves/balloon/extensions/ViewExtensionKt$circularRevealed$1$1", "<anonymous>"}, m34210k = 3, m34211mv = {1, 4, 2})
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f555e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f556i;

        public a(View view, long j10) {
            this.f555e = view;
            this.f556i = j10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f555e.isAttachedToWindow()) {
                this.f555e.setVisibility(0);
                View view = this.f555e;
                Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, (view.getLeft() + this.f555e.getRight()) / 2, (this.f555e.getTop() + this.f555e.getBottom()) / 2, 0.0f, Math.max(this.f555e.getWidth(), this.f555e.getHeight()));
                animatorCreateCircularReveal.setDuration(this.f556i);
                animatorCreateCircularReveal.start();
            }
        }
    }

    @TargetApi(21)
    @MainThread
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m758a(View circularRevealed, long j10) {
        Intrinsics3.m34267g(circularRevealed, "$this$circularRevealed");
        circularRevealed.setVisibility(4);
        circularRevealed.post(new a(circularRevealed, j10));
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int m759b(View getStatusBarHeight, boolean z9) {
        Intrinsics3.m34267g(getStatusBarHeight, "$this$getStatusBarHeight");
        Rect rect = new Rect();
        Context context = getStatusBarHeight.getContext();
        if (!(context instanceof Activity) || !z9) {
            return 0;
        }
        Window window = ((Activity) context).getWindow();
        Intrinsics3.m34266f(window, "context.window");
        window.getDecorView().getWindowVisibleDisplayFrame(rect);
        return rect.top;
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ Point m760c(View getViewPointOnScreen) {
        Intrinsics3.m34267g(getViewPointOnScreen, "$this$getViewPointOnScreen");
        int[] iArr = {0, 0};
        getViewPointOnScreen.getLocationOnScreen(iArr);
        return new Point(iArr[0], iArr[1]);
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ void m761d(View visible, boolean z9) {
        Intrinsics3.m34267g(visible, "$this$visible");
        visible.setVisibility(z9 ? 0 : 8);
    }
}

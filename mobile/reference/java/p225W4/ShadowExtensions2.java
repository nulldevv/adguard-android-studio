package p225W4;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.VisibleForTesting;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.Commons;
import p363i3.C8495b;
import p538y3.ColorExtensions;
import p538y3.DimensionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W4.o, reason: use source file name */
/* JADX INFO: compiled from: ShadowExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\n\u001a/\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0001\"\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0001\"\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a/\u0010\b\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0001\"\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\u0006\u001a;\u0010\f\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00002\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0001H\u0002¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u0011\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a)\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a7\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a7\u0010 \u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0001¢\u0006\u0004\b \u0010!¨\u0006\""}, m34209d2 = {"Landroid/view/View;", "", "viewsToObserve", "host", "Le7/E;", "g", "(Landroid/view/View;[Landroid/view/View;Landroid/view/View;)V", "e", IntegerTokenConverter.CONVERTER_KEY, "", "createFromAbove", "createFromBelow", "k", "(Landroid/view/View;ZZLandroid/view/View;[Landroid/view/View;)V", "LW4/m;", "above", "below", "c", "(LW4/m;LW4/m;Landroid/view/View;)V", "scrollSource", "fromAbove", "b", "(Landroid/view/View;Landroid/view/View;Z)LW4/m;", "canScroll", "", "contentEdge", "seenTop", "seenBottom", "l", "(ZZIII)Z", "shadowHeight", "scrollOffset", "m", "(ZIIII)I", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ShadowExtensions2 {

    /* JADX INFO: renamed from: W4.o$a */
    /* JADX INFO: compiled from: ShadowExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m34209d2 = {"W4/o$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "Le7/E;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ViewTreeObserver.OnPreDrawListener f11744e;

        public a(ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
            this.f11744e = onPreDrawListener;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v10) {
            Intrinsics3.m34267g(v10, "v");
            v10.getViewTreeObserver().addOnPreDrawListener(this.f11744e);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v10) {
            Intrinsics3.m34267g(v10, "v");
            v10.getViewTreeObserver().removeOnPreDrawListener(this.f11744e);
        }
    }

    /* JADX INFO: renamed from: W4.o$b */
    /* JADX INFO: compiled from: ShadowExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JY\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"W4/o$b", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "v", "", "l", "t", "r", "b", "ol", "ot", "or", "ob", "Le7/E;", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f11745a;

        public b(View view) {
            this.f11745a = view;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View v10, int l10, int t10, int r10, int b10, int ol, int ot, int or, int ob) {
            this.f11745a.invalidate();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final ShadowExtensions m13019b(View view, View view2, boolean z9) {
        Context context = view2.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        float fM40373b = DimensionExtensions.m40373b(context, C8495b.f33151o0);
        if (fM40373b == 0.0f) {
            Commons.m23975a().warn("Can't get a dimension id from the kit_view_shadow_height attribute");
            return null;
        }
        int iM40365a = ColorExtensions.m40365a(context, C8495b.f33148n0);
        if (iM40365a == 0) {
            Commons.m23975a().warn("Can't get a color id from the kit_view_shadow_color attribute");
            return null;
        }
        ShadowExtensions shadowExtensions = new ShadowExtensions(view, view2, iM40365a, (int) fM40373b, z9);
        view2.getOverlay().add(shadowExtensions);
        return shadowExtensions;
    }

    /* JADX INFO: renamed from: c */
    public static final void m13020c(final ShadowExtensions shadowExtensions, final ShadowExtensions shadowExtensions2, final View view) {
        final Rect rect = new Rect();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: W4.n
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return ShadowExtensions2.m13021d(view, rect, shadowExtensions, shadowExtensions2);
            }
        };
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnPreDrawListener(onPreDrawListener);
        }
        view.addOnAttachStateChangeListener(new a(onPreDrawListener));
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m13021d(View host, Rect seenPartOfHost, ShadowExtensions shadowExtensions, ShadowExtensions shadowExtensions2) {
        Intrinsics3.m34267g(host, "$host");
        Intrinsics3.m34267g(seenPartOfHost, "$seenPartOfHost");
        if (host.getLocalVisibleRect(seenPartOfHost)) {
            seenPartOfHost.offset(-host.getScrollX(), -host.getScrollY());
        } else {
            seenPartOfHost.setEmpty();
        }
        if (!(shadowExtensions != null ? shadowExtensions.m13017d(seenPartOfHost) : false) && !(shadowExtensions2 != null ? shadowExtensions2.m13017d(seenPartOfHost) : false)) {
            return true;
        }
        host.invalidate();
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static final void m13022e(View view, View[] viewsToObserve, View host) {
        Intrinsics3.m34267g(view, "<this>");
        Intrinsics3.m34267g(viewsToObserve, "viewsToObserve");
        Intrinsics3.m34267g(host, "host");
        m13028k(view, false, true, host, viewsToObserve);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m13023f(View view, View[] viewArr, View view2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            view2 = view;
        }
        m13022e(view, viewArr, view2);
    }

    /* JADX INFO: renamed from: g */
    public static final void m13024g(View view, View[] viewsToObserve, View host) {
        Intrinsics3.m34267g(view, "<this>");
        Intrinsics3.m34267g(viewsToObserve, "viewsToObserve");
        Intrinsics3.m34267g(host, "host");
        m13028k(view, true, false, host, viewsToObserve);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m13025h(View view, View[] viewArr, View view2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            view2 = view;
        }
        m13024g(view, viewArr, view2);
    }

    /* JADX INFO: renamed from: i */
    public static final void m13026i(View view, View[] viewsToObserve, View host) {
        Intrinsics3.m34267g(view, "<this>");
        Intrinsics3.m34267g(viewsToObserve, "viewsToObserve");
        Intrinsics3.m34267g(host, "host");
        m13028k(view, true, true, host, viewsToObserve);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m13027j(View view, View[] viewArr, View view2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            view2 = view;
        }
        m13026i(view, viewArr, view2);
    }

    /* JADX INFO: renamed from: k */
    public static final void m13028k(View view, boolean z9, boolean z10, View view2, View[] viewArr) {
        ShadowExtensions shadowExtensionsM13019b = z9 ? m13019b(view, view2, true) : null;
        ShadowExtensions shadowExtensionsM13019b2 = z10 ? m13019b(view, view2, false) : null;
        if (shadowExtensionsM13019b == null && shadowExtensionsM13019b2 == null) {
            return;
        }
        for (View view3 : viewArr) {
            view3.addOnLayoutChangeListener(new b(view2));
        }
        m13020c(shadowExtensionsM13019b, shadowExtensionsM13019b2, view2);
    }

    @VisibleForTesting(otherwise = 2)
    /* JADX INFO: renamed from: l */
    public static final boolean m13029l(boolean z9, boolean z10, int i10, int i11, int i12) {
        return z10 || (!z9 ? i10 <= i12 : i10 >= i11);
    }

    @VisibleForTesting(otherwise = 2)
    /* JADX INFO: renamed from: m */
    public static final int m13030m(boolean z9, int i10, int i11, int i12, int i13) {
        if (!z9) {
            i10 = i11 - i12;
        }
        return i10 + i13;
    }
}

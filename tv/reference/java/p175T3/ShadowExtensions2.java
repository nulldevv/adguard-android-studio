package p175T3;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.VisibleForTesting;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.extension.Commons3;
import p012B2.ColorExtensions;
import p012B2.DimensionExtensions;
import p362l2.C6502b;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: T3.n, reason: use source file name */
/* JADX INFO: compiled from: ShadowExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\n\u001a/\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0001\"\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0001\"\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a/\u0010\b\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0001\"\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\u0006\u001a;\u0010\f\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00002\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0001H\u0002¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u0011\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a)\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a7\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a7\u0010 \u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0001¢\u0006\u0004\b \u0010!¨\u0006\""}, m19802d2 = {"Landroid/view/View;", "", "viewsToObserve", "host", "Lm6/E;", "g", "(Landroid/view/View;[Landroid/view/View;Landroid/view/View;)V", "e", IntegerTokenConverter.CONVERTER_KEY, "", "createFromAbove", "createFromBelow", "k", "(Landroid/view/View;ZZLandroid/view/View;[Landroid/view/View;)V", "LT3/l;", "above", "below", "c", "(LT3/l;LT3/l;Landroid/view/View;)V", "scrollSource", "fromAbove", "b", "(Landroid/view/View;Landroid/view/View;Z)LT3/l;", "canScroll", "", "contentEdge", "seenTop", "seenBottom", "l", "(ZZIII)Z", "shadowHeight", "scrollOffset", "m", "(ZIIII)I", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ShadowExtensions2 {

    /* JADX INFO: renamed from: T3.n$a */
    /* JADX INFO: compiled from: ShadowExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m19802d2 = {"T3/n$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "Lm6/E;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ViewTreeObserver.OnPreDrawListener f5488e;

        public a(ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
            this.f5488e = onPreDrawListener;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v9) {
            Intrinsics.m19859f(v9, "v");
            v9.getViewTreeObserver().addOnPreDrawListener(this.f5488e);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v9) {
            Intrinsics.m19859f(v9, "v");
            v9.getViewTreeObserver().removeOnPreDrawListener(this.f5488e);
        }
    }

    /* JADX INFO: renamed from: T3.n$b */
    /* JADX INFO: compiled from: ShadowExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JY\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"T3/n$b", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "v", "", "l", "t", "r", "b", "ol", "ot", "or", "ob", "Lm6/E;", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f5489a;

        public b(View view) {
            this.f5489a = view;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View v9, int l9, int t9, int r9, int b9, int ol, int ot, int or, int ob) {
            this.f5489a.invalidate();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final ShadowExtensions m6331b(View view, View view2, boolean z9) {
        Context context = view2.getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        float fM282b = DimensionExtensions.m282b(context, C6502b.f16964j0);
        if (fM282b == 0.0f) {
            Commons3.m12037a().warn("Can't get a dimension id from the kit_view_shadow_height attribute");
            return null;
        }
        int iM275a = ColorExtensions.m275a(context, C6502b.f16962i0);
        if (iM275a == 0) {
            Commons3.m12037a().warn("Can't get a color id from the kit_view_shadow_color attribute");
            return null;
        }
        ShadowExtensions shadowExtensions = new ShadowExtensions(view, view2, iM275a, (int) fM282b, z9);
        view2.getOverlay().add(shadowExtensions);
        return shadowExtensions;
    }

    /* JADX INFO: renamed from: c */
    public static final void m6332c(final ShadowExtensions shadowExtensions, final ShadowExtensions shadowExtensions2, final View view) {
        final Rect rect = new Rect();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: T3.m
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return ShadowExtensions2.m6333d(view, rect, shadowExtensions, shadowExtensions2);
            }
        };
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnPreDrawListener(onPreDrawListener);
        }
        view.addOnAttachStateChangeListener(new a(onPreDrawListener));
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m6333d(View host, Rect seenPartOfHost, ShadowExtensions shadowExtensions, ShadowExtensions shadowExtensions2) {
        Intrinsics.m19859f(host, "$host");
        Intrinsics.m19859f(seenPartOfHost, "$seenPartOfHost");
        if (host.getLocalVisibleRect(seenPartOfHost)) {
            seenPartOfHost.offset(-host.getScrollX(), -host.getScrollY());
        } else {
            seenPartOfHost.setEmpty();
        }
        if (!(shadowExtensions != null ? shadowExtensions.m6329d(seenPartOfHost) : false) && !(shadowExtensions2 != null ? shadowExtensions2.m6329d(seenPartOfHost) : false)) {
            return true;
        }
        host.invalidate();
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static final void m6334e(View view, View[] viewsToObserve, View host) {
        Intrinsics.m19859f(view, "<this>");
        Intrinsics.m19859f(viewsToObserve, "viewsToObserve");
        Intrinsics.m19859f(host, "host");
        m6340k(view, false, true, host, viewsToObserve);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m6335f(View view, View[] viewArr, View view2, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            view2 = view;
        }
        m6334e(view, viewArr, view2);
    }

    /* JADX INFO: renamed from: g */
    public static final void m6336g(View view, View[] viewsToObserve, View host) {
        Intrinsics.m19859f(view, "<this>");
        Intrinsics.m19859f(viewsToObserve, "viewsToObserve");
        Intrinsics.m19859f(host, "host");
        m6340k(view, true, false, host, viewsToObserve);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m6337h(View view, View[] viewArr, View view2, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            view2 = view;
        }
        m6336g(view, viewArr, view2);
    }

    /* JADX INFO: renamed from: i */
    public static final void m6338i(View view, View[] viewsToObserve, View host) {
        Intrinsics.m19859f(view, "<this>");
        Intrinsics.m19859f(viewsToObserve, "viewsToObserve");
        Intrinsics.m19859f(host, "host");
        m6340k(view, true, true, host, viewsToObserve);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m6339j(View view, View[] viewArr, View view2, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            view2 = view;
        }
        m6338i(view, viewArr, view2);
    }

    /* JADX INFO: renamed from: k */
    public static final void m6340k(View view, boolean z9, boolean z10, View view2, View[] viewArr) {
        ShadowExtensions shadowExtensionsM6331b = z9 ? m6331b(view, view2, true) : null;
        ShadowExtensions shadowExtensionsM6331b2 = z10 ? m6331b(view, view2, false) : null;
        if (shadowExtensionsM6331b == null && shadowExtensionsM6331b2 == null) {
            return;
        }
        for (View view3 : viewArr) {
            view3.addOnLayoutChangeListener(new b(view2));
        }
        m6332c(shadowExtensionsM6331b, shadowExtensionsM6331b2, view2);
    }

    @VisibleForTesting(otherwise = 2)
    /* JADX INFO: renamed from: l */
    public static final boolean m6341l(boolean z9, boolean z10, int i9, int i10, int i11) {
        return z10 || (!z9 ? i9 <= i11 : i9 >= i10);
    }

    @VisibleForTesting(otherwise = 2)
    /* JADX INFO: renamed from: m */
    public static final int m6342m(boolean z9, int i9, int i10, int i11, int i12) {
        if (!z9) {
            i9 = i10 - i11;
        }
        return i9 + i12;
    }
}

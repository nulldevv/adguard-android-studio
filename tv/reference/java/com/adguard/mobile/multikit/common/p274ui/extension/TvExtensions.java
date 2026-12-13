package com.adguard.mobile.multikit.common.p274ui.extension;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;
import p386n6._Arrays;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.extension.o, reason: use source file name */
/* JADX INFO: compiled from: TvExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\u00020\u0004*\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\b\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\u0006\u001a\u001d\u0010\r\u001a\u00020\u0004*\u00020\u00012\n\u0010\f\u001a\u00020\n\"\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Landroid/widget/ScrollView;", "Landroid/view/View;", "topShadow", "bottomShadow", "Lm6/E;", "k", "(Landroid/widget/ScrollView;Landroid/view/View;Landroid/view/View;)V", "topView", "bottomView", "h", "", "", "directions", "f", "(Landroid/view/View;[I)V", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class TvExtensions {
    /* JADX INFO: renamed from: f */
    public static final void m12064f(View view, final int... directions) {
        Intrinsics.m19859f(view, "<this>");
        Intrinsics.m19859f(directions, "directions");
        view.setOnKeyListener(new View.OnKeyListener() { // from class: com.adguard.mobile.multikit.common.ui.extension.j
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i9, KeyEvent keyEvent) {
                return TvExtensions.m12065g(directions, view2, i9, keyEvent);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m12065g(int[] directions, View view, int i9, KeyEvent keyEvent) {
        Intrinsics.m19859f(directions, "$directions");
        if (!_Arrays.m22160B(directions, i9)) {
            return false;
        }
        view.clearFocus();
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static final void m12066h(final ScrollView scrollView, View view, View view2) {
        Intrinsics.m19859f(scrollView, "<this>");
        if (view != null) {
            view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.adguard.mobile.multikit.common.ui.extension.k
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view3, boolean z9) {
                    TvExtensions.m12067i(scrollView, view3, z9);
                }
            });
        }
        if (view2 != null) {
            view2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.adguard.mobile.multikit.common.ui.extension.l
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view3, boolean z9) {
                    TvExtensions.m12068j(scrollView, view3, z9);
                }
            });
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m12067i(ScrollView this_setupScrollFinishHelper, View view, boolean z9) {
        Intrinsics.m19859f(this_setupScrollFinishHelper, "$this_setupScrollFinishHelper");
        if (z9) {
            this_setupScrollFinishHelper.smoothScrollTo(0, 0);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m12068j(ScrollView this_setupScrollFinishHelper, View view, boolean z9) {
        Intrinsics.m19859f(this_setupScrollFinishHelper, "$this_setupScrollFinishHelper");
        if (z9) {
            this_setupScrollFinishHelper.smoothScrollTo(0, this_setupScrollFinishHelper.getHeight());
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m12069k(final ScrollView scrollView, final View view, final View view2) {
        Intrinsics.m19859f(scrollView, "<this>");
        scrollView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.adguard.mobile.multikit.common.ui.extension.m
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                TvExtensions.m12070l(scrollView, view, view2);
            }
        });
        scrollView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.adguard.mobile.multikit.common.ui.extension.n
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view3, int i9, int i10, int i11, int i12) {
                TvExtensions.m12071m(scrollView, view, view2, view3, i9, i10, i11, i12);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public static final void m12070l(ScrollView this_setupTopAndBottomShadow, View view, View view2) {
        Intrinsics.m19859f(this_setupTopAndBottomShadow, "$this_setupTopAndBottomShadow");
        m12072n(this_setupTopAndBottomShadow, view, view2);
    }

    /* JADX INFO: renamed from: m */
    public static final void m12071m(ScrollView this_setupTopAndBottomShadow, View view, View view2, View view3, int i9, int i10, int i11, int i12) {
        Intrinsics.m19859f(this_setupTopAndBottomShadow, "$this_setupTopAndBottomShadow");
        m12072n(this_setupTopAndBottomShadow, view, view2);
    }

    /* JADX INFO: renamed from: n */
    public static final void m12072n(ScrollView scrollView, View view, View view2) {
        if (scrollView.canScrollVertically(1) && scrollView.canScrollVertically(-1)) {
            if (view != null) {
                view.setVisibility(0);
            }
            if (view2 == null) {
                return;
            }
            view2.setVisibility(0);
            return;
        }
        if (scrollView.canScrollVertically(1)) {
            if (view != null) {
                view.setVisibility(4);
            }
            if (view2 == null) {
                return;
            }
            view2.setVisibility(0);
            return;
        }
        if (scrollView.canScrollVertically(-1)) {
            if (view != null) {
                view.setVisibility(0);
            }
            if (view2 == null) {
                return;
            }
            view2.setVisibility(4);
            return;
        }
        if (view != null) {
            view.setVisibility(4);
        }
        if (view2 == null) {
            return;
        }
        view2.setVisibility(4);
    }
}

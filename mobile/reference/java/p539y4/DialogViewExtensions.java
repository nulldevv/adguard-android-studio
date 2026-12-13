package p539y4;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.IdRes;
import androidx.annotation.Px;
import androidx.annotation.StyleRes;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.behavior.C6823a;
import com.adguard.mobile.multikit.common.p300ui.extension.ContextExtensions2;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p139N8.StringsJVM;
import p225W4.ApplyConfigExtensions;
import p225W4.MakeRoundedExtensions;
import p225W4.MakeRoundedExtensions2;
import p323e7.Unit;
import p363i3.C8495b;
import p363i3.C8499f;
import p485t4.DismissOnHideCallback;
import p488t7.InterfaceC10177a;
import p538y3.DimensionExtensions;
import p538y3.ResourceExtensions;
import p538y3.StyleExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: y4.j, reason: use source file name */
/* JADX INFO: compiled from: DialogViewExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u00020\u0001*\u00020\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u000f\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0012\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001d\u0010\u0016\u001a\u00020\u0001*\u00020\u00042\b\b\u0001\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a?\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00142\b\b\u0001\u0010\u001a\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\fH\u0000¢\u0006\u0004\b\u001f\u0010 \u001aC\u0010$\u001a\u00028\u0000\"\b\b\u0000\u0010!*\u00020\u0004\"\b\b\u0001\u0010\"*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00002\b\b\u0001\u0010\u0019\u001a\u00020\u00142\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0000¢\u0006\u0004\b$\u0010%\u001a\u0015\u0010'\u001a\u0004\u0018\u00010&*\u00020\u0000H\u0000¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010)\u001a\u00020\f*\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010*¨\u0006+"}, m34209d2 = {"Landroid/view/ViewGroup;", "Le7/E;", "m", "(Landroid/view/ViewGroup;)V", "Landroid/view/View;", "viewThatInterceptsClick", "n", "(Landroid/view/ViewGroup;Landroid/view/View;)V", "Lkotlin/Function0;", "dismissImmediately", "c", "(Landroid/view/ViewGroup;Lt7/a;)V", "", "cancelable", "dismiss", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/view/ViewGroup;ZLt7/a;)V", "rounded", "k", "(Landroid/view/ViewGroup;Z)V", "", "topMargin", "g", "(Landroid/view/View;I)V", "parent", "containerId", "styleId", "", "text", "linkMovementMethodEnabled", "Landroid/widget/TextView;", DateTokenConverter.CONVERTER_KEY, "(Landroid/view/ViewGroup;IILjava/lang/CharSequence;Z)Landroid/widget/TextView;", "T", "V", "viewSupplier", "f", "(Landroid/view/ViewGroup;ILt7/a;)Landroid/view/View;", "Ly4/k;", "l", "(Landroid/view/ViewGroup;)Ly4/k;", "h", "(Landroid/view/View;)Z", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DialogViewExtensions {

    /* JADX INFO: renamed from: y4.j$a */
    /* JADX INFO: compiled from: DialogViewExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroid/widget/TextView;", "a", "()Landroid/widget/TextView;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<TextView> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ViewGroup f42063e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f42064i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ViewGroup viewGroup, int i10) {
            super(0);
            this.f42063e = viewGroup;
            this.f42064i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return new TextView(this.f42063e.getContext(), null, 0, this.f42064i);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m40402c(ViewGroup viewGroup, InterfaceC10177a<Unit> dismissImmediately) {
        Intrinsics3.m34267g(viewGroup, "<this>");
        Intrinsics3.m34267g(dismissImmediately, "dismissImmediately");
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) C6823a.m23863a(viewGroup);
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.addBottomSheetCallback(new DismissOnHideCallback(dismissImmediately));
        }
    }

    /* JADX INFO: renamed from: d */
    public static final TextView m40403d(ViewGroup parent, int i10, @StyleRes int i11, CharSequence charSequence, boolean z9) {
        Intrinsics3.m34267g(parent, "parent");
        if (charSequence == null || StringsJVM.m8997y(charSequence)) {
            return null;
        }
        TextView textView = (TextView) m40405f(parent, i10, new a(parent, i11));
        textView.setText(charSequence);
        if (z9) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        ApplyConfigExtensions.m12977f(textView, i11);
        return textView;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ TextView m40404e(ViewGroup viewGroup, int i10, int i11, CharSequence charSequence, boolean z9, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            z9 = false;
        }
        return m40403d(viewGroup, i10, i11, charSequence, z9);
    }

    /* JADX INFO: renamed from: f */
    public static final <T extends View, V extends ViewGroup> T m40405f(ViewGroup parent, @IdRes int i10, InterfaceC10177a<? extends T> viewSupplier) {
        Intrinsics3.m34267g(parent, "parent");
        Intrinsics3.m34267g(viewSupplier, "viewSupplier");
        T tInvoke = viewSupplier.invoke();
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        ViewGroup.LayoutParams layoutParams = tInvoke.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams.setMargins(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
        }
        ViewGroup viewGroup = (ViewGroup) parent.findViewById(i10);
        if (viewGroup != null) {
            viewGroup.addView(tInvoke, marginLayoutParams);
        }
        return tInvoke;
    }

    /* JADX INFO: renamed from: g */
    public static final void m40406g(View view, @Px int i10) {
        Intrinsics3.m34267g(view, "<this>");
        if (i10 == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            int marginStart = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams2).getMarginStart() : 0;
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            int marginEnd = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams3).getMarginEnd() : 0;
            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            marginLayoutParams.setMargins(marginStart, i10, marginEnd, marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m40407h(View view) {
        return view.getContext().getResources().getConfiguration().orientation == 1;
    }

    /* JADX INFO: renamed from: i */
    public static final void m40408i(ViewGroup viewGroup, boolean z9, final InterfaceC10177a<Unit> interfaceC10177a) {
        Intrinsics3.m34267g(viewGroup, "<this>");
        if (z9) {
            viewGroup.findViewById(C8499f.f33243w).setOnClickListener(new View.OnClickListener() { // from class: y4.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DialogViewExtensions.m40409j(interfaceC10177a, view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m40409j(InterfaceC10177a interfaceC10177a, View view) {
        if (interfaceC10177a != null) {
            interfaceC10177a.invoke();
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m40410k(ViewGroup viewGroup, boolean z9) {
        Intrinsics3.m34267g(viewGroup, "<this>");
        Context context = viewGroup.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        Context contextM40395c = StyleExtensions.m40395c(context, C8495b.f33086P);
        Context context2 = viewGroup.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        int iM40382a = ResourceExtensions.m40382a(ContextExtensions2.m23985e(contextM40395c, context2, C8495b.f33088Q), C8495b.f33175x0);
        if (!z9 || iM40382a == 0) {
            return;
        }
        Context context3 = viewGroup.getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        float fM40372a = DimensionExtensions.m40372a(context3, iM40382a);
        if (fM40372a == 0.0f) {
            return;
        }
        MakeRoundedExtensions.m13003b(viewGroup, fM40372a, MakeRoundedExtensions2.Top);
    }

    /* JADX INFO: renamed from: l */
    public static final LandscapePreviewIds m40411l(ViewGroup viewGroup) {
        Intrinsics3.m34267g(viewGroup, "<this>");
        LinearLayout linearLayout = (LinearLayout) viewGroup.findViewById(C8499f.f33246z);
        if (linearLayout == null && (linearLayout = (LinearLayout) viewGroup.findViewById(C8499f.f33244x)) == null) {
            return null;
        }
        LinearLayout linearLayout2 = new LinearLayout(viewGroup.getContext());
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setId(View.generateViewId());
        LinearLayout linearLayout3 = new LinearLayout(viewGroup.getContext());
        linearLayout3.setId(View.generateViewId());
        linearLayout3.setOrientation(1);
        linearLayout3.setGravity(16);
        linearLayout2.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-2, -2, 1.0f));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        return new LandscapePreviewIds(frameLayout.getId(), linearLayout3.getId());
    }

    /* JADX INFO: renamed from: m */
    public static final void m40412m(ViewGroup viewGroup) {
        Intrinsics3.m34267g(viewGroup, "<this>");
        if (m40407h(viewGroup)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        CoordinatorLayout.LayoutParams layoutParams2 = layoutParams instanceof CoordinatorLayout.LayoutParams ? (CoordinatorLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.gravity = 17;
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = -1;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
        }
        Object parent = viewGroup.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            view.setPadding(view.getPaddingLeft() + (view.getWidth() / 10), view.getPaddingTop(), view.getPaddingRight() + (view.getWidth() / 10), view.getPaddingBottom());
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: n */
    public static final void m40413n(ViewGroup viewGroup, final View viewThatInterceptsClick) {
        Intrinsics3.m34267g(viewGroup, "<this>");
        Intrinsics3.m34267g(viewThatInterceptsClick, "viewThatInterceptsClick");
        if (viewGroup.getPaddingTop() == 0) {
            return;
        }
        viewGroup.setOnTouchListener(new View.OnTouchListener() { // from class: y4.i
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return DialogViewExtensions.m40414o(viewThatInterceptsClick, view, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m40414o(View viewThatInterceptsClick, View view, MotionEvent motionEvent) {
        Intrinsics3.m34267g(viewThatInterceptsClick, "$viewThatInterceptsClick");
        if ((motionEvent.getAction() != 0 && motionEvent.getAction() != 1) || motionEvent.getY() >= view.getPaddingTop()) {
            return false;
        }
        viewThatInterceptsClick.performClick();
        return true;
    }
}

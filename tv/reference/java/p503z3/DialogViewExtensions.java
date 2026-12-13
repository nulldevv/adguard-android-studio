package p503z3;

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
import com.adguard.mobile.multikit.common.p274ui.behavior.C4233a;
import com.adguard.mobile.multikit.common.p274ui.extension.ContextExtensions2;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p012B2.DimensionExtensions;
import p012B2.ResourceExtensions;
import p012B2.StyleExtensions;
import p016B6.InterfaceC0107a;
import p175T3.ApplyConfigExtensions;
import p175T3.MakeRoundedExtensions;
import p175T3.MakeRoundedExtensions2;
import p197V7.StringsJVM;
import p362l2.C6502b;
import p362l2.C6505e;
import p376m6.Unit;
import p473w3.DismissOnHideCallback;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: z3.h, reason: use source file name */
/* JADX INFO: compiled from: DialogViewExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u00020\u0001*\u00020\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u000f\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0012\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001d\u0010\u0016\u001a\u00020\u0001*\u00020\u00042\b\b\u0001\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a?\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00142\b\b\u0001\u0010\u001a\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\fH\u0000¢\u0006\u0004\b\u001f\u0010 \u001aC\u0010$\u001a\u00028\u0000\"\b\b\u0000\u0010!*\u00020\u0004\"\b\b\u0001\u0010\"*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00002\b\b\u0001\u0010\u0019\u001a\u00020\u00142\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0000¢\u0006\u0004\b$\u0010%\u001a\u0015\u0010'\u001a\u0004\u0018\u00010&*\u00020\u0000H\u0000¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010)\u001a\u00020\f*\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010*¨\u0006+"}, m19802d2 = {"Landroid/view/ViewGroup;", "Lm6/E;", "m", "(Landroid/view/ViewGroup;)V", "Landroid/view/View;", "viewThatInterceptsClick", "n", "(Landroid/view/ViewGroup;Landroid/view/View;)V", "Lkotlin/Function0;", "dismissImmediately", "c", "(Landroid/view/ViewGroup;LB6/a;)V", "", "cancelable", "dismiss", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/view/ViewGroup;ZLB6/a;)V", "rounded", "k", "(Landroid/view/ViewGroup;Z)V", "", "topMargin", "g", "(Landroid/view/View;I)V", "parent", "containerId", "styleId", "", "text", "linkMovementMethodEnabled", "Landroid/widget/TextView;", DateTokenConverter.CONVERTER_KEY, "(Landroid/view/ViewGroup;IILjava/lang/CharSequence;Z)Landroid/widget/TextView;", "T", "V", "viewSupplier", "f", "(Landroid/view/ViewGroup;ILB6/a;)Landroid/view/View;", "Lz3/i;", "l", "(Landroid/view/ViewGroup;)Lz3/i;", "h", "(Landroid/view/View;)Z", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class DialogViewExtensions {

    /* JADX INFO: renamed from: z3.h$a */
    /* JADX INFO: compiled from: DialogViewExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Landroid/widget/TextView;", "a", "()Landroid/widget/TextView;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<TextView> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ViewGroup f21960e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f21961i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ViewGroup viewGroup, int i9) {
            super(0);
            this.f21960e = viewGroup;
            this.f21961i = i9;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return new TextView(this.f21960e.getContext(), null, 0, this.f21961i);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m26348c(ViewGroup viewGroup, InterfaceC0107a<Unit> dismissImmediately) {
        Intrinsics.m19859f(viewGroup, "<this>");
        Intrinsics.m19859f(dismissImmediately, "dismissImmediately");
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) C4233a.m11932a(viewGroup);
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.addBottomSheetCallback(new DismissOnHideCallback(dismissImmediately));
        }
    }

    /* JADX INFO: renamed from: d */
    public static final TextView m26349d(ViewGroup parent, int i9, @StyleRes int i10, CharSequence charSequence, boolean z9) {
        Intrinsics.m19859f(parent, "parent");
        if (charSequence == null || StringsJVM.m7143y(charSequence)) {
            return null;
        }
        TextView textView = (TextView) m26351f(parent, i9, new a(parent, i10));
        textView.setText(charSequence);
        if (z9) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        ApplyConfigExtensions.m6294f(textView, i10);
        return textView;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ TextView m26350e(ViewGroup viewGroup, int i9, int i10, CharSequence charSequence, boolean z9, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            z9 = false;
        }
        return m26349d(viewGroup, i9, i10, charSequence, z9);
    }

    /* JADX INFO: renamed from: f */
    public static final <T extends View, V extends ViewGroup> T m26351f(ViewGroup parent, @IdRes int i9, InterfaceC0107a<? extends T> viewSupplier) {
        Intrinsics.m19859f(parent, "parent");
        Intrinsics.m19859f(viewSupplier, "viewSupplier");
        T tInvoke = viewSupplier.invoke();
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        ViewGroup.LayoutParams layoutParams = tInvoke.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams.setMargins(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
        }
        ViewGroup viewGroup = (ViewGroup) parent.findViewById(i9);
        if (viewGroup != null) {
            viewGroup.addView(tInvoke, marginLayoutParams);
        }
        return tInvoke;
    }

    /* JADX INFO: renamed from: g */
    public static final void m26352g(View view, @Px int i9) {
        Intrinsics.m19859f(view, "<this>");
        if (i9 == 0) {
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
            marginLayoutParams.setMargins(marginStart, i9, marginEnd, marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m26353h(View view) {
        return view.getContext().getResources().getConfiguration().orientation == 1;
    }

    /* JADX INFO: renamed from: i */
    public static final void m26354i(ViewGroup viewGroup, boolean z9, final InterfaceC0107a<Unit> interfaceC0107a) {
        Intrinsics.m19859f(viewGroup, "<this>");
        if (z9) {
            viewGroup.findViewById(C6505e.f17057w).setOnClickListener(new View.OnClickListener() { // from class: z3.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DialogViewExtensions.m26355j(interfaceC0107a, view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m26355j(InterfaceC0107a interfaceC0107a, View view) {
        if (interfaceC0107a != null) {
            interfaceC0107a.invoke();
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m26356k(ViewGroup viewGroup, boolean z9) {
        Intrinsics.m19859f(viewGroup, "<this>");
        Context context = viewGroup.getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        Context contextM297c = StyleExtensions.m297c(context, C6502b.f16929K);
        Context context2 = viewGroup.getContext();
        Intrinsics.m19858e(context2, "getContext(...)");
        int iM288a = ResourceExtensions.m288a(ContextExtensions2.m12043e(contextM297c, context2, C6502b.f16930L), C6502b.f16970m0);
        if (!z9 || iM288a == 0) {
            return;
        }
        Context context3 = viewGroup.getContext();
        Intrinsics.m19858e(context3, "getContext(...)");
        float fM281a = DimensionExtensions.m281a(context3, iM288a);
        if (fM281a == 0.0f) {
            return;
        }
        MakeRoundedExtensions.m6317b(viewGroup, fM281a, MakeRoundedExtensions2.Top);
    }

    /* JADX INFO: renamed from: l */
    public static final LandscapePreviewIds m26357l(ViewGroup viewGroup) {
        Intrinsics.m19859f(viewGroup, "<this>");
        LinearLayout linearLayout = (LinearLayout) viewGroup.findViewById(C6505e.f17059y);
        if (linearLayout == null && (linearLayout = (LinearLayout) viewGroup.findViewById(C6505e.f17058x)) == null) {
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
    public static final void m26358m(ViewGroup viewGroup) {
        Intrinsics.m19859f(viewGroup, "<this>");
        if (m26353h(viewGroup)) {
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
    public static final void m26359n(ViewGroup viewGroup, final View viewThatInterceptsClick) {
        Intrinsics.m19859f(viewGroup, "<this>");
        Intrinsics.m19859f(viewThatInterceptsClick, "viewThatInterceptsClick");
        if (viewGroup.getPaddingTop() == 0) {
            return;
        }
        viewGroup.setOnTouchListener(new View.OnTouchListener() { // from class: z3.g
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return DialogViewExtensions.m26360o(viewThatInterceptsClick, view, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m26360o(View viewThatInterceptsClick, View view, MotionEvent motionEvent) {
        Intrinsics.m19859f(viewThatInterceptsClick, "$viewThatInterceptsClick");
        if ((motionEvent.getAction() != 0 && motionEvent.getAction() != 1) || motionEvent.getY() >= view.getPaddingTop()) {
            return false;
        }
        viewThatInterceptsClick.performClick();
        return true;
    }
}

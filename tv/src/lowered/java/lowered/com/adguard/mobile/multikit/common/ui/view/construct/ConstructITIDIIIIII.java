package lowered.com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructITIDIIIIII.kt (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) */
public final class ConstructITIDIIIIII {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b; */
    public Object middleTextBlockWrapper;
    /** Lp4/p; */
    public Object startImageViewWrapper;
    /** Lp4/n; */
    public Object middleImageWrapper;
    /** Lp4/i; */
    public Object endDivImageWrapper;
    /** Lp4/k; */
    public Object firstBottomImageWrapper;
    /** Lp4/o; */
    public Object secondBottomImageWrapper;
    /** Lp4/q; */
    public Object thirdBottomImageWrapper;
    /** Lp4/l; */
    public Object fourthBottomImageWrapper;
    /** Lp4/j; */
    public Object fifthBottomImageWrapper;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i6 = 12;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) o1).$init(o2, o3, i4, i5, i6, o7);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        i2 = api.l2.f.z;
        o1 = self;
        o3 = context;
        o4 = attrs;
        i5 = defStyleAttr;
        i6 = defStyleRes;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o1).$init(i2, o3, o4, i5, i6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA4 = null;
        int iA2 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 2;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.l2.b.p;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = 0;
                    oA4 = null;
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a(IZ)V */
    public static void a(Object self, int drawableId, int startAnimation) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).a(drawableId, startAnimation);
                case 2:
                    return;
            }
        }
    }

    /** b(Landroid/graphics/drawable/Drawable;Z)V */
    public static void b(Object self, Object icon, int startAnimation) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).b(icon, startAnimation);
                case 2:
                    return;
            }
        }
    }

    /** d(Landroid/graphics/drawable/Drawable;Z)V */
    public static void d(Object self, Object icon, int startAnimation) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).endDivImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndDivImageWrapper) o0).d(icon, startAnimation);
                case 2:
                    return;
            }
        }
    }

    /** e(IZ)V */
    public static void e(Object self, int drawableId, int startAnimation) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).endDivImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndDivImageWrapper) o0).e(drawableId, startAnimation);
                case 2:
                    return;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).f();
                case 2:
                    return;
            }
        }
    }

    /** i(Landroid/util/AttributeSet;II)V */
    public static void i(Object self, Object set, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o8 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$k.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$k) o8).$init(self);
        o1 = ((api.android.view.View) self).getContext();
        o9 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o9);
        o3 = api.l2.i.M;
        o0 = "ConstructITIDIIIIII";
        api.kotlin.jvm.internal.Intrinsics.e(o3, o0);
        i6 = api.l2.i.N;
        i7 = api.l2.b.o;
        o0 = self;
        o2 = set;
        i4 = defStyleAttr;
        i5 = defStyleRes;
        defStyleAttr = api.i4.ConstructExtensions.a(o0, o1, o2, o3, i4, i5, i6, i7);
        o0 = api.p4.EndDivImageWrapper.q;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.Intrinsics.e(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$b.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$b) o5).$init(self);
        o6 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$c.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$c) o6).$init(self);
        i3 = defStyleAttr;
        i4 = defStyleRes;
        o7 = o8;
        o0 = ((api.p4.EndDivImageWrapper$a) o0).a(o1, o2, i3, i4, o5, o6, o7);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).endDivImageWrapper = o0;
        o0 = api.p4.MiddleAnimationImageWrapper.x;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.Intrinsics.e(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$d.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$d) o5).$init(self);
        o6 = o8;
        o0 = ((api.p4.MiddleAnimationImageWrapper$a) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleImageWrapper = o0;
        o0 = api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper.g0;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.Intrinsics.e(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$e.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$e) o5).$init(self);
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper$b) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper = o0;
        o0 = api.p4.StartAnimationImageWrapper.x;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.Intrinsics.e(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$f.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$f) o5).$init(self);
        o0 = ((api.p4.StartAnimationImageWrapper$a) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).startImageViewWrapper = o0;
        o0 = api.p4.FirstBottomAnimationImageWrapper.x;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.Intrinsics.e(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$g.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$g) o5).$init(self);
        o0 = ((api.p4.FirstBottomAnimationImageWrapper$a) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).firstBottomImageWrapper = o0;
        o0 = api.p4.SecondBottomAnimationImageWrapper.x;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.Intrinsics.e(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$h.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$h) o5).$init(self);
        o0 = ((api.p4.SecondBottomAnimationImageWrapper$a) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).secondBottomImageWrapper = o0;
        o0 = api.p4.ThirdBottomAnimationImageWrapper.x;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.Intrinsics.e(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$i.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$i) o5).$init(self);
        o0 = ((api.p4.ThirdBottomAnimationImageWrapper$a) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).thirdBottomImageWrapper = o0;
        o0 = api.p4.FourthBottomAnimationImageWrapper.x;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.Intrinsics.e(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$j.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$j) o5).$init(self);
        o0 = ((api.p4.FourthBottomAnimationImageWrapper$a) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).fourthBottomImageWrapper = o0;
        o0 = api.p4.FifthBottomAnimationImageWrapper.x;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.Intrinsics.e(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$a.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII$a) o5).$init(self);
        set = ((api.p4.FifthBottomAnimationImageWrapper$a) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).fifthBottomImageWrapper = set;
        return;
    }

    /** j(Landroid/view/View$OnClickListener;Landroid/view/View;)V */
    public static void j(Object self, Object onClickListener, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "v";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    if (onClickListener == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View$OnClickListener) onClickListener).onClick(arg2);
                case 2:
                    return;
            }
        }
    }

    /** onFocusChanged(ZILandroid/graphics/Rect;)V */
    public static void onFocusChanged(Object self, int gainFocus, int direction, Object previouslyFocusedRect) throws Throwable {
        Object oA2 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onFocusChanged(gainFocus, direction, previouslyFocusedRect);
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (oA2 == null) { block = 2; continue; }
                case 1:
                    iA3 = ((api.android.view.View) self).isEnabled();
                    ((api.q4.AbstractTextBlockWrapper) oA2).a(gainFocus, iA3);
                case 2:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleImageWrapper;
                    if (oA2 == null) { block = 4; continue; }
                case 3:
                    iA3 = ((api.android.view.View) self).isEnabled();
                    ((api.p4.AnimationImageWrapper) oA2).f(gainFocus, iA3);
                case 4:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).startImageViewWrapper;
                    if (oA2 == null) { block = 6; continue; }
                case 5:
                    iA3 = ((api.android.view.View) self).isEnabled();
                    ((api.p4.AnimationImageWrapper) oA2).f(gainFocus, iA3);
                case 6:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).endDivImageWrapper;
                    if (oA2 == null) { block = 8; continue; }
                case 7:
                    iA3 = ((api.android.view.View) self).isEnabled();
                    ((api.p4.EndDivImageWrapper) oA2).b(gainFocus, iA3);
                case 8:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).firstBottomImageWrapper;
                    if (oA2 == null) { block = 10; continue; }
                case 9:
                    iA3 = ((api.android.view.View) self).isEnabled();
                    ((api.p4.AnimationImageWrapper) oA2).f(gainFocus, iA3);
                case 10:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).secondBottomImageWrapper;
                    if (oA2 == null) { block = 12; continue; }
                case 11:
                    iA3 = ((api.android.view.View) self).isEnabled();
                    ((api.p4.AnimationImageWrapper) oA2).f(gainFocus, iA3);
                case 12:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).thirdBottomImageWrapper;
                    if (oA2 == null) { block = 14; continue; }
                case 13:
                    iA3 = ((api.android.view.View) self).isEnabled();
                    ((api.p4.AnimationImageWrapper) oA2).f(gainFocus, iA3);
                case 14:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).fourthBottomImageWrapper;
                    if (oA2 == null) { block = 16; continue; }
                case 15:
                    iA3 = ((api.android.view.View) self).isEnabled();
                    ((api.p4.AnimationImageWrapper) oA2).f(gainFocus, iA3);
                case 16:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).fifthBottomImageWrapper;
                    if (oA2 == null) { block = 18; continue; }
                case 17:
                    iA3 = ((api.android.view.View) self).isEnabled();
                    ((api.p4.AnimationImageWrapper) oA2).f(gainFocus, iA3);
                case 18:
                    return;
            }
        }
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) self).setEnabled(enabled);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.AbstractTextBlockWrapper) o0).i(enabled);
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).endDivImageWrapper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.p4.EndDivImageWrapper) o0).g(enabled);
                case 4:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).startImageViewWrapper;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.p4.AnimationImageWrapper) o0).q(enabled);
                case 6:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleImageWrapper;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.p4.AnimationImageWrapper) o0).q(enabled);
                case 8:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).startImageViewWrapper;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.p4.AnimationImageWrapper) o0).q(enabled);
                case 10:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).firstBottomImageWrapper;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.p4.AnimationImageWrapper) o0).q(enabled);
                case 12:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).secondBottomImageWrapper;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.p4.AnimationImageWrapper) o0).q(enabled);
                case 14:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).thirdBottomImageWrapper;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    ((api.p4.AnimationImageWrapper) o0).q(enabled);
                case 16:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).fourthBottomImageWrapper;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    ((api.p4.AnimationImageWrapper) o0).q(enabled);
                case 18:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).fifthBottomImageWrapper;
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.p4.AnimationImageWrapper) o0).q(enabled);
                case 20:
                    return;
            }
        }
    }

    /** setEndIconBackground(I)V */
    public static void setEndIconBackground(Object self, int drawableId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).endDivImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndDivImageWrapper) o0).p(drawableId);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setEndIconBackground2(Object self, Object iconBackground) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).endDivImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndDivImageWrapper) o0).i(iconBackground);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconClickListener(LB6/a;)V */
    public static void setEndIconClickListener(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.f(listener, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).endDivImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndDivImageWrapper) o0).j(listener);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setEndIconCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).endDivImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndDivImageWrapper) o0).l(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconFocusable(Z)V */
    public static void setEndIconFocusable(Object self, int enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).endDivImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndDivImageWrapper) o0).m(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconFocusableInTouchMode(Z)V */
    public static void setEndIconFocusableInTouchMode(Object self, int enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).endDivImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndDivImageWrapper) o0).n(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconTintByColorStrategy(LU3/a;)V */
    public static void setEndIconTintByColorStrategy(Object self, Object colorStrategy) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "colorStrategy";
                    api.kotlin.jvm.internal.Intrinsics.f(colorStrategy, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).endDivImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndDivImageWrapper) o0).o(colorStrategy);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconVisibility(I)V */
    public static void setEndIconVisibility(Object self, int visibility) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).endDivImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndDivImageWrapper) o0).p(visibility);
                case 2:
                    return;
            }
        }
    }

    /** setEndImageTalkback(I)V */
    public static void setEndImageTalkback(Object self, int resId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).endDivImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndDivImageWrapper) o0).q(resId);
                case 2:
                    return;
            }
        }
    }

    /** setEndImageTalkback(Ljava/lang/String;)V */
    public static void setEndImageTalkback2(Object self, Object text) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).endDivImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndDivImageWrapper) o0).r(text);
                case 2:
                    return;
            }
        }
    }

    /** setFifthBottomIconCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setFifthBottomIconCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).fifthBottomImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.BottomAnimationImageWrapper) o0).E(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setFifthBottomIconVisibility(I)V */
    public static void setFifthBottomIconVisibility(Object self, int visibility) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).fifthBottomImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.BottomAnimationImageWrapper) o0).F(visibility);
                case 2:
                    return;
            }
        }
    }

    /** setFirstBottomIconCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setFirstBottomIconCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).firstBottomImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.BottomAnimationImageWrapper) o0).E(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setFirstBottomIconVisibility(I)V */
    public static void setFirstBottomIconVisibility(Object self, int visibility) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).firstBottomImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.BottomAnimationImageWrapper) o0).F(visibility);
                case 2:
                    return;
            }
        }
    }

    /** setFourthBottomIconCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setFourthBottomIconCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).fourthBottomImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.BottomAnimationImageWrapper) o0).E(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setFourthBottomIconVisibility(I)V */
    public static void setFourthBottomIconVisibility(Object self, int visibility) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).fourthBottomImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.BottomAnimationImageWrapper) o0).F(visibility);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleIconBackground(I)V */
    public static void setMiddleIconBackground(Object self, int drawableId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.MiddleAnimationImageWrapper) o0).E(drawableId);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleIconBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setMiddleIconBackground2(Object self, Object iconBackground) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.MiddleAnimationImageWrapper) o0).F(iconBackground);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleIconClickListener(LB6/a;)V */
    public static void setMiddleIconClickListener(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.f(listener, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.MiddleAnimationImageWrapper) o0).G(listener);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleIconCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setMiddleIconCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.MiddleAnimationImageWrapper) o0).H(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleIconTalkback(I)V */
    public static void setMiddleIconTalkback(Object self, int resId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.MiddleAnimationImageWrapper) o0).I(resId);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleIconTalkback(Ljava/lang/String;)V */
    public static void setMiddleIconTalkback2(Object self, Object text) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.MiddleAnimationImageWrapper) o0).J(text);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleIconVisibility(I)V */
    public static void setMiddleIconVisibility(Object self, int visibility) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.MiddleAnimationImageWrapper) o0).K(visibility);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNote(I)V */
    public static void setMiddleNote(Object self, int resId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).a0(resId);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNote(Ljava/lang/CharSequence;)V */
    public static void setMiddleNote2(Object self, Object noteText) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).b0(noteText);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNote(Ljava/lang/String;)V */
    public static void setMiddleNote3(Object self, Object noteText) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).c0(noteText);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteAllCaps(Z)V */
    public static void setMiddleNoteAllCaps(Object self, int allCaps) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).d0(allCaps);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteColor(I)V */
    public static void setMiddleNoteColor(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).e0(color);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteColorByAttr(I)V */
    public static void setMiddleNoteColorByAttr(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).f0(color);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteCompoundStartIcon(I)V */
    public static void setMiddleNoteCompoundStartIcon(Object self, int drawableId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).g0(drawableId);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setMiddleNoteCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).h0(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V */
    public static void setMiddleNoteEllipsize(Object self, Object ellipsize) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ellipsize";
                    api.kotlin.jvm.internal.Intrinsics.f(ellipsize, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).i0(ellipsize);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteLinkColor(I)V */
    public static void setMiddleNoteLinkColor(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).j0(color);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteLinkColorByAttr(I)V */
    public static void setMiddleNoteLinkColorByAttr(Object self, int colorAttr) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).k0(colorAttr);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteMaxLines(I)V */
    public static void setMiddleNoteMaxLines(Object self, int maxLines) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).l0(maxLines);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteMovementMethod(Landroid/text/method/MovementMethod;)V */
    public static void setMiddleNoteMovementMethod(Object self, Object method) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.Intrinsics.f(method, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).m0(method);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummary(I)V */
    public static void setMiddleSummary(Object self, int resId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).n0(resId);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummary(Ljava/lang/CharSequence;)V */
    public static void setMiddleSummary2(Object self, Object summary) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).o0(summary);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummary(Ljava/lang/String;)V */
    public static void setMiddleSummary3(Object self, Object summary) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).p0(summary);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryAllCaps(Z)V */
    public static void setMiddleSummaryAllCaps(Object self, int allCaps) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).q0(allCaps);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryColor(I)V */
    public static void setMiddleSummaryColor(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).r0(color);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryColorByAttr(I)V */
    public static void setMiddleSummaryColorByAttr(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).s0(color);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setMiddleSummaryCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).t0(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V */
    public static void setMiddleSummaryEllipsize(Object self, Object ellipsize) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ellipsize";
                    api.kotlin.jvm.internal.Intrinsics.f(ellipsize, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).u0(ellipsize);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryLinkColorByAttr(I)V */
    public static void setMiddleSummaryLinkColorByAttr(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).v0(color);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryMaxLines(I)V */
    public static void setMiddleSummaryMaxLines(Object self, int maxLines) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).w0(maxLines);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryMovementMethod(Landroid/text/method/MovementMethod;)V */
    public static void setMiddleSummaryMovementMethod(Object self, Object method) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.Intrinsics.f(method, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).x0(method);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummarySingleLine(Z)V */
    public static void setMiddleSummarySingleLine(Object self, int state) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).y0(state);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryVisibility(I)V */
    public static void setMiddleSummaryVisibility(Object self, int visibility) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).z0(visibility);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitle(I)V */
    public static void setMiddleTitle(Object self, int resId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).A0(resId);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitle(Ljava/lang/CharSequence;)V */
    public static void setMiddleTitle2(Object self, Object title) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).setMiddleTitle(title);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitle(Ljava/lang/String;)V */
    public static void setMiddleTitle3(Object self, Object title) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).B0(title);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleAllCaps(Z)V */
    public static void setMiddleTitleAllCaps(Object self, int allCaps) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).setMiddleTitleAllCaps(allCaps);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleColor(I)V */
    public static void setMiddleTitleColor(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).setMiddleTitleColor(color);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleColorByAttr(I)V */
    public static void setMiddleTitleColorByAttr(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).C0(color);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleCompoundEndIcon(I)V */
    public static void setMiddleTitleCompoundEndIcon(Object self, int drawableId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).D0(drawableId);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setMiddleTitleCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).E0(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V */
    public static void setMiddleTitleEllipsize(Object self, Object ellipsize) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ellipsize";
                    api.kotlin.jvm.internal.Intrinsics.f(ellipsize, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).F0(ellipsize);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleMaxLines(I)V */
    public static void setMiddleTitleMaxLines(Object self, int maxLines) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).setMiddleTitleMaxLines(maxLines);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleMovementMethod(Landroid/text/method/MovementMethod;)V */
    public static void setMiddleTitleMovementMethod(Object self, Object method) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.Intrinsics.f(method, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).G0(method);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleSingleLine(Z)V */
    public static void setMiddleTitleSingleLine(Object self, int state) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).middleTextBlockWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.MiddleTextBlockWrapper) o0).H0(state);
                case 2:
                    return;
            }
        }
    }

    /** setSecondBottomIconCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setSecondBottomIconCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).secondBottomImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.BottomAnimationImageWrapper) o0).E(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setSecondBottomIconVisibility(I)V */
    public static void setSecondBottomIconVisibility(Object self, int visibility) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).secondBottomImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.BottomAnimationImageWrapper) o0).F(visibility);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconBackground(I)V */
    public static void setStartIconBackground(Object self, int drawableId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).E(drawableId);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setStartIconBackground2(Object self, Object iconBackground) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).F(iconBackground);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconClickListener(LB6/a;)V */
    public static void setStartIconClickListener(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.f(listener, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).G(listener);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setStartIconCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).H(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconSize(I)V */
    public static void setStartIconSize(Object self, int size) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).I(size);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconTalkback(I)V */
    public static void setStartIconTalkback(Object self, int resId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).J(resId);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconTalkback(Ljava/lang/String;)V */
    public static void setStartIconTalkback2(Object self, Object text) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).K(text);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconTintByColorStrategy(LU3/a;)V */
    public static void setStartIconTintByColorStrategy(Object self, Object colorStrategy) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "colorStrategy";
                    api.kotlin.jvm.internal.Intrinsics.f(colorStrategy, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).L(colorStrategy);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconVisibility(I)V */
    public static void setStartIconVisibility(Object self, int visibility) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).startImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.StartAnimationImageWrapper) o0).M(visibility);
                case 2:
                    return;
            }
        }
    }

    /** setThirdBottomIconCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setThirdBottomIconCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).thirdBottomImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.BottomAnimationImageWrapper) o0).E(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setThirdBottomIconVisibility(I)V */
    public static void setThirdBottomIconVisibility(Object self, int visibility) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDIIIIII) self).thirdBottomImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.BottomAnimationImageWrapper) o0).F(visibility);
                case 2:
                    return;
            }
        }
    }
}

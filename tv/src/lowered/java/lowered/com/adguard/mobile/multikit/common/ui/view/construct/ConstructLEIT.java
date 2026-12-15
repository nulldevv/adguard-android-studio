package lowered.com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructLEIT.kt (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) */
public final class ConstructLEIT {
    public int leitContainerLayoutId;
    public int labelTextViewId;
    public int editTextViewId;
    /** Lq4/d; */
    public Object editWrapper;
    /** Lq4/e; */
    public Object labelWrapper;
    /** Lp4/m; */
    public Object endImageViewWrapper;
    /** Lq4/b; */
    public Object bottomTextWrapper;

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
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o1).$init(o2, o3, i4, i5, i6, o7);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        i2 = api.l2.f.F;
        i0 = api.l2.b.F;
        o0 = api.B2.StyleExtensions.a(context, i0);
        i1 = api.l2.b.L;
        o3 = api.com.adguard.mobile.multikit.common.ui.extension.ContextExtensions.e(o0, context, i1);
        o1 = self;
        o4 = attrs;
        i5 = defStyleAttr;
        i6 = defStyleRes;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o1).$init(i2, o3, o4, i5, i6);
        iA1 = api.l2.e.D;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).leitContainerLayoutId = iA1;
        iA1 = api.l2.e.C;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).labelTextViewId = iA1;
        iA1 = api.l2.e.j;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).editTextViewId = iA1;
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
                    arg3 = api.l2.b.F;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = 0;
                    oA4 = null;
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** k(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)Lq4/d; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).editWrapper;
        return arg1;
    }

    /** l(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)Lp4/m; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).endImageViewWrapper;
        return arg1;
    }

    /** d(Landroid/graphics/drawable/Drawable;Z)V */
    public static void d(Object self, Object icon, int startAnimation) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).endImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndAnimationImageWrapper) o0).d(icon, startAnimation);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).endImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndAnimationImageWrapper) o0).e(drawableId, startAnimation);
                case 2:
                    return;
            }
        }
    }

    /** getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText; */
    public static Object getEditTextView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.q4.EditWrapper) o0).getEditTextView();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getEditTextViewId()I */
    public static int getEditTextViewId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).editTextViewId;
        return i0;
    }

    /** getHasInput()Z */
    public static int getHasInput(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.j4.Edit$a.a(self);
        return i0;
    }

    /** getLabelTextViewId()I */
    public static int getLabelTextViewId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).labelTextViewId;
        return i0;
    }

    /** getLeitContainerLayoutId()I */
    public static int getLeitContainerLayoutId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).leitContainerLayoutId;
        return i0;
    }

    /** getText()Landroid/text/Editable; */
    public static Object getText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.q4.EditWrapper) o0).getText();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getTransformationMethod()Landroid/text/method/TransformationMethod; */
    public static Object getTransformationMethod(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.q4.EditWrapper) o0).d();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getTrimmedText()Ljava/lang/String; */
    public static Object getTrimmedText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.q4.EditWrapper) o0).e();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getTrimmedTextAsCharSequence()Ljava/lang/CharSequence; */
    public static Object getTrimmedTextAsCharSequence(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.q4.EditWrapper) o0).f();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** i(Landroid/util/AttributeSet;II)V */
    public static void i(Object self, Object set, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o8 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$h.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$h) o8).$init(self);
        o1 = ((api.android.view.View) self).getContext();
        o9 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o9);
        o3 = api.l2.i.Y;
        o0 = "ConstructLEIT";
        api.kotlin.jvm.internal.Intrinsics.e(o3, o0);
        i6 = api.l2.i.Z;
        i7 = api.l2.b.E;
        o0 = self;
        o2 = set;
        i4 = defStyleAttr;
        i5 = defStyleRes;
        defStyleAttr = api.i4.ConstructExtensions.a(o0, o1, o2, o3, i4, i5, i6, i7);
        o0 = api.p4.HideableEndAnimationImageWrapper.z;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.Intrinsics.e(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$a.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$a) o5).$init(self);
        i3 = defStyleAttr;
        i4 = defStyleRes;
        o6 = o8;
        o0 = ((api.p4.HideableEndAnimationImageWrapper$a) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).endImageViewWrapper = o0;
        o0 = api.q4.EditWrapper.J;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.Intrinsics.e(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$b.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$b) o5).$init(self);
        o6 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$c.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$c) o6).$init(self);
        o7 = o8;
        o0 = ((api.q4.EditWrapper$a) o0).a(o1, o2, i3, i4, o5, o6, o7);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).editWrapper = o0;
        o0 = api.q4.LabelWrapper.m;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.Intrinsics.e(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$d.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$d) o5).$init(self);
        o6 = o8;
        o0 = ((api.q4.LabelWrapper$a) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).labelWrapper = o0;
        o0 = api.q4.BottomTextWrapper.q;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.Intrinsics.e(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$e.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$e) o5).$init(self);
        o6 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$f.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$f) o6).$init(self);
        o7 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$g.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$g) o7).$init(self);
        set = ((api.q4.BottomTextWrapper$b) o0).a(o1, o2, i3, i4, o5, o6, o7, o8);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).bottomTextWrapper = set;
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

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).bottomTextWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.BottomTextWrapper) o0).f();
                case 2:
                    return;
            }
        }
    }

    /** n(Lkotlin/jvm/functions/Function2;)Landroid/widget/TextView$OnEditorActionListener; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.q4.EditWrapper) o0).o(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** o(II)V */
    public static void o(Object self, int textId, int type) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).bottomTextWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.BottomTextWrapper) o0).k(textId, type);
                case 2:
                    return;
            }
        }
    }

    /** setBottomTextCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setBottomTextCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).bottomTextWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.BottomTextWrapper) o0).h(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setEditCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setEditCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.EditWrapper) o0).j(enabled);
                case 2:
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.EditWrapper) o0).k(enabled);
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).labelWrapper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.q4.LabelWrapper) o0).b(enabled);
                case 4:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).endImageViewWrapper;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.p4.AnimationImageWrapper) o0).q(enabled);
                case 6:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).bottomTextWrapper;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.q4.BottomTextWrapper) o0).i(enabled);
                case 8:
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).endImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndAnimationImageWrapper) o0).F(drawableId);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).endImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndAnimationImageWrapper) o0).G(iconBackground);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).endImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndAnimationImageWrapper) o0).H(listener);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).endImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndAnimationImageWrapper) o0).J(enabled);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).endImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndAnimationImageWrapper) o0).K(enabled);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).endImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndAnimationImageWrapper) o0).L(enabled);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).endImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndAnimationImageWrapper) o0).M(colorStrategy);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).endImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndAnimationImageWrapper) o0).N(visibility);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).endImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndAnimationImageWrapper) o0).O(resId);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).endImageViewWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.EndAnimationImageWrapper) o0).P(text);
                case 2:
                    return;
            }
        }
    }

    /** setHideStrategy(I)V */
    public static void setHideStrategy(Object self, int strategy) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).bottomTextWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.BottomTextWrapper) o0).j(strategy);
                case 2:
                    return;
            }
        }
    }

    /** setHint(I)V */
    public static void setHint(Object self, int hint) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.EditWrapper) o0).l(hint);
                case 2:
                    return;
            }
        }
    }

    /** setHint(Ljava/lang/CharSequence;)V */
    public static void setHint2(Object self, Object hint) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "hint";
                    api.kotlin.jvm.internal.Intrinsics.f(hint, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.EditWrapper) o0).m(hint);
                case 2:
                    return;
            }
        }
    }

    /** setInputType(I)V */
    public static void setInputType(Object self, int type) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.EditWrapper) o0).n(type);
                case 2:
                    return;
            }
        }
    }

    /** setLabelCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setLabelCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).labelWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.LabelWrapper) o0).c(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setLabelText(I)V */
    public static void setLabelText(Object self, int labelTextId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).labelWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.LabelWrapper) o0).d(labelTextId);
                case 2:
                    return;
            }
        }
    }

    /** setLabelText(Ljava/lang/CharSequence;)V */
    public static void setLabelText2(Object self, Object labelText) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "labelText";
                    api.kotlin.jvm.internal.Intrinsics.f(labelText, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).labelWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.LabelWrapper) o0).e(labelText);
                case 2:
                    return;
            }
        }
    }

    /** setLabelTextColorByAttr(I)V */
    public static void setLabelTextColorByAttr(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).labelWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.LabelWrapper) o0).f(color);
                case 2:
                    return;
            }
        }
    }

    /** setLabelTextColorByRes(I)V */
    public static void setLabelTextColorByRes(Object self, int color) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).labelWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.LabelWrapper) o0).g(color);
                case 2:
                    return;
            }
        }
    }

    /** setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V */
    public static void setOnEditorActionListener(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.EditWrapper) o0).p(listener);
                case 2:
                    return;
            }
        }
    }

    /** setSingleLine(Z)V */
    public static void setSingleLine(Object self, int singleLine) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.EditWrapper) o0).r(singleLine);
                case 2:
                    return;
            }
        }
    }

    /** setText(Ljava/lang/CharSequence;)V */
    public static void setText(Object self, Object text) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "text";
                    api.kotlin.jvm.internal.Intrinsics.f(text, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.EditWrapper) o0).s(text);
                case 2:
                    return;
            }
        }
    }

    /** setTransformationMethod(Landroid/text/method/TransformationMethod;)V */
    public static void setTransformationMethod(Object self, Object method) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.Intrinsics.f(method, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.EditWrapper) o0).t(method);
                case 2:
                    return;
            }
        }
    }
}

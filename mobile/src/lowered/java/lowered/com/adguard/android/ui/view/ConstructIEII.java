package lowered.com.adguard.android.ui.view;

/** ConstructIEII.kt (com.adguard.android.ui.view.ConstructIEII) */
public final class ConstructIEII {
    /** Lu5/p; */
    public Object startImageWrapper;
    /** Lv5/d; */
    public Object editWrapper;
    /** Lu5/n; */
    public Object middleImageWrapper;
    /** Lu5/g; */
    public Object endImageWrapper;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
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
        ((api.com.adguard.android.ui.view.ConstructIEII) o1).$init(o2, o3, i4, i5, i6, o7);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        i2 = api.e.g.v5;
        i0 = api.e.b.d;
        o0 = api.y3.StyleExtensions.a(context, i0);
        i1 = api.e.b.p;
        o3 = api.com.adguard.mobile.multikit.common.ui.extension.ContextExtensions.e(o0, context, i1);
        o1 = self;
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
                    arg3 = api.e.b.d;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = 0;
                    oA4 = null;
                case 6:
                    ((api.com.adguard.android.ui.view.ConstructIEII) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** b(IZ)V */
    public static void b(Object self, int drawableId, int startAnimation) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).startImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).b(drawableId, startAnimation);
                case 2:
                    return;
            }
        }
    }

    /** f(IZ)V */
    public static void f(Object self, int drawableId, int startAnimation) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).middleImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.MiddleAnimationImageWrapper) o0).f(drawableId, startAnimation);
                case 2:
                    return;
            }
        }
    }

    /** g(Landroid/graphics/drawable/Drawable;Z)V */
    public static void g(Object self, Object icon, int startAnimation) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).startImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).g(icon, startAnimation);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.v5.EditWrapper) o0).getEditTextView();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getHasInput()Z */
    public static int getHasInput(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.p5.Edit$a.a(self);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.v5.EditWrapper) o0).getText();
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.v5.EditWrapper) o0).d();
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.v5.EditWrapper) o0).e();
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.v5.EditWrapper) o0).f();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** h(Landroid/graphics/drawable/Drawable;Z)V */
    public static void h(Object self, Object icon, int startAnimation) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).endImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.EndAnimationImageWrapper) o0).h(icon, startAnimation);
                case 2:
                    return;
            }
        }
    }

    /** j(IZ)V */
    public static void j(Object self, int drawableId, int startAnimation) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).endImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.EndAnimationImageWrapper) o0).j(drawableId, startAnimation);
                case 2:
                    return;
            }
        }
    }

    /** k(Landroid/text/TextWatcher;)V */
    public static void k(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.EditWrapper) o0).k(listener);
                case 2:
                    return;
            }
        }
    }

    /** p(Landroid/util/AttributeSet;II)V */
    public static void p(Object self, Object set, int defStyleAttr, int defStyleRes) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i3 = 0, i4 = 0;
        o8 = api.com.adguard.android.ui.view.ConstructIEII$f.$allocate();
        ((api.com.adguard.android.ui.view.ConstructIEII$f) o8).$init(self);
        o0 = api.u5.StartAnimationImageWrapper.x;
        o1 = ((api.android.view.View) self).getContext();
        o9 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o9);
        o5 = api.com.adguard.android.ui.view.ConstructIEII$a.$allocate();
        ((api.com.adguard.android.ui.view.ConstructIEII$a) o5).$init(self);
        o2 = set;
        i3 = defStyleAttr;
        i4 = defStyleRes;
        o6 = o8;
        o0 = ((api.u5.StartAnimationImageWrapper$a) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.android.ui.view.ConstructIEII) self).startImageWrapper = o0;
        o0 = api.v5.EditWrapper.J;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.Intrinsics.f(o1, o9);
        o5 = api.com.adguard.android.ui.view.ConstructIEII$b.e;
        o6 = api.com.adguard.android.ui.view.ConstructIEII$c.$allocate();
        ((api.com.adguard.android.ui.view.ConstructIEII$c) o6).$init(self);
        o7 = o8;
        o0 = ((api.v5.EditWrapper$a) o0).a(o1, o2, i3, i4, o5, o6, o7);
        ((api.com.adguard.android.ui.view.ConstructIEII) self).editWrapper = o0;
        o0 = api.u5.MiddleAnimationImageWrapper.x;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.Intrinsics.f(o1, o9);
        o5 = api.com.adguard.android.ui.view.ConstructIEII$d.$allocate();
        ((api.com.adguard.android.ui.view.ConstructIEII$d) o5).$init(self);
        o6 = o8;
        o0 = ((api.u5.MiddleAnimationImageWrapper$a) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.android.ui.view.ConstructIEII) self).middleImageWrapper = o0;
        o0 = api.u5.EndAnimationImageWrapper.x;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.Intrinsics.f(o1, o9);
        o5 = api.com.adguard.android.ui.view.ConstructIEII$e.$allocate();
        ((api.com.adguard.android.ui.view.ConstructIEII$e) o5).$init(self);
        set = ((api.u5.EndAnimationImageWrapper$a) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.android.ui.view.ConstructIEII) self).endImageWrapper = set;
        return;
    }

    /** q(Landroid/view/View$OnClickListener;Landroid/view/View;)V */
    public static void q(Object self, Object onClickListener, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "v";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    if (onClickListener == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View$OnClickListener) onClickListener).onClick(arg2);
                case 2:
                    return;
            }
        }
    }

    /** r(Landroid/text/TextWatcher;)V */
    public static void r(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.EditWrapper) o0).m(listener);
                case 2:
                    return;
            }
        }
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.EditWrapper) o0).n();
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.EditWrapper) o0).o(enabled);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).startImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.AnimationImageWrapper) o0).w(enabled);
                case 2:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).editWrapper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.v5.EditWrapper) o0).p(enabled);
                case 4:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).middleImageWrapper;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.u5.AnimationImageWrapper) o0).w(enabled);
                case 6:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).endImageWrapper;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.u5.AnimationImageWrapper) o0).w(enabled);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).endImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.EndAnimationImageWrapper) o0).L(drawableId);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).endImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.EndAnimationImageWrapper) o0).M(iconBackground);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconClickListener(Lt7/a;)V */
    public static void setEndIconClickListener(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).endImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.EndAnimationImageWrapper) o0).N(listener);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).endImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.EndAnimationImageWrapper) o0).P(enabled);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).endImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.EndAnimationImageWrapper) o0).Q(enabled);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).endImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.EndAnimationImageWrapper) o0).R(enabled);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconTintByColorStrategy(LX4/a;)V */
    public static void setEndIconTintByColorStrategy(Object self, Object colorStrategy) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "colorStrategy";
                    api.kotlin.jvm.internal.Intrinsics.g(colorStrategy, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).endImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.EndAnimationImageWrapper) o0).S(colorStrategy);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).endImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.EndAnimationImageWrapper) o0).setEndIconVisibility(visibility);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).endImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.EndAnimationImageWrapper) o0).T(resId);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).endImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.EndAnimationImageWrapper) o0).U(text);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.EditWrapper) o0).q(hint);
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
                    api.kotlin.jvm.internal.Intrinsics.g(hint, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.EditWrapper) o0).r(hint);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.EditWrapper) o0).s(type);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).middleImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.MiddleAnimationImageWrapper) o0).K(drawableId);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).middleImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.MiddleAnimationImageWrapper) o0).L(iconBackground);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleIconClickListener(Lt7/a;)V */
    public static void setMiddleIconClickListener(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).middleImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.MiddleAnimationImageWrapper) o0).M(listener);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).middleImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.MiddleAnimationImageWrapper) o0).N(enabled);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).middleImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.MiddleAnimationImageWrapper) o0).O(resId);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).middleImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.MiddleAnimationImageWrapper) o0).P(text);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).middleImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.MiddleAnimationImageWrapper) o0).Q(visibility);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.EditWrapper) o0).u(listener);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.EditWrapper) o0).w(singleLine);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).startImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).K(drawableId);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).startImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).L(iconBackground);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconClickListener(Lt7/a;)V */
    public static void setStartIconClickListener(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).startImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).M(listener);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).startImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).N(enabled);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).startImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).O(size);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).startImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).P(resId);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).startImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).Q(text);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconTintByColorStrategy(LX4/a;)V */
    public static void setStartIconTintByColorStrategy(Object self, Object colorStrategy) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "colorStrategy";
                    api.kotlin.jvm.internal.Intrinsics.g(colorStrategy, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).startImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).setStartIconTintByColorStrategy(colorStrategy);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).startImageWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.StartAnimationImageWrapper) o0).setStartIconVisibility(visibility);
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
                    api.kotlin.jvm.internal.Intrinsics.g(text, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.EditWrapper) o0).x(text);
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
                    api.kotlin.jvm.internal.Intrinsics.g(method, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.EditWrapper) o0).y(method);
                case 2:
                    return;
            }
        }
    }

    /** t(Lkotlin/jvm/functions/Function2;)Landroid/widget/TextView$OnEditorActionListener; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).editWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.v5.EditWrapper) o0).t(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }
}

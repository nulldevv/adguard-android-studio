package lowered.com.adguard.mobile.multikit.common.ui.view.construct;

/** com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT */
public final class ConstructLEIT {
    public int k;
    public int l;
    public int m;
    /** Lq4/d; */
    public Object n;
    /** Lq4/e; */
    public Object o;
    /** Lp4/m; */
    public Object p;
    /** Lq4/b; */
    public Object q;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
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
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        i2 = api.l2.f.F;
        i0 = api.l2.b.F;
        o0 = api.B2.l.a(arg1, i0);
        i1 = api.l2.b.L;
        o3 = api.com.adguard.mobile.multikit.common.ui.extension.c.e(o0, arg1, i1);
        o1 = self;
        o4 = arg2;
        i5 = arg3;
        i6 = arg4;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o1).$init(i2, o3, o4, i5, i6);
        iA1 = api.l2.e.D;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).k = iA1;
        iA1 = api.l2.e.C;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).l = iA1;
        iA1 = api.l2.e.j;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).m = iA1;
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
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).n;
        return arg1;
    }

    /** l(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)Lp4/m; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).p;
        return arg1;
    }

    /** d(Landroid/graphics/drawable/Drawable;Z)V */
    public static void d(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).p;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.g) o0).d(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** e(IZ)V */
    public static void e(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).p;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.g) o0).e(arg1, arg2);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.q4.d) o0).c();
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
        i0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).m;
        return i0;
    }

    /** getHasInput()Z */
    public static int getHasInput(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.j4.a$a.a(self);
        return i0;
    }

    /** getLabelTextViewId()I */
    public static int getLabelTextViewId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).l;
        return i0;
    }

    /** getLeitContainerLayoutId()I */
    public static int getLeitContainerLayoutId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).k;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.q4.d) o0).getText();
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.q4.d) o0).d();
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.q4.d) o0).e();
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.q4.d) o0).f();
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
    public static void i(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o8 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$h.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$h) o8).$init(self);
        o1 = ((api.android.view.View) self).getContext();
        o9 = "getContext(...)";
        api.kotlin.jvm.internal.p.e(o1, o9);
        o3 = api.l2.i.Y;
        o0 = "ConstructLEIT";
        api.kotlin.jvm.internal.p.e(o3, o0);
        i6 = api.l2.i.Z;
        i7 = api.l2.b.E;
        o0 = self;
        o2 = arg1;
        i4 = arg2;
        i5 = arg3;
        arg2 = api.i4.e.a(o0, o1, o2, o3, i4, i5, i6, i7);
        o0 = api.p4.m.z;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.p.e(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$a.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$a) o5).$init(self);
        i3 = arg2;
        i4 = arg3;
        o6 = o8;
        o0 = ((api.p4.m$a) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).p = o0;
        o0 = api.q4.d.J;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.p.e(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$b.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$b) o5).$init(self);
        o6 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$c.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$c) o6).$init(self);
        o7 = o8;
        o0 = ((api.q4.d$a) o0).a(o1, o2, i3, i4, o5, o6, o7);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).n = o0;
        o0 = api.q4.e.m;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.p.e(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$d.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$d) o5).$init(self);
        o6 = o8;
        o0 = ((api.q4.e$a) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).o = o0;
        o0 = api.q4.b.q;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.p.e(o1, o9);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$e.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$e) o5).$init(self);
        o6 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$f.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$f) o6).$init(self);
        o7 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$g.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT$g) o7).$init(self);
        arg1 = ((api.q4.b$b) o0).a(o1, o2, i3, i4, o5, o6, o7, o8);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).q = arg1;
        return;
    }

    /** j(Landroid/view/View$OnClickListener;Landroid/view/View;)V */
    public static void j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "v";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View$OnClickListener) arg1).onClick(arg2);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).q;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.b) o0).f();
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
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.q4.d) o0).o(arg1);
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
    public static void o(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).q;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.b) o0).k(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** setBottomTextCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setBottomTextCustomEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).q;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.b) o0).h(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setEditCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setEditCustomEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.d) o0).j(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) self).$parent$setEnabled(arg1);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.d) o0).k(arg1);
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).o;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.q4.e) o0).b(arg1);
                case 4:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).p;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.p4.d) o0).q(arg1);
                case 6:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).q;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.q4.b) o0).i(arg1);
                case 8:
                    return;
            }
        }
    }

    /** setEndIconBackground(I)V */
    public static void setEndIconBackground(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).p;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.g) o0).F(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setEndIconBackground$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).p;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.g) o0).G(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconClickListener(LB6/a;)V */
    public static void setEndIconClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).p;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.g) o0).H(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setEndIconCustomEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).p;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.g) o0).J(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconFocusable(Z)V */
    public static void setEndIconFocusable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).p;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.g) o0).K(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconFocusableInTouchMode(Z)V */
    public static void setEndIconFocusableInTouchMode(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).p;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.g) o0).L(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconTintByColorStrategy(LU3/a;)V */
    public static void setEndIconTintByColorStrategy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "colorStrategy";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).p;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.g) o0).M(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconVisibility(I)V */
    public static void setEndIconVisibility(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).p;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.g) o0).N(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setEndImageTalkback(I)V */
    public static void setEndImageTalkback(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).p;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.g) o0).O(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setEndImageTalkback(Ljava/lang/String;)V */
    public static void setEndImageTalkback$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).p;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p4.g) o0).P(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setHideStrategy(I)V */
    public static void setHideStrategy(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).q;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.b) o0).j(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setHint(I)V */
    public static void setHint(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.d) o0).l(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setHint(Ljava/lang/CharSequence;)V */
    public static void setHint$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "hint";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.d) o0).m(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setInputType(I)V */
    public static void setInputType(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.d) o0).n(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setLabelCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setLabelCustomEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).o;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.e) o0).c(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setLabelText(I)V */
    public static void setLabelText(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).o;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.e) o0).d(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setLabelText(Ljava/lang/CharSequence;)V */
    public static void setLabelText$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "labelText";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).o;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.e) o0).e(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setLabelTextColorByAttr(I)V */
    public static void setLabelTextColorByAttr(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).o;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.e) o0).f(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setLabelTextColorByRes(I)V */
    public static void setLabelTextColorByRes(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).o;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.e) o0).g(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V */
    public static void setOnEditorActionListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.d) o0).p(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setSingleLine(Z)V */
    public static void setSingleLine(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.d) o0).r(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setText(Ljava/lang/CharSequence;)V */
    public static void setText(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "text";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.d) o0).s(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setTransformationMethod(Landroid/text/method/TransformationMethod;)V */
    public static void setTransformationMethod(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.q4.d) o0).t(arg1);
                case 2:
                    return;
            }
        }
    }
}

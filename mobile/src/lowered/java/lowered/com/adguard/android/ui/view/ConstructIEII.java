package lowered.com.adguard.android.ui.view;

/** com.adguard.android.ui.view.ConstructIEII */
public final class ConstructIEII {
    /** Lu5/p; */
    public Object k;
    /** Lv5/d; */
    public Object l;
    /** Lu5/n; */
    public Object m;
    /** Lu5/g; */
    public Object n;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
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
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i2 = api.e.g.v5;
        i0 = api.e.b.d;
        o0 = api.y3.l.a(arg1, i0);
        i1 = api.e.b.p;
        o3 = api.com.adguard.mobile.multikit.common.ui.extension.e.e(o0, arg1, i1);
        o1 = self;
        o4 = arg2;
        i5 = arg3;
        i6 = arg4;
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
    public static void b(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.p) o0).b(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** f(IZ)V */
    public static void f(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.n) o0).f(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** g(Landroid/graphics/drawable/Drawable;Z)V */
    public static void g(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.p) o0).g(arg1, arg2);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.v5.d) o0).c();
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
        i0 = api.p5.c$a.a(self);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.v5.d) o0).getText();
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.v5.d) o0).d();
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.v5.d) o0).e();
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.v5.d) o0).f();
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
    public static void h(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.g) o0).h(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** j(IZ)V */
    public static void j(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.g) o0).j(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** k(Landroid/text/TextWatcher;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.d) o0).k(arg1);
                case 2:
                    return;
            }
        }
    }

    /** p(Landroid/util/AttributeSet;II)V */
    public static void p(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i3 = 0, i4 = 0;
        o8 = api.com.adguard.android.ui.view.ConstructIEII$f.$allocate();
        ((api.com.adguard.android.ui.view.ConstructIEII$f) o8).$init(self);
        o0 = api.u5.p.x;
        o1 = ((api.android.view.View) self).getContext();
        o9 = "getContext(...)";
        api.kotlin.jvm.internal.p.f(o1, o9);
        o5 = api.com.adguard.android.ui.view.ConstructIEII$a.$allocate();
        ((api.com.adguard.android.ui.view.ConstructIEII$a) o5).$init(self);
        o2 = arg1;
        i3 = arg2;
        i4 = arg3;
        o6 = o8;
        o0 = ((api.u5.p$a) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.android.ui.view.ConstructIEII) self).k = o0;
        o0 = api.v5.d.J;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.p.f(o1, o9);
        o5 = api.com.adguard.android.ui.view.ConstructIEII$b.e;
        o6 = api.com.adguard.android.ui.view.ConstructIEII$c.$allocate();
        ((api.com.adguard.android.ui.view.ConstructIEII$c) o6).$init(self);
        o7 = o8;
        o0 = ((api.v5.d$a) o0).a(o1, o2, i3, i4, o5, o6, o7);
        ((api.com.adguard.android.ui.view.ConstructIEII) self).l = o0;
        o0 = api.u5.n.x;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.p.f(o1, o9);
        o5 = api.com.adguard.android.ui.view.ConstructIEII$d.$allocate();
        ((api.com.adguard.android.ui.view.ConstructIEII$d) o5).$init(self);
        o6 = o8;
        o0 = ((api.u5.n$a) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.android.ui.view.ConstructIEII) self).m = o0;
        o0 = api.u5.g.x;
        o1 = ((api.android.view.View) self).getContext();
        api.kotlin.jvm.internal.p.f(o1, o9);
        o5 = api.com.adguard.android.ui.view.ConstructIEII$e.$allocate();
        ((api.com.adguard.android.ui.view.ConstructIEII$e) o5).$init(self);
        arg1 = ((api.u5.g$a) o0).a(o1, o2, i3, i4, o5, o6);
        ((api.com.adguard.android.ui.view.ConstructIEII) self).n = arg1;
        return;
    }

    /** q(Landroid/view/View$OnClickListener;Landroid/view/View;)V */
    public static void q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "v";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View$OnClickListener) arg1).onClick(arg2);
                case 2:
                    return;
            }
        }
    }

    /** r(Landroid/text/TextWatcher;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.d) o0).m(arg1);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.d) o0).n();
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.d) o0).o(arg1);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.d) o0).w(arg1);
                case 2:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).l;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.v5.d) o0).p(arg1);
                case 4:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).m;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.u5.d) o0).w(arg1);
                case 6:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).n;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.u5.d) o0).w(arg1);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.g) o0).L(arg1);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.g) o0).M(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconClickListener(Lt7/a;)V */
    public static void setEndIconClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.g) o0).N(arg1);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.g) o0).P(arg1);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.g) o0).Q(arg1);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.g) o0).R(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setEndIconTintByColorStrategy(LX4/a;)V */
    public static void setEndIconTintByColorStrategy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "colorStrategy";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.g) o0).S(arg1);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.g) o0).setEndIconVisibility(arg1);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.g) o0).T(arg1);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.g) o0).U(arg1);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.d) o0).q(arg1);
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
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.d) o0).r(arg1);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.d) o0).s(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleIconBackground(I)V */
    public static void setMiddleIconBackground(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.n) o0).K(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleIconBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setMiddleIconBackground$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.n) o0).L(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleIconClickListener(Lt7/a;)V */
    public static void setMiddleIconClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.n) o0).M(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleIconCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setMiddleIconCustomEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.n) o0).N(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleIconTalkback(I)V */
    public static void setMiddleIconTalkback(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.n) o0).O(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleIconTalkback(Ljava/lang/String;)V */
    public static void setMiddleIconTalkback$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.n) o0).P(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleIconVisibility(I)V */
    public static void setMiddleIconVisibility(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.n) o0).Q(arg1);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.d) o0).u(arg1);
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
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.d) o0).w(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconBackground(I)V */
    public static void setStartIconBackground(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.p) o0).K(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setStartIconBackground$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.p) o0).L(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconClickListener(Lt7/a;)V */
    public static void setStartIconClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.p) o0).M(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setStartIconCustomEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.p) o0).N(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconSize(I)V */
    public static void setStartIconSize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.p) o0).O(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconTalkback(I)V */
    public static void setStartIconTalkback(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.p) o0).P(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconTalkback(Ljava/lang/String;)V */
    public static void setStartIconTalkback$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.p) o0).Q(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconTintByColorStrategy(LX4/a;)V */
    public static void setStartIconTintByColorStrategy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "colorStrategy";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.p) o0).setStartIconTintByColorStrategy(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setStartIconVisibility(I)V */
    public static void setStartIconVisibility(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.p) o0).setStartIconVisibility(arg1);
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
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.d) o0).x(arg1);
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
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.d) o0).y(arg1);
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
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.v5.d) o0).t(arg1);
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

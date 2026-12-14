package lowered.com.adguard.mobile.multikit.common.ui.view.construct;

/** com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS */
public final class ConstructITS {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b; */
    public Object k;
    /** Lu5/p; */
    public Object l;
    /** Lt5/n; */
    public Object m;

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
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o1).$init(o2, o3, i4, i5, i6, o7);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i2 = api.i3.g.W;
        o1 = self;
        o3 = arg1;
        o4 = arg2;
        i5 = arg3;
        i6 = arg4;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o1).$init(i2, o3, o4, i5, i6);
        arg1 = api.o5.g.$allocate();
        ((api.o5.g) arg1).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) self).setOnClickListener(arg1);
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
                    arg3 = api.i3.b.G;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = 0;
                    oA4 = null;
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** r(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.s(arg1, arg2);
        return;
    }

    /** s(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Landroid/view/View;)V */
    public static void s(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, arg2);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).m;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.t5.o) arg1).g();
                case 2:
                    return;
            }
        }
    }

    /** t(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).k;
        return arg1;
    }

    /** u(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)Lu5/p; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).l;
        return arg1;
    }

    /** b(IZ)V */
    public static void b(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).l;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    ((api.u5.p) o0).b(arg1, arg2);
                    oA1 = api.e7.E.a;
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (oA1 == null) { block = 6; continue; }
                case 2:
                    oA2 = ((api.u5.d) o0).q();
                    if (oA2 == null) { block = 4; continue; }
                case 3:
                    oA2 = ((api.android.widget.ImageView) oA2).getDrawable();
                    block = 5; continue;
                case 4:
                    arg2 = 0;
                    oA2 = null;
                case 5:
                    ((api.t5.n) oA1).o(oA2);
                case 6:
                    return;
            }
        }
    }

    /** g(Landroid/graphics/drawable/Drawable;Z)V */
    public static void g(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).l;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    ((api.u5.p) o0).g(arg1, arg2);
                    arg1 = api.e7.E.a;
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (arg1 == null) { block = 6; continue; }
                case 2:
                    oA2 = ((api.u5.d) o0).q();
                    if (oA2 == null) { block = 4; continue; }
                case 3:
                    oA2 = ((api.android.widget.ImageView) oA2).getDrawable();
                    block = 5; continue;
                case 4:
                    arg2 = 0;
                    oA2 = null;
                case 5:
                    ((api.t5.n) arg1).o(oA2);
                case 6:
                    return;
            }
        }
    }

    /** isChecked()Z */
    public static int isChecked(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.t5.o) o0).isChecked();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).l();
                case 2:
                    return;
            }
        }
    }

    /** onFocusChanged(ZILandroid/graphics/Rect;)V */
    public static void onFocusChanged(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onFocusChanged(arg1, arg2, arg3);
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (oA2 == null) { block = 2; continue; }
                case 1:
                    iA3 = ((api.android.view.View) self).isEnabled();
                    ((api.v5.a) oA2).a(arg1, iA3);
                case 2:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).l;
                    if (oA2 == null) { block = 4; continue; }
                case 3:
                    iA3 = ((api.android.view.View) self).isEnabled();
                    ((api.u5.d) oA2).k(arg1, iA3);
                case 4:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (oA2 == null) { block = 6; continue; }
                case 5:
                    iA3 = ((api.android.view.View) self).isEnabled();
                    ((api.t5.o) oA2).b(arg1, iA3);
                case 6:
                    return;
            }
        }
    }

    /** p(Landroid/util/AttributeSet;II)V */
    public static void p(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$f.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$f) o10).$init(self);
                    o1 = ((api.android.view.View) self).getContext();
                    o8 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(o1, o8);
                    o3 = api.i3.j.r0;
                    o0 = "ConstructITS";
                    api.kotlin.jvm.internal.p.f(o3, o0);
                    i6 = api.i3.j.s0;
                    i7 = api.i3.b.F;
                    o0 = self;
                    o2 = arg1;
                    i4 = arg2;
                    i5 = arg3;
                    arg2 = api.o5.e.a(o0, o1, o2, o3, i4, i5, i6, i7);
                    o0 = api.u5.p.x;
                    o1 = ((api.android.view.View) self).getContext();
                    api.kotlin.jvm.internal.p.f(o1, o8);
                    o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$a.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$a) o5).$init(self);
                    i3 = arg2;
                    i4 = arg3;
                    o6 = o10;
                    o0 = ((api.u5.p$a) o0).a(o1, o2, i3, i4, o5, o6);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).l = o0;
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b.g0;
                    o1 = ((api.android.view.View) self).getContext();
                    api.kotlin.jvm.internal.p.f(o1, o8);
                    o5 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$b.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$b) o5).$init(self);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b$b) o0).a(o1, o2, i3, i4, o5, o6);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k = o0;
                    o0 = api.t5.n.D;
                    o1 = ((api.android.view.View) self).getContext();
                    api.kotlin.jvm.internal.p.f(o1, o8);
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o2).c0();
                    o5 = o2;
                    block = 3; continue;
                case 2:
                    o5 = o3;
                case 3:
                    o6 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$c.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$c) o6).$init(self);
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).l;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.u5.d) o2).n();
                    o7 = o2;
                    block = 6; continue;
                case 5:
                    o7 = o3;
                case 6:
                    o8 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$d.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$d) o8).$init(self);
                    o9 = api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$e.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$e) o9).$init(self);
                    o2 = arg1;
                    i3 = arg2;
                    i4 = arg3;
                    arg1 = ((api.t5.n$a) o0).a(o1, o2, i3, i4, o5, o6, o7, o8, o9, o10);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m = arg1;
                    return;
            }
        }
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

    /** setActiveStartIcon(I)V */
    public static void setActiveStartIcon(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.android.view.View) self).getContext();
                    oA1 = ((api.android.content.Context) o1).getDrawable(arg1);
                    ((api.t5.n) o0).n(oA1);
                case 2:
                    return;
            }
        }
    }

    /** setActiveStartIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setActiveStartIcon$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "icon";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.t5.n) o0).n(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.t5.n) o0).setChecked(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCheckedQuietly(Z)V */
    public static void setCheckedQuietly(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.t5.n) o0).setCheckedQuietly(arg1);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.v5.a) o0).i(arg1);
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.t5.o) o0).h(arg1);
                case 4:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).l;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.u5.d) o0).w(arg1);
                case 6:
                    return;
            }
        }
    }

    /** setMiddleNote(I)V */
    public static void setMiddleNote(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).d0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNote(Ljava/lang/CharSequence;)V */
    public static void setMiddleNote$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).setMiddleNote(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNote(Ljava/lang/String;)V */
    public static void setMiddleNote$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).e0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteAllCaps(Z)V */
    public static void setMiddleNoteAllCaps(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).f0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteColor(I)V */
    public static void setMiddleNoteColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).g0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteColorByAttr(I)V */
    public static void setMiddleNoteColorByAttr(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).setMiddleNoteColorByAttr(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteCompoundStartIcon(I)V */
    public static void setMiddleNoteCompoundStartIcon(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).h0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setMiddleNoteCustomEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).i0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V */
    public static void setMiddleNoteEllipsize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ellipsize";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).j0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteLinkColor(I)V */
    public static void setMiddleNoteLinkColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).k0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteLinkColorByAttr(I)V */
    public static void setMiddleNoteLinkColorByAttr(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).l0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteMaxLines(I)V */
    public static void setMiddleNoteMaxLines(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).m0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleNoteMovementMethod(Landroid/text/method/MovementMethod;)V */
    public static void setMiddleNoteMovementMethod(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).setMiddleNoteMovementMethod(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummary(I)V */
    public static void setMiddleSummary(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).n0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummary(Ljava/lang/CharSequence;)V */
    public static void setMiddleSummary$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).setMiddleSummary(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummary(Ljava/lang/String;)V */
    public static void setMiddleSummary$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).o0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryAllCaps(Z)V */
    public static void setMiddleSummaryAllCaps(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).p0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryColor(I)V */
    public static void setMiddleSummaryColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).q0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryColorByAttr(I)V */
    public static void setMiddleSummaryColorByAttr(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).setMiddleSummaryColorByAttr(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setMiddleSummaryCustomEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).r0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V */
    public static void setMiddleSummaryEllipsize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ellipsize";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).setMiddleSummaryEllipsize(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryLinkColorByAttr(I)V */
    public static void setMiddleSummaryLinkColorByAttr(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).s0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryMaxLines(I)V */
    public static void setMiddleSummaryMaxLines(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).setMiddleSummaryMaxLines(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryMovementMethod(Landroid/text/method/MovementMethod;)V */
    public static void setMiddleSummaryMovementMethod(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).t0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummarySingleLine(Z)V */
    public static void setMiddleSummarySingleLine(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).u0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleSummaryVisibility(I)V */
    public static void setMiddleSummaryVisibility(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).v0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitle(I)V */
    public static void setMiddleTitle(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).setMiddleTitle(arg1);
                    oA1 = api.e7.E.a;
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).c0();
                    ((api.t5.n) oA1).p(o0);
                case 3:
                    return;
            }
        }
    }

    /** setMiddleTitle(Ljava/lang/CharSequence;)V */
    public static void setMiddleTitle$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).setMiddleTitle(arg1);
                    arg1 = api.e7.E.a;
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).c0();
                    ((api.t5.n) arg1).p(o0);
                case 3:
                    return;
            }
        }
    }

    /** setMiddleTitle(Ljava/lang/String;)V */
    public static void setMiddleTitle$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).setMiddleTitle$2(arg1);
                    arg1 = api.e7.E.a;
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).c0();
                    ((api.t5.n) arg1).p(o0);
                case 3:
                    return;
            }
        }
    }

    /** setMiddleTitleAllCaps(Z)V */
    public static void setMiddleTitleAllCaps(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).setMiddleTitleAllCaps(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleColor(I)V */
    public static void setMiddleTitleColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).setMiddleTitleColor(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleColorByAttr(I)V */
    public static void setMiddleTitleColorByAttr(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).y0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleCompoundEndIcon(I)V */
    public static void setMiddleTitleCompoundEndIcon(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).z0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setMiddleTitleCustomEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).A0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleEllipsize(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V */
    public static void setMiddleTitleEllipsize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ellipsize";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).B0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleMaxLines(I)V */
    public static void setMiddleTitleMaxLines(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).setMiddleTitleMaxLines(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleMovementMethod(Landroid/text/method/MovementMethod;)V */
    public static void setMiddleTitleMovementMethod(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).C0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setMiddleTitleSingleLine(Z)V */
    public static void setMiddleTitleSingleLine(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).D0(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setNonActiveStartIcon(I)V */
    public static void setNonActiveStartIcon(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.android.view.View) self).getContext();
                    oA1 = ((api.android.content.Context) o1).getDrawable(arg1);
                    ((api.t5.n) o0).q(oA1);
                case 2:
                    return;
            }
        }
    }

    /** setNonActiveStartIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setNonActiveStartIcon$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "icon";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.t5.n) o0).q(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setOnSwitchCheckedChangeListener(Lkotlin/jvm/functions/Function1;)V */
    public static void setOnSwitchCheckedChangeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.t5.o) o0).setOnSwitchCheckedChangeListener(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setOnSwitchClickListener(Landroid/view/View$OnClickListener;)V */
    public static void setOnSwitchClickListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.t5.o) o0).j(arg1);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).l;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).l;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).l;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).l;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).l;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).l;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).l;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).l;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u5.p) o0).setStartIconVisibility(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setSwitchCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setSwitchCustomEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.t5.o) o0).k(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setSwitchTalkback(I)V */
    public static void setSwitchTalkback(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.t5.o) o0).setSwitchTalkback(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setSwitchTalkback(Ljava/lang/String;)V */
    public static void setSwitchTalkback$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.t5.o) o0).setSwitchTalkback(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setThumbTintListColorByAttribute(I)V */
    public static void setThumbTintListColorByAttribute(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.t5.o) o0).setThumbTintListColorByAttribute(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setTrackTintListColorByAttribute(I)V */
    public static void setTrackTintListColorByAttribute(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.t5.o) o0).setTrackTintListColorByAttribute(arg1);
                case 2:
                    return;
            }
        }
    }

    /** toggle()V */
    public static void toggle(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.t5.n) o0).toggle();
                case 2:
                    return;
            }
        }
    }

    /** v(II)V */
    public static void v(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).k;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).w0(arg1, arg2);
                    oA1 = api.e7.E.a;
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b) o0).c0();
                    ((api.t5.n) oA1).p(oA2);
                case 3:
                    return;
            }
        }
    }

    /** w(ZLkotlin/jvm/functions/Function1;)V */
    public static void w(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "onCheckChanged";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.t5.o) o0).l(arg1, arg2);
                case 2:
                    return;
            }
        }
    }
}

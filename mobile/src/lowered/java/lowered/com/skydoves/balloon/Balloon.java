package lowered.com.skydoves.balloon;

/** Balloon.kt (com.skydoves.balloon.Balloon) */
public final class Balloon {
    /** LA6/a; */
    public Object binding;
    /** LA6/b; */
    public Object overlayBinding;
    /** Landroid/widget/PopupWindow; */
    public Object bodyWindow;
    /** Landroid/widget/PopupWindow; */
    public Object overlayWindow;
    /** Lcom/skydoves/balloon/Balloon$a; */
    public Object balloonState;
    public boolean destroyed;
    /** Le7/g; */
    public Object handler;
    /** Le7/g; */
    public Object autoDismissRunnable;
    /** Le7/g; */
    public Object balloonPersistence;
    /** Landroid/content/Context; */
    public Object context;
    /** Lcom/skydoves/balloon/Balloon$b; */
    public Object builder;

    /** <init>(Landroid/content/Context;Lcom/skydoves/balloon/Balloon$b;)V */
    public static void initialize(Object self, Object arg1, Object builder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "builder";
        api.kotlin.jvm.internal.Intrinsics.g(builder, o0);
        ((api.java.lang.Object) self).$init();
        ((api.com.skydoves.balloon.Balloon) self).context = arg1;
        ((api.com.skydoves.balloon.Balloon) self).builder = builder;
        o0 = api.android.view.LayoutInflater.from(arg1);
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        o0 = api.A6.LayoutBalloonLibrarySkydovesBinding.c(o0, o1, i2);
        o3 = "LayoutBalloonLibrarySkyd\u2026om(context), null, false)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
        ((api.com.skydoves.balloon.Balloon) self).binding = o0;
        arg1 = api.android.view.LayoutInflater.from(arg1);
        arg1 = api.A6.LayoutBalloonOverlayLibrarySkydovesBinding.c(arg1, o1, i2);
        o1 = "LayoutBalloonOverlayLibr\u2026om(context), null, false)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
        ((api.com.skydoves.balloon.Balloon) self).overlayBinding = arg1;
        o1 = api.com.skydoves.balloon.Balloon$a.ReadyToShow;
        ((api.com.skydoves.balloon.Balloon) self).balloonState = o1;
        ((api.java.lang.Object) builder).$getClass();
        builder = api.e7.Lazy$k.NONE;
        o1 = api.com.skydoves.balloon.Balloon$g.e;
        o1 = api.e7.h.a(builder, o1);
        ((api.com.skydoves.balloon.Balloon) self).handler = o1;
        o1 = api.com.skydoves.balloon.Balloon$c.$allocate();
        ((api.com.skydoves.balloon.Balloon$c) o1).$init(self);
        o1 = api.e7.h.a(builder, o1);
        ((api.com.skydoves.balloon.Balloon) self).autoDismissRunnable = o1;
        o1 = api.com.skydoves.balloon.Balloon$d.$allocate();
        ((api.com.skydoves.balloon.Balloon$d) o1).$init(self);
        builder = api.e7.h.a(builder, o1);
        ((api.com.skydoves.balloon.Balloon) self).balloonPersistence = builder;
        builder = api.android.widget.PopupWindow.$allocate();
        o0 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o0).b();
        i1 = -2;
        ((api.android.widget.PopupWindow) builder).$init(o0, i1, i1);
        ((api.com.skydoves.balloon.Balloon) self).bodyWindow = builder;
        builder = api.android.widget.PopupWindow.$allocate();
        arg1 = ((api.A6.LayoutBalloonOverlayLibrarySkydovesBinding) arg1).b();
        i0 = -1;
        ((api.android.widget.PopupWindow) builder).$init(arg1, i0, i0);
        ((api.com.skydoves.balloon.Balloon) self).overlayWindow = builder;
        ((api.com.skydoves.balloon.Balloon) self).C();
        return;
    }

    /** O()Landroid/os/Handler; */
    public static Object getHandler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.skydoves.balloon.Balloon) self).handler;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.android.os.Handler.class);
        return o0;
    }

    /** a(Lcom/skydoves/balloon/Balloon;Landroidx/appcompat/widget/AppCompatImageView;FF)Landroid/graphics/Bitmap; */
    public static Object a(Object arg1, Object arg2, float arg3, float arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        arg1 = ((api.com.skydoves.balloon.Balloon) arg1).x(arg2, Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
        return arg1;
    }

    /** b(Lcom/skydoves/balloon/Balloon;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.com.skydoves.balloon.Balloon) arg1).y(arg2);
        return;
    }

    /** c(Lcom/skydoves/balloon/Balloon;)V */
    public static void c(Object arg1) throws Throwable {
        ((api.com.skydoves.balloon.Balloon) arg1).A();
        return;
    }

    /** d(Lcom/skydoves/balloon/Balloon;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.com.skydoves.balloon.Balloon) arg1).B();
        return;
    }

    /** e(Lcom/skydoves/balloon/Balloon;Landroid/view/View;)F */
    public static float e(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon) arg1).G(arg2));
        return Float.intBitsToFloat(iA0);
    }

    /** f(Lcom/skydoves/balloon/Balloon;Landroid/view/View;)F */
    public static float f(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon) arg1).H(arg2));
        return Float.intBitsToFloat(iA0);
    }

    /** g(Lcom/skydoves/balloon/Balloon;)Lz6/d; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.com.skydoves.balloon.Balloon) arg1).getAutoDismissRunnable();
        return arg1;
    }

    /** h(Lcom/skydoves/balloon/Balloon;)Landroid/view/animation/Animation; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.com.skydoves.balloon.Balloon) arg1).J();
        return arg1;
    }

    /** i(Lcom/skydoves/balloon/Balloon;)Lz6/h; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.com.skydoves.balloon.Balloon) arg1).getBalloonPersistence();
        return arg1;
    }

    /** j(Lcom/skydoves/balloon/Balloon;)LA6/a; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.com.skydoves.balloon.Balloon) arg1).binding;
        return arg1;
    }

    /** k(Lcom/skydoves/balloon/Balloon;)Landroid/widget/PopupWindow; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.com.skydoves.balloon.Balloon) arg1).bodyWindow;
        return arg1;
    }

    /** l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.com.skydoves.balloon.Balloon) arg1).builder;
        return arg1;
    }

    /** m(Lcom/skydoves/balloon/Balloon;)Landroid/content/Context; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.com.skydoves.balloon.Balloon) arg1).context;
        return arg1;
    }

    /** n(Lcom/skydoves/balloon/Balloon;)Z */
    public static int n(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.skydoves.balloon.Balloon) arg1).destroyed;
        return iA0;
    }

    /** n0(Lcom/skydoves/balloon/Balloon;Landroid/view/View;IIILjava/lang/Object;)V */
    public static void n0(Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg3 = i0;
                case 2:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = i0;
                case 4:
                    ((api.com.skydoves.balloon.Balloon) arg1).m0(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** o(Lcom/skydoves/balloon/Balloon;)Landroid/os/Handler; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.com.skydoves.balloon.Balloon) arg1).getHandler();
        return arg1;
    }

    /** p(Lcom/skydoves/balloon/Balloon;)Landroid/widget/PopupWindow; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.com.skydoves.balloon.Balloon) arg1).overlayWindow;
        return arg1;
    }

    /** q(Lcom/skydoves/balloon/Balloon;Landroid/view/View;)V */
    public static void q(Object arg1, Object arg2) throws Throwable {
        ((api.com.skydoves.balloon.Balloon) arg1).U(arg2);
        return;
    }

    /** r(Lcom/skydoves/balloon/Balloon;)V */
    public static void r(Object arg1) throws Throwable {
        ((api.com.skydoves.balloon.Balloon) arg1).W();
        return;
    }

    /** s(Lcom/skydoves/balloon/Balloon;)V */
    public static void s(Object arg1) throws Throwable {
        ((api.com.skydoves.balloon.Balloon) arg1).e0();
        return;
    }

    /** t(Lcom/skydoves/balloon/Balloon;Lcom/skydoves/balloon/Balloon$a;)V */
    public static void t(Object arg1, Object arg2) throws Throwable {
        ((api.com.skydoves.balloon.Balloon) arg1).balloonState = arg2;
        return;
    }

    /** u(Lcom/skydoves/balloon/Balloon;Landroid/view/View;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        ((api.com.skydoves.balloon.Balloon) arg1).o0(arg2);
        return;
    }

    /** v(Lcom/skydoves/balloon/Balloon;)V */
    public static void v(Object arg1) throws Throwable {
        ((api.com.skydoves.balloon.Balloon) arg1).p0();
        return;
    }

    /** w(Lcom/skydoves/balloon/Balloon;)V */
    public static void w(Object arg1) throws Throwable {
        ((api.com.skydoves.balloon.Balloon) arg1).q0();
        return;
    }

    /** A()V */
    public static void A(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o0).r0;
                    i2 = -2147483648;
                    if (i1 != i2) { block = 12; continue; }
                case 1:
                    o0 = ((api.com.skydoves.balloon.Balloon$b) o0).t0;
                    o1 = api.z6.e.g;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 11; continue; }
                case 2:
                    i1 = 2;
                    if (i0 == i1) { block = 10; continue; }
                case 3:
                    i1 = 3;
                    if (i0 == i1) { block = 9; continue; }
                case 4:
                    i1 = 4;
                    if (i0 == i1) { block = 8; continue; }
                case 5:
                    i1 = 5;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    block = 13; continue;
                case 7:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).bodyWindow;
                    i1 = api.z6.s.d;
                    ((api.android.widget.PopupWindow) o0).setAnimationStyle(i1);
                    block = 13; continue;
                case 8:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).bodyWindow;
                    i1 = api.z6.s.e;
                    ((api.android.widget.PopupWindow) o0).setAnimationStyle(i1);
                    block = 13; continue;
                case 9:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).bodyWindow;
                    i1 = api.z6.s.b;
                    ((api.android.widget.PopupWindow) o0).setAnimationStyle(i1);
                    block = 13; continue;
                case 10:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).bodyWindow;
                    o0 = ((api.android.widget.PopupWindow) o0).getContentView();
                    o1 = "bodyWindow.contentView";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    l1 = ((api.com.skydoves.balloon.Balloon$b) o1).v0;
                    api.B6.ViewExtension.a(o0, l1);
                    o0 = ((api.com.skydoves.balloon.Balloon) self).bodyWindow;
                    i1 = api.z6.s.c;
                    ((api.android.widget.PopupWindow) o0).setAnimationStyle(i1);
                    block = 13; continue;
                case 11:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).bodyWindow;
                    i1 = api.z6.s.a;
                    ((api.android.widget.PopupWindow) o0).setAnimationStyle(i1);
                    block = 13; continue;
                case 12:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).bodyWindow;
                    ((api.android.widget.PopupWindow) o0).setAnimationStyle(i1);
                case 13:
                    return;
            }
        }
    }

    /** B()V */
    public static void B(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o0).s0;
                    i2 = -2147483648;
                    if (i1 != i2) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.skydoves.balloon.Balloon$b) o0).u0;
                    o1 = api.z6.e.h;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).overlayWindow;
                    i1 = api.z6.s.d;
                    ((api.android.widget.PopupWindow) o0).setAnimationStyle(i1);
                    block = 5; continue;
                case 3:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).overlayWindow;
                    i1 = api.z6.s.b;
                    ((api.android.widget.PopupWindow) o0).setAnimationStyle(i1);
                    block = 5; continue;
                case 4:
                    o1 = ((api.com.skydoves.balloon.Balloon) self).overlayWindow;
                    i0 = ((api.com.skydoves.balloon.Balloon$b) o0).r0;
                    ((api.android.widget.PopupWindow) o1).setAnimationStyle(i0);
                case 5:
                    return;
            }
        }
    }

    /** C()V */
    public static void C(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.skydoves.balloon.Balloon) self).V();
                    ((api.com.skydoves.balloon.Balloon) self).a0();
                    ((api.com.skydoves.balloon.Balloon) self).b0();
                    ((api.com.skydoves.balloon.Balloon) self).X();
                    ((api.com.skydoves.balloon.Balloon) self).W();
                    ((api.com.skydoves.balloon.Balloon) self).Z();
                    ((api.com.skydoves.balloon.Balloon) self).Y();
                    o0 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o0 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o0).b();
                    o1 = "binding.root";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.com.skydoves.balloon.Balloon) self).z(o0);
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    o1 = ((api.com.skydoves.balloon.Balloon$b) o0).q0;
                    if (o1 != null) { block = 3; continue; }
                case 1:
                    o2 = ((api.com.skydoves.balloon.Balloon) self).context;
                    i3 = (o2 instanceof api.androidx.lifecycle.LifecycleOwner ? 1 : 0);
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o2 = bridge.Runtime.cast(o2, api.androidx.lifecycle.LifecycleOwner.class);
                    ((api.com.skydoves.balloon.Balloon$b) o0).g(o2);
                    o0 = ((api.com.skydoves.balloon.Balloon) self).context;
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.LifecycleOwner.class);
                    o0 = ((api.androidx.lifecycle.LifecycleOwner) o0).getLifecycle();
                    ((api.androidx.lifecycle.Lifecycle) o0).addObserver(self);
                    block = 6; continue;
                case 3:
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.lifecycle.LifecycleOwner) o1).getLifecycle();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.lifecycle.Lifecycle) o0).addObserver(self);
                case 6:
                    return;
            }
        }
    }

    /** D()V */
    public static void D(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).balloonState;
                    o1 = api.com.skydoves.balloon.Balloon$a.Shown;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    o0 = api.com.skydoves.balloon.Balloon$f.$allocate();
                    ((api.com.skydoves.balloon.Balloon$f) o0).$init(self);
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    o1 = ((api.com.skydoves.balloon.Balloon$b) o1).t0;
                    o2 = api.z6.BalloonAnimation.CIRCULAR;
                    if (o1 != o2) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.skydoves.balloon.Balloon) self).bodyWindow;
                    o1 = ((api.android.widget.PopupWindow) o1).getContentView();
                    o2 = "this.bodyWindow.contentView";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    l2 = ((api.com.skydoves.balloon.Balloon$b) o2).v0;
                    o4 = api.com.skydoves.balloon.Balloon$e.$allocate();
                    ((api.com.skydoves.balloon.Balloon$e) o4).$init(o1, l2, o0);
                    ((api.android.view.View) o1).post(o4);
                    block = 5; continue;
                case 3:
                    ((api.t7.Functions$a) o0).invoke();
                    block = 5; continue;
                case 4:
                    o0 = api.com.skydoves.balloon.Balloon$a.Dismissed;
                    ((api.com.skydoves.balloon.Balloon) self).balloonState = o0;
                case 5:
                    return;
            }
        }
    }

    /** E(J)Z */
    public static int E(Object self, long delay) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = ((api.com.skydoves.balloon.Balloon) self).getHandler();
        o1 = ((api.com.skydoves.balloon.Balloon) self).getAutoDismissRunnable();
        iA1 = ((api.android.os.Handler) o0).postDelayed(o1, delay);
        return iA1;
    }

    /** F(Landroid/graphics/drawable/Drawable;II)Landroid/graphics/Bitmap; */
    public static Object F(Object self, Object drawable, int width, int height) throws Throwable {
        Object o0 = null, o2 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = api.android.graphics.Bitmap$Config.ARGB_8888;
        oA2 = api.android.graphics.Bitmap.createBitmap(width, height, o0);
        oA3 = api.android.graphics.Canvas.$allocate();
        ((api.android.graphics.Canvas) oA3).$init(oA2);
        i0 = ((api.android.graphics.Canvas) oA3).getWidth();
        i1 = ((api.android.graphics.Canvas) oA3).getHeight();
        i2 = 0;
        o2 = null;
        ((api.android.graphics.drawable.Drawable) drawable).setBounds(i2, i2, i0, i1);
        ((api.android.graphics.drawable.Drawable) drawable).draw(oA3);
        drawable = "bitmap";
        api.kotlin.jvm.internal.Intrinsics.f(oA2, drawable);
        return oA2;
    }

    /** G(Landroid/view/View;)F */
    public static float G(Object self, Object anchor) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o0 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o0).e;
                    o1 = "binding.balloonContent";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = api.B6.ViewExtension.c(o0);
                    i0 = ((api.android.graphics.Point) o0).x;
                    o1 = api.B6.ViewExtension.c(anchor);
                    i1 = ((api.android.graphics.Point) o1).x;
                    i2 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon) self).S());
                    i3 = ((api.com.skydoves.balloon.Balloon) self).R();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i2));
                    o4 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i5 = ((api.com.skydoves.balloon.Balloon$b) o4).l;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i5));
                    i5 = ((api.com.skydoves.balloon.Balloon$b) o4).m;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i5));
                    i5 = ((api.com.skydoves.balloon.Balloon$b) o4).s;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i6 = 0x40000000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i6));
                    o4 = ((api.com.skydoves.balloon.Balloon$b) o4).v;
                    o6 = api.z6.e.d;
                    i4 = ((api.java.lang.Enum) o4).ordinal();
                    i4 = ((int[]) o6)[i4];
                    i6 = 1;
                    if (i4 == i6) { block = 12; continue; }
                case 1:
                    i6 = 2;
                    if (i4 != i6) { block = 11; continue; }
                case 2:
                    i4 = ((api.android.view.View) anchor).getWidth();
                    i4 = i4 + i1;
                    if (i4 >= i0) { block = 4; continue; }
                case 3:
                    block = 13; continue;
                case 4:
                    i4 = ((api.com.skydoves.balloon.Balloon) self).R();
                    i4 = i4 + i0;
                    if (i4 >= i1) { block = 6; continue; }
                case 5:
                    i2 = i3;
                    block = 13; continue;
                case 6:
                    iA1 = ((api.android.view.View) anchor).getWidth();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    o4 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i4 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o4).u);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i4));
                    i1 = Float.floatToRawIntBits((float) i1);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits((float) i0);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i0));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i5));
                    i0 = ((api.com.skydoves.balloon.Balloon) self).N();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
                    if (i0 > 0) { block = 8; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    i0 = ((api.com.skydoves.balloon.Balloon) self).R();
                    i1 = ((api.com.skydoves.balloon.Balloon) self).N();
                    i0 = i0 - i1;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
                    if (i0 <= 0) { block = 10; continue; }
                case 9:
                    block = 5; continue;
                case 10:
                    i2 = iA1;
                    block = 13; continue;
                case 11:
                    anchor = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) anchor).$init();
                    throw (Throwable) anchor;
                case 12:
                    anchor = ((api.com.skydoves.balloon.Balloon) self).binding;
                    anchor = ((api.A6.LayoutBalloonLibrarySkydovesBinding) anchor).g;
                    o0 = "binding.balloonWrapper";
                    api.kotlin.jvm.internal.Intrinsics.f(anchor, o0);
                    iA1 = ((api.android.view.View) anchor).getWidth();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i0 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o0).u);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i5));
                case 13:
                    return Float.intBitsToFloat(i2);
            }
        }
    }

    /** H(Landroid/view/View;)F */
    public static float H(Object self, Object anchor) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i0 = ((api.com.skydoves.balloon.Balloon$b) o0).F0;
                    i0 = api.B6.ViewExtension.b(anchor, i0);
                    o1 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o1 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o1).e;
                    o2 = "binding.balloonContent";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = api.B6.ViewExtension.c(o1);
                    i1 = ((api.android.graphics.Point) o1).y;
                    i1 = i1 - i0;
                    o2 = api.B6.ViewExtension.c(anchor);
                    i2 = ((api.android.graphics.Point) o2).y;
                    i2 = i2 - i0;
                    i0 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon) self).S());
                    i3 = ((api.com.skydoves.balloon.Balloon) self).P();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i0));
                    o4 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i5 = ((api.com.skydoves.balloon.Balloon$b) o4).n;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i5));
                    i5 = ((api.com.skydoves.balloon.Balloon$b) o4).o;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i5));
                    i5 = ((api.com.skydoves.balloon.Balloon$b) o4).s;
                    i6 = 2;
                    i5 = i5 / i6;
                    o4 = ((api.com.skydoves.balloon.Balloon$b) o4).v;
                    o7 = api.z6.e.e;
                    i4 = ((api.java.lang.Enum) o4).ordinal();
                    i4 = ((int[]) o7)[i4];
                    i7 = 1;
                    if (i4 == i7) { block = 12; continue; }
                case 1:
                    if (i4 != i6) { block = 11; continue; }
                case 2:
                    i4 = ((api.android.view.View) anchor).getHeight();
                    i4 = i4 + i2;
                    if (i4 >= i1) { block = 4; continue; }
                case 3:
                    block = 13; continue;
                case 4:
                    i4 = ((api.com.skydoves.balloon.Balloon) self).P();
                    i4 = i4 + i1;
                    if (i4 >= i2) { block = 6; continue; }
                case 5:
                    i0 = i3;
                    block = 13; continue;
                case 6:
                    iA1 = ((api.android.view.View) anchor).getHeight();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    o4 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i4 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o4).u);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i4));
                    i2 = Float.floatToRawIntBits((float) i2);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits((float) i1);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits((float) i5);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i1));
                    i1 = ((api.com.skydoves.balloon.Balloon) self).N();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i1));
                    if (i1 > 0) { block = 8; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    i0 = ((api.com.skydoves.balloon.Balloon) self).P();
                    i1 = ((api.com.skydoves.balloon.Balloon) self).N();
                    i0 = i0 - i1;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
                    if (i0 <= 0) { block = 10; continue; }
                case 9:
                    block = 5; continue;
                case 10:
                    i0 = iA1;
                    block = 13; continue;
                case 11:
                    anchor = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) anchor).$init();
                    throw (Throwable) anchor;
                case 12:
                    anchor = ((api.com.skydoves.balloon.Balloon) self).binding;
                    anchor = ((api.A6.LayoutBalloonLibrarySkydovesBinding) anchor).g;
                    o0 = "binding.balloonWrapper";
                    api.kotlin.jvm.internal.Intrinsics.f(anchor, o0);
                    iA1 = ((api.android.view.View) anchor).getHeight();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i0 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o0).u);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits((float) i5);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i0));
                case 13:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** I()Lz6/d; */
    public static Object getAutoDismissRunnable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.skydoves.balloon.Balloon) self).autoDismissRunnable;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.z6.AutoDismissRunnable.class);
        return o0;
    }

    /** J()Landroid/view/animation/Animation; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o0).x0;
                    i2 = -2147483648;
                    if (i1 != i2) { block = 14; continue; }
                case 1:
                    o0 = ((api.com.skydoves.balloon.Balloon$b) o0).w0;
                    o1 = api.z6.e.j;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 3:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i2 = ((api.com.skydoves.balloon.Balloon$b) o0).p;
                    if (i2 == 0) { block = 13; continue; }
                case 4:
                    o0 = ((api.com.skydoves.balloon.Balloon$b) o0).x;
                    o2 = api.z6.e.i;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o2)[i0];
                    if (i0 == i1) { block = 12; continue; }
                case 5:
                    i1 = 2;
                    if (i0 == i1) { block = 11; continue; }
                case 6:
                    i1 = 3;
                    if (i0 == i1) { block = 10; continue; }
                case 7:
                    i1 = 4;
                    if (i0 != i1) { block = 9; continue; }
                case 8:
                    i1 = api.z6.p.c;
                    block = 14; continue;
                case 9:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 10:
                    i1 = api.z6.p.d;
                    block = 14; continue;
                case 11:
                    i1 = api.z6.p.e;
                    block = 14; continue;
                case 12:
                    i1 = api.z6.p.a;
                    block = 14; continue;
                case 13:
                    i1 = api.z6.p.b;
                case 14:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).context;
                    o0 = api.android.view.animation.AnimationUtils.loadAnimation(o0, i1);
                    return o0;
            }
        }
    }

    /** K()Lz6/h; */
    public static Object getBalloonPersistence(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.skydoves.balloon.Balloon) self).balloonPersistence;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.z6.BalloonPersistence.class);
        return o0;
    }

    /** L()Lcom/skydoves/balloon/Balloon$a; */
    public static Object getBalloonState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.skydoves.balloon.Balloon) self).balloonState;
        return o0;
    }

    /** M(FF)Le7/n; */
    public static Object M(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o0 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o0).d;
                    o1 = "binding.balloonCard";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = ((api.android.view.View) o0).getBackground();
                    o2 = "binding.balloonCard.background";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    o2 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o2 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o2).d;
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o1);
                    i2 = ((api.android.view.View) o2).getWidth();
                    i3 = 1;
                    i2 = i2 + i3;
                    o4 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o4 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o4).d;
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o1);
                    i1 = ((api.android.view.View) o4).getHeight();
                    i1 = i1 + i3;
                    o0 = ((api.com.skydoves.balloon.Balloon) self).F(o0, i2, i1);
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    o1 = ((api.com.skydoves.balloon.Balloon$b) o1).x;
                    o2 = api.z6.e.c;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    i2 = 0x40000000;
                    if (i1 == i3) { block = 7; continue; }
                case 1:
                    i3 = 2;
                    if (i1 == i3) { block = 7; continue; }
                case 2:
                    i3 = 3;
                    if (i1 == i3) { block = 6; continue; }
                case 3:
                    i3 = 4;
                    if (i1 != i3) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    oA1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) oA1).$init();
                    throw (Throwable) oA1;
                case 6:
                    bits1 = (int) Float.intBitsToFloat(bits1);
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o1).s;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(bits2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    i1 = ((api.android.graphics.Bitmap) o0).getPixel(bits1, i1);
                    o3 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i3 = ((api.com.skydoves.balloon.Balloon$b) o3).s;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i2));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(i3));
                    bits2 = (int) Float.intBitsToFloat(bits2);
                    bits1 = ((api.android.graphics.Bitmap) o0).getPixel(bits1, bits2);
                    block = 8; continue;
                case 7:
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o1).s;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(bits1));
                    i1 = (int) Float.intBitsToFloat(i1);
                    bits2 = (int) Float.intBitsToFloat(bits2);
                    i1 = ((api.android.graphics.Bitmap) o0).getPixel(i1, bits2);
                    o3 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i3 = ((api.com.skydoves.balloon.Balloon$b) o3).s;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i2));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i3));
                    bits1 = (int) Float.intBitsToFloat(bits1);
                    bits1 = ((api.android.graphics.Bitmap) o0).getPixel(bits1, bits2);
                case 8:
                    oA2 = api.e7.Tuples$n.$allocate();
                    o0 = api.java.lang.Integer.valueOf(i1);
                    oA1 = api.java.lang.Integer.valueOf(bits1);
                    ((api.e7.Tuples$n) oA2).$init(o0, oA1);
                    return oA2;
            }
        }
    }

    /** N()I */
    public static int N(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
        i0 = ((api.com.skydoves.balloon.Balloon$b) o0).s;
        i0 = i0 * 2;
        return i0;
    }

    /** P()I */
    public static int P(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i0 = ((api.com.skydoves.balloon.Balloon$b) o0).g;
                    i1 = -2147483648;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o0 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o0).b();
                    o1 = "this.binding.root";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i0 = ((api.android.view.View) o0).getMeasuredHeight();
                    return i0;
            }
        }
    }

    /** Q(ILandroid/view/View;)I */
    public static int Q(Object self, int measuredWidth, Object rootView) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).context;
                    o0 = api.B6.ContextExtension.b(o0);
                    i0 = ((api.android.graphics.Point) o0).x;
                    i1 = ((api.android.view.View) rootView).getPaddingLeft();
                    iA2 = ((api.android.view.View) rootView).getPaddingRight();
                    i1 = i1 + iA2;
                    rootView = ((api.com.skydoves.balloon.Balloon) self).builder;
                    o2 = ((api.com.skydoves.balloon.Balloon$b) rootView).S;
                    if (o2 == null) { block = 3; continue; }
                case 1:
                    i2 = ((api.com.skydoves.balloon.Balloon$b) rootView).U;
                    i3 = ((api.com.skydoves.balloon.Balloon$b) rootView).W;
                case 2:
                    i2 = i2 + i3;
                    block = 4; continue;
                case 3:
                    i2 = ((api.com.skydoves.balloon.Balloon$b) rootView).l;
                    i3 = ((api.com.skydoves.balloon.Balloon$b) rootView).m;
                    i2 = i2 + i3;
                    i3 = ((api.com.skydoves.balloon.Balloon$b) rootView).s;
                    i3 = i3 * 2;
                    block = 2; continue;
                case 4:
                    i1 = i1 + i2;
                    i2 = i0 - i1;
                    i3 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) rootView).d);
                    i4 = 0;
                    o4 = null;
                    i5 = bridge.Runtime.cmpg(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i5 == 0) { block = 7; continue; }
                case 5:
                    measuredWidth = Float.floatToRawIntBits((float) i0);
                    measuredWidth = Float.floatToRawIntBits(Float.intBitsToFloat(measuredWidth) * Float.intBitsToFloat(i3));
                    measuredWidth = (int) Float.intBitsToFloat(measuredWidth);
                case 6:
                    measuredWidth = measuredWidth - i1;
                    block = 18; continue;
                case 7:
                    i3 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) rootView).e);
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i3 != 0) { block = 14; continue; }
                case 8:
                    i3 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) rootView).f);
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    block = 14; continue;
                case 10:
                    iA2 = ((api.com.skydoves.balloon.Balloon$b) rootView).a;
                    i3 = -2147483648;
                    if (iA2 == i3) { block = 13; continue; }
                case 11:
                    if (iA2 > i0) { block = 13; continue; }
                case 12:
                    measuredWidth = iA2 - i1;
                    block = 18; continue;
                case 13:
                    measuredWidth = api.z7.l.f(measuredWidth, i2);
                    block = 18; continue;
                case 14:
                    measuredWidth = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) rootView).f);
                    iA2 = bridge.Runtime.cmpg(Float.intBitsToFloat(measuredWidth), Float.intBitsToFloat(i4));
                    if (iA2 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    measuredWidth = 0x3f800000;
                case 17:
                    rootView = ((api.com.skydoves.balloon.Balloon) self).binding;
                    rootView = ((api.A6.LayoutBalloonLibrarySkydovesBinding) rootView).b();
                    o2 = "binding.root";
                    api.kotlin.jvm.internal.Intrinsics.f(rootView, o2);
                    iA2 = ((api.android.view.View) rootView).getMeasuredWidth();
                    i0 = Float.floatToRawIntBits((float) i0);
                    o2 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i2 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o2).e);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
                    i2 = (int) Float.intBitsToFloat(i2);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(measuredWidth));
                    measuredWidth = (int) Float.intBitsToFloat(i0);
                    measuredWidth = api.z7.l.j(iA2, i2, measuredWidth);
                    block = 6; continue;
                case 18:
                    return measuredWidth;
            }
        }
    }

    /** R()I */
    public static int R(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).context;
                    o0 = api.B6.ContextExtension.b(o0);
                    i0 = ((api.android.graphics.Point) o0).x;
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i2 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o1).d);
                    i3 = 0;
                    o3 = null;
                    i4 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i4 == 0) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
                    i0 = (int) Float.intBitsToFloat(i0);
                    block = 12; continue;
                case 2:
                    i2 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o1).e);
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    o4 = "binding.root";
                    if (i2 != 0) { block = 8; continue; }
                case 3:
                    i2 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o1).f);
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o1).a;
                    i2 = -2147483648;
                    if (i1 == i2) { block = 7; continue; }
                case 6:
                    i0 = api.z7.l.f(i1, i0);
                    block = 12; continue;
                case 7:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o0 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o0).b();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o4);
                    i0 = ((api.android.view.View) o0).getMeasuredWidth();
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i2 = ((api.com.skydoves.balloon.Balloon$b) o1).b;
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o1).c;
                    i0 = api.z7.l.j(i0, i2, i1);
                    block = 12; continue;
                case 8:
                    i1 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o1).f);
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i1 = 0x3f800000;
                case 11:
                    o2 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o2 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o2).b();
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o4);
                    i2 = ((api.android.view.View) o2).getMeasuredWidth();
                    i0 = Float.floatToRawIntBits((float) i0);
                    o3 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i3 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o3).e);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i0));
                    i3 = (int) Float.intBitsToFloat(i3);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i0 = (int) Float.intBitsToFloat(i0);
                    i0 = api.z7.l.j(i2, i3, i0);
                case 12:
                    return i0;
            }
        }
    }

    /** S()F */
    public static float S(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
        i1 = ((api.com.skydoves.balloon.Balloon$b) o0).s;
        i1 = Float.floatToRawIntBits((float) i1);
        i2 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o0).E);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
        i0 = ((api.com.skydoves.balloon.Balloon$b) o0).D;
        i0 = Float.floatToRawIntBits((float) i0);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i0));
        return Float.intBitsToFloat(i1);
    }

    /** T()Z */
    public static int T(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    o1 = ((api.com.skydoves.balloon.Balloon$b) o0).c0;
                    if (o1 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.skydoves.balloon.Balloon$b) o0).b0;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** U(Landroid/view/View;)V */
    public static void U(Object self, Object anchor) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o0 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o0).c;
                    o1 = api.android.widget.FrameLayout$LayoutParams.$allocate();
                    o2 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i3 = ((api.com.skydoves.balloon.Balloon$b) o2).t;
                    i2 = ((api.com.skydoves.balloon.Balloon$b) o2).s;
                    ((api.android.widget.FrameLayout$LayoutParams) o1).$init(i3, i2);
                    ((api.android.view.View) o0).setLayoutParams(o1);
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i1 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o1).Z);
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i1));
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    o1 = ((api.com.skydoves.balloon.Balloon$b) o1).y;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatImageView) o0).setImageDrawable(o1);
                case 2:
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i2 = ((api.com.skydoves.balloon.Balloon$b) o1).z;
                    i3 = ((api.com.skydoves.balloon.Balloon$b) o1).B;
                    i4 = ((api.com.skydoves.balloon.Balloon$b) o1).A;
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o1).C;
                    ((api.android.view.View) o0).setPadding(i2, i3, i4, i1);
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i2 = ((api.com.skydoves.balloon.Balloon$b) o1).q;
                    i3 = -2147483648;
                    if (i2 == i3) { block = 4; continue; }
                case 3:
                    o1 = api.android.content.res.ColorStateList.valueOf(i2);
                    api.androidx.core.widget.ImageViewCompat.setImageTintList(o0, o1);
                    block = 5; continue;
                case 4:
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o1).G;
                    o1 = api.android.content.res.ColorStateList.valueOf(i1);
                    api.androidx.core.widget.ImageViewCompat.setImageTintList(o0, o1);
                case 5:
                    o1 = api.android.view.ViewOutlineProvider.BOUNDS;
                    ((api.android.view.View) o0).setOutlineProvider(o1);
                    o1 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o1 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o1).d;
                    o2 = api.com.skydoves.balloon.Balloon$h.$allocate();
                    ((api.com.skydoves.balloon.Balloon$h) o2).$init(o0, self, anchor);
                    ((api.android.view.View) o1).post(o2);
                    return;
            }
        }
    }

    /** V()V */
    public static void V(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o0 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o0).d;
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i1 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o1).Z);
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i1));
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i1 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o1).I);
                    ((api.com.skydoves.balloon.radius.RadiusLayout) o0).setRadius(Float.intBitsToFloat(i1));
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i1 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o1).a0);
                    api.androidx.core.view.ViewCompat.setElevation(o0, Float.intBitsToFloat(i1));
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    o1 = ((api.com.skydoves.balloon.Balloon$b) o1).H;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = api.android.graphics.drawable.GradientDrawable.$allocate();
                    ((api.android.graphics.drawable.GradientDrawable) o1).$init();
                    o2 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i2 = ((api.com.skydoves.balloon.Balloon$b) o2).G;
                    ((api.android.graphics.drawable.GradientDrawable) o1).setColor(i2);
                    o2 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i2 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o2).I);
                    ((api.android.graphics.drawable.GradientDrawable) o1).setCornerRadius(Float.intBitsToFloat(i2));
                    o2 = api.e7.Unit.a;
                case 3:
                    ((api.android.view.View) o0).setBackground(o1);
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i2 = ((api.com.skydoves.balloon.Balloon$b) o1).h;
                    i3 = ((api.com.skydoves.balloon.Balloon$b) o1).i;
                    i4 = ((api.com.skydoves.balloon.Balloon$b) o1).j;
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o1).k;
                    ((api.android.view.View) o0).setPadding(i2, i3, i4, i1);
                    return;
            }
        }
    }

    /** W()V */
    public static void W(Object self) throws Throwable {
        Object o0 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o0).s;
                    i2 = 1;
                    i1 = i1 - i2;
                    i3 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o0).a0);
                    i3 = (int) Float.intBitsToFloat(i3);
                    o4 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o4 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o4).e;
                    o0 = ((api.com.skydoves.balloon.Balloon$b) o0).x;
                    o5 = api.z6.e.f;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o5)[i0];
                    if (i0 == i2) { block = 8; continue; }
                case 1:
                    i2 = 2;
                    if (i0 == i2) { block = 7; continue; }
                case 2:
                    i2 = 3;
                    if (i0 == i2) { block = 6; continue; }
                case 3:
                    i2 = 4;
                    if (i0 == i2) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    i0 = api.z7.l.c(i1, i3);
                    ((api.android.view.View) o4).setPadding(i3, i1, i3, i0);
                    block = 9; continue;
                case 6:
                    i0 = api.z7.l.c(i1, i3);
                    ((api.android.view.View) o4).setPadding(i3, i1, i3, i0);
                    block = 9; continue;
                case 7:
                    ((api.android.view.View) o4).setPadding(i1, i3, i1, i3);
                    block = 9; continue;
                case 8:
                    ((api.android.view.View) o4).setPadding(i1, i3, i1, i3);
                case 9:
                    return;
            }
        }
    }

    /** X()V */
    public static void X(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.skydoves.balloon.Balloon) self).T();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.skydoves.balloon.Balloon) self).c0();
                    block = 3; continue;
                case 2:
                    ((api.com.skydoves.balloon.Balloon) self).d0();
                    ((api.com.skydoves.balloon.Balloon) self).e0();
                case 3:
                    return;
            }
        }
    }

    /** Y()V */
    public static void Y(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
        ((api.java.lang.Object) o0).$getClass();
        i0 = 0;
        o0 = null;
        ((api.com.skydoves.balloon.Balloon) self).g0(o0);
        o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
        ((api.java.lang.Object) o1).$getClass();
        ((api.com.skydoves.balloon.Balloon) self).h0(o0);
        o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
        ((api.java.lang.Object) o1).$getClass();
        ((api.com.skydoves.balloon.Balloon) self).i0(o0);
        o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
        o1 = ((api.com.skydoves.balloon.Balloon$b) o1).i0;
        ((api.com.skydoves.balloon.Balloon) self).l0(o1);
        o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
        ((api.java.lang.Object) o1).$getClass();
        ((api.com.skydoves.balloon.Balloon) self).j0(o0);
        o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
        o0 = ((api.com.skydoves.balloon.Balloon$b) o0).j0;
        ((api.com.skydoves.balloon.Balloon) self).k0(o0);
        return;
    }

    /** Z()V */
    public static void Z(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o0).d0;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.skydoves.balloon.Balloon) self).overlayBinding;
                    o1 = ((api.A6.LayoutBalloonOverlayLibrarySkydovesBinding) o1).b;
                    i0 = ((api.com.skydoves.balloon.Balloon$b) o0).e0;
                    ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) o1).setOverlayColor(i0);
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i0 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o0).f0);
                    ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) o1).setOverlayPadding(Float.intBitsToFloat(i0));
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    o0 = ((api.com.skydoves.balloon.Balloon$b) o0).g0;
                    ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) o1).setOverlayPosition(o0);
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    o0 = ((api.com.skydoves.balloon.Balloon$b) o0).h0;
                    ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) o1).setBalloonOverlayShape(o0);
                    o0 = ((api.com.skydoves.balloon.Balloon) self).overlayWindow;
                    i1 = 0;
                    o1 = null;
                    ((api.android.widget.PopupWindow) o0).setClippingEnabled(i1);
                case 2:
                    return;
            }
        }
    }

    /** a0()V */
    public static void a0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o0 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o0).g;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup$MarginLayoutParams.class);
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i2 = ((api.com.skydoves.balloon.Balloon$b) o1).m;
                    i3 = ((api.com.skydoves.balloon.Balloon$b) o1).n;
                    i4 = ((api.com.skydoves.balloon.Balloon$b) o1).l;
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o1).o;
                    ((api.android.view.ViewGroup$MarginLayoutParams) o0).setMargins(i2, i3, i4, i1);
                    return;
                case 2:
                    o0 = api.java.lang.NullPointerException.$allocate();
                    o1 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams";
                    ((api.java.lang.NullPointerException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b0()V */
    public static void b0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.com.skydoves.balloon.Balloon) self).bodyWindow;
        i1 = 1;
        ((api.android.widget.PopupWindow) o0).setOutsideTouchable(i1);
        o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
        i1 = ((api.com.skydoves.balloon.Balloon$b) o1).E0;
        ((api.android.widget.PopupWindow) o0).setFocusable(i1);
        o1 = api.android.graphics.drawable.ColorDrawable.$allocate();
        i2 = 0;
        o2 = null;
        ((api.android.graphics.drawable.ColorDrawable) o1).$init(i2);
        ((api.android.widget.PopupWindow) o0).setBackgroundDrawable(o1);
        o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
        i1 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o1).a0);
        ((api.android.widget.PopupWindow) o0).setElevation(Float.intBitsToFloat(i1));
        return;
    }

    /** c0()V */
    public static void c0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    o0 = ((api.com.skydoves.balloon.Balloon$b) o0).c0;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.com.skydoves.balloon.Balloon) self).context;
                    o1 = api.android.view.LayoutInflater.from(o1);
                    o2 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o2 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o2).d;
                    i3 = 0;
                    o3 = null;
                    o0 = ((api.android.view.LayoutInflater) o1).inflate(i0, o2, i3);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    o0 = ((api.com.skydoves.balloon.Balloon$b) o0).b0;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o1 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o1).d;
                    ((api.android.view.ViewGroup) o1).removeAllViews();
                    o1 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o1 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o1).d;
                    ((api.android.view.ViewGroup) o1).addView(o0);
                    o0 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o0 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o0).d;
                    o1 = "binding.balloonCard";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.com.skydoves.balloon.Balloon) self).r0(o0);
                    return;
                case 6:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "The custom layout is null.";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** d0()V */
    public static void d0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o0 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o0).f;
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    o1 = ((api.com.skydoves.balloon.Balloon$b) o1).Y;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    api.B6.TextViewExtension.b(o0, o1);
                    block = 3; continue;
                case 2:
                    o1 = ((api.android.view.View) o0).getContext();
                    o2 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = api.z6.IconForm$a.$allocate();
                    ((api.z6.IconForm$a) o2).$init(o1);
                    o1 = api.com.skydoves.balloon.Balloon.l(self);
                    o1 = ((api.com.skydoves.balloon.Balloon$b) o1).S;
                    ((api.z6.IconForm$a) o2).b(o1);
                    o1 = api.com.skydoves.balloon.Balloon.l(self);
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o1).U;
                    ((api.z6.IconForm$a) o2).g(i1);
                    o1 = api.com.skydoves.balloon.Balloon.l(self);
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o1).V;
                    ((api.z6.IconForm$a) o2).e(i1);
                    o1 = api.com.skydoves.balloon.Balloon.l(self);
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o1).X;
                    ((api.z6.IconForm$a) o2).d(i1);
                    o1 = api.com.skydoves.balloon.Balloon.l(self);
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o1).W;
                    ((api.z6.IconForm$a) o2).f(i1);
                    o1 = api.com.skydoves.balloon.Balloon.l(self);
                    o1 = ((api.com.skydoves.balloon.Balloon$b) o1).T;
                    ((api.z6.IconForm$a) o2).c(o1);
                    o1 = api.e7.Unit.a;
                    o1 = ((api.z6.IconForm$a) o2).a();
                    api.B6.TextViewExtension.b(o0, o1);
                case 3:
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o1).C0;
                    ((api.com.skydoves.balloon.vectortext.VectorTextView) o0).b(i1);
                    return;
            }
        }
    }

    /** e0()V */
    public static void e0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o0 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o0).f;
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    o1 = ((api.com.skydoves.balloon.Balloon$b) o1).R;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    api.B6.TextViewExtension.c(o0, o1);
                    block = 3; continue;
                case 2:
                    o1 = ((api.android.view.View) o0).getContext();
                    o2 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = api.z6.TextForm$a.$allocate();
                    ((api.z6.TextForm$a) o2).$init(o1);
                    o1 = api.com.skydoves.balloon.Balloon.l(self);
                    o1 = ((api.com.skydoves.balloon.Balloon$b) o1).J;
                    ((api.z6.TextForm$a) o2).b(o1);
                    o1 = api.com.skydoves.balloon.Balloon.l(self);
                    i1 = Float.floatToRawIntBits(((api.com.skydoves.balloon.Balloon$b) o1).N);
                    ((api.z6.TextForm$a) o2).f(Float.intBitsToFloat(i1));
                    o1 = api.com.skydoves.balloon.Balloon.l(self);
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o1).K;
                    ((api.z6.TextForm$a) o2).c(i1);
                    o1 = api.com.skydoves.balloon.Balloon.l(self);
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o1).L;
                    ((api.z6.TextForm$a) o2).e(i1);
                    o1 = api.com.skydoves.balloon.Balloon.l(self);
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o1).Q;
                    ((api.z6.TextForm$a) o2).d(i1);
                    o1 = api.com.skydoves.balloon.Balloon.l(self);
                    i1 = ((api.com.skydoves.balloon.Balloon$b) o1).O;
                    ((api.z6.TextForm$a) o2).g(i1);
                    o1 = api.com.skydoves.balloon.Balloon.l(self);
                    o1 = ((api.com.skydoves.balloon.Balloon$b) o1).P;
                    ((api.z6.TextForm$a) o2).h(o1);
                    o1 = api.com.skydoves.balloon.Balloon.l(self);
                    o1 = ((api.com.skydoves.balloon.Balloon$b) o1).M;
                    ((api.android.widget.TextView) o0).setMovementMethod(o1);
                    o1 = api.e7.Unit.a;
                    o1 = ((api.z6.TextForm$a) o2).a();
                    api.B6.TextViewExtension.c(o0, o1);
                case 3:
                    o1 = "this";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o1 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o1).d;
                    o2 = "binding.balloonCard";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    ((api.com.skydoves.balloon.Balloon) self).f0(o0, o1);
                    return;
            }
        }
    }

    /** f0(Landroidx/appcompat/widget/AppCompatTextView;Landroid/view/View;)V */
    public static void f0(Object self, Object textView, Object rootView) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = api.android.view.View$MeasureSpec.makeMeasureSpec(i0, i0);
                    o2 = ((api.android.view.View) textView).getContext();
                    o3 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o2 = api.B6.ContextExtension.b(o2);
                    i2 = ((api.android.graphics.Point) o2).y;
                    i0 = api.android.view.View$MeasureSpec.makeMeasureSpec(i2, i0);
                    ((api.android.view.View) textView).measure(i1, i0);
                    i0 = ((api.android.view.View) textView).getMeasuredWidth();
                    iA2 = ((api.com.skydoves.balloon.Balloon) self).Q(i0, rootView);
                    ((api.android.widget.TextView) textView).setMaxWidth(iA2);
                    rootView = ((api.android.widget.TextView) textView).getCompoundDrawablesRelative();
                    o0 = "compoundDrawablesRelative";
                    api.kotlin.jvm.internal.Intrinsics.f(rootView, o0);
                    iA2 = api.B6.DrawableExtension.c(rootView);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    rootView = ((api.android.widget.TextView) textView).getCompoundDrawablesRelative();
                    api.kotlin.jvm.internal.Intrinsics.f(rootView, o0);
                    iA2 = api.B6.DrawableExtension.b(rootView);
                    ((api.android.widget.TextView) textView).setMinHeight(iA2);
                    block = 4; continue;
                case 2:
                    rootView = ((api.android.widget.TextView) textView).getCompoundDrawables();
                    o0 = "compoundDrawables";
                    api.kotlin.jvm.internal.Intrinsics.f(rootView, o0);
                    iA2 = api.B6.DrawableExtension.c(rootView);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    rootView = ((api.android.widget.TextView) textView).getCompoundDrawables();
                    api.kotlin.jvm.internal.Intrinsics.f(rootView, o0);
                    iA2 = api.B6.DrawableExtension.b(rootView);
                    ((api.android.widget.TextView) textView).setMinHeight(iA2);
                case 4:
                    return;
            }
        }
    }

    /** g0(Lz6/l;)V */
    public static void g0(Object self, Object onBalloonClickListener) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.skydoves.balloon.Balloon) self).binding;
        o0 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o0).g;
        o1 = api.com.skydoves.balloon.Balloon$i.$allocate();
        ((api.com.skydoves.balloon.Balloon$i) o1).$init(self, onBalloonClickListener);
        ((api.android.view.View) o0).setOnClickListener(o1);
        return;
    }

    /** h0(Lz6/m;)V */
    public static void h0(Object self, Object onBalloonDismissListener) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.skydoves.balloon.Balloon) self).bodyWindow;
        o1 = api.com.skydoves.balloon.Balloon$j.$allocate();
        ((api.com.skydoves.balloon.Balloon$j) o1).$init(self, onBalloonDismissListener);
        ((api.android.widget.PopupWindow) o0).setOnDismissListener(o1);
        return;
    }

    /** i0(Lz6/n;)V */
    public static void i0(Object self, Object onBalloonOutsideTouchListener) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.skydoves.balloon.Balloon) self).bodyWindow;
        o1 = api.com.skydoves.balloon.Balloon$k.$allocate();
        ((api.com.skydoves.balloon.Balloon$k) o1).$init(self, onBalloonOutsideTouchListener);
        ((api.android.widget.PopupWindow) o0).setTouchInterceptor(o1);
        return;
    }

    /** j0(Lz6/o;)V */
    public static void j0(Object self, Object onBalloonOverlayClickListener) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.skydoves.balloon.Balloon) self).overlayBinding;
        o0 = ((api.A6.LayoutBalloonOverlayLibrarySkydovesBinding) o0).b();
        o1 = api.com.skydoves.balloon.Balloon$l.$allocate();
        ((api.com.skydoves.balloon.Balloon$l) o1).$init(self, onBalloonOverlayClickListener);
        ((api.android.view.View) o0).setOnClickListener(o1);
        return;
    }

    /** k0(Landroid/view/View$OnTouchListener;)V */
    public static void k0(Object self, Object onTouchListener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (onTouchListener == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).overlayWindow;
                    ((api.android.widget.PopupWindow) o0).setTouchInterceptor(onTouchListener);
                case 2:
                    return;
            }
        }
    }

    /** l0(Landroid/view/View$OnTouchListener;)V */
    public static void l0(Object self, Object onTouchListener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (onTouchListener == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).bodyWindow;
                    ((api.android.widget.PopupWindow) o0).setTouchInterceptor(onTouchListener);
                case 2:
                    return;
            }
        }
    }

    /** m0(Landroid/view/View;II)V */
    public static void m0(Object self, Object anchor, int xOff, int yOff) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "anchor";
                    api.kotlin.jvm.internal.Intrinsics.g(anchor, o0);
                    o0 = ((api.com.skydoves.balloon.Balloon) self).getBalloonState();
                    o1 = api.com.skydoves.balloon.Balloon$a.Shown;
                    if (o0 == o1) { block = 6; continue; }
                case 1:
                    i0 = api.com.skydoves.balloon.Balloon.n(self);
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    o0 = api.com.skydoves.balloon.Balloon.m(self);
                    i0 = api.B6.ContextExtension.c(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = api.com.skydoves.balloon.Balloon.k(self);
                    o0 = ((api.android.widget.PopupWindow) o0).getContentView();
                    o1 = "bodyWindow.contentView";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = ((api.android.view.View) o0).getParent();
                    if (o0 != null) { block = 6; continue; }
                case 4:
                    i0 = api.androidx.core.view.ViewCompat.isAttachedToWindow(anchor);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.com.skydoves.balloon.Balloon$m.$allocate();
                    o1 = o0;
                    o2 = self;
                    o3 = anchor;
                    o4 = self;
                    o5 = anchor;
                    i6 = xOff;
                    i7 = yOff;
                    ((api.com.skydoves.balloon.Balloon$m) o1).$init(o2, o3, o4, o5, i6, i7);
                    ((api.android.view.View) anchor).post(o0);
                    block = 8; continue;
                case 6:
                    anchor = api.com.skydoves.balloon.Balloon.l(self);
                    iA1 = ((api.com.skydoves.balloon.Balloon$b) anchor).l0;
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.skydoves.balloon.Balloon) self).D();
                case 8:
                    return;
            }
        }
    }

    /** o0(Landroid/view/View;)V */
    public static void o0(Object self, Object anchor) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i0 = ((api.com.skydoves.balloon.Balloon$b) o0).d0;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).overlayBinding;
                    o0 = ((api.A6.LayoutBalloonOverlayLibrarySkydovesBinding) o0).b;
                    ((api.com.skydoves.balloon.overlay.BalloonAnchorOverlayView) o0).setAnchorView(anchor);
                    o0 = ((api.com.skydoves.balloon.Balloon) self).overlayWindow;
                    i1 = 17;
                    i2 = 0;
                    o2 = null;
                    ((api.android.widget.PopupWindow) o0).showAtLocation(anchor, i1, i2, i2);
                case 2:
                    return;
            }
        }
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        ((api.com.skydoves.balloon.Balloon) self).destroyed = i0;
        o0 = ((api.com.skydoves.balloon.Balloon) self).overlayWindow;
        ((api.android.widget.PopupWindow) o0).dismiss();
        o0 = ((api.com.skydoves.balloon.Balloon) self).bodyWindow;
        ((api.android.widget.PopupWindow) o0).dismiss();
        return;
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    i0 = ((api.com.skydoves.balloon.Balloon$b) o0).o0;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.skydoves.balloon.Balloon) self).D();
                case 2:
                    return;
            }
        }
    }

    /** p0()V */
    public static void p0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.skydoves.balloon.Balloon) self).binding;
        o0 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o0).b;
        o1 = api.com.skydoves.balloon.Balloon$n.$allocate();
        ((api.com.skydoves.balloon.Balloon$n) o1).$init(self);
        ((api.android.view.View) o0).post(o1);
        return;
    }

    /** q0()V */
    public static void q0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).binding;
                    o0 = ((api.A6.LayoutBalloonLibrarySkydovesBinding) o0).b;
                    o1 = ((api.android.view.View) o0).getAnimation();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.animation.Animation) o1).cancel();
                    ((api.android.view.animation.Animation) o1).reset();
                case 2:
                    ((api.android.view.View) o0).clearAnimation();
                    return;
            }
        }
    }

    /** r0(Landroid/view/ViewGroup;)V */
    public static void r0(Object self, Object parent) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) parent).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 7; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) parent).getChildAt(i1);
                    o3 = "getChildAt(index)";
                    api.kotlin.jvm.internal.Intrinsics.c(o2, o3);
                    i3 = (o2 instanceof api.androidx.appcompat.widget.AppCompatTextView ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.androidx.appcompat.widget.AppCompatTextView.class);
                    ((api.com.skydoves.balloon.Balloon) self).f0(o2, parent);
                    block = 6; continue;
                case 4:
                    i3 = (o2 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup.class);
                    ((api.com.skydoves.balloon.Balloon) self).r0(o2);
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    return;
            }
        }
    }

    /** x(Landroidx/appcompat/widget/AppCompatImageView;FF)Landroid/graphics/Bitmap; */
    public static Object x(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o13 = null, o14 = null, o15 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = ((api.com.skydoves.balloon.Balloon) o0).builder;
                    i2 = ((api.com.skydoves.balloon.Balloon$b) o2).G;
                    o3 = api.android.graphics.PorterDuff$Mode.SRC_IN;
                    ((api.android.widget.ImageView) o1).setColorFilter(i2, o3);
                    o2 = ((api.android.widget.ImageView) arg1).getDrawable();
                    o4 = "imageView.drawable";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o4);
                    o5 = ((api.android.widget.ImageView) arg1).getDrawable();
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o4);
                    i5 = ((api.android.graphics.drawable.Drawable) o5).getIntrinsicWidth();
                    o6 = ((api.android.widget.ImageView) arg1).getDrawable();
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o4);
                    i4 = ((api.android.graphics.drawable.Drawable) o6).getIntrinsicHeight();
                    o2 = ((api.com.skydoves.balloon.Balloon) o0).F(o2, i5, i4);
                    i4 = bits2;
                    i5 = bits3;
                case 1:
                    try {
                        o4 = ((api.com.skydoves.balloon.Balloon) o0).M(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 2:
                    o5 = ((api.e7.Tuples$n) o4).c();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i11 = ((api.java.lang.Number) o5).intValue();
                    o4 = ((api.e7.Tuples$n) o4).d();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    i12 = ((api.java.lang.Number) o4).intValue();
                    i4 = ((api.android.graphics.Bitmap) o2).getWidth();
                    i5 = ((api.android.graphics.Bitmap) o2).getHeight();
                    o6 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    o4 = api.android.graphics.Bitmap.createBitmap(i4, i5, o6);
                    o5 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) o5).$init(o4);
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    ((api.android.graphics.Canvas) o5).drawBitmap(o2, Float.intBitsToFloat(i7), Float.intBitsToFloat(i7), o6);
                    o14 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) o14).$init();
                    o6 = ((api.com.skydoves.balloon.Balloon) o0).builder;
                    o6 = ((api.com.skydoves.balloon.Balloon$b) o6).x;
                    o7 = api.z6.e.b;
                    i6 = ((api.java.lang.Enum) o6).ordinal();
                    i6 = ((int[]) o7)[i6];
                    i7 = 1;
                    i8 = 2;
                    if (i6 == i7) { block = 9; continue; }
                case 3:
                    if (i6 == i8) { block = 9; continue; }
                case 4:
                    i7 = 3;
                    if (i6 == i7) { block = 8; continue; }
                case 5:
                    i7 = 4;
                    if (i6 != i7) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o1).$init();
                    throw (Throwable) o1;
                case 8:
                    o15 = api.android.graphics.LinearGradient.$allocate();
                    i6 = ((api.android.graphics.Bitmap) o2).getWidth();
                    i6 = Float.floatToRawIntBits((float) i6);
                    i7 = Float.floatToRawIntBits((float) i8);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i7));
                    o7 = ((api.com.skydoves.balloon.Balloon) o0).builder;
                    i7 = ((api.com.skydoves.balloon.Balloon$b) o7).s;
                    i7 = i7 / i8;
                    i7 = Float.floatToRawIntBits((float) i7);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i6));
                    i10 = 0;
                    o10 = null;
                    o13 = api.android.graphics.Shader$TileMode.CLAMP;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o6 = o15;
                    ((api.android.graphics.LinearGradient) o6).$init(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), i11, i12, o13);
                    block = 10; continue;
                case 9:
                    o15 = api.android.graphics.LinearGradient.$allocate();
                    i6 = ((api.android.graphics.Bitmap) o2).getWidth();
                    i6 = Float.floatToRawIntBits((float) i6);
                    i7 = Float.floatToRawIntBits((float) i8);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i7));
                    o7 = ((api.com.skydoves.balloon.Balloon) o0).builder;
                    i7 = ((api.com.skydoves.balloon.Balloon$b) o7).s;
                    i7 = i7 / i8;
                    i7 = Float.floatToRawIntBits((float) i7);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i7));
                    i6 = ((api.android.graphics.Bitmap) o2).getWidth();
                    i9 = Float.floatToRawIntBits((float) i6);
                    i10 = 0;
                    o10 = null;
                    o13 = api.android.graphics.Shader$TileMode.CLAMP;
                    i8 = 0;
                    o8 = null;
                    o6 = o15;
                    ((api.android.graphics.LinearGradient) o6).$init(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), i11, i12, o13);
                case 10:
                    ((api.android.graphics.Paint) o14).setShader(o15);
                    o6 = api.android.graphics.PorterDuffXfermode.$allocate();
                    ((api.android.graphics.PorterDuffXfermode) o6).$init(o3);
                    ((api.android.graphics.Paint) o14).setXfermode(o6);
                    i6 = ((api.android.graphics.Bitmap) o2).getWidth();
                    i8 = Float.floatToRawIntBits((float) i6);
                    i2 = ((api.android.graphics.Bitmap) o2).getHeight();
                    i9 = Float.floatToRawIntBits((float) i2);
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o10 = o14;
                    ((api.android.graphics.Canvas) o5).drawRect(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), o10);
                    i2 = 0;
                    o2 = null;
                    ((api.android.widget.ImageView) o1).setColorFilter(i2, o3);
                    o1 = "updatedBitmap";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o1);
                    return o4;
                case 11:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = "Arrow attached outside balloon. Could not get a matching color.";
                    ((api.java.lang.IllegalArgumentException) o1).$init(o2);
                    throw (Throwable) o1;
            }
        }
    }

    /** y(Landroid/view/View;)V */
    public static void y(Object self, Object anchor) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    o0 = ((api.com.skydoves.balloon.Balloon$b) o0).w;
                    o1 = api.z6.ArrowOrientationRules.ALIGN_FIXED;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.android.view.View) anchor).getGlobalVisibleRect(o0);
                    iA1 = 0;
                    anchor = null;
                    anchor = new int[] {iA1, iA1};
                    o1 = ((api.com.skydoves.balloon.Balloon) self).bodyWindow;
                    o1 = ((api.android.widget.PopupWindow) o1).getContentView();
                    ((api.android.view.View) o1).getLocationOnScreen(anchor);
                    o1 = ((api.com.skydoves.balloon.Balloon) self).builder;
                    o2 = ((api.com.skydoves.balloon.Balloon$b) o1).x;
                    o3 = api.z6.ArrowOrientation.TOP;
                    i4 = 1;
                    if (o2 != o3) { block = 5; continue; }
                case 3:
                    i5 = ((int[]) anchor)[i4];
                    i6 = ((api.android.graphics.Rect) o0).bottom;
                    if (i5 >= i6) { block = 5; continue; }
                case 4:
                    anchor = api.z6.ArrowOrientation.BOTTOM;
                    ((api.com.skydoves.balloon.Balloon$b) o1).b(anchor);
                    block = 8; continue;
                case 5:
                    o5 = api.z6.ArrowOrientation.BOTTOM;
                    if (o2 != o5) { block = 8; continue; }
                case 6:
                    iA1 = ((int[]) anchor)[i4];
                    i0 = ((api.android.graphics.Rect) o0).top;
                    if (iA1 <= i0) { block = 8; continue; }
                case 7:
                    ((api.com.skydoves.balloon.Balloon$b) o1).b(o3);
                case 8:
                    ((api.com.skydoves.balloon.Balloon) self).W();
                    return;
            }
        }
    }

    /** z(Landroid/view/ViewGroup;)V */
    public static void z(Object self, Object parent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) parent).setFitsSystemWindows(i0);
                    i1 = ((api.android.view.ViewGroup) parent).getChildCount();
                    o1 = api.z7.l.q(i0, i1);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.f7.PrimitiveIterators$I.class);
                    i3 = ((api.f7.PrimitiveIterators$I) o3).nextInt();
                    o3 = ((api.android.view.ViewGroup) parent).getChildAt(i3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 3:
                    parent = ((api.java.lang.Iterable) o2).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) parent).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) parent).next();
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    o2 = "child";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    ((api.android.view.View) o1).setFitsSystemWindows(i0);
                    i2 = (o1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                    ((api.com.skydoves.balloon.Balloon) self).z(o1);
                    block = 4; continue;
                case 7:
                    return;
            }
        }
    }
}

package lowered.com.airbnb.lottie;

/** LottieAnimationView.java (com.airbnb.lottie.LottieAnimationView) */
public final class LottieAnimationView {
    public static final String v = "LottieAnimationView";
    /** Lcom/airbnb/lottie/F; */
    public static Object w;
    /** Lcom/airbnb/lottie/F; */
    public Object e;
    /** Lcom/airbnb/lottie/F; */
    public Object i;
    /** Lcom/airbnb/lottie/F; */
    public Object j;
    public int k;
    /** Lcom/airbnb/lottie/D; */
    public Object l;
    public String m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    /** Ljava/util/Set; */
    public Object r;
    /** Ljava/util/Set; */
    public Object s;
    /** Lcom/airbnb/lottie/L; */
    public Object t;
    /** Lcom/airbnb/lottie/h; */
    public Object u;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.airbnb.lottie.e.$allocate();
        ((api.com.airbnb.lottie.e) o0).$init();
        api.com.airbnb.lottie.LottieAnimationView.w = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.androidx.appcompat.widget.AppCompatImageView) self).$init(arg1, arg2);
        arg1 = api.com.airbnb.lottie.g.$allocate();
        ((api.com.airbnb.lottie.g) arg1).$init(self);
        ((api.com.airbnb.lottie.LottieAnimationView) self).e = arg1;
        arg1 = api.com.airbnb.lottie.LottieAnimationView$a.$allocate();
        ((api.com.airbnb.lottie.LottieAnimationView$a) arg1).$init(self);
        ((api.com.airbnb.lottie.LottieAnimationView) self).i = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.airbnb.lottie.LottieAnimationView) self).k = iA1;
        o0 = api.com.airbnb.lottie.LottieDrawable.$allocate();
        ((api.com.airbnb.lottie.LottieDrawable) o0).$init();
        ((api.com.airbnb.lottie.LottieAnimationView) self).l = o0;
        ((api.com.airbnb.lottie.LottieAnimationView) self).o = iA1;
        ((api.com.airbnb.lottie.LottieAnimationView) self).p = iA1;
        iA1 = 1;
        ((api.com.airbnb.lottie.LottieAnimationView) self).q = iA1;
        arg1 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) arg1).$init();
        ((api.com.airbnb.lottie.LottieAnimationView) self).r = arg1;
        arg1 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) arg1).$init();
        ((api.com.airbnb.lottie.LottieAnimationView) self).s = arg1;
        iA1 = api.com.airbnb.lottie.N.a;
        ((api.com.airbnb.lottie.LottieAnimationView) self).o(arg2, iA1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.androidx.appcompat.widget.AppCompatImageView) self).$init(arg1, arg2, arg3);
        arg1 = api.com.airbnb.lottie.g.$allocate();
        ((api.com.airbnb.lottie.g) arg1).$init(self);
        ((api.com.airbnb.lottie.LottieAnimationView) self).e = arg1;
        arg1 = api.com.airbnb.lottie.LottieAnimationView$a.$allocate();
        ((api.com.airbnb.lottie.LottieAnimationView$a) arg1).$init(self);
        ((api.com.airbnb.lottie.LottieAnimationView) self).i = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.airbnb.lottie.LottieAnimationView) self).k = iA1;
        o0 = api.com.airbnb.lottie.LottieDrawable.$allocate();
        ((api.com.airbnb.lottie.LottieDrawable) o0).$init();
        ((api.com.airbnb.lottie.LottieAnimationView) self).l = o0;
        ((api.com.airbnb.lottie.LottieAnimationView) self).o = iA1;
        ((api.com.airbnb.lottie.LottieAnimationView) self).p = iA1;
        iA1 = 1;
        ((api.com.airbnb.lottie.LottieAnimationView) self).q = iA1;
        arg1 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) arg1).$init();
        ((api.com.airbnb.lottie.LottieAnimationView) self).r = arg1;
        arg1 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) arg1).$init();
        ((api.com.airbnb.lottie.LottieAnimationView) self).s = arg1;
        ((api.com.airbnb.lottie.LottieAnimationView) self).o(arg2, arg3);
        return;
    }

    /** a(Lcom/airbnb/lottie/LottieAnimationView;Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.airbnb.lottie.LottieAnimationView) arg1).q(arg2);
        return arg1;
    }

    /** b(Ljava/lang/Throwable;)V */
    public static void b(Object arg1) throws Throwable {
        api.com.airbnb.lottie.LottieAnimationView.s(arg1);
        return;
    }

    /** c(Lcom/airbnb/lottie/LottieAnimationView;I)Lcom/airbnb/lottie/J; */
    public static Object c(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.com.airbnb.lottie.LottieAnimationView) arg1).r(arg2);
        return arg1;
    }

    /** d(Lcom/airbnb/lottie/LottieAnimationView;)I */
    public static int d(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.airbnb.lottie.LottieAnimationView) arg1).k;
        return iA0;
    }

    /** e(Lcom/airbnb/lottie/LottieAnimationView;)Lcom/airbnb/lottie/F; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.com.airbnb.lottie.LottieAnimationView) arg1).j;
        return arg1;
    }

    /** f()Lcom/airbnb/lottie/F; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.com.airbnb.lottie.LottieAnimationView.w;
        return o0;
    }

    /** s(Ljava/lang/Throwable;)V */
    public static void s(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.Y5.Utils.k(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "Unable to load composition.";
                    api.Y5.Logger.d(o0, arg1);
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Unable to parse composition";
                    ((api.java.lang.IllegalStateException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** setCompositionTask(Lcom/airbnb/lottie/L;)V */
    public static void setCompositionTask(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).r;
        o1 = api.com.airbnb.lottie.LottieAnimationView$b.SET_ANIMATION;
        ((api.java.util.Set) o0).add(o1);
        ((api.com.airbnb.lottie.LottieAnimationView) self).k();
        ((api.com.airbnb.lottie.LottieAnimationView) self).j();
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).e;
        arg1 = ((api.com.airbnb.lottie.LottieTask) arg1).d(o0);
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).i;
        arg1 = ((api.com.airbnb.lottie.LottieTask) arg1).c(o0);
        ((api.com.airbnb.lottie.LottieAnimationView) self).t = arg1;
        return;
    }

    /** A(II)V */
    public static void A(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).I0(arg1, arg2);
        return;
    }

    /** g(Landroid/animation/Animator$AnimatorListener;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).p(arg1);
        return;
    }

    /** getClipToCompositionBounds()Z */
    public static int getClipToCompositionBounds(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        i0 = ((api.com.airbnb.lottie.LottieDrawable) o0).F();
        return i0;
    }

    /** getComposition()Lcom/airbnb/lottie/h; */
    public static Object getComposition(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).u;
        return o0;
    }

    /** getDuration()J */
    public static long getDuration(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).u;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieComposition) o0).d());
                    l0 = (long) Float.intBitsToFloat(i0);
                    block = 3; continue;
                case 2:
                    l0 = 0L;
                case 3:
                    return l0;
            }
        }
    }

    /** getFrame()I */
    public static int getFrame(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        i0 = ((api.com.airbnb.lottie.LottieDrawable) o0).J();
        return i0;
    }

    /** getImageAssetsFolder()Ljava/lang/String; */
    public static Object getImageAssetsFolder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        o0 = ((api.com.airbnb.lottie.LottieDrawable) o0).L();
        return o0;
    }

    /** getMaintainOriginalImageBounds()Z */
    public static int getMaintainOriginalImageBounds(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        i0 = ((api.com.airbnb.lottie.LottieDrawable) o0).N();
        return i0;
    }

    /** getMaxFrame()F */
    public static float getMaxFrame(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieDrawable) o0).O());
        return Float.intBitsToFloat(i0);
    }

    /** getMinFrame()F */
    public static float getMinFrame(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieDrawable) o0).P());
        return Float.intBitsToFloat(i0);
    }

    /** getPerformanceTracker()Lcom/airbnb/lottie/M; */
    public static Object getPerformanceTracker(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        o0 = ((api.com.airbnb.lottie.LottieDrawable) o0).Q();
        return o0;
    }

    /** getProgress()F */
    public static float getProgress(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieDrawable) o0).R());
        return Float.intBitsToFloat(i0);
    }

    /** getRenderMode()Lcom/airbnb/lottie/P; */
    public static Object getRenderMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        o0 = ((api.com.airbnb.lottie.LottieDrawable) o0).S();
        return o0;
    }

    /** getRepeatCount()I */
    public static int getRepeatCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        i0 = ((api.com.airbnb.lottie.LottieDrawable) o0).T();
        return i0;
    }

    /** getRepeatMode()I */
    public static int getRepeatMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        i0 = ((api.com.airbnb.lottie.LottieDrawable) o0).U();
        return i0;
    }

    /** getSpeed()F */
    public static float getSpeed(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieDrawable) o0).V());
        return Float.intBitsToFloat(i0);
    }

    /** h(LR5/e;Ljava/lang/Object;LZ5/c;)V */
    public static void h(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).q(arg1, arg2, arg3);
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).r;
        o1 = api.com.airbnb.lottie.LottieAnimationView$b.PLAY_OPTION;
        ((api.java.util.Set) o0).add(o1);
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).t();
        return;
    }

    /** invalidate()V */
    public static void invalidate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$invalidate();
                    o0 = ((api.android.widget.ImageView) self).getDrawable();
                    i1 = (o0 instanceof api.com.airbnb.lottie.LottieDrawable ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.airbnb.lottie.LottieDrawable.class);
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) o0).S();
                    o1 = api.com.airbnb.lottie.RenderMode.SOFTWARE;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
                    ((api.com.airbnb.lottie.LottieDrawable) o0).invalidateSelf();
                case 3:
                    return;
            }
        }
    }

    /** invalidateDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void invalidateDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.widget.ImageView) self).getDrawable();
                    o1 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$invalidateDrawable(o1);
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) self).$parent$invalidateDrawable(arg1);
                case 3:
                    return;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).t;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.airbnb.lottie.LottieAnimationView) self).e;
                    ((api.com.airbnb.lottie.LottieTask) o0).j(o1);
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).t;
                    o1 = ((api.com.airbnb.lottie.LottieAnimationView) self).i;
                    ((api.com.airbnb.lottie.LottieTask) o0).i(o1);
                case 2:
                    return;
            }
        }
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.airbnb.lottie.LottieAnimationView) self).u = o0;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).u();
        return;
    }

    /** l(Z)V */
    public static void l(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).z(arg1);
        return;
    }

    /** m(Ljava/lang/String;)Lcom/airbnb/lottie/L; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).isInEditMode();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.airbnb.lottie.LottieTask.$allocate();
                    o1 = api.com.airbnb.lottie.d.$allocate();
                    ((api.com.airbnb.lottie.d) o1).$init(self, arg1);
                    iA1 = 1;
                    ((api.com.airbnb.lottie.LottieTask) o0).$init(o1, iA1);
                    return o0;
                case 2:
                    i0 = ((api.com.airbnb.lottie.LottieAnimationView) self).q;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.android.view.View) self).getContext();
                    arg1 = api.com.airbnb.lottie.LottieCompositionFactory.j(o0, arg1);
                    block = 5; continue;
                case 4:
                    o0 = ((api.android.view.View) self).getContext();
                    i1 = 0;
                    o1 = null;
                    arg1 = api.com.airbnb.lottie.LottieCompositionFactory.k(o0, arg1, o1);
                case 5:
                    return arg1;
            }
        }
    }

    /** n(I)Lcom/airbnb/lottie/L; */
    public static Object n(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).isInEditMode();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.airbnb.lottie.LottieTask.$allocate();
                    o1 = api.com.airbnb.lottie.f.$allocate();
                    ((api.com.airbnb.lottie.f) o1).$init(self, arg1);
                    arg1 = 1;
                    ((api.com.airbnb.lottie.LottieTask) o0).$init(o1, arg1);
                    return o0;
                case 2:
                    i0 = ((api.com.airbnb.lottie.LottieAnimationView) self).q;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.android.view.View) self).getContext();
                    oA1 = api.com.airbnb.lottie.LottieCompositionFactory.t(o0, arg1);
                    block = 5; continue;
                case 4:
                    o0 = ((api.android.view.View) self).getContext();
                    i1 = 0;
                    o1 = null;
                    oA1 = api.com.airbnb.lottie.LottieCompositionFactory.u(o0, arg1, o1);
                case 5:
                    return oA1;
            }
        }
    }

    /** o(Landroid/util/AttributeSet;I)V */
    public static void o(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = api.com.airbnb.lottie.O.C;
                    i2 = 0;
                    o2 = null;
                    arg1 = ((api.android.content.Context) o0).obtainStyledAttributes(arg1, o1, arg2, i2);
                    arg2 = api.com.airbnb.lottie.O.E;
                    i0 = 1;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getBoolean(arg2, i0);
                    ((api.com.airbnb.lottie.LottieAnimationView) self).q = arg2;
                    arg2 = api.com.airbnb.lottie.O.O;
                    arg2 = ((api.android.content.res.TypedArray) arg1).hasValue(arg2);
                    i1 = api.com.airbnb.lottie.O.J;
                    i1 = ((api.android.content.res.TypedArray) arg1).hasValue(i1);
                    i3 = api.com.airbnb.lottie.O.T;
                    i3 = ((api.android.content.res.TypedArray) arg1).hasValue(i3);
                    if (arg2 == 0) { block = 4; continue; }
                case 1:
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 4:
                    if (arg2 == 0) { block = 7; continue; }
                case 5:
                    arg2 = api.com.airbnb.lottie.O.O;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getResourceId(arg2, i2);
                    if (arg2 == 0) { block = 13; continue; }
                case 6:
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setAnimation(arg2);
                    block = 13; continue;
                case 7:
                    if (i1 == 0) { block = 10; continue; }
                case 8:
                    arg2 = api.com.airbnb.lottie.O.J;
                    oA2 = ((api.android.content.res.TypedArray) arg1).getString(arg2);
                    if (oA2 == null) { block = 13; continue; }
                case 9:
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setAnimation(oA2);
                    block = 13; continue;
                case 10:
                    if (i3 == 0) { block = 13; continue; }
                case 11:
                    arg2 = api.com.airbnb.lottie.O.T;
                    oA2 = ((api.android.content.res.TypedArray) arg1).getString(arg2);
                    if (oA2 == null) { block = 13; continue; }
                case 12:
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setAnimationFromUrl(oA2);
                case 13:
                    arg2 = api.com.airbnb.lottie.O.I;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getResourceId(arg2, i2);
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setFallbackResource(arg2);
                    arg2 = api.com.airbnb.lottie.O.D;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getBoolean(arg2, i2);
                    if (arg2 == 0) { block = 15; continue; }
                case 14:
                    ((api.com.airbnb.lottie.LottieAnimationView) self).p = i0;
                case 15:
                    arg2 = api.com.airbnb.lottie.O.M;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getBoolean(arg2, i2);
                    i1 = -1;
                    if (arg2 == 0) { block = 17; continue; }
                case 16:
                    oA2 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
                    ((api.com.airbnb.lottie.LottieDrawable) oA2).R0(i1);
                case 17:
                    arg2 = api.com.airbnb.lottie.O.R;
                    arg2 = ((api.android.content.res.TypedArray) arg1).hasValue(arg2);
                    if (arg2 == 0) { block = 19; continue; }
                case 18:
                    arg2 = api.com.airbnb.lottie.O.R;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getInt(arg2, i0);
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setRepeatMode(arg2);
                case 19:
                    arg2 = api.com.airbnb.lottie.O.Q;
                    arg2 = ((api.android.content.res.TypedArray) arg1).hasValue(arg2);
                    if (arg2 == 0) { block = 21; continue; }
                case 20:
                    arg2 = api.com.airbnb.lottie.O.Q;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getInt(arg2, i1);
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setRepeatCount(arg2);
                case 21:
                    arg2 = api.com.airbnb.lottie.O.S;
                    arg2 = ((api.android.content.res.TypedArray) arg1).hasValue(arg2);
                    if (arg2 == 0) { block = 23; continue; }
                case 22:
                    arg2 = api.com.airbnb.lottie.O.S;
                    i3 = 0x3f800000;
                    arg2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(arg2, Float.intBitsToFloat(i3)));
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setSpeed(Float.intBitsToFloat(arg2));
                case 23:
                    arg2 = api.com.airbnb.lottie.O.F;
                    arg2 = ((api.android.content.res.TypedArray) arg1).hasValue(arg2);
                    if (arg2 == 0) { block = 25; continue; }
                case 24:
                    arg2 = api.com.airbnb.lottie.O.F;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getBoolean(arg2, i0);
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setClipToCompositionBounds(arg2);
                case 25:
                    arg2 = api.com.airbnb.lottie.O.L;
                    oA2 = ((api.android.content.res.TypedArray) arg1).getString(arg2);
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setImageAssetsFolder(oA2);
                    arg2 = api.com.airbnb.lottie.O.N;
                    i3 = 0;
                    o3 = null;
                    arg2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(arg2, Float.intBitsToFloat(i3)));
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setProgress(Float.intBitsToFloat(arg2));
                    arg2 = api.com.airbnb.lottie.O.H;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getBoolean(arg2, i2);
                    ((api.com.airbnb.lottie.LottieAnimationView) self).l(arg2);
                    arg2 = api.com.airbnb.lottie.O.G;
                    arg2 = ((api.android.content.res.TypedArray) arg1).hasValue(arg2);
                    if (arg2 == 0) { block = 27; continue; }
                case 26:
                    arg2 = api.com.airbnb.lottie.O.G;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getResourceId(arg2, i1);
                    o1 = ((api.android.view.View) self).getContext();
                    oA2 = api.androidx.appcompat.content.res.AppCompatResources.getColorStateList(o1, arg2);
                    o1 = api.com.airbnb.lottie.SimpleColorFilter.$allocate();
                    arg2 = ((api.android.content.res.ColorStateList) oA2).getDefaultColor();
                    ((api.com.airbnb.lottie.SimpleColorFilter) o1).$init(arg2);
                    oA2 = api.R5.KeyPath.$allocate();
                    o4 = "**";
                    o4 = new api.java.lang.String[] {(api.java.lang.String) o4};
                    ((api.R5.KeyPath) oA2).$init(o4);
                    o4 = api.Z5.LottieValueCallback.$allocate();
                    ((api.Z5.LottieValueCallback) o4).$init(o1);
                    o1 = api.com.airbnb.lottie.LottieProperty.K;
                    ((api.com.airbnb.lottie.LottieAnimationView) self).h(oA2, o1, o4);
                case 27:
                    arg2 = api.com.airbnb.lottie.O.P;
                    arg2 = ((api.android.content.res.TypedArray) arg1).hasValue(arg2);
                    if (arg2 == 0) { block = 31; continue; }
                case 28:
                    arg2 = api.com.airbnb.lottie.O.P;
                    o1 = api.com.airbnb.lottie.RenderMode.AUTOMATIC;
                    i4 = ((api.java.lang.Enum) o1).ordinal();
                    arg2 = ((api.android.content.res.TypedArray) arg1).getInt(arg2, i4);
                    o4 = api.com.airbnb.lottie.RenderMode.values();
                    i4 = java.lang.reflect.Array.getLength(o4);
                    if (arg2 < i4) { block = 30; continue; }
                case 29:
                    arg2 = ((api.java.lang.Enum) o1).ordinal();
                case 30:
                    o1 = api.com.airbnb.lottie.RenderMode.values();
                    oA2 = ((Object[]) o1)[arg2];
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setRenderMode(oA2);
                case 31:
                    arg2 = api.com.airbnb.lottie.O.K;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getBoolean(arg2, i2);
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setIgnoreDisabledSystemAnimations(arg2);
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    arg1 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
                    oA2 = ((api.android.view.View) self).getContext();
                    arg2 = Float.floatToRawIntBits(api.Y5.Utils.f(oA2));
                    arg2 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg2), Float.intBitsToFloat(i3));
                    if (arg2 == 0) { block = 33; continue; }
                case 32:
                    i2 = i0;
                case 33:
                    oA2 = api.java.lang.Boolean.valueOf(i2);
                    ((api.com.airbnb.lottie.LottieDrawable) arg1).V0(oA2);
                    return;
            }
        }
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onAttachedToWindow();
                    i0 = ((api.android.view.View) self).isInEditMode();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.airbnb.lottie.LottieAnimationView) self).p;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
                    ((api.com.airbnb.lottie.LottieDrawable) o0).q0();
                case 3:
                    return;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.airbnb.lottie.LottieAnimationView$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.airbnb.lottie.LottieAnimationView$SavedState.class);
                    o0 = ((api.android.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(o0);
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView$SavedState) arg1).e;
                    ((api.com.airbnb.lottie.LottieAnimationView) self).m = o0;
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).r;
                    o1 = api.com.airbnb.lottie.LottieAnimationView$b.SET_ANIMATION;
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).m;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).m;
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setAnimation(o0);
                case 5:
                    i0 = ((api.com.airbnb.lottie.LottieAnimationView$SavedState) arg1).i;
                    ((api.com.airbnb.lottie.LottieAnimationView) self).n = i0;
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).r;
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    if (i0 != 0) { block = 8; continue; }
                case 6:
                    i0 = ((api.com.airbnb.lottie.LottieAnimationView) self).n;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setAnimation(i0);
                case 8:
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).r;
                    o1 = api.com.airbnb.lottie.LottieAnimationView$b.SET_PROGRESS;
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieAnimationView$SavedState) arg1).j);
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setProgress(Float.intBitsToFloat(i0));
                case 10:
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).r;
                    o1 = api.com.airbnb.lottie.LottieAnimationView$b.PLAY_OPTION;
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    if (i0 != 0) { block = 13; continue; }
                case 11:
                    i0 = ((api.com.airbnb.lottie.LottieAnimationView$SavedState) arg1).k;
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    ((api.com.airbnb.lottie.LottieAnimationView) self).u();
                case 13:
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).r;
                    o1 = api.com.airbnb.lottie.LottieAnimationView$b.SET_IMAGE_ASSETS;
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView$SavedState) arg1).l;
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setImageAssetsFolder(o0);
                case 15:
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).r;
                    o1 = api.com.airbnb.lottie.LottieAnimationView$b.SET_REPEAT_MODE;
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    i0 = ((api.com.airbnb.lottie.LottieAnimationView$SavedState) arg1).m;
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setRepeatMode(i0);
                case 17:
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).r;
                    o1 = api.com.airbnb.lottie.LottieAnimationView$b.SET_REPEAT_COUNT;
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    iA1 = ((api.com.airbnb.lottie.LottieAnimationView$SavedState) arg1).n;
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setRepeatCount(iA1);
                case 19:
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.android.view.View) self).$parent$onSaveInstanceState();
        o1 = api.com.airbnb.lottie.LottieAnimationView$SavedState.$allocate();
        ((api.com.airbnb.lottie.LottieAnimationView$SavedState) o1).$init(o0);
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).m;
        ((api.com.airbnb.lottie.LottieAnimationView$SavedState) o1).e = o0;
        i0 = ((api.com.airbnb.lottie.LottieAnimationView) self).n;
        ((api.com.airbnb.lottie.LottieAnimationView$SavedState) o1).i = i0;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieDrawable) o0).R());
        ((api.com.airbnb.lottie.LottieAnimationView$SavedState) o1).j = Float.intBitsToFloat(i0);
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        i0 = ((api.com.airbnb.lottie.LottieDrawable) o0).a0();
        ((api.com.airbnb.lottie.LottieAnimationView$SavedState) o1).k = i0;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        o0 = ((api.com.airbnb.lottie.LottieDrawable) o0).L();
        ((api.com.airbnb.lottie.LottieAnimationView$SavedState) o1).l = o0;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        i0 = ((api.com.airbnb.lottie.LottieDrawable) o0).U();
        ((api.com.airbnb.lottie.LottieAnimationView$SavedState) o1).m = i0;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        i0 = ((api.com.airbnb.lottie.LottieDrawable) o0).T();
        ((api.com.airbnb.lottie.LottieAnimationView$SavedState) o1).n = i0;
        return o1;
    }

    /** p()Z */
    public static int p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        i0 = ((api.com.airbnb.lottie.LottieDrawable) o0).Z();
        return i0;
    }

    /** q(Ljava/lang/String;)Lcom/airbnb/lottie/J; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.airbnb.lottie.LottieAnimationView) self).q;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    arg1 = api.com.airbnb.lottie.LottieCompositionFactory.l(o0, arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.android.view.View) self).getContext();
                    i1 = 0;
                    o1 = null;
                    arg1 = api.com.airbnb.lottie.LottieCompositionFactory.m(o0, arg1, o1);
                case 3:
                    return arg1;
            }
        }
    }

    /** r(I)Lcom/airbnb/lottie/J; */
    public static Object r(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.airbnb.lottie.LottieAnimationView) self).q;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    oA1 = api.com.airbnb.lottie.LottieCompositionFactory.v(o0, arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.android.view.View) self).getContext();
                    i1 = 0;
                    o1 = null;
                    oA1 = api.com.airbnb.lottie.LottieCompositionFactory.w(o0, arg1, o1);
                case 3:
                    return oA1;
            }
        }
    }

    /** setAnimation(I)V */
    public static void setAnimation(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        ((api.com.airbnb.lottie.LottieAnimationView) self).n = arg1;
        i0 = 0;
        o0 = null;
        ((api.com.airbnb.lottie.LottieAnimationView) self).m = o0;
        oA1 = ((api.com.airbnb.lottie.LottieAnimationView) self).n(arg1);
        ((api.com.airbnb.lottie.LottieAnimationView) self).setCompositionTask(oA1);
        return;
    }

    /** setAnimation(Ljava/lang/String;)V */
    public static void setAnimation$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.airbnb.lottie.LottieAnimationView) self).m = arg1;
        i0 = 0;
        o0 = null;
        ((api.com.airbnb.lottie.LottieAnimationView) self).n = i0;
        arg1 = ((api.com.airbnb.lottie.LottieAnimationView) self).m(arg1);
        ((api.com.airbnb.lottie.LottieAnimationView) self).setCompositionTask(arg1);
        return;
    }

    /** setAnimationFromJson(Ljava/lang/String;)V */
    public static void setAnimationFromJson(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.airbnb.lottie.LottieAnimationView) self).y(arg1, o0);
        return;
    }

    /** setAnimationFromUrl(Ljava/lang/String;)V */
    public static void setAnimationFromUrl(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.airbnb.lottie.LottieAnimationView) self).q;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    arg1 = api.com.airbnb.lottie.LottieCompositionFactory.x(o0, arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.android.view.View) self).getContext();
                    i1 = 0;
                    o1 = null;
                    arg1 = api.com.airbnb.lottie.LottieCompositionFactory.y(o0, arg1, o1);
                case 3:
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setCompositionTask(arg1);
                    return;
            }
        }
    }

    /** setApplyingOpacityToLayersEnabled(Z)V */
    public static void setApplyingOpacityToLayersEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).w0(arg1);
        return;
    }

    /** setCacheComposition(Z)V */
    public static void setCacheComposition(Object self, int arg1) throws Throwable {
        ((api.com.airbnb.lottie.LottieAnimationView) self).q = arg1;
        return;
    }

    /** setClipToCompositionBounds(Z)V */
    public static void setClipToCompositionBounds(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).x0(arg1);
        return;
    }

    /** setComposition(Lcom/airbnb/lottie/h;)V */
    public static void setComposition(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.airbnb.lottie.c.a;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.airbnb.lottie.LottieAnimationView.v;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Set Composition \n";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.android.util.Log.v(o0, o1);
                case 2:
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
                    ((api.android.graphics.drawable.Drawable) o0).setCallback(self);
                    ((api.com.airbnb.lottie.LottieAnimationView) self).u = arg1;
                    i0 = 1;
                    ((api.com.airbnb.lottie.LottieAnimationView) self).o = i0;
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
                    i0 = ((api.com.airbnb.lottie.LottieDrawable) o0).y0(arg1);
                    i1 = 0;
                    o1 = null;
                    ((api.com.airbnb.lottie.LottieAnimationView) self).o = i1;
                    o1 = ((api.android.widget.ImageView) self).getDrawable();
                    o2 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
                    if (o1 != o2) { block = 5; continue; }
                case 3:
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    ((api.com.airbnb.lottie.LottieAnimationView) self).z();
                case 7:
                    i0 = ((api.android.view.View) self).getVisibility();
                    ((api.android.view.View) self).onVisibilityChanged(self, i0);
                    ((api.android.view.View) self).requestLayout();
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).s;
                    o0 = ((api.java.util.Set) o0).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.airbnb.lottie.LottieOnCompositionLoadedListener.class);
                    ((api.com.airbnb.lottie.LottieOnCompositionLoadedListener) o1).a(arg1);
                    block = 8; continue;
                case 10:
                    return;
            }
        }
    }

    /** setFailureListener(Lcom/airbnb/lottie/F;)V */
    public static void setFailureListener(Object self, Object arg1) throws Throwable {
        ((api.com.airbnb.lottie.LottieAnimationView) self).j = arg1;
        return;
    }

    /** setFallbackResource(I)V */
    public static void setFallbackResource(Object self, int arg1) throws Throwable {
        ((api.com.airbnb.lottie.LottieAnimationView) self).k = arg1;
        return;
    }

    /** setFontAssetDelegate(Lcom/airbnb/lottie/a;)V */
    public static void setFontAssetDelegate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).z0(arg1);
        return;
    }

    /** setFrame(I)V */
    public static void setFrame(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).A0(arg1);
        return;
    }

    /** setIgnoreDisabledSystemAnimations(Z)V */
    public static void setIgnoreDisabledSystemAnimations(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).B0(arg1);
        return;
    }

    /** setImageAssetDelegate(Lcom/airbnb/lottie/b;)V */
    public static void setImageAssetDelegate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).C0(arg1);
        return;
    }

    /** setImageAssetsFolder(Ljava/lang/String;)V */
    public static void setImageAssetsFolder(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).D0(arg1);
        return;
    }

    /** setImageBitmap(Landroid/graphics/Bitmap;)V */
    public static void setImageBitmap(Object self, Object arg1) throws Throwable {
        ((api.com.airbnb.lottie.LottieAnimationView) self).j();
        ((api.androidx.appcompat.widget.AppCompatImageView) self).$parent$setImageBitmap(arg1);
        return;
    }

    /** setImageDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setImageDrawable(Object self, Object arg1) throws Throwable {
        ((api.com.airbnb.lottie.LottieAnimationView) self).j();
        ((api.androidx.appcompat.widget.AppCompatImageView) self).$parent$setImageDrawable(arg1);
        return;
    }

    /** setImageResource(I)V */
    public static void setImageResource(Object self, int arg1) throws Throwable {
        ((api.com.airbnb.lottie.LottieAnimationView) self).j();
        ((api.androidx.appcompat.widget.AppCompatImageView) self).$parent$setImageResource(arg1);
        return;
    }

    /** setMaintainOriginalImageBounds(Z)V */
    public static void setMaintainOriginalImageBounds(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).E0(arg1);
        return;
    }

    /** setMaxFrame(I)V */
    public static void setMaxFrame(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).F0(arg1);
        return;
    }

    /** setMaxFrame(Ljava/lang/String;)V */
    public static void setMaxFrame$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).G0(arg1);
        return;
    }

    /** setMaxProgress(F)V */
    public static void setMaxProgress(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).H0(Float.intBitsToFloat(bits1));
        return;
    }

    /** setMinAndMaxFrame(Ljava/lang/String;)V */
    public static void setMinAndMaxFrame(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).J0(arg1);
        return;
    }

    /** setMinFrame(I)V */
    public static void setMinFrame(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).K0(arg1);
        return;
    }

    /** setMinFrame(Ljava/lang/String;)V */
    public static void setMinFrame$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).L0(arg1);
        return;
    }

    /** setMinProgress(F)V */
    public static void setMinProgress(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).M0(Float.intBitsToFloat(bits1));
        return;
    }

    /** setOutlineMasksAndMattes(Z)V */
    public static void setOutlineMasksAndMattes(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).N0(arg1);
        return;
    }

    /** setPerformanceTrackingEnabled(Z)V */
    public static void setPerformanceTrackingEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).O0(arg1);
        return;
    }

    /** setProgress(F)V */
    public static void setProgress(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).r;
        o1 = api.com.airbnb.lottie.LottieAnimationView$b.SET_PROGRESS;
        ((api.java.util.Set) o0).add(o1);
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).P0(Float.intBitsToFloat(bits1));
        return;
    }

    /** setRenderMode(Lcom/airbnb/lottie/P;)V */
    public static void setRenderMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).Q0(arg1);
        return;
    }

    /** setRepeatCount(I)V */
    public static void setRepeatCount(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).r;
        o1 = api.com.airbnb.lottie.LottieAnimationView$b.SET_REPEAT_COUNT;
        ((api.java.util.Set) o0).add(o1);
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).R0(arg1);
        return;
    }

    /** setRepeatMode(I)V */
    public static void setRepeatMode(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).r;
        o1 = api.com.airbnb.lottie.LottieAnimationView$b.SET_REPEAT_MODE;
        ((api.java.util.Set) o0).add(o1);
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).S0(arg1);
        return;
    }

    /** setSafeMode(Z)V */
    public static void setSafeMode(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).T0(arg1);
        return;
    }

    /** setSpeed(F)V */
    public static void setSpeed(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).U0(Float.intBitsToFloat(bits1));
        return;
    }

    /** setTextDelegate(Lcom/airbnb/lottie/S;)V */
    public static void setTextDelegate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).W0(arg1);
        return;
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.airbnb.lottie.LottieAnimationView) self).p = i0;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).p0();
        return;
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).r;
        o1 = api.com.airbnb.lottie.LottieAnimationView$b.PLAY_OPTION;
        ((api.java.util.Set) o0).add(o1);
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).q0();
        return;
    }

    /** unscheduleDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void unscheduleDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.airbnb.lottie.LottieAnimationView) self).o;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
                    if (arg1 != o0) { block = 4; continue; }
                case 2:
                    i0 = ((api.com.airbnb.lottie.LottieDrawable) o0).Z();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.airbnb.lottie.LottieAnimationView) self).t();
                    block = 8; continue;
                case 4:
                    i0 = ((api.com.airbnb.lottie.LottieAnimationView) self).o;
                    if (i0 != 0) { block = 8; continue; }
                case 5:
                    i0 = (arg1 instanceof api.com.airbnb.lottie.LottieDrawable ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.airbnb.lottie.LottieDrawable.class);
                    i1 = ((api.com.airbnb.lottie.LottieDrawable) o0).Z();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.airbnb.lottie.LottieDrawable) o0).p0();
                case 8:
                    ((api.android.view.View) self).$parent$unscheduleDrawable(arg1);
                    return;
            }
        }
    }

    /** v(Landroid/animation/Animator$AnimatorListener;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).r0(arg1);
        return;
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).r;
        o1 = api.com.airbnb.lottie.LottieAnimationView$b.PLAY_OPTION;
        ((api.java.util.Set) o0).add(o1);
        o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
        ((api.com.airbnb.lottie.LottieDrawable) o0).u0();
        return;
    }

    /** x(Ljava/io/InputStream;Ljava/lang/String;)V */
    public static void x(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.airbnb.lottie.LottieCompositionFactory.n(arg1, arg2);
        ((api.com.airbnb.lottie.LottieAnimationView) self).setCompositionTask(arg1);
        return;
    }

    /** y(Ljava/lang/String;Ljava/lang/String;)V */
    public static void y(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.java.io.ByteArrayInputStream.$allocate();
        arg1 = ((api.java.lang.String) arg1).getBytes();
        ((api.java.io.ByteArrayInputStream) o0).$init(arg1);
        ((api.com.airbnb.lottie.LottieAnimationView) self).x(o0, arg2);
        return;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.airbnb.lottie.LottieAnimationView) self).p();
                    i1 = 0;
                    o1 = null;
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setImageDrawable(o1);
                    o1 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setImageDrawable(o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).l;
                    ((api.com.airbnb.lottie.LottieDrawable) o0).u0();
                case 2:
                    return;
            }
        }
    }
}

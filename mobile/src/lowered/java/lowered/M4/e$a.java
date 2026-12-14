package lowered.M4;

/** M4.e$a */
public final class e$a {
    /** LM4/e$a$a; */
    public static Object j;
    public long e;
    /** Lt7/a; */
    public Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.M4.e$a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.M4.e$a$a) o0).$init(o1);
        api.M4.e$a.j = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        long l1 = 0L;
        i4 = 3;
        i5 = 0;
        o5 = null;
        l1 = 0L;
        i3 = 0;
        o3 = null;
        o0 = self;
        ((api.M4.e$a) o0).$init(l1, o3, i4, o5);
        return;
    }

    /** <init>(JLt7/a;)V */
    public static void initialize$2(Object self, long arg1, Object arg2) throws Throwable {
        ((api.android.transition.Transition) self).$init();
        ((api.M4.e$a) self).e = arg1;
        ((api.M4.e$a) self).i = arg2;
        return;
    }

    /** <init>(JLt7/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, long arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA3 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg3 & 1;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg1 = -1L;
                case 2:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    iA3 = 0;
                    arg2 = null;
                case 4:
                    ((api.M4.e$a) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a(LM4/e$a;)Lt7/a; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.M4.e$a) arg1).i;
        return arg1;
    }

    /** captureEndValues(Landroid/transition/TransitionValues;)V */
    public static void captureEndValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "transitionValues";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.android.transition.TransitionValues) arg1).values;
        o0 = "values";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        i0 = 0;
        o0 = null;
        o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
        o1 = "fadeouttransition:alpha";
        ((api.java.util.Map) arg1).put(o1, o0);
        return;
    }

    /** captureStartValues(Landroid/transition/TransitionValues;)V */
    public static void captureStartValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "transitionValues";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.android.transition.TransitionValues) arg1).values;
        o1 = "values";
        api.kotlin.jvm.internal.p.f(o0, o1);
        arg1 = ((api.android.transition.TransitionValues) arg1).view;
        iA1 = Float.floatToRawIntBits(((api.android.view.View) arg1).getAlpha());
        arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
        o1 = "fadeouttransition:alpha";
        ((api.java.util.Map) o0).put(o1, arg1);
        return;
    }

    /** createAnimator(Landroid/view/ViewGroup;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator; */
    public static Object createAnimator(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o8 = null;
        int i0 = 0, i7 = 0, i8 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        long l3 = 0L, l5 = 0L, lA1 = 0L, lA2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sceneRoot";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    arg2 = ((api.android.transition.TransitionValues) arg2).view;
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o2 = arg2;
                    block = 9; continue;
                case 4:
                    if (arg3 == null) { block = 6; continue; }
                case 5:
                    arg2 = ((api.android.transition.TransitionValues) arg3).view;
                    block = 7; continue;
                case 6:
                    arg2 = o0;
                case 7:
                    if (arg2 != null) { block = 3; continue; }
                case 8:
                    return o0;
                case 9:
                    lA2 = ((api.M4.e$a) self).e;
                    arg2 = api.java.lang.Long.valueOf(lA2);
                    l3 = ((api.java.lang.Number) arg2).longValue();
                    l5 = 0L;
                    iA3 = Long.compare(l3, l5);
                    if (iA3 <= 0) { block = 11; continue; }
                case 10:
                    o0 = arg2;
                case 11:
                    if (o0 == null) { block = 14; continue; }
                case 12:
                    lA1 = ((api.java.lang.Long) o0).longValue();
                case 13:
                    l3 = lA1;
                    block = 15; continue;
                case 14:
                    arg1 = ((api.android.view.View) arg1).getResources();
                    iA2 = api.androidx.appcompat.R$integer.abc_config_activityShortDur;
                    iA1 = ((api.android.content.res.Resources) arg1).getInteger(iA2);
                    lA1 = (long) iA1;
                    block = 13; continue;
                case 15:
                    o1 = api.h5.a.a;
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    l5 = 0L;
                    arg1 = api.h5.a.w(o1, o2, l3, l5, i7, o8);
                    arg2 = api.M4.e$a$b.$allocate();
                    ((api.M4.e$a$b) arg2).$init(self);
                    ((api.android.animation.Animator) arg1).addListener(arg2);
                    return arg1;
            }
        }
    }
}

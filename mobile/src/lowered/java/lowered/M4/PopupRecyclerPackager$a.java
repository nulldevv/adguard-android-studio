package lowered.M4;

/** PopupRecyclerPackager.kt (M4.e$a) */
public final class PopupRecyclerPackager$a {
    /** LM4/e$a$a; */
    public static Object j;
    public long duration;
    /** Lt7/a; */
    public Object doOnEnd;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.M4.PopupRecyclerPackager$a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.M4.PopupRecyclerPackager$a$a) o0).$init(o1);
        api.M4.PopupRecyclerPackager$a.j = o0;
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
        ((api.M4.PopupRecyclerPackager$a) o0).$init(l1, o3, i4, o5);
        return;
    }

    /** <init>(JLt7/a;)V */
    public static void initialize$2(Object self, long duration, Object doOnEnd) throws Throwable {
        ((api.android.transition.Transition) self).$init();
        ((api.M4.PopupRecyclerPackager$a) self).duration = duration;
        ((api.M4.PopupRecyclerPackager$a) self).doOnEnd = doOnEnd;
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
                    ((api.M4.PopupRecyclerPackager$a) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a(LM4/e$a;)Lt7/a; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.M4.PopupRecyclerPackager$a) arg1).doOnEnd;
        return arg1;
    }

    /** captureEndValues(Landroid/transition/TransitionValues;)V */
    public static void captureEndValues(Object self, Object transitionValues) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "transitionValues";
        api.kotlin.jvm.internal.Intrinsics.g(transitionValues, o0);
        transitionValues = ((api.android.transition.TransitionValues) transitionValues).values;
        o0 = "values";
        api.kotlin.jvm.internal.Intrinsics.f(transitionValues, o0);
        i0 = 0;
        o0 = null;
        o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
        o1 = "fadeouttransition:alpha";
        ((api.java.util.Map) transitionValues).put(o1, o0);
        return;
    }

    /** captureStartValues(Landroid/transition/TransitionValues;)V */
    public static void captureStartValues(Object self, Object transitionValues) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "transitionValues";
        api.kotlin.jvm.internal.Intrinsics.g(transitionValues, o0);
        o0 = ((api.android.transition.TransitionValues) transitionValues).values;
        o1 = "values";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        transitionValues = ((api.android.transition.TransitionValues) transitionValues).view;
        iA1 = Float.floatToRawIntBits(((api.android.view.View) transitionValues).getAlpha());
        transitionValues = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
        o1 = "fadeouttransition:alpha";
        ((api.java.util.Map) o0).put(o1, transitionValues);
        return;
    }

    /** createAnimator(Landroid/view/ViewGroup;Landroid/transition/TransitionValues;Landroid/transition/TransitionValues;)Landroid/animation/Animator; */
    public static Object createAnimator(Object self, Object sceneRoot, Object startValues, Object endValues) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o8 = null;
        int i0 = 0, i7 = 0, i8 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        long l3 = 0L, l5 = 0L, lA1 = 0L, lA2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sceneRoot";
                    api.kotlin.jvm.internal.Intrinsics.g(sceneRoot, o0);
                    i0 = 0;
                    o0 = null;
                    if (startValues == null) { block = 4; continue; }
                case 1:
                    startValues = ((api.android.transition.TransitionValues) startValues).view;
                    if (startValues != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o2 = startValues;
                    block = 9; continue;
                case 4:
                    if (endValues == null) { block = 6; continue; }
                case 5:
                    startValues = ((api.android.transition.TransitionValues) endValues).view;
                    block = 7; continue;
                case 6:
                    startValues = o0;
                case 7:
                    if (startValues != null) { block = 3; continue; }
                case 8:
                    return o0;
                case 9:
                    lA2 = ((api.M4.PopupRecyclerPackager$a) self).duration;
                    startValues = api.java.lang.Long.valueOf(lA2);
                    l3 = ((api.java.lang.Number) startValues).longValue();
                    l5 = 0L;
                    iA3 = Long.compare(l3, l5);
                    if (iA3 <= 0) { block = 11; continue; }
                case 10:
                    o0 = startValues;
                case 11:
                    if (o0 == null) { block = 14; continue; }
                case 12:
                    lA1 = ((api.java.lang.Long) o0).longValue();
                case 13:
                    l3 = lA1;
                    block = 15; continue;
                case 14:
                    sceneRoot = ((api.android.view.View) sceneRoot).getResources();
                    iA2 = api.androidx.appcompat.R$integer.abc_config_activityShortDur;
                    iA1 = ((api.android.content.res.Resources) sceneRoot).getInteger(iA2);
                    lA1 = (long) iA1;
                    block = 13; continue;
                case 15:
                    o1 = api.h5.Animation.a;
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    l5 = 0L;
                    sceneRoot = api.h5.Animation.w(o1, o2, l3, l5, i7, o8);
                    startValues = api.M4.Animator$a$b.$allocate();
                    ((api.M4.Animator$a$b) startValues).$init(self);
                    ((api.android.animation.Animator) sceneRoot).addListener(startValues);
                    return sceneRoot;
            }
        }
    }
}

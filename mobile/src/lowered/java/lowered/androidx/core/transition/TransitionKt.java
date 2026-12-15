package lowered.androidx.core.transition;

/** Transition.kt (androidx.core.transition.TransitionKt) */
public final class TransitionKt {

    /** addListener(Landroid/transition/Transition;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroid/transition/Transition$TransitionListener; */
    public static Object addListener(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.androidx.core.transition.TransitionKt$addListener$listener$1.$allocate();
        o0 = o6;
        o1 = arg2;
        o2 = arg5;
        o3 = arg6;
        o4 = arg4;
        o5 = arg3;
        ((api.androidx.core.transition.TransitionKt$addListener$listener$1) o0).$init(o1, o2, o3, o4, o5);
        ((api.android.transition.Transition) arg1).addListener(o6);
        return o6;
    }

    /** addListener$default(Landroid/transition/Transition;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroid/transition/Transition$TransitionListener; */
    public static Object addListener$default(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, oA6 = null;
        int iA2 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg7 & 1;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.core.transition.TransitionKt$addListener$1.INSTANCE;
                case 2:
                    iA7 = arg7 & 2;
                    if (iA7 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.androidx.core.transition.TransitionKt$addListener$2.INSTANCE;
                case 4:
                    arg8 = arg3;
                    iA2 = arg7 & 4;
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg4 = api.androidx.core.transition.TransitionKt$addListener$3.INSTANCE;
                case 6:
                    o0 = arg4;
                    iA2 = arg7 & 8;
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg5 = api.androidx.core.transition.TransitionKt$addListener$4.INSTANCE;
                case 8:
                    iA2 = arg7 & 16;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg6 = api.androidx.core.transition.TransitionKt$addListener$5.INSTANCE;
                case 10:
                    o1 = api.androidx.core.transition.TransitionKt$addListener$listener$1.$allocate();
                    arg3 = o1;
                    arg4 = arg2;
                    oA6 = o0;
                    ((api.androidx.core.transition.TransitionKt$addListener$listener$1) arg3).$init(arg4, arg5, arg6, oA6, arg8);
                    ((api.android.transition.Transition) arg1).addListener(o1);
                    return o1;
            }
        }
    }

    /** doOnCancel(Landroid/transition/Transition;Lkotlin/jvm/functions/Function1;)Landroid/transition/Transition$TransitionListener; */
    public static Object doOnCancel(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.transition.TransitionKt$doOnCancel$$inlined$addListener$default$1.$allocate();
        ((api.androidx.core.transition.TransitionKt$doOnCancel$$inlined$addListener$default$1) o0).$init(arg2);
        ((api.android.transition.Transition) arg1).addListener(o0);
        return o0;
    }

    /** doOnEnd(Landroid/transition/Transition;Lkotlin/jvm/functions/Function1;)Landroid/transition/Transition$TransitionListener; */
    public static Object doOnEnd(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.transition.TransitionKt$doOnEnd$$inlined$addListener$default$1.$allocate();
        ((api.androidx.core.transition.TransitionKt$doOnEnd$$inlined$addListener$default$1) o0).$init(arg2);
        ((api.android.transition.Transition) arg1).addListener(o0);
        return o0;
    }

    /** doOnPause(Landroid/transition/Transition;Lkotlin/jvm/functions/Function1;)Landroid/transition/Transition$TransitionListener; */
    public static Object doOnPause(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.transition.TransitionKt$doOnPause$$inlined$addListener$default$1.$allocate();
        ((api.androidx.core.transition.TransitionKt$doOnPause$$inlined$addListener$default$1) o0).$init(arg2);
        ((api.android.transition.Transition) arg1).addListener(o0);
        return o0;
    }

    /** doOnResume(Landroid/transition/Transition;Lkotlin/jvm/functions/Function1;)Landroid/transition/Transition$TransitionListener; */
    public static Object doOnResume(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.transition.TransitionKt$doOnResume$$inlined$addListener$default$1.$allocate();
        ((api.androidx.core.transition.TransitionKt$doOnResume$$inlined$addListener$default$1) o0).$init(arg2);
        ((api.android.transition.Transition) arg1).addListener(o0);
        return o0;
    }

    /** doOnStart(Landroid/transition/Transition;Lkotlin/jvm/functions/Function1;)Landroid/transition/Transition$TransitionListener; */
    public static Object doOnStart(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.transition.TransitionKt$doOnStart$$inlined$addListener$default$1.$allocate();
        ((api.androidx.core.transition.TransitionKt$doOnStart$$inlined$addListener$default$1) o0).$init(arg2);
        ((api.android.transition.Transition) arg1).addListener(o0);
        return o0;
    }
}

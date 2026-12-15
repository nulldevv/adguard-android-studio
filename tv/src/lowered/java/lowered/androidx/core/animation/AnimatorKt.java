package lowered.androidx.core.animation;

/** Animator.kt (androidx.core.animation.AnimatorKt) */
public final class AnimatorKt {

    /** addListener(Landroid/animation/Animator;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroid/animation/Animator$AnimatorListener; */
    public static Object addListener(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.animation.AnimatorKt$addListener$listener$1.$allocate();
        ((api.androidx.core.animation.AnimatorKt$addListener$listener$1) o0).$init(arg5, arg2, arg4, arg3);
        ((api.android.animation.Animator) arg1).addListener(o0);
        return o0;
    }

    /** addListener$default(Landroid/animation/Animator;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroid/animation/Animator$AnimatorListener; */
    public static Object addListener$default(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object oA5 = null;
        int iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 1;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.core.animation.AnimatorKt$addListener$1.INSTANCE;
                case 2:
                    iA6 = arg6 & 2;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.androidx.core.animation.AnimatorKt$addListener$2.INSTANCE;
                case 4:
                    iA6 = arg6 & 4;
                    if (iA6 == 0) { block = 6; continue; }
                case 5:
                    arg4 = api.androidx.core.animation.AnimatorKt$addListener$3.INSTANCE;
                case 6:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 8; continue; }
                case 7:
                    arg5 = api.androidx.core.animation.AnimatorKt$addListener$4.INSTANCE;
                case 8:
                    oA5 = api.androidx.core.animation.AnimatorKt$addListener$listener$1.$allocate();
                    ((api.androidx.core.animation.AnimatorKt$addListener$listener$1) oA5).$init(arg5, arg2, arg4, arg3);
                    ((api.android.animation.Animator) arg1).addListener(oA5);
                    return oA5;
            }
        }
    }

    /** addPauseListener(Landroid/animation/Animator;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroid/animation/Animator$AnimatorPauseListener; */
    public static Object addPauseListener(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.animation.AnimatorKt$addPauseListener$listener$1.$allocate();
        ((api.androidx.core.animation.AnimatorKt$addPauseListener$listener$1) o0).$init(arg3, arg2);
        ((api.android.animation.Animator) arg1).addPauseListener(o0);
        return o0;
    }

    /** addPauseListener$default(Landroid/animation/Animator;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroid/animation/Animator$AnimatorPauseListener; */
    public static Object addPauseListener$default(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.core.animation.AnimatorKt$addPauseListener$1.INSTANCE;
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.androidx.core.animation.AnimatorKt$addPauseListener$2.INSTANCE;
                case 4:
                    arg1 = api.androidx.core.animation.AnimatorKt.addPauseListener(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** doOnCancel(Landroid/animation/Animator;Lkotlin/jvm/functions/Function1;)Landroid/animation/Animator$AnimatorListener; */
    public static Object doOnCancel(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.animation.AnimatorKt$doOnCancel$$inlined$addListener$default$1.$allocate();
        ((api.androidx.core.animation.AnimatorKt$doOnCancel$$inlined$addListener$default$1) o0).$init(arg2);
        ((api.android.animation.Animator) arg1).addListener(o0);
        return o0;
    }

    /** doOnEnd(Landroid/animation/Animator;Lkotlin/jvm/functions/Function1;)Landroid/animation/Animator$AnimatorListener; */
    public static Object doOnEnd(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.animation.AnimatorKt$doOnEnd$$inlined$addListener$default$1.$allocate();
        ((api.androidx.core.animation.AnimatorKt$doOnEnd$$inlined$addListener$default$1) o0).$init(arg2);
        ((api.android.animation.Animator) arg1).addListener(o0);
        return o0;
    }

    /** doOnPause(Landroid/animation/Animator;Lkotlin/jvm/functions/Function1;)Landroid/animation/Animator$AnimatorPauseListener; */
    public static Object doOnPause(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        arg1 = api.androidx.core.animation.AnimatorKt.addPauseListener$default(arg1, o0, arg2, i1, o0);
        return arg1;
    }

    /** doOnRepeat(Landroid/animation/Animator;Lkotlin/jvm/functions/Function1;)Landroid/animation/Animator$AnimatorListener; */
    public static Object doOnRepeat(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.animation.AnimatorKt$doOnRepeat$$inlined$addListener$default$1.$allocate();
        ((api.androidx.core.animation.AnimatorKt$doOnRepeat$$inlined$addListener$default$1) o0).$init(arg2);
        ((api.android.animation.Animator) arg1).addListener(o0);
        return o0;
    }

    /** doOnResume(Landroid/animation/Animator;Lkotlin/jvm/functions/Function1;)Landroid/animation/Animator$AnimatorPauseListener; */
    public static Object doOnResume(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 2;
        arg1 = api.androidx.core.animation.AnimatorKt.addPauseListener$default(arg1, arg2, o0, i1, o0);
        return arg1;
    }

    /** doOnStart(Landroid/animation/Animator;Lkotlin/jvm/functions/Function1;)Landroid/animation/Animator$AnimatorListener; */
    public static Object doOnStart(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.animation.AnimatorKt$doOnStart$$inlined$addListener$default$1.$allocate();
        ((api.androidx.core.animation.AnimatorKt$doOnStart$$inlined$addListener$default$1) o0).$init(arg2);
        ((api.android.animation.Animator) arg1).addListener(o0);
        return o0;
    }
}

package lowered.androidx.fragment.app;

/** FragmentAnim.java (androidx.fragment.app.FragmentAnim) */
public final class FragmentAnim {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getNextAnim(Landroidx/fragment/app/Fragment;ZZ)I */
    public static int getNextAnim(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == 0) { block = 4; continue; }
                case 1:
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    iA0 = ((api.androidx.fragment.app.Fragment) arg1).getPopEnterAnim();
                    return iA0;
                case 3:
                    iA0 = ((api.androidx.fragment.app.Fragment) arg1).getPopExitAnim();
                    return iA0;
                case 4:
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    iA0 = ((api.androidx.fragment.app.Fragment) arg1).getEnterAnim();
                    return iA0;
                case 6:
                    iA0 = ((api.androidx.fragment.app.Fragment) arg1).getExitAnim();
                    return iA0;
            }
        }
    }

    /** loadAnimation(Landroid/content/Context;Landroidx/fragment/app/Fragment;ZZ)Landroidx/fragment/app/FragmentAnim$AnimationOrAnimator; */
    public static Object loadAnimation(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) arg2).getNextTransition();
                    arg4 = api.androidx.fragment.app.FragmentAnim.getNextAnim(arg2, arg3, arg4);
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.fragment.app.Fragment) arg2).setAnimations(i1, i1, i1, i1);
                    o1 = ((api.androidx.fragment.app.Fragment) arg2).mContainer;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    i3 = api.androidx.fragment.R$id.visible_removing_fragment_view_tag;
                    o1 = ((api.android.view.View) o1).getTag(i3);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) arg2).mContainer;
                    i3 = api.androidx.fragment.R$id.visible_removing_fragment_view_tag;
                    ((api.android.view.View) o1).setTag(i3, o2);
                case 3:
                    o1 = ((api.androidx.fragment.app.Fragment) arg2).mContainer;
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.android.view.ViewGroup) o1).getLayoutTransition();
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    return o2;
                case 6:
                    o1 = ((api.androidx.fragment.app.Fragment) arg2).onCreateAnimation(i0, arg3, arg4);
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    arg1 = api.androidx.fragment.app.FragmentAnim$AnimationOrAnimator.$allocate();
                    ((api.androidx.fragment.app.FragmentAnim$AnimationOrAnimator) arg1).$init(o1);
                    return arg1;
                case 8:
                    arg2 = ((api.androidx.fragment.app.Fragment) arg2).onCreateAnimator(i0, arg3, arg4);
                    if (arg2 == null) { block = 10; continue; }
                case 9:
                    arg1 = api.androidx.fragment.app.FragmentAnim$AnimationOrAnimator.$allocate();
                    ((api.androidx.fragment.app.FragmentAnim$AnimationOrAnimator) arg1).$init$2(arg2);
                    return arg1;
                case 10:
                    if (arg4 != 0) { block = 13; continue; }
                case 11:
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    arg4 = api.androidx.fragment.app.FragmentAnim.transitToAnimResourceId(arg1, i0, arg3);
                case 13:
                    if (arg4 == 0) { block = 26; continue; }
                case 14:
                    arg2 = ((api.android.content.Context) arg1).getResources();
                    arg2 = ((api.android.content.res.Resources) arg2).getResourceTypeName(arg4);
                    oA2 = "anim";
                    iA1 = ((api.java.lang.String) oA2).$equals(arg2);
                    if (iA1 == 0) { block = 19; continue; }
                case 15:
                    try {
                        oA2 = api.android.view.animation.AnimationUtils.loadAnimation(arg1, arg4);
                        if (oA2 == null) { block = 26; continue; }
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 16:
                    try {
                        o0 = api.androidx.fragment.app.FragmentAnim$AnimationOrAnimator.$allocate();
                        ((api.androidx.fragment.app.FragmentAnim$AnimationOrAnimator) o0).$init(oA2);
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 17:
                    return o0;
                case 18:
                    arg1 = caughtError;
                    throw (Throwable) arg1;
                case 19:
                    try {
                        oA2 = api.android.animation.AnimatorInflater.loadAnimator(arg1, arg4);
                        if (oA2 == null) { block = 26; continue; }
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 20:
                    try {
                        o0 = api.androidx.fragment.app.FragmentAnim$AnimationOrAnimator.$allocate();
                        ((api.androidx.fragment.app.FragmentAnim$AnimationOrAnimator) o0).$init$2(oA2);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 21:
                    return o0;
                case 22:
                    oA2 = caughtError;
                    if (iA1 != 0) { block = 25; continue; }
                case 23:
                    arg1 = api.android.view.animation.AnimationUtils.loadAnimation(arg1, arg4);
                    if (arg1 == null) { block = 26; continue; }
                case 24:
                    arg2 = api.androidx.fragment.app.FragmentAnim$AnimationOrAnimator.$allocate();
                    ((api.androidx.fragment.app.FragmentAnim$AnimationOrAnimator) arg2).$init(arg1);
                    return arg2;
                case 25:
                    throw (Throwable) oA2;
                case 26:
                    return o2;
            }
        }
    }

    /** toActivityTransitResId(Landroid/content/Context;I)I */
    public static int toActivityTransitResId(Object arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        i0 = 0x1030001;
        oA1 = new int[] {arg2};
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(i0, oA1);
        arg2 = 0;
        oA1 = null;
        i0 = -1;
        arg2 = ((api.android.content.res.TypedArray) arg1).getResourceId(arg2, i0);
        ((api.android.content.res.TypedArray) arg1).recycle();
        return arg2;
    }

    /** transitToAnimResourceId(Landroid/content/Context;IZ)I */
    public static int transitToAnimResourceId(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4097;
                    if (arg2 == i0) { block = 18; continue; }
                case 1:
                    i0 = 8194;
                    if (arg2 == i0) { block = 15; continue; }
                case 2:
                    i0 = 8197;
                    if (arg2 == i0) { block = 12; continue; }
                case 3:
                    i0 = 4099;
                    if (arg2 == i0) { block = 9; continue; }
                case 4:
                    i0 = 4100;
                    if (arg2 == i0) { block = 6; continue; }
                case 5:
                    iA0 = -1;
                    block = 21; continue;
                case 6:
                    if (arg3 == 0) { block = 8; continue; }
                case 7:
                    arg2 = 0x10100b8;
                    iA0 = api.androidx.fragment.app.FragmentAnim.toActivityTransitResId(arg1, arg2);
                    block = 21; continue;
                case 8:
                    arg2 = 0x10100b9;
                    iA0 = api.androidx.fragment.app.FragmentAnim.toActivityTransitResId(arg1, arg2);
                    block = 21; continue;
                case 9:
                    if (arg3 == 0) { block = 11; continue; }
                case 10:
                    iA0 = api.androidx.fragment.R$animator.fragment_fade_enter;
                    block = 21; continue;
                case 11:
                    iA0 = api.androidx.fragment.R$animator.fragment_fade_exit;
                    block = 21; continue;
                case 12:
                    if (arg3 == 0) { block = 14; continue; }
                case 13:
                    arg2 = 0x10100ba;
                    iA0 = api.androidx.fragment.app.FragmentAnim.toActivityTransitResId(arg1, arg2);
                    block = 21; continue;
                case 14:
                    arg2 = 0x10100bb;
                    iA0 = api.androidx.fragment.app.FragmentAnim.toActivityTransitResId(arg1, arg2);
                    block = 21; continue;
                case 15:
                    if (arg3 == 0) { block = 17; continue; }
                case 16:
                    iA0 = api.androidx.fragment.R$animator.fragment_close_enter;
                    block = 21; continue;
                case 17:
                    iA0 = api.androidx.fragment.R$animator.fragment_close_exit;
                    block = 21; continue;
                case 18:
                    if (arg3 == 0) { block = 20; continue; }
                case 19:
                    iA0 = api.androidx.fragment.R$animator.fragment_open_enter;
                    block = 21; continue;
                case 20:
                    iA0 = api.androidx.fragment.R$animator.fragment_open_exit;
                case 21:
                    return iA0;
            }
        }
    }
}

package lowered.com.google.android.material.search;

/** SearchViewAnimationHelper.java (com.google.android.material.search.SearchViewAnimationHelper) */
public final class SearchViewAnimationHelper {
    public static final float CONTENT_FROM_SCALE = 0x1.e666660000000p-1f;
    public static final long HIDE_CLEAR_BUTTON_ALPHA_DURATION_MS = 42L;
    public static final long HIDE_CLEAR_BUTTON_ALPHA_START_DELAY_MS = 0L;
    public static final long HIDE_CONTENT_ALPHA_DURATION_MS = 83L;
    public static final long HIDE_CONTENT_ALPHA_START_DELAY_MS = 0L;
    public static final long HIDE_CONTENT_SCALE_DURATION_MS = 250L;
    public static final long HIDE_DURATION_MS = 250L;
    public static final long HIDE_TRANSLATE_DURATION_MS = 300L;
    public static final long SHOW_CLEAR_BUTTON_ALPHA_DURATION_MS = 50L;
    public static final long SHOW_CLEAR_BUTTON_ALPHA_START_DELAY_MS = 250L;
    public static final long SHOW_CONTENT_ALPHA_DURATION_MS = 150L;
    public static final long SHOW_CONTENT_ALPHA_START_DELAY_MS = 75L;
    public static final long SHOW_CONTENT_SCALE_DURATION_MS = 300L;
    public static final long SHOW_DURATION_MS = 300L;
    public static final long SHOW_TRANSLATE_DURATION_MS = 350L;
    public static final long SHOW_TRANSLATE_KEYBOARD_START_DELAY_MS = 150L;
    /** Landroid/widget/ImageButton; */
    public Object clearButton;
    /** Lcom/google/android/material/internal/TouchObserverFrameLayout; */
    public Object contentContainer;
    /** Landroid/view/View; */
    public Object divider;
    /** Landroidx/appcompat/widget/Toolbar; */
    public Object dummyToolbar;
    /** Landroid/widget/EditText; */
    public Object editText;
    /** Landroid/widget/FrameLayout; */
    public Object headerContainer;
    /** Lcom/google/android/material/internal/ClippableRoundedCornerLayout; */
    public Object rootView;
    /** Landroid/view/View; */
    public Object scrim;
    /** Lcom/google/android/material/search/SearchBar; */
    public Object searchBar;
    /** Landroid/widget/TextView; */
    public Object searchPrefix;
    /** Lcom/google/android/material/search/SearchView; */
    public Object searchView;
    /** Landroidx/appcompat/widget/Toolbar; */
    public Object toolbar;
    /** Landroid/widget/FrameLayout; */
    public Object toolbarContainer;

    /** <init>(Lcom/google/android/material/search/SearchView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchView = arg1;
        o0 = ((api.com.google.android.material.search.SearchView) arg1).scrim;
        ((api.com.google.android.material.search.SearchViewAnimationHelper) self).scrim = o0;
        o0 = ((api.com.google.android.material.search.SearchView) arg1).rootView;
        ((api.com.google.android.material.search.SearchViewAnimationHelper) self).rootView = o0;
        o0 = ((api.com.google.android.material.search.SearchView) arg1).headerContainer;
        ((api.com.google.android.material.search.SearchViewAnimationHelper) self).headerContainer = o0;
        o0 = ((api.com.google.android.material.search.SearchView) arg1).toolbarContainer;
        ((api.com.google.android.material.search.SearchViewAnimationHelper) self).toolbarContainer = o0;
        o0 = ((api.com.google.android.material.search.SearchView) arg1).toolbar;
        ((api.com.google.android.material.search.SearchViewAnimationHelper) self).toolbar = o0;
        o0 = ((api.com.google.android.material.search.SearchView) arg1).dummyToolbar;
        ((api.com.google.android.material.search.SearchViewAnimationHelper) self).dummyToolbar = o0;
        o0 = ((api.com.google.android.material.search.SearchView) arg1).searchPrefix;
        ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchPrefix = o0;
        o0 = ((api.com.google.android.material.search.SearchView) arg1).editText;
        ((api.com.google.android.material.search.SearchViewAnimationHelper) self).editText = o0;
        o0 = ((api.com.google.android.material.search.SearchView) arg1).clearButton;
        ((api.com.google.android.material.search.SearchViewAnimationHelper) self).clearButton = o0;
        o0 = ((api.com.google.android.material.search.SearchView) arg1).divider;
        ((api.com.google.android.material.search.SearchViewAnimationHelper) self).divider = o0;
        arg1 = ((api.com.google.android.material.search.SearchView) arg1).contentContainer;
        ((api.com.google.android.material.search.SearchViewAnimationHelper) self).contentContainer = arg1;
        return;
    }

    /** a(Lcom/google/android/material/search/SearchViewAnimationHelper;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.com.google.android.material.search.SearchViewAnimationHelper) arg1).lambda$startShowAnimationTranslate$1();
        return;
    }

    /** access$000(Lcom/google/android/material/search/SearchViewAnimationHelper;)Lcom/google/android/material/search/SearchView; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) arg1).searchView;
        return arg1;
    }

    /** access$100(Lcom/google/android/material/search/SearchViewAnimationHelper;)Lcom/google/android/material/internal/ClippableRoundedCornerLayout; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) arg1).rootView;
        return arg1;
    }

    /** access$200(Lcom/google/android/material/search/SearchViewAnimationHelper;F)V */
    public static void access$200(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.com.google.android.material.search.SearchViewAnimationHelper) arg1).setContentViewsAlpha(Float.intBitsToFloat(bits1));
        return;
    }

    /** access$300(Lcom/google/android/material/search/SearchViewAnimationHelper;)Lcom/google/android/material/search/SearchBar; */
    public static Object access$300(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) arg1).searchBar;
        return arg1;
    }

    /** addActionMenuViewAnimatorIfNeeded(Landroid/animation/AnimatorSet;)V */
    public static void addActionMenuViewAnimatorIfNeeded(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    o3 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).toolbar;
                    o3 = api.com.google.android.material.internal.ToolbarUtils.getActionMenuView(o3);
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i4 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getFromTranslationXEnd(o3);
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = 0;
                    o5 = null;
                    o6 = new float[i0];
                    ((float[]) o6)[i2] = Float.intBitsToFloat(i4);
                    ((float[]) o6)[i1] = Float.intBitsToFloat(i5);
                    o4 = api.android.animation.ValueAnimator.ofFloat(o6);
                    o6 = new api.android.view.View[i1];
                    ((Object[]) o6)[i2] = o3;
                    o6 = api.com.google.android.material.internal.MultiViewUpdateListener.translationXListener$2(o6);
                    ((api.android.animation.ValueAnimator) o4).addUpdateListener(o6);
                    i6 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getFromTranslationY();
                    i6 = Float.floatToRawIntBits((float) i6);
                    o7 = new float[i0];
                    ((float[]) o7)[i2] = Float.intBitsToFloat(i6);
                    ((float[]) o7)[i1] = Float.intBitsToFloat(i5);
                    o5 = api.android.animation.ValueAnimator.ofFloat(o7);
                    o6 = new api.android.view.View[i1];
                    ((Object[]) o6)[i2] = o3;
                    o3 = api.com.google.android.material.internal.MultiViewUpdateListener.translationYListener(o6);
                    ((api.android.animation.ValueAnimator) o5).addUpdateListener(o3);
                    o0 = new api.android.animation.Animator[i0];
                    ((Object[]) o0)[i2] = o4;
                    ((Object[]) o0)[i1] = o5;
                    ((api.android.animation.AnimatorSet) arg1).playTogether(o0);
                    return;
            }
        }
    }

    /** addBackButtonProgressAnimatorIfNeeded(Landroid/animation/AnimatorSet;)V */
    public static void addBackButtonProgressAnimatorIfNeeded(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).toolbar;
                    o0 = api.com.google.android.material.internal.ToolbarUtils.getNavigationIconButton(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.widget.ImageView) o0).getDrawable();
                    o0 = api.androidx.core.graphics.drawable.DrawableCompat.unwrap(o0);
                    o1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchView;
                    i1 = ((api.com.google.android.material.search.SearchView) o1).isAnimatedNavigationIcon();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.search.SearchViewAnimationHelper) self).addDrawerArrowDrawableAnimatorIfNeeded(arg1, o0);
                    ((api.com.google.android.material.search.SearchViewAnimationHelper) self).addFadeThroughDrawableAnimatorIfNeeded(arg1, o0);
                    block = 5; continue;
                case 4:
                    ((api.com.google.android.material.search.SearchViewAnimationHelper) self).setFullDrawableProgressIfNeeded(o0);
                case 5:
                    return;
            }
        }
    }

    /** addBackButtonTranslationAnimatorIfNeeded(Landroid/animation/AnimatorSet;)V */
    public static void addBackButtonTranslationAnimatorIfNeeded(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    o3 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).toolbar;
                    o3 = api.com.google.android.material.internal.ToolbarUtils.getNavigationIconButton(o3);
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i4 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getFromTranslationXStart(o3);
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = 0;
                    o5 = null;
                    o6 = new float[i0];
                    ((float[]) o6)[i2] = Float.intBitsToFloat(i4);
                    ((float[]) o6)[i1] = Float.intBitsToFloat(i5);
                    o4 = api.android.animation.ValueAnimator.ofFloat(o6);
                    o6 = new api.android.view.View[i1];
                    ((Object[]) o6)[i2] = o3;
                    o6 = api.com.google.android.material.internal.MultiViewUpdateListener.translationXListener$2(o6);
                    ((api.android.animation.ValueAnimator) o4).addUpdateListener(o6);
                    i6 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getFromTranslationY();
                    i6 = Float.floatToRawIntBits((float) i6);
                    o7 = new float[i0];
                    ((float[]) o7)[i2] = Float.intBitsToFloat(i6);
                    ((float[]) o7)[i1] = Float.intBitsToFloat(i5);
                    o5 = api.android.animation.ValueAnimator.ofFloat(o7);
                    o6 = new api.android.view.View[i1];
                    ((Object[]) o6)[i2] = o3;
                    o3 = api.com.google.android.material.internal.MultiViewUpdateListener.translationYListener(o6);
                    ((api.android.animation.ValueAnimator) o5).addUpdateListener(o3);
                    o0 = new api.android.animation.Animator[i0];
                    ((Object[]) o0)[i2] = o4;
                    ((Object[]) o0)[i1] = o5;
                    ((api.android.animation.AnimatorSet) arg1).playTogether(o0);
                    return;
            }
        }
    }

    /** addDrawerArrowDrawableAnimatorIfNeeded(Landroid/animation/AnimatorSet;Landroid/graphics/drawable/Drawable;)V */
    public static void addDrawerArrowDrawableAnimatorIfNeeded(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable.class);
                    i0 = 2;
                    o0 = new float[i0];
                    ((float[]) o0)[0] = Float.intBitsToFloat(0);
                    ((float[]) o0)[1] = Float.intBitsToFloat(1065353216);
                    o0 = api.android.animation.ValueAnimator.ofFloat(o0);
                    o1 = api.com.google.android.material.search.t.$allocate();
                    ((api.com.google.android.material.search.t) o1).$init(arg2);
                    ((api.android.animation.ValueAnimator) o0).addUpdateListener(o1);
                    iA2 = 1;
                    arg2 = new api.android.animation.Animator[iA2];
                    i1 = 0;
                    o1 = null;
                    ((Object[]) arg2)[i1] = o0;
                    ((api.android.animation.AnimatorSet) arg1).playTogether(arg2);
                case 2:
                    return;
            }
        }
    }

    /** addFadeThroughDrawableAnimatorIfNeeded(Landroid/animation/AnimatorSet;Landroid/graphics/drawable/Drawable;)V */
    public static void addFadeThroughDrawableAnimatorIfNeeded(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.com.google.android.material.internal.FadeThroughDrawable ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.android.material.internal.FadeThroughDrawable.class);
                    i0 = 2;
                    o0 = new float[i0];
                    ((float[]) o0)[0] = Float.intBitsToFloat(0);
                    ((float[]) o0)[1] = Float.intBitsToFloat(1065353216);
                    o0 = api.android.animation.ValueAnimator.ofFloat(o0);
                    o1 = api.com.google.android.material.search.v.$allocate();
                    ((api.com.google.android.material.search.v) o1).$init(arg2);
                    ((api.android.animation.ValueAnimator) o0).addUpdateListener(o1);
                    iA2 = 1;
                    arg2 = new api.android.animation.Animator[iA2];
                    i1 = 0;
                    o1 = null;
                    ((Object[]) arg2)[i1] = o0;
                    ((api.android.animation.AnimatorSet) arg1).playTogether(arg2);
                case 2:
                    return;
            }
        }
    }

    /** b(Lcom/google/android/material/search/SearchViewAnimationHelper;FLandroid/graphics/Rect;Landroid/animation/ValueAnimator;)V */
    public static void b(Object arg1, float arg2, Object arg3, Object arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.com.google.android.material.search.SearchViewAnimationHelper) arg1).lambda$getRootViewAnimator$2(Float.intBitsToFloat(bits1), arg3, arg4);
        return;
    }

    /** c(Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable;Landroid/animation/ValueAnimator;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        api.com.google.android.material.search.SearchViewAnimationHelper.lambda$addDrawerArrowDrawableAnimatorIfNeeded$3(arg1, arg2);
        return;
    }

    /** calculateFromClipBounds()Landroid/graphics/Rect; */
    public static Object calculateFromClipBounds(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        i0 = 2;
        o1 = new int[i0];
        o2 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar;
        ((api.android.view.View) o2).getLocationOnScreen(o1);
        i2 = 0;
        o2 = null;
        i3 = ((int[]) o1)[i2];
        i4 = 1;
        i1 = ((int[]) o1)[i4];
        o0 = new int[i0];
        o5 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).rootView;
        ((api.android.view.View) o5).getLocationOnScreen(o0);
        i2 = ((int[]) o0)[i2];
        i0 = ((int[]) o0)[i4];
        i3 = i3 - i2;
        i1 = i1 - i0;
        o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar;
        i0 = ((api.android.view.View) o0).getWidth();
        i0 = i0 + i3;
        o2 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar;
        i2 = ((api.android.view.View) o2).getHeight();
        i2 = i2 + i1;
        o4 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o4).$init(i3, i1, i0, i2);
        return o4;
    }

    /** d(Lcom/google/android/material/search/SearchViewAnimationHelper;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.com.google.android.material.search.SearchViewAnimationHelper) arg1).lambda$startShowAnimationExpand$0();
        return;
    }

    /** e(Lcom/google/android/material/internal/FadeThroughDrawable;Landroid/animation/ValueAnimator;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        api.com.google.android.material.search.SearchViewAnimationHelper.lambda$addFadeThroughDrawableAnimatorIfNeeded$4(arg1, arg2);
        return;
    }

    /** getActionMenuViewsAlphaAnimator(Z)Landroid/animation/Animator; */
    public static Object getActionMenuViewsAlphaAnimator(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o0 = new float[i0];
                    ((float[]) o0)[0] = Float.intBitsToFloat(0);
                    ((float[]) o0)[1] = Float.intBitsToFloat(1065353216);
                    o0 = api.android.animation.ValueAnimator.ofFloat(o0);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    l1 = 300L;
                    block = 3; continue;
                case 2:
                    l1 = 250L;
                case 3:
                    ((api.android.animation.ValueAnimator) o0).setDuration(l1);
                    o1 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
                    oA1 = api.com.google.android.material.internal.ReversableAnimatedValueInterpolator.of(arg1, o1);
                    ((api.android.animation.ValueAnimator) o0).setInterpolator(oA1);
                    oA1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchView;
                    arg1 = ((api.com.google.android.material.search.SearchView) oA1).isMenuItemsAnimated();
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    oA1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).dummyToolbar;
                    oA1 = api.com.google.android.material.internal.ToolbarUtils.getActionMenuView(oA1);
                    o1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).toolbar;
                    o1 = api.com.google.android.material.internal.ToolbarUtils.getActionMenuView(o1);
                    o2 = api.com.google.android.material.internal.FadeThroughUpdateListener.$allocate();
                    ((api.com.google.android.material.internal.FadeThroughUpdateListener) o2).$init(oA1, o1);
                    ((api.android.animation.ValueAnimator) o0).addUpdateListener(o2);
                case 5:
                    return o0;
            }
        }
    }

    /** getButtonsAnimator(Z)Landroid/animation/Animator; */
    public static Object getButtonsAnimator(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) o0).$init();
                    ((api.com.google.android.material.search.SearchViewAnimationHelper) self).addBackButtonTranslationAnimatorIfNeeded(o0);
                    ((api.com.google.android.material.search.SearchViewAnimationHelper) self).addBackButtonProgressAnimatorIfNeeded(o0);
                    ((api.com.google.android.material.search.SearchViewAnimationHelper) self).addActionMenuViewAnimatorIfNeeded(o0);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    l1 = 300L;
                    block = 3; continue;
                case 2:
                    l1 = 250L;
                case 3:
                    ((api.android.animation.AnimatorSet) o0).setDuration(l1);
                    o1 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
                    oA1 = api.com.google.android.material.internal.ReversableAnimatedValueInterpolator.of(arg1, o1);
                    ((api.android.animation.AnimatorSet) o0).setInterpolator(oA1);
                    return o0;
            }
        }
    }

    /** getClearButtonAnimator(Z)Landroid/animation/Animator; */
    public static Object getClearButtonAnimator(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o0 = new float[i0];
                    ((float[]) o0)[0] = Float.intBitsToFloat(0);
                    ((float[]) o0)[1] = Float.intBitsToFloat(1065353216);
                    o0 = api.android.animation.ValueAnimator.ofFloat(o0);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    l1 = 50L;
                    block = 3; continue;
                case 2:
                    l1 = 42L;
                case 3:
                    ((api.android.animation.ValueAnimator) o0).setDuration(l1);
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    l1 = 250L;
                    block = 6; continue;
                case 5:
                    l1 = 0L;
                case 6:
                    ((api.android.animation.ValueAnimator) o0).setStartDelay(l1);
                    o1 = api.com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR;
                    oA1 = api.com.google.android.material.internal.ReversableAnimatedValueInterpolator.of(arg1, o1);
                    ((api.android.animation.ValueAnimator) o0).setInterpolator(oA1);
                    oA1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).clearButton;
                    i1 = 1;
                    o1 = new api.android.view.View[i1];
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o1)[i2] = oA1;
                    oA1 = api.com.google.android.material.internal.MultiViewUpdateListener.alphaListener$2(o1);
                    ((api.android.animation.ValueAnimator) o0).addUpdateListener(oA1);
                    return o0;
            }
        }
    }

    /** getContentAlphaAnimator(Z)Landroid/animation/Animator; */
    public static Object getContentAlphaAnimator(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i3 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o1 = new float[i0];
                    ((float[]) o1)[0] = Float.intBitsToFloat(0);
                    ((float[]) o1)[1] = Float.intBitsToFloat(1065353216);
                    o1 = api.android.animation.ValueAnimator.ofFloat(o1);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    l2 = 150L;
                    block = 3; continue;
                case 2:
                    l2 = 83L;
                case 3:
                    ((api.android.animation.ValueAnimator) o1).setDuration(l2);
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    l2 = 75L;
                    block = 6; continue;
                case 5:
                    l2 = 0L;
                case 6:
                    ((api.android.animation.ValueAnimator) o1).setStartDelay(l2);
                    o2 = api.com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR;
                    oA1 = api.com.google.android.material.internal.ReversableAnimatedValueInterpolator.of(arg1, o2);
                    ((api.android.animation.ValueAnimator) o1).setInterpolator(oA1);
                    oA1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).divider;
                    o2 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).contentContainer;
                    o0 = new api.android.view.View[i0];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o0)[i3] = oA1;
                    arg1 = 1;
                    ((Object[]) o0)[arg1] = o2;
                    oA1 = api.com.google.android.material.internal.MultiViewUpdateListener.alphaListener$2(o0);
                    ((api.android.animation.ValueAnimator) o1).addUpdateListener(oA1);
                    return o1;
            }
        }
    }

    /** getContentAnimator(Z)Landroid/animation/Animator; */
    public static Object getContentAnimator(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        o0 = api.android.animation.AnimatorSet.$allocate();
        ((api.android.animation.AnimatorSet) o0).$init();
        o1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getContentAlphaAnimator(arg1);
        o2 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getDividerAnimator(arg1);
        oA1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getContentScaleAnimator(arg1);
        oA1 = new api.android.animation.Animator[] {(api.android.animation.Animator) o1, (api.android.animation.Animator) o2, (api.android.animation.Animator) oA1};
        ((api.android.animation.AnimatorSet) o0).playTogether(oA1);
        return o0;
    }

    /** getContentScaleAnimator(Z)Landroid/animation/Animator; */
    public static Object getContentScaleAnimator(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o0 = new float[i0];
                    ((float[]) o0)[0] = Float.intBitsToFloat(1064514355);
                    ((float[]) o0)[1] = Float.intBitsToFloat(1065353216);
                    o0 = api.android.animation.ValueAnimator.ofFloat(o0);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    l1 = 300L;
                    block = 3; continue;
                case 2:
                    l1 = 250L;
                case 3:
                    ((api.android.animation.ValueAnimator) o0).setDuration(l1);
                    o1 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
                    oA1 = api.com.google.android.material.internal.ReversableAnimatedValueInterpolator.of(arg1, o1);
                    ((api.android.animation.ValueAnimator) o0).setInterpolator(oA1);
                    oA1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).contentContainer;
                    i1 = 1;
                    o1 = new api.android.view.View[i1];
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o1)[i2] = oA1;
                    oA1 = api.com.google.android.material.internal.MultiViewUpdateListener.scaleListener(o1);
                    ((api.android.animation.ValueAnimator) o0).addUpdateListener(oA1);
                    return o0;
            }
        }
    }

    /** getDividerAnimator(Z)Landroid/animation/Animator; */
    public static Object getDividerAnimator(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).contentContainer;
                    i0 = ((api.android.view.View) o0).getHeight();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = 0x3d4cccd0;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i1 = 0x40000000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    i1 = 2;
                    o1 = new float[i1];
                    i2 = 0;
                    o2 = null;
                    ((float[]) o1)[i2] = Float.intBitsToFloat(i0);
                    i0 = 0;
                    o0 = null;
                    i2 = 1;
                    ((float[]) o1)[i2] = Float.intBitsToFloat(i0);
                    o0 = api.android.animation.ValueAnimator.ofFloat(o1);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    l1 = 300L;
                    block = 3; continue;
                case 2:
                    l1 = 250L;
                case 3:
                    ((api.android.animation.ValueAnimator) o0).setDuration(l1);
                    o1 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
                    oA1 = api.com.google.android.material.internal.ReversableAnimatedValueInterpolator.of(arg1, o1);
                    ((api.android.animation.ValueAnimator) o0).setInterpolator(oA1);
                    oA1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).divider;
                    oA1 = new api.android.view.View[] {(api.android.view.View) oA1};
                    oA1 = api.com.google.android.material.internal.MultiViewUpdateListener.translationYListener(oA1);
                    ((api.android.animation.ValueAnimator) o0).addUpdateListener(oA1);
                    return o0;
            }
        }
    }

    /** getDummyToolbarAnimator(Z)Landroid/animation/Animator; */
    public static Object getDummyToolbarAnimator(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).dummyToolbar;
        oA1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getTranslationAnimator(arg1, i0, o1);
        return oA1;
    }

    /** getEditTextAnimator(Z)Landroid/animation/Animator; */
    public static Object getEditTextAnimator(Object self, int arg1) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0;
        i0 = 1;
        o1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).editText;
        oA1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getTranslationAnimator(arg1, i0, o1);
        return oA1;
    }

    /** getExpandCollapseAnimatorSet(Z)Landroid/animation/AnimatorSet; */
    public static Object getExpandCollapseAnimatorSet(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        o0 = api.android.animation.AnimatorSet.$allocate();
        ((api.android.animation.AnimatorSet) o0).$init();
        o1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getScrimAlphaAnimator(arg1);
        o2 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getRootViewAnimator(arg1);
        o3 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getClearButtonAnimator(arg1);
        o4 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getContentAnimator(arg1);
        o5 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getButtonsAnimator(arg1);
        o6 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getHeaderContainerAnimator(arg1);
        o7 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getDummyToolbarAnimator(arg1);
        o8 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getActionMenuViewsAlphaAnimator(arg1);
        o9 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getEditTextAnimator(arg1);
        o10 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getSearchPrefixAnimator(arg1);
        o1 = new api.android.animation.Animator[] {(api.android.animation.Animator) o1, (api.android.animation.Animator) o2, (api.android.animation.Animator) o3, (api.android.animation.Animator) o4, (api.android.animation.Animator) o5, (api.android.animation.Animator) o6, (api.android.animation.Animator) o7, (api.android.animation.Animator) o8, (api.android.animation.Animator) o9, (api.android.animation.Animator) o10};
        ((api.android.animation.AnimatorSet) o0).playTogether(o1);
        o1 = api.com.google.android.material.search.SearchViewAnimationHelper$5.$allocate();
        ((api.com.google.android.material.search.SearchViewAnimationHelper$5) o1).$init(self, arg1);
        ((api.android.animation.Animator) o0).addListener(o1);
        return o0;
    }

    /** getFromTranslationXEnd(Landroid/view/View;)I */
    public static int getFromTranslationXEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    iA1 = api.androidx.core.view.MarginLayoutParamsCompat.getMarginEnd(arg1);
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar;
                    i0 = api.com.google.android.material.internal.ViewUtils.isLayoutRtl(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar;
                    i0 = ((api.android.view.View) o0).getLeft();
                    i0 = i0 - iA1;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar;
                    i0 = ((api.android.view.View) o0).getRight();
                    o1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchView;
                    i1 = ((api.android.view.View) o1).getWidth();
                    i0 = i0 - i1;
                    i0 = i0 + iA1;
                case 3:
                    return i0;
            }
        }
    }

    /** getFromTranslationXStart(Landroid/view/View;)I */
    public static int getFromTranslationXStart(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    iA1 = api.androidx.core.view.MarginLayoutParamsCompat.getMarginStart(arg1);
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar;
                    i0 = api.androidx.core.view.ViewCompat.getPaddingStart(o0);
                    o1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar;
                    i1 = api.com.google.android.material.internal.ViewUtils.isLayoutRtl(o1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar;
                    i1 = ((api.android.view.View) o1).getWidth();
                    o2 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar;
                    i2 = ((api.android.view.View) o2).getRight();
                    i1 = i1 - i2;
                    i1 = i1 + iA1;
                    i1 = i1 - i0;
                    block = 3; continue;
                case 2:
                    o1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar;
                    i1 = ((api.android.view.View) o1).getLeft();
                    i1 = i1 - iA1;
                    i1 = i1 + i0;
                case 3:
                    return i1;
            }
        }
    }

    /** getFromTranslationY()I */
    public static int getFromTranslationY(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).toolbarContainer;
        i0 = ((api.android.view.View) o0).getTop();
        o1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).toolbarContainer;
        i1 = ((api.android.view.View) o1).getBottom();
        i0 = i0 + i1;
        i0 = i0 / 2;
        o1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar;
        i1 = ((api.android.view.View) o1).getTop();
        o2 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar;
        i2 = ((api.android.view.View) o2).getBottom();
        i1 = i1 + i2;
        i1 = i1 / 2;
        i1 = i1 - i0;
        return i1;
    }

    /** getHeaderContainerAnimator(Z)Landroid/animation/Animator; */
    public static Object getHeaderContainerAnimator(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).headerContainer;
        oA1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getTranslationAnimator(arg1, i0, o1);
        return oA1;
    }

    /** getRootViewAnimator(Z)Landroid/animation/Animator; */
    public static Object getRootViewAnimator(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i3 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchView;
                    o0 = api.com.google.android.material.internal.ViewUtils.calculateRectFromBounds(o0);
                    o1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).calculateFromClipBounds();
                    o2 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o2).$init(o1);
                    o3 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar;
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.search.SearchBar) o3).getCornerSize());
                    o4 = api.com.google.android.material.internal.RectEvaluator.$allocate();
                    ((api.com.google.android.material.internal.RectEvaluator) o4).$init(o2);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o0};
                    o0 = api.android.animation.ValueAnimator.ofObject(o4, o0);
                    o1 = api.com.google.android.material.search.s.$allocate();
                    ((api.com.google.android.material.search.s) o1).$init(self, Float.intBitsToFloat(i3), o2);
                    ((api.android.animation.ValueAnimator) o0).addUpdateListener(o1);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    l1 = 300L;
                    block = 3; continue;
                case 2:
                    l1 = 250L;
                case 3:
                    ((api.android.animation.ValueAnimator) o0).setDuration(l1);
                    o1 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
                    oA1 = api.com.google.android.material.internal.ReversableAnimatedValueInterpolator.of(arg1, o1);
                    ((api.android.animation.ValueAnimator) o0).setInterpolator(oA1);
                    return o0;
            }
        }
    }

    /** getScrimAlphaAnimator(Z)Landroid/animation/Animator; */
    public static Object getScrimAlphaAnimator(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR;
                    block = 3; continue;
                case 2:
                    o0 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
                case 3:
                    i1 = 2;
                    o1 = new float[i1];
                    ((float[]) o1)[0] = Float.intBitsToFloat(0);
                    ((float[]) o1)[1] = Float.intBitsToFloat(1065353216);
                    o1 = api.android.animation.ValueAnimator.ofFloat(o1);
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    l2 = 300L;
                    block = 6; continue;
                case 5:
                    l2 = 250L;
                case 6:
                    ((api.android.animation.ValueAnimator) o1).setDuration(l2);
                    oA1 = api.com.google.android.material.internal.ReversableAnimatedValueInterpolator.of(arg1, o0);
                    ((api.android.animation.ValueAnimator) o1).setInterpolator(oA1);
                    oA1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).scrim;
                    oA1 = new api.android.view.View[] {(api.android.view.View) oA1};
                    oA1 = api.com.google.android.material.internal.MultiViewUpdateListener.alphaListener$2(oA1);
                    ((api.android.animation.ValueAnimator) o1).addUpdateListener(oA1);
                    return o1;
            }
        }
    }

    /** getSearchPrefixAnimator(Z)Landroid/animation/Animator; */
    public static Object getSearchPrefixAnimator(Object self, int arg1) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0;
        i0 = 1;
        o1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchPrefix;
        oA1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getTranslationAnimator(arg1, i0, o1);
        return oA1;
    }

    /** getTranslateAnimatorSet(Z)Landroid/animation/AnimatorSet; */
    public static Object getTranslateAnimatorSet(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) o0).$init();
                    o1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getTranslationYAnimator();
                    o1 = new api.android.animation.Animator[] {(api.android.animation.Animator) o1};
                    ((api.android.animation.AnimatorSet) o0).playTogether(o1);
                    ((api.com.google.android.material.search.SearchViewAnimationHelper) self).addBackButtonProgressAnimatorIfNeeded(o0);
                    o1 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
                    o1 = api.com.google.android.material.internal.ReversableAnimatedValueInterpolator.of(arg1, o1);
                    ((api.android.animation.AnimatorSet) o0).setInterpolator(o1);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    l1 = 350L;
                    block = 3; continue;
                case 2:
                    l1 = 300L;
                case 3:
                    ((api.android.animation.AnimatorSet) o0).setDuration(l1);
                    return o0;
            }
        }
    }

    /** getTranslationAnimator(ZZLandroid/view/View;)Landroid/animation/Animator; */
    public static Object getTranslationAnimator(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getFromTranslationXStart(arg3);
                    block = 3; continue;
                case 2:
                    arg2 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getFromTranslationXEnd(arg3);
                case 3:
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    i3 = 0;
                    o3 = null;
                    o4 = new float[i2];
                    ((float[]) o4)[i1] = Float.intBitsToFloat(arg2);
                    ((float[]) o4)[i0] = Float.intBitsToFloat(i3);
                    oA2 = api.android.animation.ValueAnimator.ofFloat(o4);
                    o4 = new api.android.view.View[] {(api.android.view.View) arg3};
                    o4 = api.com.google.android.material.internal.MultiViewUpdateListener.translationXListener$2(o4);
                    ((api.android.animation.ValueAnimator) oA2).addUpdateListener(o4);
                    i4 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getFromTranslationY();
                    i4 = Float.floatToRawIntBits((float) i4);
                    o5 = new float[i2];
                    ((float[]) o5)[i1] = Float.intBitsToFloat(i4);
                    ((float[]) o5)[i0] = Float.intBitsToFloat(i3);
                    o3 = api.android.animation.ValueAnimator.ofFloat(o5);
                    arg3 = new api.android.view.View[] {(api.android.view.View) arg3};
                    arg3 = api.com.google.android.material.internal.MultiViewUpdateListener.translationYListener(arg3);
                    ((api.android.animation.ValueAnimator) o3).addUpdateListener(arg3);
                    arg3 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) arg3).$init();
                    o2 = new api.android.animation.Animator[i2];
                    ((Object[]) o2)[i1] = oA2;
                    ((Object[]) o2)[i0] = o3;
                    ((api.android.animation.AnimatorSet) arg3).playTogether(o2);
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    l0 = 300L;
                    block = 6; continue;
                case 5:
                    l0 = 250L;
                case 6:
                    ((api.android.animation.AnimatorSet) arg3).setDuration(l0);
                    oA2 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
                    oA1 = api.com.google.android.material.internal.ReversableAnimatedValueInterpolator.of(arg1, oA2);
                    ((api.android.animation.AnimatorSet) arg3).setInterpolator(oA1);
                    return arg3;
            }
        }
    }

    /** getTranslationYAnimator()Landroid/animation/Animator; */
    public static Object getTranslationYAnimator(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).rootView;
        i0 = ((api.android.view.View) o0).getHeight();
        i0 = Float.floatToRawIntBits((float) i0);
        i1 = 2;
        o1 = new float[i1];
        i2 = 0;
        o2 = null;
        ((float[]) o1)[i2] = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        i3 = 1;
        ((float[]) o1)[i3] = Float.intBitsToFloat(i0);
        o0 = api.android.animation.ValueAnimator.ofFloat(o1);
        o1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).rootView;
        o3 = new api.android.view.View[i3];
        ((Object[]) o3)[i2] = o1;
        o1 = api.com.google.android.material.internal.MultiViewUpdateListener.translationYListener(o3);
        ((api.android.animation.ValueAnimator) o0).addUpdateListener(o1);
        return o0;
    }

    /** lambda$addDrawerArrowDrawableAnimatorIfNeeded$3(Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable;Landroid/animation/ValueAnimator;)V */
    public static void lambda$addDrawerArrowDrawableAnimatorIfNeeded$3(Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = Float.floatToRawIntBits(((api.android.animation.ValueAnimator) arg2).getAnimatedFraction());
        ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) arg1).setProgress(Float.intBitsToFloat(iA1));
        return;
    }

    /** lambda$addFadeThroughDrawableAnimatorIfNeeded$4(Lcom/google/android/material/internal/FadeThroughDrawable;Landroid/animation/ValueAnimator;)V */
    public static void lambda$addFadeThroughDrawableAnimatorIfNeeded$4(Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = Float.floatToRawIntBits(((api.android.animation.ValueAnimator) arg2).getAnimatedFraction());
        ((api.com.google.android.material.internal.FadeThroughDrawable) arg1).setProgress(Float.intBitsToFloat(iA1));
        return;
    }

    /** lambda$getRootViewAnimator$2(FLandroid/graphics/Rect;Landroid/animation/ValueAnimator;)V */
    public static void lambda$getRootViewAnimator$2(Object self, float arg1, Object arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0, iA3 = 0;
        i0 = 0x3f800000;
        iA3 = Float.floatToRawIntBits(((api.android.animation.ValueAnimator) arg3).getAnimatedFraction());
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(iA3));
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
        arg3 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).rootView;
        ((api.com.google.android.material.internal.ClippableRoundedCornerLayout) arg3).updateClipBoundsAndCornerRadius$2(arg2, Float.intBitsToFloat(bits1));
        return;
    }

    /** lambda$startShowAnimationExpand$0()V */
    public static void lambda$startShowAnimationExpand$0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 1;
        o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getExpandCollapseAnimatorSet(i0);
        o1 = api.com.google.android.material.search.SearchViewAnimationHelper$1.$allocate();
        ((api.com.google.android.material.search.SearchViewAnimationHelper$1) o1).$init(self);
        ((api.android.animation.Animator) o0).addListener(o1);
        ((api.android.animation.AnimatorSet) o0).start();
        return;
    }

    /** lambda$startShowAnimationTranslate$1()V */
    public static void lambda$startShowAnimationTranslate$1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).rootView;
        i1 = ((api.android.view.View) o0).getHeight();
        i1 = Float.floatToRawIntBits((float) i1);
        ((api.android.view.View) o0).setTranslationY(Float.intBitsToFloat(i1));
        i0 = 1;
        o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getTranslateAnimatorSet(i0);
        o1 = api.com.google.android.material.search.SearchViewAnimationHelper$3.$allocate();
        ((api.com.google.android.material.search.SearchViewAnimationHelper$3) o1).$init(self);
        ((api.android.animation.Animator) o0).addListener(o1);
        ((api.android.animation.AnimatorSet) o0).start();
        return;
    }

    /** setActionMenuViewAlphaIfNeeded(F)V */
    public static void setActionMenuViewAlphaIfNeeded(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchView;
                    i0 = ((api.com.google.android.material.search.SearchView) o0).isMenuItemsAnimated();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).toolbar;
                    o0 = api.com.google.android.material.internal.ToolbarUtils.getActionMenuView(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(bits1));
                case 3:
                    return;
            }
        }
    }

    /** setContentViewsAlpha(F)V */
    public static void setContentViewsAlpha(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).clearButton;
        ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(bits1));
        o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).divider;
        ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(bits1));
        o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).contentContainer;
        ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(bits1));
        ((api.com.google.android.material.search.SearchViewAnimationHelper) self).setActionMenuViewAlphaIfNeeded(Float.intBitsToFloat(bits1));
        return;
    }

    /** setFullDrawableProgressIfNeeded(Landroid/graphics/drawable/Drawable;)V */
    public static void setFullDrawableProgressIfNeeded(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable ? 1 : 0);
                    i1 = 0x3f800000;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable.class);
                    ((api.androidx.appcompat.graphics.drawable.DrawerArrowDrawable) o0).setProgress(Float.intBitsToFloat(i1));
                case 2:
                    i0 = (arg1 instanceof api.com.google.android.material.internal.FadeThroughDrawable ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.internal.FadeThroughDrawable.class);
                    ((api.com.google.android.material.internal.FadeThroughDrawable) arg1).setProgress(Float.intBitsToFloat(i1));
                case 4:
                    return;
            }
        }
    }

    /** setMenuItemsNotClickable(Landroidx/appcompat/widget/Toolbar;)V */
    public static void setMenuItemsNotClickable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.google.android.material.internal.ToolbarUtils.getActionMenuView(arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 2:
                    i2 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    if (i1 >= i2) { block = 4; continue; }
                case 3:
                    o2 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                    ((api.android.view.View) o2).setClickable(i0);
                    ((api.android.view.View) o2).setFocusable(i0);
                    ((api.android.view.View) o2).setFocusableInTouchMode(i0);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setUpDummyToolbarIfNeeded()V */
    public static void setUpDummyToolbarIfNeeded(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).dummyToolbar;
                    o0 = ((api.androidx.appcompat.widget.Toolbar) o0).getMenu();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.Menu) o0).clear();
                case 2:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar;
                    i0 = ((api.com.google.android.material.search.SearchBar) o0).getMenuResId();
                    i1 = -1;
                    if (i0 == i1) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchView;
                    i0 = ((api.com.google.android.material.search.SearchView) o0).isMenuItemsAnimated();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).dummyToolbar;
                    o1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar;
                    i1 = ((api.com.google.android.material.search.SearchBar) o1).getMenuResId();
                    ((api.androidx.appcompat.widget.Toolbar) o0).inflateMenu(i1);
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).dummyToolbar;
                    ((api.com.google.android.material.search.SearchViewAnimationHelper) self).setMenuItemsNotClickable(o0);
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).dummyToolbar;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setVisibility(i1);
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).dummyToolbar;
                    i1 = 8;
                    ((api.android.view.View) o0).setVisibility(i1);
                case 6:
                    return;
            }
        }
    }

    /** startHideAnimationCollapse()V */
    public static void startHideAnimationCollapse(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchView;
                    i0 = ((api.com.google.android.material.search.SearchView) o0).isAdjustNothingSoftInputMode();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchView;
                    ((api.com.google.android.material.search.SearchView) o0).clearFocusAndHideKeyboard();
                case 2:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getExpandCollapseAnimatorSet(i0);
                    o1 = api.com.google.android.material.search.SearchViewAnimationHelper$2.$allocate();
                    ((api.com.google.android.material.search.SearchViewAnimationHelper$2) o1).$init(self);
                    ((api.android.animation.Animator) o0).addListener(o1);
                    ((api.android.animation.AnimatorSet) o0).start();
                    return;
            }
        }
    }

    /** startHideAnimationTranslate()V */
    public static void startHideAnimationTranslate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchView;
                    i0 = ((api.com.google.android.material.search.SearchView) o0).isAdjustNothingSoftInputMode();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchView;
                    ((api.com.google.android.material.search.SearchView) o0).clearFocusAndHideKeyboard();
                case 2:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).getTranslateAnimatorSet(i0);
                    o1 = api.com.google.android.material.search.SearchViewAnimationHelper$4.$allocate();
                    ((api.com.google.android.material.search.SearchViewAnimationHelper$4) o1).$init(self);
                    ((api.android.animation.Animator) o0).addListener(o1);
                    ((api.android.animation.AnimatorSet) o0).start();
                    return;
            }
        }
    }

    /** startShowAnimationExpand()V */
    public static void startShowAnimationExpand(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchView;
                    i0 = ((api.com.google.android.material.search.SearchView) o0).isAdjustNothingSoftInputMode();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchView;
                    ((api.com.google.android.material.search.SearchView) o0).requestFocusAndShowKeyboardIfNeeded();
                case 2:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchView;
                    o1 = api.com.google.android.material.search.SearchView$TransitionState.SHOWING;
                    ((api.com.google.android.material.search.SearchView) o0).setTransitionState(o1);
                    ((api.com.google.android.material.search.SearchViewAnimationHelper) self).setUpDummyToolbarIfNeeded();
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).editText;
                    o1 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar;
                    o1 = ((api.com.google.android.material.search.SearchBar) o1).getText();
                    ((api.android.widget.TextView) o0).setText(o1);
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).editText;
                    o1 = ((api.android.widget.EditText) o0).getText();
                    i1 = ((api.java.lang.CharSequence) o1).length();
                    ((api.android.widget.EditText) o0).setSelection(i1);
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).rootView;
                    i1 = 4;
                    ((api.android.view.View) o0).setVisibility(i1);
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).rootView;
                    o1 = api.com.google.android.material.search.u.$allocate();
                    ((api.com.google.android.material.search.u) o1).$init(self);
                    ((api.android.view.View) o0).post(o1);
                    return;
            }
        }
    }

    /** startShowAnimationTranslate()V */
    public static void startShowAnimationTranslate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchView;
                    i0 = ((api.com.google.android.material.search.SearchView) o0).isAdjustNothingSoftInputMode();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchView;
                    api.java.util.Objects.requireNonNull(o0);
                    o1 = api.com.google.android.material.search.w.$allocate();
                    ((api.com.google.android.material.search.w) o1).$init(o0);
                    l2 = 150L;
                    ((api.android.view.View) o0).postDelayed(o1, l2);
                case 2:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).rootView;
                    i1 = 4;
                    ((api.android.view.View) o0).setVisibility(i1);
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).rootView;
                    o1 = api.com.google.android.material.search.x.$allocate();
                    ((api.com.google.android.material.search.x) o1).$init(self);
                    ((api.android.view.View) o0).post(o1);
                    return;
            }
        }
    }

    /** hide()V */
    public static void hide(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.search.SearchViewAnimationHelper) self).startHideAnimationCollapse();
                    block = 3; continue;
                case 2:
                    ((api.com.google.android.material.search.SearchViewAnimationHelper) self).startHideAnimationTranslate();
                case 3:
                    return;
            }
        }
    }

    /** setSearchBar(Lcom/google/android/material/search/SearchBar;)V */
    public static void setSearchBar(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar = arg1;
        return;
    }

    /** show()V */
    public static void show(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.search.SearchViewAnimationHelper) self).searchBar;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.search.SearchViewAnimationHelper) self).startShowAnimationExpand();
                    block = 3; continue;
                case 2:
                    ((api.com.google.android.material.search.SearchViewAnimationHelper) self).startShowAnimationTranslate();
                case 3:
                    return;
            }
        }
    }
}

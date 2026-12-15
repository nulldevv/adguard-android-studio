package lowered.androidx.vectordrawable.graphics.drawable;

/** AnimatedVectorDrawableCompat.java (androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) */
public final class AnimatedVectorDrawableCompat {
    public static final String ANIMATED_VECTOR = "animated-vector";
    public static final boolean DBG_ANIMATION_VECTOR_DRAWABLE = false;
    public static final String LOGTAG = "AnimatedVDCompat";
    public static final String TARGET = "target";
    /** Landroidx/vectordrawable/graphics/drawable/AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState; */
    public Object mAnimatedVectorState;
    /** Ljava/util/ArrayList; */
    public Object mAnimationCallbacks;
    /** Landroid/animation/Animator$AnimatorListener; */
    public Object mAnimatorListener;
    /** Landroid/animation/ArgbEvaluator; */
    public Object mArgbEvaluator;
    /** Landroidx/vectordrawable/graphics/drawable/AnimatedVectorDrawableCompat$AnimatedVectorDrawableDelegateState; */
    public Object mCachedConstantStateDelegate;
    /** Landroid/graphics/drawable/Drawable$Callback; */
    public Object mCallback;
    /** Landroid/content/Context; */
    public Object mContext;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).$init(o0, o0, o0);
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).$init(arg1, o0, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/vectordrawable/graphics/drawable/AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState;Landroid/content/res/Resources;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mArgbEvaluator = o0;
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatorListener = o0;
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimationCallbacks = o0;
                    o0 = api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$1.$allocate();
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$1) o0).$init(self);
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mCallback = o0;
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mContext = arg1;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState = arg2;
                    block = 3; continue;
                case 2:
                    o1 = api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState.$allocate();
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o1).$init(arg1, arg2, o0, arg3);
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState = o1;
                case 3:
                    return;
            }
        }
    }

    /** clearAnimationCallbacks(Landroid/graphics/drawable/Drawable;)V */
    public static void clearAnimationCallbacks(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.graphics.drawable.Animatable ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.drawable.AnimatedVectorDrawable.class);
                    ((api.android.graphics.drawable.AnimatedVectorDrawable) arg1).clearAnimationCallbacks();
                    return;
            }
        }
    }

    /** create(Landroid/content/Context;I)Landroidx/vectordrawable/graphics/drawable/AnimatedVectorDrawableCompat; */
    public static Object create(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.$allocate();
        ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) o0).$init(arg1);
        o1 = ((api.android.content.Context) arg1).getResources();
        arg1 = ((api.android.content.Context) arg1).getTheme();
        arg1 = api.androidx.core.content.res.ResourcesCompat.getDrawable(o1, arg2, arg1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) o0).mDelegateDrawable = arg1;
        oA1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) o0).mCallback;
        ((api.android.graphics.drawable.Drawable) arg1).setCallback(oA1);
        arg1 = api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableDelegateState.$allocate();
        oA1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) o0).mDelegateDrawable;
        oA1 = ((api.android.graphics.drawable.Drawable) oA1).getConstantState();
        ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableDelegateState) arg1).$init(oA1);
        ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) o0).mCachedConstantStateDelegate = arg1;
        return o0;
    }

    /** createFromXmlInner(Landroid/content/Context;Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroidx/vectordrawable/graphics/drawable/AnimatedVectorDrawableCompat; */
    public static Object createFromXmlInner(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.$allocate();
        ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) o0).$init(arg1);
        ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) o0).inflate(arg2, arg3, arg4, arg5);
        return o0;
    }

    /** registerAnimationCallback(Landroid/graphics/drawable/Drawable;Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback;)V */
    public static void registerAnimationCallback(Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = (arg1 instanceof api.android.graphics.drawable.Animatable ? 1 : 0);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.drawable.AnimatedVectorDrawable.class);
                    api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.registerPlatformCallback(arg1, arg2);
                case 6:
                    return;
            }
        }
    }

    /** registerPlatformCallback(Landroid/graphics/drawable/AnimatedVectorDrawable;Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback;)V */
    public static void registerPlatformCallback(Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) arg2).getPlatformCallback();
        ((api.android.graphics.drawable.AnimatedVectorDrawable) arg1).registerAnimationCallback(arg2);
        return;
    }

    /** removeAnimatorSetListener()V */
    public static void removeAnimatorSetListener(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatorListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o1).mAnimatorSet;
                    ((api.android.animation.Animator) o1).removeListener(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatorListener = o0;
                case 2:
                    return;
            }
        }
    }

    /** setupAnimatorsForTarget(Ljava/lang/String;Landroid/animation/Animator;)V */
    public static void setupAnimatorsForTarget(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mVectorDrawable;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).getTargetByName(arg1);
                    ((api.android.animation.Animator) arg2).setTarget(o0);
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mAnimators;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mAnimators = o1;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o1 = api.androidx.collection.ArrayMap.$allocate();
                    ((api.androidx.collection.ArrayMap) o1).$init();
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mTargetNameMap = o1;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mAnimators;
                    ((api.java.util.ArrayList) o0).add(arg2);
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mTargetNameMap;
                    ((api.androidx.collection.SimpleArrayMap) o0).put(arg2, arg1);
                    return;
            }
        }
    }

    /** setupColorAnimator(Landroid/animation/Animator;)V */
    public static void setupColorAnimator(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.animation.AnimatorSet ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.android.animation.AnimatorSet.class);
                    o0 = ((api.android.animation.AnimatorSet) o0).getChildAnimations();
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = ((api.java.util.List) o0).size();
                    if (i1 >= i2) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.List) o0).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.android.animation.Animator.class);
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).setupColorAnimator(o2);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    i0 = (arg1 instanceof api.android.animation.ObjectAnimator ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.android.animation.ObjectAnimator.class);
                    o0 = ((api.android.animation.ObjectAnimator) arg1).getPropertyName();
                    o1 = "fillColor";
                    i1 = ((api.java.lang.String) o1).$equals(o0);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    o1 = "strokeColor";
                    i0 = ((api.java.lang.String) o1).$equals(o0);
                    if (i0 == 0) { block = 11; continue; }
                case 8:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mArgbEvaluator;
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = api.android.animation.ArgbEvaluator.$allocate();
                    ((api.android.animation.ArgbEvaluator) o0).$init();
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mArgbEvaluator = o0;
                case 10:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mArgbEvaluator;
                    ((api.android.animation.ValueAnimator) arg1).setEvaluator(o0);
                case 11:
                    return;
            }
        }
    }

    /** unregisterAnimationCallback(Landroid/graphics/drawable/Drawable;Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback;)Z */
    public static int unregisterAnimationCallback(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i1 = (arg1 instanceof api.android.graphics.drawable.Animatable ? 1 : 0);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.drawable.AnimatedVectorDrawable.class);
                    iA0 = api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.unregisterPlatformCallback(arg1, arg2);
                    return iA0;
                case 6:
                    return i0;
            }
        }
    }

    /** unregisterPlatformCallback(Landroid/graphics/drawable/AnimatedVectorDrawable;Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback;)Z */
    public static int unregisterPlatformCallback(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        arg2 = ((api.androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback) arg2).getPlatformCallback();
        iA0 = ((api.android.graphics.drawable.AnimatedVectorDrawable) arg1).unregisterAnimationCallback(arg2);
        return iA0;
    }

    /** applyTheme(Landroid/content/res/Resources$Theme;)V */
    public static void applyTheme(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.graphics.drawable.DrawableCompat.applyTheme(o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** canApplyTheme()Z */
    public static int canApplyTheme(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.core.graphics.drawable.DrawableCompat.canApplyTheme(o0);
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** clearAnimationCallbacks()V */
    public static void clearAnimationCallbacks$2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.AnimatedVectorDrawable.class);
                    ((api.android.graphics.drawable.AnimatedVectorDrawable) o0).clearAnimationCallbacks();
                    return;
                case 2:
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).removeAnimatorSetListener();
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimationCallbacks;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.java.util.ArrayList) o0).clear();
                    return;
            }
        }
    }

    /** clearColorFilter()V */
    public static void clearColorFilter(Object self) throws Throwable {
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$clearColorFilter();
        return;
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
                    return;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mVectorDrawable;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).draw(arg1);
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) arg1).mAnimatorSet;
                    iA1 = ((api.android.animation.AnimatorSet) arg1).isStarted();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                case 4:
                    return;
            }
        }
    }

    /** getAlpha()I */
    public static int getAlpha(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.core.graphics.drawable.DrawableCompat.getAlpha(o0);
                    return i0;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mVectorDrawable;
                    i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).getAlpha();
                    return i0;
            }
        }
    }

    /** getChangingConfigurations()I */
    public static int getChangingConfigurations(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getChangingConfigurations();
                    return i0;
                case 2:
                    i0 = ((api.android.graphics.drawable.Drawable) self).$parent$getChangingConfigurations();
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    i1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o1).mChangingConfigurations;
                    i0 = i0 | i1;
                    return i0;
            }
        }
    }

    /** getColorFilter()Landroid/graphics/ColorFilter; */
    public static Object getColorFilter(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.graphics.drawable.DrawableCompat.getColorFilter(o0);
                    return o0;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mVectorDrawable;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).getColorFilter();
                    return o0;
            }
        }
    }

    /** getConstantState()Landroid/graphics/drawable/Drawable$ConstantState; */
    public static Object getConstantState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableDelegateState.$allocate();
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    o1 = ((api.android.graphics.drawable.Drawable) o1).getConstantState();
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableDelegateState) o0).$init(o1);
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getCurrent()Landroid/graphics/drawable/Drawable; */
    public static Object getCurrent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$getCurrent();
        return o0;
    }

    /** getIntrinsicHeight()I */
    public static int getIntrinsicHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicHeight();
                    return i0;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mVectorDrawable;
                    i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).getIntrinsicHeight();
                    return i0;
            }
        }
    }

    /** getIntrinsicWidth()I */
    public static int getIntrinsicWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
                    return i0;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mVectorDrawable;
                    i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).getIntrinsicWidth();
                    return i0;
            }
        }
    }

    /** getMinimumHeight()I */
    public static int getMinimumHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$getMinimumHeight();
        return i0;
    }

    /** getMinimumWidth()I */
    public static int getMinimumWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$getMinimumWidth();
        return i0;
    }

    /** getOpacity()I */
    public static int getOpacity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getOpacity();
                    return i0;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mVectorDrawable;
                    i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).getOpacity();
                    return i0;
            }
        }
    }

    /** getPadding(Landroid/graphics/Rect;)Z */
    public static int getPadding(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$getPadding(arg1);
        return iA1;
    }

    /** getState()[I */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$getState();
        return o0;
    }

    /** getTransparentRegion()Landroid/graphics/Region; */
    public static Object getTransparentRegion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$getTransparentRegion();
        return o0;
    }

    /** inflate(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;)V */
    public static void inflate(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).inflate(arg1, arg2, arg3, o0);
        return;
    }

    /** inflate(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V */
    public static void inflate$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.graphics.drawable.DrawableCompat.inflate(o0, arg1, arg2, arg3, arg4);
                    return;
                case 2:
                    i0 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getEventType();
                    i1 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getDepth();
                    i2 = 1;
                    i1 = i1 + i2;
                case 3:
                    if (i0 == i2) { block = 20; continue; }
                case 4:
                    i3 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getDepth();
                    if (i3 >= i1) { block = 6; continue; }
                case 5:
                    i3 = 3;
                    if (i0 == i3) { block = 20; continue; }
                case 6:
                    i3 = 2;
                    if (i0 != i3) { block = 19; continue; }
                case 7:
                    o0 = ((api.org.xmlpull.v1.XmlPullParser) arg2).getName();
                    o3 = "animated-vector";
                    i3 = ((api.java.lang.String) o3).$equals(o0);
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 13; continue; }
                case 8:
                    o0 = api.androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_ANIMATED_VECTOR_DRAWABLE;
                    o0 = api.androidx.core.content.res.TypedArrayUtils.obtainAttributes(arg1, arg4, arg3, o0);
                    i3 = ((api.android.content.res.TypedArray) o0).getResourceId(i4, i4);
                    if (i3 == 0) { block = 12; continue; }
                case 9:
                    o3 = api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.create(arg1, i3, arg4);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o3).setAllowCaching(i4);
                    o4 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mCallback;
                    ((api.android.graphics.drawable.Drawable) o3).setCallback(o4);
                    o4 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o4 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o4).mVectorDrawable;
                    if (o4 == null) { block = 11; continue; }
                case 10:
                    i5 = 0;
                    o5 = null;
                    ((api.android.graphics.drawable.Drawable) o4).setCallback(o5);
                case 11:
                    o4 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o4).mVectorDrawable = o3;
                case 12:
                    ((api.android.content.res.TypedArray) o0).recycle();
                    block = 19; continue;
                case 13:
                    o3 = "target";
                    i0 = ((api.java.lang.String) o3).$equals(o0);
                    if (i0 == 0) { block = 19; continue; }
                case 14:
                    o0 = api.androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_ANIMATED_VECTOR_DRAWABLE_TARGET;
                    o0 = ((api.android.content.res.Resources) arg1).obtainAttributes(arg3, o0);
                    o3 = ((api.android.content.res.TypedArray) o0).getString(i4);
                    i4 = ((api.android.content.res.TypedArray) o0).getResourceId(i2, i4);
                    if (i4 == 0) { block = 18; continue; }
                case 15:
                    o5 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mContext;
                    if (o5 == null) { block = 17; continue; }
                case 16:
                    o4 = api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadAnimator(o5, i4);
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).setupAnimatorsForTarget(o3, o4);
                    block = 18; continue;
                case 17:
                    ((api.android.content.res.TypedArray) o0).recycle();
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Context can\'t be null when inflating animators";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 18:
                    ((api.android.content.res.TypedArray) o0).recycle();
                case 19:
                    i0 = ((api.org.xmlpull.v1.XmlPullParser) arg2).next();
                    block = 3; continue;
                case 20:
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) arg1).setupAnimatorSet();
                    return;
            }
        }
    }

    /** isAutoMirrored()Z */
    public static int isAutoMirrored(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.core.graphics.drawable.DrawableCompat.isAutoMirrored(o0);
                    return i0;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mVectorDrawable;
                    i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).isAutoMirrored();
                    return i0;
            }
        }
    }

    /** isRunning()Z */
    public static int isRunning(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.AnimatedVectorDrawable.class);
                    i0 = ((api.android.graphics.drawable.AnimatedVectorDrawable) o0).isRunning();
                    return i0;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mAnimatorSet;
                    i0 = ((api.android.animation.AnimatorSet) o0).isRunning();
                    return i0;
            }
        }
    }

    /** isStateful()Z */
    public static int isStateful(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).isStateful();
                    return i0;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mVectorDrawable;
                    i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).isStateful();
                    return i0;
            }
        }
    }

    /** jumpToCurrentState()V */
    public static void jumpToCurrentState(Object self) throws Throwable {
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$jumpToCurrentState();
        return;
    }

    /** mutate()Landroid/graphics/drawable/Drawable; */
    public static Object mutate(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).mutate();
                case 2:
                    return self;
            }
        }
    }

    /** onBoundsChange(Landroid/graphics/Rect;)V */
    public static void onBoundsChange(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(arg1);
                    return;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mVectorDrawable;
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(arg1);
                    return;
            }
        }
    }

    /** onLevelChange(I)Z */
    public static int onLevelChange(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.graphics.drawable.Drawable) o0).setLevel(arg1);
                    return arg1;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mVectorDrawable;
                    arg1 = ((api.android.graphics.drawable.Drawable) o0).setLevel(arg1);
                    return arg1;
            }
        }
    }

    /** onStateChange([I)Z */
    public static int onStateChange(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.graphics.drawable.Drawable) o0).setState(arg1);
                    return iA1;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mVectorDrawable;
                    iA1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).setState(arg1);
                    return iA1;
            }
        }
    }

    /** registerAnimationCallback(Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback;)V */
    public static void registerAnimationCallback$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.AnimatedVectorDrawable.class);
                    api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.registerPlatformCallback(o0, arg1);
                    return;
                case 2:
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimationCallbacks;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimationCallbacks = o0;
                case 6:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimationCallbacks;
                    i0 = ((api.java.util.ArrayList) o0).contains(arg1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimationCallbacks;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatorListener;
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    arg1 = api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$2.$allocate();
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$2) arg1).$init(self);
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatorListener = arg1;
                case 10:
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) arg1).mAnimatorSet;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatorListener;
                    ((api.android.animation.Animator) arg1).addListener(o0);
                    return;
            }
        }
    }

    /** setAlpha(I)V */
    public static void setAlpha(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).setAlpha(arg1);
                    return;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mVectorDrawable;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).setAlpha(arg1);
                    return;
            }
        }
    }

    /** setAutoMirrored(Z)V */
    public static void setAutoMirrored(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.graphics.drawable.DrawableCompat.setAutoMirrored(o0, arg1);
                    return;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mVectorDrawable;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).setAutoMirrored(arg1);
                    return;
            }
        }
    }

    /** setChangingConfigurations(I)V */
    public static void setChangingConfigurations(Object self, int arg1) throws Throwable {
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$setChangingConfigurations(arg1);
        return;
    }

    /** setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V */
    public static void setColorFilter(Object self, int arg1, Object arg2) throws Throwable {
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$setColorFilter(arg1, arg2);
        return;
    }

    /** setColorFilter(Landroid/graphics/ColorFilter;)V */
    public static void setColorFilter$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).setColorFilter(arg1);
                    return;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mVectorDrawable;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).setColorFilter(arg1);
                    return;
            }
        }
    }

    /** setFilterBitmap(Z)V */
    public static void setFilterBitmap(Object self, int arg1) throws Throwable {
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$setFilterBitmap(arg1);
        return;
    }

    /** setHotspot(FF)V */
    public static void setHotspot(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$setHotspot(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
        return;
    }

    /** setHotspotBounds(IIII)V */
    public static void setHotspotBounds(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$setHotspotBounds(arg1, arg2, arg3, arg4);
        return;
    }

    /** setState([I)Z */
    public static int setState(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).$parent$setState(arg1);
        return iA1;
    }

    /** setTint(I)V */
    public static void setTint(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.graphics.drawable.DrawableCompat.setTint(o0, arg1);
                    return;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mVectorDrawable;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).setTint(arg1);
                    return;
            }
        }
    }

    /** setTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, arg1);
                    return;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mVectorDrawable;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).setTintList(arg1);
                    return;
            }
        }
    }

    /** setTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintMode(o0, arg1);
                    return;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mVectorDrawable;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).setTintMode(arg1);
                    return;
            }
        }
    }

    /** setVisible(ZZ)Z */
    public static int setVisible(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.graphics.drawable.Drawable) o0).setVisible(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mVectorDrawable;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o0).setVisible(arg1, arg2);
                    arg1 = ((api.android.graphics.drawable.Drawable) self).$parent$setVisible(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.AnimatedVectorDrawable.class);
                    ((api.android.graphics.drawable.AnimatedVectorDrawable) o0).start();
                    return;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mAnimatorSet;
                    i0 = ((api.android.animation.AnimatorSet) o0).isStarted();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mAnimatorSet;
                    ((api.android.animation.AnimatorSet) o0).start();
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                    return;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.AnimatedVectorDrawable.class);
                    ((api.android.graphics.drawable.AnimatedVectorDrawable) o0).stop();
                    return;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimatedVectorState;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) o0).mAnimatorSet;
                    ((api.android.animation.AnimatorSet) o0).end();
                    return;
            }
        }
    }

    /** unregisterAnimationCallback(Landroidx/vectordrawable/graphics/drawable/Animatable2Compat$AnimationCallback;)Z */
    public static int unregisterAnimationCallback$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCommon) self).mDelegateDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.AnimatedVectorDrawable.class);
                    api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.unregisterPlatformCallback(o0, arg1);
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimationCallbacks;
                    if (o0 == null) { block = 8; continue; }
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    iA1 = ((api.java.util.ArrayList) o0).remove(arg1);
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).mAnimationCallbacks;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) self).removeAnimatorSetListener();
                case 7:
                    return iA1;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }
}

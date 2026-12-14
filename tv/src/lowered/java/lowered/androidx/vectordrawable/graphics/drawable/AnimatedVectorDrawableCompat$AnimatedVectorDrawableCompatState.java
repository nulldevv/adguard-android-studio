package lowered.androidx.vectordrawable.graphics.drawable;

/** androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState */
public final class AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState {
    /** Landroid/animation/AnimatorSet; */
    public Object mAnimatorSet;
    /** Ljava/util/ArrayList; */
    public Object mAnimators;
    public int mChangingConfigurations;
    /** Landroidx/collection/ArrayMap; */
    public Object mTargetNameMap;
    /** Landroidx/vectordrawable/graphics/drawable/VectorDrawableCompat; */
    public Object mVectorDrawable;

    /** <init>(Landroid/content/Context;Landroidx/vectordrawable/graphics/drawable/AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState;Landroid/graphics/drawable/Drawable$Callback;Landroid/content/res/Resources;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.drawable.Drawable$ConstantState) self).$init();
                    if (arg2 == null) { block = 11; continue; }
                case 1:
                    iA1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) arg2).mChangingConfigurations;
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) self).mChangingConfigurations = iA1;
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) arg2).mVectorDrawable;
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 2:
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) arg1).getConstantState();
                    if (arg4 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.android.graphics.drawable.Drawable$ConstantState) arg1).newDrawable(arg4);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.class);
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) self).mVectorDrawable = arg1;
                    block = 5; continue;
                case 4:
                    arg1 = ((api.android.graphics.drawable.Drawable$ConstantState) arg1).newDrawable();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.class);
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) self).mVectorDrawable = arg1;
                case 5:
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) self).mVectorDrawable;
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) arg1).mutate();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.class);
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) self).mVectorDrawable = arg1;
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(arg3);
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) self).mVectorDrawable;
                    arg3 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) arg2).mVectorDrawable;
                    arg3 = ((api.android.graphics.drawable.Drawable) arg3).getBounds();
                    ((api.android.graphics.drawable.Drawable) arg1).setBounds(arg3);
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) self).mVectorDrawable;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) arg1).setAllowCaching(i0);
                case 6:
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) arg2).mAnimators;
                    if (arg1 == null) { block = 11; continue; }
                case 7:
                    iA1 = ((api.java.util.ArrayList) arg1).size();
                    arg3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg3).$init(iA1);
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) self).mAnimators = arg3;
                    arg3 = api.androidx.collection.ArrayMap.$allocate();
                    ((api.androidx.collection.ArrayMap) arg3).$init(iA1);
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) self).mTargetNameMap = arg3;
                case 8:
                    if (i0 >= iA1) { block = 10; continue; }
                case 9:
                    arg3 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) arg2).mAnimators;
                    arg3 = ((api.java.util.ArrayList) arg3).get(i0);
                    arg3 = bridge.Runtime.cast(arg3, api.android.animation.Animator.class);
                    arg4 = ((api.android.animation.Animator) arg3).$clone();
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) arg2).mTargetNameMap;
                    arg3 = ((api.androidx.collection.SimpleArrayMap) o1).get(arg3);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) self).mVectorDrawable;
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat) o1).getTargetByName(arg3);
                    ((api.android.animation.Animator) arg4).setTarget(o1);
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) self).mAnimators;
                    ((api.java.util.ArrayList) o1).add(arg4);
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) self).mTargetNameMap;
                    ((api.androidx.collection.SimpleArrayMap) o1).put(arg4, arg3);
                    i0 = i0 + 1;
                    block = 8; continue;
                case 10:
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) self).setupAnimatorSet();
                case 11:
                    return;
            }
        }
    }

    /** getChangingConfigurations()I */
    public static int getChangingConfigurations(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) self).mChangingConfigurations;
        return i0;
    }

    /** newDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object newDrawable(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        o1 = "No constant state support for SDK < 24.";
        ((api.java.lang.IllegalStateException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** newDrawable(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable; */
    public static Object newDrawable$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.IllegalStateException.$allocate();
        o0 = "No constant state support for SDK < 24.";
        ((api.java.lang.IllegalStateException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** setupAnimatorSet()V */
    public static void setupAnimatorSet(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) self).mAnimatorSet;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.animation.AnimatorSet.$allocate();
                    ((api.android.animation.AnimatorSet) o0).$init();
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) self).mAnimatorSet = o0;
                case 2:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) self).mAnimatorSet;
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$AnimatedVectorDrawableCompatState) self).mAnimators;
                    ((api.android.animation.AnimatorSet) o0).playTogether$2(o1);
                    return;
            }
        }
    }
}

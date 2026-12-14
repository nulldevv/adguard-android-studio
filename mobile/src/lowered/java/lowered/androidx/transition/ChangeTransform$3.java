package lowered.androidx.transition;

/** androidx.transition.ChangeTransform$3 */
public final class ChangeTransform$3 {
    public boolean mIsCanceled;
    /** Landroid/graphics/Matrix; */
    public Object mTempMatrix;
    /** Landroidx/transition/ChangeTransform; */
    public Object this$0;
    /** Landroid/graphics/Matrix; */
    public Object val$finalEndMatrix;
    public boolean val$handleParentChange;
    /** Landroidx/transition/ChangeTransform$PathAnimatorMatrix; */
    public Object val$pathAnimatorMatrix;
    /** Landroidx/transition/ChangeTransform$Transforms; */
    public Object val$transforms;
    /** Landroid/view/View; */
    public Object val$view;

    /** <init>(Landroidx/transition/ChangeTransform;ZLandroid/graphics/Matrix;Landroid/view/View;Landroidx/transition/ChangeTransform$Transforms;Landroidx/transition/ChangeTransform$PathAnimatorMatrix;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        ((api.androidx.transition.ChangeTransform$3) self).this$0 = arg1;
        ((api.androidx.transition.ChangeTransform$3) self).val$handleParentChange = arg2;
        ((api.androidx.transition.ChangeTransform$3) self).val$finalEndMatrix = arg3;
        ((api.androidx.transition.ChangeTransform$3) self).val$view = arg4;
        ((api.androidx.transition.ChangeTransform$3) self).val$transforms = arg5;
        ((api.androidx.transition.ChangeTransform$3) self).val$pathAnimatorMatrix = arg6;
        ((api.android.animation.AnimatorListenerAdapter) self).$init();
        arg1 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) arg1).$init();
        ((api.androidx.transition.ChangeTransform$3) self).mTempMatrix = arg1;
        return;
    }

    /** setCurrentMatrix(Landroid/graphics/Matrix;)V */
    public static void setCurrentMatrix(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.transition.ChangeTransform$3) self).mTempMatrix;
        ((api.android.graphics.Matrix) o0).set(arg1);
        arg1 = ((api.androidx.transition.ChangeTransform$3) self).val$view;
        i0 = api.androidx.transition.R$id.transition_transform;
        o1 = ((api.androidx.transition.ChangeTransform$3) self).mTempMatrix;
        ((api.android.view.View) arg1).setTag(i0, o1);
        arg1 = ((api.androidx.transition.ChangeTransform$3) self).val$transforms;
        o0 = ((api.androidx.transition.ChangeTransform$3) self).val$view;
        ((api.androidx.transition.ChangeTransform$Transforms) arg1).restore(o0);
        return;
    }

    /** onAnimationCancel(Landroid/animation/Animator;)V */
    public static void onAnimationCancel(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        ((api.androidx.transition.ChangeTransform$3) self).mIsCanceled = iA1;
        return;
    }

    /** onAnimationEnd(Landroid/animation/Animator;)V */
    public static void onAnimationEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.transition.ChangeTransform$3) self).mIsCanceled;
                    i0 = 0;
                    o0 = null;
                    if (iA1 != 0) { block = 5; continue; }
                case 1:
                    iA1 = ((api.androidx.transition.ChangeTransform$3) self).val$handleParentChange;
                    if (iA1 == 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.androidx.transition.ChangeTransform$3) self).this$0;
                    iA1 = ((api.androidx.transition.ChangeTransform) arg1).mUseOverlay;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.transition.ChangeTransform$3) self).val$finalEndMatrix;
                    ((api.androidx.transition.ChangeTransform$3) self).setCurrentMatrix(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.androidx.transition.ChangeTransform$3) self).val$view;
                    i1 = api.androidx.transition.R$id.transition_transform;
                    ((api.android.view.View) arg1).setTag(i1, o0);
                    arg1 = ((api.androidx.transition.ChangeTransform$3) self).val$view;
                    i1 = api.androidx.transition.R$id.parent_matrix;
                    ((api.android.view.View) arg1).setTag(i1, o0);
                case 5:
                    arg1 = ((api.androidx.transition.ChangeTransform$3) self).val$view;
                    api.androidx.transition.ViewUtils.setAnimationMatrix(arg1, o0);
                    arg1 = ((api.androidx.transition.ChangeTransform$3) self).val$transforms;
                    o0 = ((api.androidx.transition.ChangeTransform$3) self).val$view;
                    ((api.androidx.transition.ChangeTransform$Transforms) arg1).restore(o0);
                    return;
            }
        }
    }

    /** onAnimationPause(Landroid/animation/Animator;)V */
    public static void onAnimationPause(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.transition.ChangeTransform$3) self).val$pathAnimatorMatrix;
        arg1 = ((api.androidx.transition.ChangeTransform$PathAnimatorMatrix) arg1).getMatrix();
        ((api.androidx.transition.ChangeTransform$3) self).setCurrentMatrix(arg1);
        return;
    }

    /** onAnimationResume(Landroid/animation/Animator;)V */
    public static void onAnimationResume(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.transition.ChangeTransform$3) self).val$view;
        api.androidx.transition.ChangeTransform.setIdentityTransforms(arg1);
        return;
    }
}

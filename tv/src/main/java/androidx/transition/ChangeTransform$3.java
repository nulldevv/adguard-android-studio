package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Matrix;
import android.view.View;
import androidx.transition.ChangeTransform$PathAnimatorMatrix;
import androidx.transition.ChangeTransform$Transforms;
import androidx.transition.R.id;

/** ChangeTransform.java */
class ChangeTransform$3 extends AnimatorListenerAdapter {
    private boolean mIsCanceled;
    private Matrix mTempMatrix;
    final ChangeTransform this$0;
    final Matrix val$finalEndMatrix;
    final boolean val$handleParentChange;
    final ChangeTransform$PathAnimatorMatrix val$pathAnimatorMatrix;
    final ChangeTransform$Transforms val$transforms;
    final View val$view;

    public ChangeTransform$3(ChangeTransform this$0, boolean val$handleParentChange, Matrix val$finalEndMatrix, View val$view, ChangeTransform$Transforms val$transforms, ChangeTransform$PathAnimatorMatrix val$pathAnimatorMatrix) {
        this.this$0 = this$0;
        this.val$handleParentChange = val$handleParentChange;
        this.val$finalEndMatrix = val$finalEndMatrix;
        this.val$view = val$view;
        this.val$transforms = val$transforms;
        this.val$pathAnimatorMatrix = val$pathAnimatorMatrix;
        this.mTempMatrix = new Matrix();
    }

    private void setCurrentMatrix(Matrix matrix) {
        this.mTempMatrix.set(matrix);
        this.val$view.setTag(id.transition_transform, this.mTempMatrix);
        this.val$transforms.restore(this.val$view);
    }

    public void onAnimationCancel(Animator animator) {
        this.mIsCanceled = true;
    }

    public void onAnimationEnd(Animator animator) {
        if (!this.mIsCanceled) {
            if (this.val$handleParentChange && this.this$0.mUseOverlay) {
                this.setCurrentMatrix(this.val$finalEndMatrix);
            } else {
                this.val$view.setTag(id.transition_transform, null);
                this.val$view.setTag(id.parent_matrix, null);
            }
        }

        ViewUtils.setAnimationMatrix(this.val$view, null);
        this.val$transforms.restore(this.val$view);
    }

    public void onAnimationPause(Animator animator) {
        this.setCurrentMatrix(this.val$pathAnimatorMatrix.getMatrix());
    }

    public void onAnimationResume(Animator animator) {
        ChangeTransform.setIdentityTransforms(this.val$view);
    }
}

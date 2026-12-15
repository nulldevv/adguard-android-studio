package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import androidx.core.view.OneShotPreDrawListener;

/** FragmentAnim.java */
class FragmentAnim$EndViewTransitionAnimation extends AnimationSet implements Runnable {
    private boolean mAnimating = true;
    private final View mChild;
    private boolean mEnded;
    private final ViewGroup mParent;
    private boolean mTransitionEnded;

    public FragmentAnim$EndViewTransitionAnimation(Animation animation, ViewGroup mParent, View mChild) {
        super(false);
        this.mParent = mParent;
        this.mChild = mChild;
        this.addAnimation(animation);
        mParent.post(this);
    }

    public boolean getTransformation(long number, Transformation transformation) {
        this.mAnimating = true;
        if (this.mEnded) {
            return this.mTransitionEnded ^ true;
        } else {
            if (!super.getTransformation(number, transformation)) {
                this.mEnded = true;
                OneShotPreDrawListener.add(this.mParent, this);
            }

            return true;
        }
    }

    public boolean getTransformation(long number, Transformation transformation, float amount) {
        this.mAnimating = true;
        if (this.mEnded) {
            return this.mTransitionEnded ^ true;
        } else {
            if (!super.getTransformation(number, transformation, amount)) {
                this.mEnded = true;
                OneShotPreDrawListener.add(this.mParent, this);
            }

            return true;
        }
    }

    public void run() {
        if (!this.mEnded && this.mAnimating) {
            this.mAnimating = false;
            this.mParent.post(this);
        } else {
            this.mParent.endViewTransition(this.mChild);
            this.mTransitionEnded = true;
        }
    }
}

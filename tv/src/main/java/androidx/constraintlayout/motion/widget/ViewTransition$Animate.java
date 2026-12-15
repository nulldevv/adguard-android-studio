package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.view.animation.Interpolator;
import androidx.constraintlayout.core.motion.utils.KeyCache;

/** ViewTransition.java */
class ViewTransition$Animate {
    boolean hold_at_100;
    KeyCache mCache = new KeyCache();
    private final int mClearsTag;
    float mDpositionDt;
    int mDuration;
    Interpolator mInterpolator;
    long mLastRender;
    MotionController mMC;
    float mPosition;
    private final int mSetsTag;
    long mStart;
    Rect mTempRec;
    int mUpDuration;
    ViewTransitionController mVtController;
    boolean reverse = false;

    public ViewTransition$Animate(ViewTransitionController mVtController, MotionController mMC, int mDuration, int mUpDuration, int number, Interpolator mInterpolator, int mSetsTag, int mClearsTag) {
        this.mTempRec = new Rect();
        this.hold_at_100 = false;
        this.mVtController = mVtController;
        this.mMC = mMC;
        this.mDuration = mDuration;
        this.mUpDuration = mUpDuration;
        long number2 = System.nanoTime();
        this.mStart = number2;
        this.mLastRender = number2;
        this.mVtController.addAnimation(this);
        this.mInterpolator = mInterpolator;
        this.mSetsTag = mSetsTag;
        this.mClearsTag = mClearsTag;
        if (number == 3) {
            this.hold_at_100 = true;
        }

        float amount;
        if (mDuration == 0) {
            amount = Float.MAX_VALUE;
        } else {
            amount = 1.0F / mDuration;
        }

        this.mDpositionDt = amount;
        this.mutate();
    }

    public void mutate() {
        if (this.reverse) {
            this.mutateReverse();
        } else {
            this.mutateForward();
        }
    }

    public void mutateForward() {
        long number = System.nanoTime();
        long mLastRender = this.mLastRender;
        this.mLastRender = number;
        float mPosition = this.mPosition + (float)((number - mLastRender) * 1.0E-6) * this.mDpositionDt;
        this.mPosition = mPosition;
        if (mPosition >= 1.0F) {
            this.mPosition = 1.0F;
        }

        Interpolator mInterpolator = this.mInterpolator;
        if (mInterpolator == null) {
            mPosition = this.mPosition;
        } else {
            mPosition = mInterpolator.getInterpolation(this.mPosition);
        }

        MotionController mMC = this.mMC;
        boolean flag = mMC.interpolate(mMC.mView, mPosition, number, this.mCache);
        if (this.mPosition >= 1.0F) {
            if (this.mSetsTag != -1) {
                this.mMC.getView().setTag(this.mSetsTag, System.nanoTime());
            }

            if (this.mClearsTag != -1) {
                this.mMC.getView().setTag(this.mClearsTag, null);
            }

            if (!this.hold_at_100) {
                this.mVtController.removeAnimation(this);
            }
        }

        if (this.mPosition < 1.0F || flag) {
            this.mVtController.invalidate();
        }
    }

    public void mutateReverse() {
        long number = System.nanoTime();
        long mLastRender = this.mLastRender;
        this.mLastRender = number;
        float mPosition = this.mPosition - (float)((number - mLastRender) * 1.0E-6) * this.mDpositionDt;
        this.mPosition = mPosition;
        if (mPosition < 0.0F) {
            this.mPosition = 0.0F;
        }

        Interpolator mInterpolator = this.mInterpolator;
        if (mInterpolator == null) {
            mPosition = this.mPosition;
        } else {
            mPosition = mInterpolator.getInterpolation(this.mPosition);
        }

        MotionController mMC = this.mMC;
        boolean flag = mMC.interpolate(mMC.mView, mPosition, number, this.mCache);
        if (this.mPosition <= 0.0F) {
            if (this.mSetsTag != -1) {
                this.mMC.getView().setTag(this.mSetsTag, System.nanoTime());
            }

            if (this.mClearsTag != -1) {
                this.mMC.getView().setTag(this.mClearsTag, null);
            }

            this.mVtController.removeAnimation(this);
        }

        if (this.mPosition > 0.0F || flag) {
            this.mVtController.invalidate();
        }
    }

    public void reactTo(int number, float amount, float amount2) {
        if (number != 1) {
            if (number == 2) {
                this.mMC.getView().getHitRect(this.mTempRec);
                if (!this.mTempRec.contains((int)amount, (int)amount2) && !this.reverse) {
                    this.reverse(true);
                }
            }
        } else {
            if (!this.reverse) {
                this.reverse(true);
            }
        }
    }

    public void reverse(boolean reverse2) {
        this.reverse = reverse2;
        if (reverse2) {
            int mUpDuration = this.mUpDuration;
            if (mUpDuration != -1) {
                float amount;
                if (mUpDuration == 0) {
                    amount = Float.MAX_VALUE;
                } else {
                    amount = 1.0F / mUpDuration;
                }

                this.mDpositionDt = amount;
            }
        }

        this.mVtController.invalidate();
        this.mLastRender = System.nanoTime();
    }
}

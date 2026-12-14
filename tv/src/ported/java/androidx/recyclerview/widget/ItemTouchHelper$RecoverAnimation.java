package androidx.recyclerview.widget;

/** ItemTouchHelper.java */
class ItemTouchHelper$RecoverAnimation implements android.animation.Animator.AnimatorListener {
    final int mActionState;
    final int mAnimationType;
    boolean mEnded;
    private float mFraction;
    boolean mIsPendingCleanup;
    boolean mOverridden;
    final float mStartDx;
    final float mStartDy;
    final float mTargetX;
    final float mTargetY;
    private final android.animation.ValueAnimator mValueAnimator;
    final androidx.recyclerview.widget.RecyclerView$ViewHolder mViewHolder;
    float mX;
    float mY;

    public ItemTouchHelper$RecoverAnimation(androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder, int value, int value2, float value3, float value4, float value5, float value6) {
        this.mOverridden = false;
        this.mEnded = false;
        this.mActionState = value2;
        this.mAnimationType = value;
        this.mViewHolder = viewHolder;
        this.mStartDx = value3;
        this.mStartDy = value4;
        this.mTargetX = value5;
        this.mTargetY = value6;
        float[] array = new float[2];
        array[0] = 0.0f;
        array[1] = 1.0f;
        android.animation.ValueAnimator valueAnimator = android.animation.ValueAnimator.ofFloat(array);
        this.mValueAnimator = valueAnimator;
        androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation$1 item = new androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation$1(this);
        valueAnimator.addUpdateListener((android.animation.ValueAnimator.AnimatorUpdateListener) item);
        android.view.View view = viewHolder.itemView;
        ((android.animation.Animator) valueAnimator).setTarget((Object) view);
        ((android.animation.Animator) valueAnimator).addListener((android.animation.Animator.AnimatorListener) this);
        this.setFraction(0.0f);
    }

    public void cancel() {
        android.animation.ValueAnimator valueAnimator = this.mValueAnimator;
        valueAnimator.cancel();
    }

    public void onAnimationCancel(android.animation.Animator animator) {
        this.setFraction(1.0f);
    }

    public void onAnimationEnd(android.animation.Animator animator) {
        boolean flag = this.mEnded;
        if (flag) {
            this.mEnded = true;
            return;
        }
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = this.mViewHolder;
        viewHolder.setIsRecyclable(true);
        this.mEnded = true;
    }

    public void onAnimationRepeat(android.animation.Animator animator) {

    }

    public void onAnimationStart(android.animation.Animator animator) {

    }

    public void setDuration(long value) {
        android.animation.ValueAnimator valueAnimator = this.mValueAnimator;
        valueAnimator.setDuration(value);
    }

    public void setFraction(float value) {
        this.mFraction = value;
    }

    public void start() {
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = this.mViewHolder;
        viewHolder.setIsRecyclable(false);
        android.animation.ValueAnimator valueAnimator = this.mValueAnimator;
        valueAnimator.start();
    }

    public void update() {
        float value = this.mStartDx;
        float value2 = this.mTargetX;
        int value3 = (value == value2 ? 0 : value > value2 ? 1 : -1);
        if (value3 != 0) {
            float value4 = this.mFraction;
            float value5 = (value2 - value);
            float value6 = (value4 * value5);
            float value7 = (value + value6);
            this.mX = value7;
            float value8 = this.mStartDy;
            float value9 = this.mTargetY;
            int value10 = (value8 == value9 ? 0 : value8 > value9 ? 1 : -1);
            if (value10 != 0) {
                float value11 = this.mFraction;
                float value12 = (value9 - value8);
                float value13 = (value11 * value12);
                float value14 = (value8 + value13);
                this.mY = value14;
                return;
            }
            androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = this.mViewHolder;
            android.view.View view = viewHolder.itemView;
            float value15 = view.getTranslationY();
            this.mY = value15;
            return;
        }
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder2 = this.mViewHolder;
        android.view.View view2 = viewHolder2.itemView;
        float value16 = view2.getTranslationX();
        this.mX = value16;
        float value17 = this.mStartDy;
        float value18 = this.mTargetY;
        int value19 = (value17 == value18 ? 0 : value17 > value18 ? 1 : -1);
        if (value19 != 0) {
            float value20 = this.mFraction;
            float value21 = (value18 - value17);
            float value22 = (value20 * value21);
            float value23 = (value17 + value22);
            this.mY = value23;
            return;
        }
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder3 = this.mViewHolder;
        android.view.View view3 = viewHolder3.itemView;
        float value24 = view3.getTranslationY();
        this.mY = value24;
    }
}

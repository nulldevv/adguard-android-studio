package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView$LayoutManager;
import androidx.recyclerview.widget.RecyclerView$State;
import androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action;
import androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider;
import io.sentry.android.core.w0;

/** RecyclerView.java */
public abstract class RecyclerView$SmoothScroller {
    private RecyclerView$LayoutManager mLayoutManager;
    private boolean mPendingInitialRun;
    private RecyclerView mRecyclerView;
    private final RecyclerView$SmoothScroller$Action mRecyclingAction;
    private boolean mRunning;
    private boolean mStarted;
    private int mTargetPosition = -1;
    private View mTargetView;

    public RecyclerView$SmoothScroller() {
        this.mRecyclingAction = new RecyclerView$SmoothScroller$Action(0, 0);
    }

    public PointF computeScrollVectorForPosition(int number) {
        RecyclerView$LayoutManager layoutManager = this.getLayoutManager();
        if (layoutManager instanceof RecyclerView$SmoothScroller$ScrollVectorProvider) {
            return ((RecyclerView$SmoothScroller$ScrollVectorProvider)layoutManager).computeScrollVectorForPosition(number);
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("You should override computeScrollVectorForPosition when the LayoutManager does not implement ");
            builder.append(RecyclerView$SmoothScroller$ScrollVectorProvider.class.getCanonicalName());
            w0.f("RecyclerView", builder.toString());
            return null;
        }
    }

    public View findViewByPosition(int number) {
        return this.mRecyclerView.mLayout.findViewByPosition(number);
    }

    public int getChildCount() {
        return this.mRecyclerView.mLayout.getChildCount();
    }

    public int getChildPosition(View view) {
        return this.mRecyclerView.getChildLayoutPosition(view);
    }

    public RecyclerView$LayoutManager getLayoutManager() {
        return this.mLayoutManager;
    }

    public int getTargetPosition() {
        return this.mTargetPosition;
    }

    public void instantScrollToPosition(int number) {
        this.mRecyclerView.scrollToPosition(number);
    }

    public boolean isPendingInitialRun() {
        return this.mPendingInitialRun;
    }

    public boolean isRunning() {
        return this.mRunning;
    }

    public void normalize(PointF pointF) {
        float amount = pointF.x;
        float amount2 = pointF.y;
        amount2 = (float)Math.sqrt(amount * amount + amount2 * amount2);
        pointF.x /= amount2;
        pointF.y /= amount2;
    }

    public void onAnimation(int number, int number2) {
        RecyclerView mRecyclerView = this.mRecyclerView;
        if (this.mTargetPosition == -1 || mRecyclerView == null) {
            this.stop();
        }

        if (this.mPendingInitialRun && this.mTargetView == null && this.mLayoutManager != null) {
            PointF pointF = this.computeScrollVectorForPosition(this.mTargetPosition);
            if (pointF != null) {
                float amount = pointF.x;
                if (amount != 0.0F || pointF.y != 0.0F) {
                    mRecyclerView.scrollStep((int)Math.signum(amount), (int)Math.signum(pointF.y), null);
                }
            }
        }

        this.mPendingInitialRun = false;
        View mTargetView = this.mTargetView;
        if (mTargetView != null) {
            if (this.getChildPosition(mTargetView) == this.mTargetPosition) {
                this.onTargetFound(this.mTargetView, mRecyclerView.mState, this.mRecyclingAction);
                this.mRecyclingAction.runIfNecessary(mRecyclerView);
                this.stop();
            } else {
                w0.d("RecyclerView", "Passed over target position while smooth scrolling.");
                this.mTargetView = null;
            }
        }

        if (this.mRunning) {
            this.onSeekTargetStep(number, number2, mRecyclerView.mState, this.mRecyclingAction);
            boolean flag = this.mRecyclingAction.hasJumpTarget();
            this.mRecyclingAction.runIfNecessary(mRecyclerView);
            if (flag && this.mRunning) {
                this.mPendingInitialRun = true;
                mRecyclerView.mViewFlinger.postOnAnimation();
            }
        }
    }

    public void onChildAttachedToWindow(View mTargetView) {
        if (this.getChildPosition(mTargetView) == this.getTargetPosition()) {
            this.mTargetView = mTargetView;
        }
    }

    public abstract void onSeekTargetStep(int number, int number2, RecyclerView$State state, RecyclerView$SmoothScroller$Action action);

    public abstract void onStart();

    public abstract void onStop();

    public abstract void onTargetFound(View view, RecyclerView$State state, RecyclerView$SmoothScroller$Action action);

    public void setTargetPosition(int mTargetPosition) {
        this.mTargetPosition = mTargetPosition;
    }

    public void start(RecyclerView mRecyclerView, RecyclerView$LayoutManager mLayoutManager) {
        mRecyclerView.mViewFlinger.stop();
        if (this.mStarted) {
            StringBuilder builder = new StringBuilder();
            builder.append("An instance of ");
            builder.append(this.getClass().getSimpleName());
            builder.append(" was started more than once. Each instance of");
            builder.append(this.getClass().getSimpleName());
            builder.append(" is intended to only be used once. You should create a new instance for each use.");
            w0.f("RecyclerView", builder.toString());
        }

        this.mRecyclerView = mRecyclerView;
        this.mLayoutManager = mLayoutManager;
        int mTargetPosition = this.mTargetPosition;
        if (mTargetPosition != -1) {
            mRecyclerView.mState.mTargetPosition = mTargetPosition;
            this.mRunning = true;
            this.mPendingInitialRun = true;
            this.mTargetView = this.findViewByPosition(this.getTargetPosition());
            this.onStart();
            this.mRecyclerView.mViewFlinger.postOnAnimation();
            this.mStarted = true;
        } else {
            throw new IllegalArgumentException("Invalid target position");
        }
    }

    public final void stop() {
        if (this.mRunning) {
            this.mRunning = false;
            this.onStop();
            this.mRecyclerView.mState.mTargetPosition = -1;
            this.mTargetView = null;
            this.mTargetPosition = -1;
            this.mPendingInitialRun = false;
            this.mLayoutManager.onSmoothScrollerStopped(this);
            this.mLayoutManager = null;
            this.mRecyclerView = null;
        }
    }
}

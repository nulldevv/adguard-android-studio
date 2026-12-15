package androidx.viewpager2.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;

final class FakeDrag {
    private int mActualDraggedDistance;
    private long mFakeDragBeginTime;
    private int mMaximumVelocity;
    private final RecyclerView mRecyclerView;
    private float mRequestedDragDistance;
    private final ScrollEventAdapter mScrollEventAdapter;
    private VelocityTracker mVelocityTracker;
    private final ViewPager2 mViewPager;

    public FakeDrag(ViewPager2 mViewPager, ScrollEventAdapter mScrollEventAdapter, RecyclerView mRecyclerView) {
        this.mViewPager = mViewPager;
        this.mScrollEventAdapter = mScrollEventAdapter;
        this.mRecyclerView = mRecyclerView;
    }

    private void addFakeMotionEvent(long number, int number2, float amount, float amount2) {
        MotionEvent motionEvent = MotionEvent.obtain(this.mFakeDragBeginTime, number, number2, amount, amount2, 0);
        this.mVelocityTracker.addMovement(motionEvent);
        motionEvent.recycle();
    }

    private void beginFakeVelocityTracker() {
        VelocityTracker mVelocityTracker = this.mVelocityTracker;
        if (mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
            this.mMaximumVelocity = ViewConfiguration.get(this.mViewPager.getContext()).getScaledMaximumFlingVelocity();
        } else {
            mVelocityTracker.clear();
        }
    }

    public boolean beginFakeDrag() {
        if (this.mScrollEventAdapter.isDragging()) {
            return false;
        } else {
            this.mActualDraggedDistance = 0;
            this.mRequestedDragDistance = 0;
            this.mFakeDragBeginTime = SystemClock.uptimeMillis();
            this.beginFakeVelocityTracker();
            this.mScrollEventAdapter.notifyBeginFakeDrag();
            if (!this.mScrollEventAdapter.isIdle()) {
                this.mRecyclerView.stopScroll();
            }

            this.addFakeMotionEvent(this.mFakeDragBeginTime, 0, 0.0F, 0.0F);
            return true;
        }
    }

    public boolean endFakeDrag() {
        if (!this.mScrollEventAdapter.isFakeDragging()) {
            return false;
        } else {
            this.mScrollEventAdapter.notifyEndFakeDrag();
            VelocityTracker mVelocityTracker = this.mVelocityTracker;
            mVelocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
            int number = (int)mVelocityTracker.getXVelocity();
            int number2 = (int)mVelocityTracker.getYVelocity();
            if (!this.mRecyclerView.fling(number, number2)) {
                this.mViewPager.snapToPage();
            }

            return true;
        }
    }

    public boolean fakeDragBy(float mRequestedDragDistance) {
        boolean flag = this.mScrollEventAdapter.isFakeDragging();
        byte octet = 0;
        if (!flag) {
            return false;
        } else {
            mRequestedDragDistance = this.mRequestedDragDistance - mRequestedDragDistance;
            this.mRequestedDragDistance = mRequestedDragDistance;
            int number = Math.round(mRequestedDragDistance - this.mActualDraggedDistance);
            this.mActualDraggedDistance += number;
            long number2 = SystemClock.uptimeMillis();
            boolean flag2 = this.mViewPager.getOrientation() == 0;

            int number3;
            if (flag2) {
                number3 = number;
            } else {
                number3 = 0;
            }

            if (flag2) {
                number = octet;
            }

            float mRequestedDragDistance2 = 0.0F;
            if (flag2) {
                mRequestedDragDistance = this.mRequestedDragDistance;
            } else {
                mRequestedDragDistance = 0.0F;
            }

            if (!flag2) {
                mRequestedDragDistance2 = this.mRequestedDragDistance;
            }

            this.mRecyclerView.scrollBy(number3, number);
            this.addFakeMotionEvent(number2, 2, mRequestedDragDistance, mRequestedDragDistance2);
            return true;
        }
    }

    public boolean isFakeDragging() {
        return this.mScrollEventAdapter.isFakeDragging();
    }
}

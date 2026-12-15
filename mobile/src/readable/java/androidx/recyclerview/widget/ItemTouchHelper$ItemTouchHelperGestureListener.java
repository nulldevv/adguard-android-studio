package androidx.recyclerview.widget;

import android.view.MotionEvent;
import android.view.View;
import android.view.GestureDetector.SimpleOnGestureListener;
import androidx.recyclerview.widget.RecyclerView$ViewHolder;

/** ItemTouchHelper.java */
class ItemTouchHelper$ItemTouchHelperGestureListener extends SimpleOnGestureListener {
    private boolean mShouldReactToLongPress;
    final ItemTouchHelper this$0;

    public ItemTouchHelper$ItemTouchHelperGestureListener(ItemTouchHelper this$0) {
        this.this$0 = this$0;
        this.mShouldReactToLongPress = true;
    }

    public void doNotReactToLongPress() {
        this.mShouldReactToLongPress = false;
    }

    public boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    public void onLongPress(MotionEvent motionEvent) {
        if (this.mShouldReactToLongPress) {
            View view = this.this$0.findChildView(motionEvent);
            if (view != null) {
                RecyclerView$ViewHolder childViewHolder = this.this$0.mRecyclerView.getChildViewHolder(view);
                if (childViewHolder != null) {
                    ItemTouchHelper itemTouchHelper = this.this$0;
                    if (!itemTouchHelper.mCallback.hasDragFlag(itemTouchHelper.mRecyclerView, childViewHolder)) {
                        return;
                    }

                    int pointerId = motionEvent.getPointerId(0);
                    int number = this.this$0.mActivePointerId;
                    if (pointerId == number) {
                        pointerId = motionEvent.findPointerIndex(number);
                        float amount = motionEvent.getX(pointerId);
                        float amount2 = motionEvent.getY(pointerId);
                        ItemTouchHelper itemTouchHelper2 = this.this$0;
                        itemTouchHelper2.mInitialTouchX = amount;
                        itemTouchHelper2.mInitialTouchY = amount2;
                        itemTouchHelper2.mDy = 0.0F;
                        itemTouchHelper2.mDx = 0.0F;
                        if (itemTouchHelper2.mCallback.isLongPressDragEnabled()) {
                            this.this$0.select(childViewHolder, 2);
                        }
                    }
                }
            }
        }
    }
}

package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.coordinatorlayout.R.styleable;
import androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;

/** CoordinatorLayout.java */
public class CoordinatorLayout$LayoutParams extends MarginLayoutParams {
    public int anchorGravity;
    public int dodgeInsetEdges;
    public int gravity;
    public int insetEdge;
    public int keyline;
    View mAnchorDirectChild;
    int mAnchorId;
    View mAnchorView;
    CoordinatorLayout$Behavior mBehavior;
    boolean mBehaviorResolved = false;
    Object mBehaviorTag;
    private boolean mDidAcceptNestedScrollNonTouch;
    private boolean mDidAcceptNestedScrollTouch;
    private boolean mDidBlockInteraction;
    private boolean mDidChangeAfterNestedScroll;
    int mInsetOffsetX;
    int mInsetOffsetY;
    final Rect mLastChildRect;

    public CoordinatorLayout$LayoutParams(int number, int number2) {
        super(number, number2);
        this.gravity = 0;
        this.anchorGravity = 0;
        this.keyline = -1;
        this.mAnchorId = -1;
        this.insetEdge = 0;
        this.dodgeInsetEdges = 0;
        this.mLastChildRect = new Rect();
    }

    public CoordinatorLayout$LayoutParams(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.gravity = 0;
        this.anchorGravity = 0;
        this.keyline = -1;
        this.mAnchorId = -1;
        this.insetEdge = 0;
        this.dodgeInsetEdges = 0;
        this.mLastChildRect = new Rect();
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, styleable.CoordinatorLayout_Layout);
        this.gravity = typedArray.getInteger(styleable.CoordinatorLayout_Layout_android_layout_gravity, 0);
        this.mAnchorId = typedArray.getResourceId(styleable.CoordinatorLayout_Layout_layout_anchor, -1);
        this.anchorGravity = typedArray.getInteger(styleable.CoordinatorLayout_Layout_layout_anchorGravity, 0);
        this.keyline = typedArray.getInteger(styleable.CoordinatorLayout_Layout_layout_keyline, -1);
        this.insetEdge = typedArray.getInt(styleable.CoordinatorLayout_Layout_layout_insetEdge, 0);
        this.dodgeInsetEdges = typedArray.getInt(styleable.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
        boolean flag = typedArray.hasValue(styleable.CoordinatorLayout_Layout_layout_behavior);
        this.mBehaviorResolved = flag;
        if (flag) {
            this.mBehavior = CoordinatorLayout.parseBehavior(context, attributeSet, typedArray.getString(styleable.CoordinatorLayout_Layout_layout_behavior));
        }

        typedArray.recycle();
        CoordinatorLayout$Behavior mBehavior = this.mBehavior;
        if (mBehavior != null) {
            mBehavior.onAttachedToLayoutParams(this);
        }
    }

    public CoordinatorLayout$LayoutParams(LayoutParams layoutParams) {
        super(layoutParams);
        this.gravity = 0;
        this.anchorGravity = 0;
        this.keyline = -1;
        this.mAnchorId = -1;
        this.insetEdge = 0;
        this.dodgeInsetEdges = 0;
        this.mLastChildRect = new Rect();
    }

    public CoordinatorLayout$LayoutParams(MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.gravity = 0;
        this.anchorGravity = 0;
        this.keyline = -1;
        this.mAnchorId = -1;
        this.insetEdge = 0;
        this.dodgeInsetEdges = 0;
        this.mLastChildRect = new Rect();
    }

    public CoordinatorLayout$LayoutParams(CoordinatorLayout$LayoutParams layoutParams) {
        super(layoutParams);
        this.gravity = 0;
        this.anchorGravity = 0;
        this.keyline = -1;
        this.mAnchorId = -1;
        this.insetEdge = 0;
        this.dodgeInsetEdges = 0;
        this.mLastChildRect = new Rect();
    }

    private void resolveAnchorView(View view, CoordinatorLayout coordinatorLayout) {
        View view2 = coordinatorLayout.findViewById(this.mAnchorId);
        this.mAnchorView = view2;
        if (view2 == null) {
            if (coordinatorLayout.isInEditMode()) {
                this.mAnchorDirectChild = null;
                this.mAnchorView = null;
            } else {
                StringBuilder builder = new StringBuilder();
                builder.append("Could not find CoordinatorLayout descendant view with id ");
                builder.append(coordinatorLayout.getResources().getResourceName(this.mAnchorId));
                builder.append(" to anchor view ");
                builder.append(view);
                throw new IllegalStateException(builder.toString());
            }
        } else if (view2 == coordinatorLayout) {
            if (coordinatorLayout.isInEditMode()) {
                this.mAnchorDirectChild = null;
                this.mAnchorView = null;
            } else {
                throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
            }
        } else {
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (coordinatorLayout.isInEditMode()) {
                        this.mAnchorDirectChild = null;
                        this.mAnchorView = null;
                        return;
                    }

                    throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                }

                if (parent instanceof View) {
                    view2 = (View)parent;
                }
            }

            this.mAnchorDirectChild = view2;
        }
    }

    private boolean shouldDodge(View view, int number) {
        int absoluteGravity = GravityCompat.getAbsoluteGravity(((CoordinatorLayout$LayoutParams)view.getLayoutParams()).insetEdge, number);
        boolean flag = absoluteGravity != 0 && (GravityCompat.getAbsoluteGravity(this.dodgeInsetEdges, number) & absoluteGravity) == absoluteGravity;

        return flag;
    }

    private boolean verifyAnchorView(View view, CoordinatorLayout coordinatorLayout) {
        if (this.mAnchorView.getId() != this.mAnchorId) {
            return false;
        } else {
            View mAnchorView = this.mAnchorView;

            for (ViewParent parent = mAnchorView.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.mAnchorDirectChild = null;
                    this.mAnchorView = null;
                    return false;
                }

                if (parent instanceof View) {
                    mAnchorView = (View)parent;
                }
            }

            this.mAnchorDirectChild = mAnchorView;
            return true;
        }
    }

    public boolean checkAnchorChanged() {
        boolean flag = this.mAnchorView == null && this.mAnchorId != -1;

        return flag;
    }

    public boolean dependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view2 != this.mAnchorDirectChild && !this.shouldDodge(view2, ViewCompat.getLayoutDirection(coordinatorLayout))) {
            CoordinatorLayout$Behavior mBehavior = this.mBehavior;
            if (mBehavior == null || !mBehavior.layoutDependsOn(coordinatorLayout, view, view2)) {
                return false;
            }
        }

        return true;
    }

    public boolean didBlockInteraction() {
        if (this.mBehavior == null) {
            this.mDidBlockInteraction = false;
        }

        return this.mDidBlockInteraction;
    }

    public View findAnchorView(CoordinatorLayout coordinatorLayout, View view) {
        if (this.mAnchorId == -1) {
            this.mAnchorDirectChild = null;
            this.mAnchorView = null;
            return null;
        } else {
            if (this.mAnchorView == null || !this.verifyAnchorView(view, coordinatorLayout)) {
                this.resolveAnchorView(view, coordinatorLayout);
            }

            return this.mAnchorView;
        }
    }

    public int getAnchorId() {
        return this.mAnchorId;
    }

    public CoordinatorLayout$Behavior getBehavior() {
        return this.mBehavior;
    }

    public boolean getChangedAfterNestedScroll() {
        return this.mDidChangeAfterNestedScroll;
    }

    public Rect getLastChildRect() {
        return this.mLastChildRect;
    }

    public void invalidateAnchor() {
        this.mAnchorDirectChild = null;
        this.mAnchorView = null;
    }

    public boolean isBlockingInteractionBelow(CoordinatorLayout coordinatorLayout, View view) {
        boolean mDidBlockInteraction = this.mDidBlockInteraction;
        if (mDidBlockInteraction) {
            return true;
        } else {
            CoordinatorLayout$Behavior mBehavior = this.mBehavior;
            boolean flag;
            if (mBehavior != null) {
                flag = mBehavior.blocksInteractionBelow(coordinatorLayout, view);
            } else {
                flag = false;
            }

            flag |= mDidBlockInteraction;
            this.mDidBlockInteraction = flag;
            return flag;
        }
    }

    public boolean isNestedScrollAccepted(int number) {
        if (number != 0) {
            return number != 1 ? false : this.mDidAcceptNestedScrollNonTouch;
        } else {
            return this.mDidAcceptNestedScrollTouch;
        }
    }

    public void resetChangedAfterNestedScroll() {
        this.mDidChangeAfterNestedScroll = false;
    }

    public void resetNestedScroll(int number) {
        this.setNestedScrollAccepted(number, false);
    }

    public void resetTouchBehaviorTracking() {
        this.mDidBlockInteraction = false;
    }

    public void setAnchorId(int mAnchorId) {
        this.invalidateAnchor();
        this.mAnchorId = mAnchorId;
    }

    public void setBehavior(CoordinatorLayout$Behavior mBehavior) {
        CoordinatorLayout$Behavior mBehavior2 = this.mBehavior;
        if (mBehavior2 != mBehavior) {
            if (mBehavior2 != null) {
                mBehavior2.onDetachedFromLayoutParams();
            }

            this.mBehavior = mBehavior;
            this.mBehaviorTag = null;
            this.mBehaviorResolved = true;
            if (mBehavior != null) {
                mBehavior.onAttachedToLayoutParams(this);
            }
        }
    }

    public void setChangedAfterNestedScroll(boolean mDidChangeAfterNestedScroll) {
        this.mDidChangeAfterNestedScroll = mDidChangeAfterNestedScroll;
    }

    public void setLastChildRect(Rect rect) {
        this.mLastChildRect.set(rect);
    }

    public void setNestedScrollAccepted(int number, boolean mDidAcceptNestedScrollNonTouch) {
        if (number != 0) {
            if (number == 1) {
                this.mDidAcceptNestedScrollNonTouch = mDidAcceptNestedScrollNonTouch;
            }
        } else {
            this.mDidAcceptNestedScrollTouch = mDidAcceptNestedScrollNonTouch;
        }
    }
}

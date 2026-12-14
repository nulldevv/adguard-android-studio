package androidx.recyclerview.widget;

/** SnapHelper.java */
public abstract class SnapHelper extends androidx.recyclerview.widget.RecyclerView$OnFlingListener {
    static final float MILLISECONDS_PER_INCH = 100.0f;
    private android.widget.Scroller mGravityScroller;
    androidx.recyclerview.widget.RecyclerView mRecyclerView;
    private final androidx.recyclerview.widget.RecyclerView$OnScrollListener mScrollListener;

    public SnapHelper() {
        super();
        androidx.recyclerview.widget.SnapHelper$1 item = new androidx.recyclerview.widget.SnapHelper$1(this);
        this.mScrollListener = item;
    }

    private void destroyCallbacks() {
        androidx.recyclerview.widget.RecyclerView recyclerView = this.mRecyclerView;
        androidx.recyclerview.widget.RecyclerView$OnScrollListener onScrollListener = this.mScrollListener;
        recyclerView.removeOnScrollListener(onScrollListener);
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.mRecyclerView;
        recyclerView2.setOnFlingListener((androidx.recyclerview.widget.RecyclerView$OnFlingListener) null);
    }

    private void setupCallbacks() {
        androidx.recyclerview.widget.RecyclerView recyclerView = this.mRecyclerView;
        androidx.recyclerview.widget.RecyclerView$OnFlingListener onFlingListener = recyclerView.getOnFlingListener();
        if (onFlingListener != null) {
            IllegalStateException illegalStateException = new IllegalStateException("An instance of OnFlingListener already set.");
            throw illegalStateException;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.mRecyclerView;
        androidx.recyclerview.widget.RecyclerView$OnScrollListener onScrollListener = this.mScrollListener;
        recyclerView2.addOnScrollListener(onScrollListener);
        androidx.recyclerview.widget.RecyclerView recyclerView3 = this.mRecyclerView;
        recyclerView3.setOnFlingListener((androidx.recyclerview.widget.RecyclerView$OnFlingListener) this);
    }

    private boolean snapFromFling(androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager, int value, int value2) {
        boolean flag = layoutManager instanceof androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider;
        if (flag) {
            androidx.recyclerview.widget.RecyclerView$SmoothScroller smoothScroller = this.createScroller(layoutManager);
            if (smoothScroller != null) {
                int value3 = this.findTargetSnapPosition(layoutManager, value, value2);
                if (value3 != -1) {
                    smoothScroller.setTargetPosition(value3);
                    layoutManager.startSmoothScroll(smoothScroller);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public void attachToRecyclerView(androidx.recyclerview.widget.RecyclerView recyclerView) {
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 == null) {
                this.mRecyclerView = recyclerView;
                if (recyclerView == null) {
                    return;
                }
                this.setupCallbacks();
                androidx.recyclerview.widget.RecyclerView recyclerView3 = this.mRecyclerView;
                android.content.Context context = ((android.view.View) recyclerView3).getContext();
                android.view.animation.DecelerateInterpolator decelerateInterpolator = new android.view.animation.DecelerateInterpolator();
                android.widget.Scroller scroller = new android.widget.Scroller(context, (android.view.animation.Interpolator) decelerateInterpolator);
                this.mGravityScroller = scroller;
                this.snapToTargetExistingView();
                return;
            }
            this.destroyCallbacks();
            this.mRecyclerView = recyclerView;
            if (recyclerView == null) {
                return;
            }
            this.setupCallbacks();
            androidx.recyclerview.widget.RecyclerView recyclerView4 = this.mRecyclerView;
            android.content.Context context2 = ((android.view.View) recyclerView4).getContext();
            android.view.animation.DecelerateInterpolator decelerateInterpolator2 = new android.view.animation.DecelerateInterpolator();
            android.widget.Scroller scroller2 = new android.widget.Scroller(context2, (android.view.animation.Interpolator) decelerateInterpolator2);
            this.mGravityScroller = scroller2;
            this.snapToTargetExistingView();
            return;
        }
    }

    public abstract int[] calculateDistanceToFinalSnap(androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager, android.view.View view);

    public int[] calculateScrollDistance(int value, int value2) {
        android.widget.Scroller scroller = this.mGravityScroller;
        scroller.fling(0, 0, value, value2, -2147483648, 0x7fffffff, -2147483648, 0x7fffffff);
        android.widget.Scroller scroller2 = this.mGravityScroller;
        int value3 = scroller2.getFinalX();
        android.widget.Scroller scroller3 = this.mGravityScroller;
        int value4 = scroller3.getFinalY();
        int[] array = new int[] {value3, value4};
        return array;
    }

    public androidx.recyclerview.widget.RecyclerView$SmoothScroller createScroller(androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager) {
        androidx.recyclerview.widget.LinearSmoothScroller linearSmoothScroller = this.createSnapScroller(layoutManager);
        return linearSmoothScroller;
    }

    public androidx.recyclerview.widget.LinearSmoothScroller createSnapScroller(androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager) {
        boolean flag = layoutManager instanceof androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider;
        if (flag) {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.mRecyclerView;
            android.content.Context context = ((android.view.View) recyclerView).getContext();
            androidx.recyclerview.widget.SnapHelper$2 item = new androidx.recyclerview.widget.SnapHelper$2(this, context);
            return item;
        }
        return null;
    }

    public abstract android.view.View findSnapView(androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager);

    public abstract int findTargetSnapPosition(androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager, int value, int value2);

    public boolean onFling(int value, int value2) {
        androidx.recyclerview.widget.RecyclerView recyclerView = this.mRecyclerView;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            androidx.recyclerview.widget.RecyclerView recyclerView2 = this.mRecyclerView;
            androidx.recyclerview.widget.RecyclerView$Adapter adapter = recyclerView2.getAdapter();
            if (adapter != null) {
                androidx.recyclerview.widget.RecyclerView recyclerView3 = this.mRecyclerView;
                int value3 = recyclerView3.getMinFlingVelocity();
                int value4 = Math.abs(value2);
                if (value4 > value3) {
                    boolean flag = this.snapFromFling(layoutManager, value, value2);
                    if (!flag) {
                        return false;
                    }
                    return true;
                }
                int value5 = Math.abs(value);
                if (value5 <= value3) {
                    return false;
                }
                boolean flag2 = this.snapFromFling(layoutManager, value, value2);
                if (!flag2) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public void snapToTargetExistingView() {
        androidx.recyclerview.widget.RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                android.view.View view = this.findSnapView(layoutManager);
                if (view != null) {
                    int[] array = this.calculateDistanceToFinalSnap(layoutManager, view);
                    int value = array[0];
                    if (value != 0) {
                        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.mRecyclerView;
                        int value2 = array[1];
                        recyclerView2.smoothScrollBy(value, value2);
                        return;
                    }
                    int value3 = array[1];
                    if (value3 == 0) {
                        return;
                    }
                    androidx.recyclerview.widget.RecyclerView recyclerView3 = this.mRecyclerView;
                    int value4 = array[1];
                    recyclerView3.smoothScrollBy(value, value4);
                    return;
                }
                return;
            }
            return;
        }
    }
}

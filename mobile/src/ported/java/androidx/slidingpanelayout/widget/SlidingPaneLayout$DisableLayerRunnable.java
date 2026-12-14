package androidx.slidingpanelayout.widget;

/** SlidingPaneLayout.java */
class SlidingPaneLayout$DisableLayerRunnable implements Runnable {
    final android.view.View mChildView;
    final androidx.slidingpanelayout.widget.SlidingPaneLayout this$0;

    public SlidingPaneLayout$DisableLayerRunnable(androidx.slidingpanelayout.widget.SlidingPaneLayout slidingPaneLayout, android.view.View view) {
        this.this$0 = slidingPaneLayout;
        this.mChildView = view;
    }

    public void run() {
        android.view.View view = this.mChildView;
        android.view.ViewParent viewParent = view.getParent();
        androidx.slidingpanelayout.widget.SlidingPaneLayout slidingPaneLayout = this.this$0;
        if (viewParent != slidingPaneLayout) {
            androidx.slidingpanelayout.widget.SlidingPaneLayout slidingPaneLayout2 = this.this$0;
            java.util.ArrayList arrayList = slidingPaneLayout2.mPostedRunnables;
            arrayList.remove((Object) this);
            return;
        }
        android.view.View view2 = this.mChildView;
        view2.setLayerType(0, (android.graphics.Paint) null);
        androidx.slidingpanelayout.widget.SlidingPaneLayout slidingPaneLayout3 = this.this$0;
        android.view.View view3 = this.mChildView;
        slidingPaneLayout3.invalidateChildRegion(view3);
        androidx.slidingpanelayout.widget.SlidingPaneLayout slidingPaneLayout4 = this.this$0;
        java.util.ArrayList arrayList2 = slidingPaneLayout4.mPostedRunnables;
        arrayList2.remove((Object) this);
    }
}

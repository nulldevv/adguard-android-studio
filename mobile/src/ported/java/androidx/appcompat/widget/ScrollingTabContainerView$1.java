package androidx.appcompat.widget;

/** ScrollingTabContainerView.java */
class ScrollingTabContainerView$1 implements Runnable {
    final androidx.appcompat.widget.ScrollingTabContainerView this$0;
    final android.view.View val$tabView;

    public ScrollingTabContainerView$1(androidx.appcompat.widget.ScrollingTabContainerView scrollingTabContainerView, android.view.View view) {
        this.this$0 = scrollingTabContainerView;
        this.val$tabView = view;
    }

    public void run() {
        android.view.View view = this.val$tabView;
        int value = view.getLeft();
        androidx.appcompat.widget.ScrollingTabContainerView scrollingTabContainerView = this.this$0;
        int value2 = ((android.view.View) scrollingTabContainerView).getWidth();
        android.view.View view2 = this.val$tabView;
        int value3 = view2.getWidth();
        int value4 = (value2 - value3);
        int value5 = (value4 / 2);
        int value6 = (value - value5);
        androidx.appcompat.widget.ScrollingTabContainerView scrollingTabContainerView2 = this.this$0;
        ((android.widget.HorizontalScrollView) scrollingTabContainerView2).smoothScrollTo(value6, 0);
        androidx.appcompat.widget.ScrollingTabContainerView scrollingTabContainerView3 = this.this$0;
        scrollingTabContainerView3.mTabSelector = null;
    }
}

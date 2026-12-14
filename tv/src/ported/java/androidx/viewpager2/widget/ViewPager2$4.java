package androidx.viewpager2.widget;

/** ViewPager2.java */
class ViewPager2$4 implements androidx.recyclerview.widget.RecyclerView$OnChildAttachStateChangeListener {
    final androidx.viewpager2.widget.ViewPager2 this$0;

    public ViewPager2$4(androidx.viewpager2.widget.ViewPager2 viewPager2) {
        this.this$0 = viewPager2;
    }

    public void onChildViewAttachedToWindow(android.view.View view) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        androidx.recyclerview.widget.RecyclerView$LayoutParams layoutParams2 = (androidx.recyclerview.widget.RecyclerView$LayoutParams) layoutParams;
        int value = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).width;
        if (value != -1) {
            IllegalStateException illegalStateException = new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            throw illegalStateException;
        }
        int value2 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams2).height;
        if (value2 != -1) {
            IllegalStateException illegalStateException2 = new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            throw illegalStateException2;
        }
    }

    public void onChildViewDetachedFromWindow(android.view.View view) {

    }
}

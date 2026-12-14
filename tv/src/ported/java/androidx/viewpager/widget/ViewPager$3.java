package androidx.viewpager.widget;

/** ViewPager.java */
class ViewPager$3 implements Runnable {
    final androidx.viewpager.widget.ViewPager this$0;

    public ViewPager$3(androidx.viewpager.widget.ViewPager viewPager) {
        this.this$0 = viewPager;
    }

    public void run() {
        androidx.viewpager.widget.ViewPager viewPager = this.this$0;
        viewPager.setScrollState(0);
        androidx.viewpager.widget.ViewPager viewPager2 = this.this$0;
        viewPager2.populate();
    }
}

package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView$LayoutManager;

/** ViewPager2.java */
class ViewPager2$PagerSnapHelperImpl extends PagerSnapHelper {
    final ViewPager2 this$0;

    public ViewPager2$PagerSnapHelperImpl(ViewPager2 this$0) {
        this.this$0 = this$0;
    }

    public View findSnapView(RecyclerView$LayoutManager layoutManager) {
        View view;
        if (this.this$0.isFakeDragging()) {
            view = null;
        } else {
            view = super.findSnapView(layoutManager);
        }

        return view;
    }
}

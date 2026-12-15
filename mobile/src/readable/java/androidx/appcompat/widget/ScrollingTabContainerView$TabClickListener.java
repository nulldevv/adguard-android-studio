package androidx.appcompat.widget;

import android.view.View;
import android.view.View.OnClickListener;
import androidx.appcompat.widget.ScrollingTabContainerView$TabView;

/** ScrollingTabContainerView.java */
class ScrollingTabContainerView$TabClickListener implements OnClickListener {
    final ScrollingTabContainerView this$0;

    public ScrollingTabContainerView$TabClickListener(ScrollingTabContainerView this$0) {
        this.this$0 = this$0;
    }

    public void onClick(View view) {
        ((ScrollingTabContainerView$TabView)view).getTab().select();
        int childCount = this.this$0.mTabLayout.getChildCount();

        for (int index = 0; index < childCount; index++) {
            View childAt = this.this$0.mTabLayout.getChildAt(index);
            boolean flag = childAt == view;

            childAt.setSelected(flag);
        }
    }
}

package androidx.appcompat.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.app.ActionBar$Tab;
import androidx.appcompat.widget.ScrollingTabContainerView$TabView;

/** ScrollingTabContainerView.java */
class ScrollingTabContainerView$TabAdapter extends BaseAdapter {
    final ScrollingTabContainerView this$0;

    public ScrollingTabContainerView$TabAdapter(ScrollingTabContainerView this$0) {
        this.this$0 = this$0;
    }

    public int getCount() {
        return this.this$0.mTabLayout.getChildCount();
    }

    public Object getItem(int number) {
        return ((ScrollingTabContainerView$TabView)this.this$0.mTabLayout.getChildAt(number)).getTab();
    }

    public long getItemId(int number) {
        return number;
    }

    public View getView(int number, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.this$0.createTabView((ActionBar$Tab)this.getItem(number), true);
        } else {
            ((ScrollingTabContainerView$TabView)view).bindTab((ActionBar$Tab)this.getItem(number));
        }

        return (View)view;
    }
}

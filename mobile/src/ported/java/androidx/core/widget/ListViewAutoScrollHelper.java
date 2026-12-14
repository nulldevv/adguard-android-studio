package androidx.core.widget;

/** ListViewAutoScrollHelper.java */
public class ListViewAutoScrollHelper extends androidx.core.widget.AutoScrollHelper {
    private final android.widget.ListView mTarget;

    public ListViewAutoScrollHelper(android.widget.ListView listView) {
        super((android.view.View) listView);
        this.mTarget = listView;
    }

    public boolean canTargetScrollHorizontally(int value) {
        return false;
    }

    public boolean canTargetScrollVertically(int value) {
        android.widget.ListView listView = this.mTarget;
        int value2 = ((android.widget.AdapterView) listView).getCount();
        if (value2 != 0) {
            int value3 = ((android.view.ViewGroup) listView).getChildCount();
            int value4 = ((android.widget.AdapterView) listView).getFirstVisiblePosition();
            int value5 = (value4 + value3);
            if (value <= 0) {
                if (value >= 0) {
                    return false;
                }
                if (value4 > 0) {
                    return true;
                }
                android.view.View view = ((android.view.ViewGroup) listView).getChildAt(0);
                int value6 = view.getTop();
                if (value6 < 0) {
                    return true;
                }
                return false;
            }
            if (value5 < value2) {
                return true;
            }
            int value7 = (value3 - 1);
            android.view.View view2 = ((android.view.ViewGroup) listView).getChildAt(value7);
            int value8 = view2.getBottom();
            int value9 = ((android.view.View) listView).getHeight();
            if (value8 > value9) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void scrollTargetBy(int value, int value2) {
        android.widget.ListView listView = this.mTarget;
        ((android.widget.AbsListView) listView).scrollListBy(value2);
    }
}

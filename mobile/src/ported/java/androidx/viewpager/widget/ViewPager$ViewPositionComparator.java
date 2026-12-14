package androidx.viewpager.widget;

/** ViewPager.java */
class ViewPager$ViewPositionComparator implements java.util.Comparator {
    public ViewPager$ViewPositionComparator() {}

    public int compare(android.view.View view, android.view.View view2) {
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        androidx.viewpager.widget.ViewPager$LayoutParams layoutParams2 = (androidx.viewpager.widget.ViewPager$LayoutParams) layoutParams;
        android.view.ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
        androidx.viewpager.widget.ViewPager$LayoutParams layoutParams4 = (androidx.viewpager.widget.ViewPager$LayoutParams) layoutParams3;
        boolean flag = layoutParams2.isDecor;
        boolean flag2 = layoutParams4.isDecor;
        if (flag == flag2) {
            int value = layoutParams2.position;
            int value2 = layoutParams4.position;
            return (value - value2);
        }
        if (!flag) {
            return -1;
        }
        return 1;
    }

    public int compare(Object object, Object object2) {
        android.view.View view = (android.view.View) object;
        android.view.View view2 = (android.view.View) object2;
        return this.compare(view, view2);
    }
}

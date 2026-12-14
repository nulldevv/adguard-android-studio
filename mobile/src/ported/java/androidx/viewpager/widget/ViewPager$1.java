package androidx.viewpager.widget;

/** ViewPager.java */
final class ViewPager$1 implements java.util.Comparator {
    public ViewPager$1() {}

    public int compare(androidx.viewpager.widget.ViewPager$ItemInfo itemInfo, androidx.viewpager.widget.ViewPager$ItemInfo itemInfo2) {
        int value = itemInfo.position;
        int value2 = itemInfo2.position;
        return (value - value2);
    }

    public int compare(Object object, Object object2) {
        androidx.viewpager.widget.ViewPager$ItemInfo itemInfo = (androidx.viewpager.widget.ViewPager$ItemInfo) object;
        androidx.viewpager.widget.ViewPager$ItemInfo itemInfo2 = (androidx.viewpager.widget.ViewPager$ItemInfo) object2;
        return this.compare(itemInfo, itemInfo2);
    }
}

package androidx.coordinatorlayout.widget;

/** CoordinatorLayout.java */
class CoordinatorLayout$ViewElevationComparator implements java.util.Comparator {
    public CoordinatorLayout$ViewElevationComparator() {}

    public int compare(android.view.View view, android.view.View view2) {
        float value = androidx.core.view.ViewCompat.getZ(view);
        float value2 = androidx.core.view.ViewCompat.getZ(view2);
        int value3 = (value == value2 ? 0 : value > value2 ? 1 : -1);
        if (value3 <= 0) {
            int value4 = (value == value2 ? 0 : value < value2 ? -1 : 1);
            if (value4 >= 0) {
                return 0;
            }
            return 1;
        }
        return -1;
    }

    public int compare(Object object, Object object2) {
        android.view.View view = (android.view.View) object;
        android.view.View view2 = (android.view.View) object2;
        return this.compare(view, view2);
    }
}

package androidx.core.view;

/** ViewGroupCompat.java */
class ViewGroupCompat$Api21Impl {
    private ViewGroupCompat$Api21Impl() {}

    public static int getNestedScrollAxes(android.view.ViewGroup viewGroup) {
        return viewGroup.getNestedScrollAxes();
    }

    public static boolean isTransitionGroup(android.view.ViewGroup viewGroup) {
        return viewGroup.isTransitionGroup();
    }

    public static void setTransitionGroup(android.view.ViewGroup viewGroup, boolean flag) {
        viewGroup.setTransitionGroup(flag);
    }
}

package androidx.viewpager2.widget;

/** ViewPager2.java */
abstract class ViewPager2$AccessibilityProvider {
    final androidx.viewpager2.widget.ViewPager2 this$0;

    private ViewPager2$AccessibilityProvider(androidx.viewpager2.widget.ViewPager2 viewPager2) {
        this.this$0 = viewPager2;
    }

    public ViewPager2$AccessibilityProvider(androidx.viewpager2.widget.ViewPager2 viewPager2, androidx.viewpager2.widget.ViewPager2$1 item) {
        this(viewPager2);
    }

    public boolean handlesGetAccessibilityClassName() {
        return false;
    }

    public boolean handlesLmPerformAccessibilityAction(int value) {
        return false;
    }

    public boolean handlesPerformAccessibilityAction(int value, android.os.Bundle bundle) {
        return false;
    }

    public boolean handlesRvGetAccessibilityClassName() {
        return false;
    }

    public void onAttachAdapter(androidx.recyclerview.widget.RecyclerView$Adapter adapter) {

    }

    public void onDetachAdapter(androidx.recyclerview.widget.RecyclerView$Adapter adapter) {

    }

    public String onGetAccessibilityClassName() {
        IllegalStateException illegalStateException = new IllegalStateException("Not implemented.");
        throw illegalStateException;
    }

    public void onInitialize(androidx.viewpager2.widget.CompositeOnPageChangeCallback compositeOnPageChangeCallback, androidx.recyclerview.widget.RecyclerView recyclerView) {

    }

    public void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo) {

    }

    public void onLmInitializeAccessibilityNodeInfo(androidx.core.view.accessibility.AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {

    }

    public boolean onLmPerformAccessibilityAction(int value) {
        IllegalStateException illegalStateException = new IllegalStateException("Not implemented.");
        throw illegalStateException;
    }

    public boolean onPerformAccessibilityAction(int value, android.os.Bundle bundle) {
        IllegalStateException illegalStateException = new IllegalStateException("Not implemented.");
        throw illegalStateException;
    }

    public void onRestorePendingState() {

    }

    public CharSequence onRvGetAccessibilityClassName() {
        IllegalStateException illegalStateException = new IllegalStateException("Not implemented.");
        throw illegalStateException;
    }

    public void onRvInitializeAccessibilityEvent(android.view.accessibility.AccessibilityEvent accessibilityEvent) {

    }

    public void onSetLayoutDirection() {

    }

    public void onSetNewCurrentItem() {

    }

    public void onSetOrientation() {

    }

    public void onSetUserInputEnabled() {

    }
}

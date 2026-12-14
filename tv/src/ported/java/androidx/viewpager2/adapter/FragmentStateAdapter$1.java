package androidx.viewpager2.adapter;

/** FragmentStateAdapter.java */
class FragmentStateAdapter$1 implements android.view.View.OnLayoutChangeListener {
    final androidx.viewpager2.adapter.FragmentStateAdapter this$0;
    final android.widget.FrameLayout val$container;
    final androidx.viewpager2.adapter.FragmentViewHolder val$holder;

    public FragmentStateAdapter$1(androidx.viewpager2.adapter.FragmentStateAdapter fragmentStateAdapter, android.widget.FrameLayout frameLayout, androidx.viewpager2.adapter.FragmentViewHolder fragmentViewHolder) {
        this.this$0 = fragmentStateAdapter;
        this.val$container = frameLayout;
        this.val$holder = fragmentViewHolder;
    }

    public void onLayoutChange(android.view.View view, int value, int value2, int value3, int value4, int value5, int value6, int value7, int value8) {
        android.widget.FrameLayout frameLayout = this.val$container;
        android.view.ViewParent viewParent = ((android.view.View) frameLayout).getParent();
        if (viewParent == null) {
            return;
        }
        android.widget.FrameLayout frameLayout2 = this.val$container;
        ((android.view.View) frameLayout2).removeOnLayoutChangeListener((android.view.View.OnLayoutChangeListener) this);
        androidx.viewpager2.adapter.FragmentStateAdapter fragmentStateAdapter = this.this$0;
        androidx.viewpager2.adapter.FragmentViewHolder fragmentViewHolder = this.val$holder;
        fragmentStateAdapter.placeFragmentInViewHolder(fragmentViewHolder);
    }
}

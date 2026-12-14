package androidx.viewpager2.adapter;

/** FragmentStateAdapter.java */
class FragmentStateAdapter$2 implements androidx.lifecycle.LifecycleEventObserver {
    final androidx.viewpager2.adapter.FragmentStateAdapter this$0;
    final androidx.viewpager2.adapter.FragmentViewHolder val$holder;

    public FragmentStateAdapter$2(androidx.viewpager2.adapter.FragmentStateAdapter fragmentStateAdapter, androidx.viewpager2.adapter.FragmentViewHolder fragmentViewHolder) {
        this.this$0 = fragmentStateAdapter;
        this.val$holder = fragmentViewHolder;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.viewpager2.adapter.FragmentStateAdapter fragmentStateAdapter = this.this$0;
        boolean flag = fragmentStateAdapter.shouldDelayFragmentTransactions();
        if (!flag) {
            androidx.lifecycle.Lifecycle lifecycle = lifecycleOwner.getLifecycle();
            lifecycle.removeObserver((androidx.lifecycle.LifecycleObserver) this);
            androidx.viewpager2.adapter.FragmentViewHolder fragmentViewHolder = this.val$holder;
            android.widget.FrameLayout frameLayout = fragmentViewHolder.getContainer();
            boolean flag2 = androidx.core.view.ViewCompat.isAttachedToWindow((android.view.View) frameLayout);
            if (!flag2) {
                return;
            }
            androidx.viewpager2.adapter.FragmentStateAdapter fragmentStateAdapter2 = this.this$0;
            androidx.viewpager2.adapter.FragmentViewHolder fragmentViewHolder2 = this.val$holder;
            fragmentStateAdapter2.placeFragmentInViewHolder(fragmentViewHolder2);
            return;
        }
    }
}

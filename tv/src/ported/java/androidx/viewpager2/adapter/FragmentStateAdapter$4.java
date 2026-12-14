package androidx.viewpager2.adapter;

/** FragmentStateAdapter.java */
class FragmentStateAdapter$4 implements Runnable {
    final androidx.viewpager2.adapter.FragmentStateAdapter this$0;

    public FragmentStateAdapter$4(androidx.viewpager2.adapter.FragmentStateAdapter fragmentStateAdapter) {
        this.this$0 = fragmentStateAdapter;
    }

    public void run() {
        androidx.viewpager2.adapter.FragmentStateAdapter fragmentStateAdapter = this.this$0;
        fragmentStateAdapter.mIsInGracePeriod = false;
        fragmentStateAdapter.gcFragments();
    }
}

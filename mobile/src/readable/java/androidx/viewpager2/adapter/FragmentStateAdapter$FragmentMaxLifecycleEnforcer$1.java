package androidx.viewpager2.adapter;

import androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;

/** FragmentStateAdapter.java */
class FragmentStateAdapter$FragmentMaxLifecycleEnforcer$1 extends ViewPager2$OnPageChangeCallback {
    final FragmentStateAdapter$FragmentMaxLifecycleEnforcer this$1;

    public FragmentStateAdapter$FragmentMaxLifecycleEnforcer$1(FragmentStateAdapter$FragmentMaxLifecycleEnforcer this$1) {
        this.this$1 = this$1;
    }

    public void onPageScrollStateChanged(int number) {
        this.this$1.updateFragmentMaxLifecycle(false);
    }

    public void onPageSelected(int number) {
        this.this$1.updateFragmentMaxLifecycle(false);
    }
}

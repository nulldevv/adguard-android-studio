package androidx.viewpager2.adapter;

import androidx.viewpager2.adapter.FragmentStateAdapter$DataSetChangeObserver;
import androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer;

/** FragmentStateAdapter.java */
class FragmentStateAdapter$FragmentMaxLifecycleEnforcer$2 extends FragmentStateAdapter$DataSetChangeObserver {
    final FragmentStateAdapter$FragmentMaxLifecycleEnforcer this$1;

    public FragmentStateAdapter$FragmentMaxLifecycleEnforcer$2(FragmentStateAdapter$FragmentMaxLifecycleEnforcer this$1) {
        super(null);
        this.this$1 = this$1;
    }

    public void onChanged() {
        this.this$1.updateFragmentMaxLifecycle(true);
    }
}

package androidx.viewpager2.adapter;

/** FragmentStateAdapter.java */
class FragmentStateAdapter$FragmentMaxLifecycleEnforcer$3 implements androidx.lifecycle.LifecycleEventObserver {
    final androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer this$1;

    public FragmentStateAdapter$FragmentMaxLifecycleEnforcer$3(androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer fragmentMaxLifecycleEnforcer) {
        this.this$1 = fragmentMaxLifecycleEnforcer;
    }

    public void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle$Event event) {
        androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer fragmentMaxLifecycleEnforcer = this.this$1;
        fragmentMaxLifecycleEnforcer.updateFragmentMaxLifecycle(false);
    }
}

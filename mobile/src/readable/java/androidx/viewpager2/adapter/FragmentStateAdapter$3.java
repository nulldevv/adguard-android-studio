package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks;

/** FragmentStateAdapter.java */
class FragmentStateAdapter$3 extends FragmentManager$FragmentLifecycleCallbacks {
    final FragmentStateAdapter this$0;
    final FrameLayout val$container;
    final Fragment val$fragment;

    public FragmentStateAdapter$3(FragmentStateAdapter this$0, Fragment val$fragment, FrameLayout val$container) {
        this.this$0 = this$0;
        this.val$fragment = val$fragment;
        this.val$container = val$container;
    }

    public void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
        if (fragment == this.val$fragment) {
            fragmentManager.unregisterFragmentLifecycleCallbacks(this);
            this.this$0.addViewToContainer(view, this.val$container);
        }
    }
}

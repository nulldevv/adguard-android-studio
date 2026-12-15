package androidx.fragment.app;

import androidx.activity.OnBackPressedCallback;

/** FragmentManager.java */
class FragmentManager$1 extends OnBackPressedCallback {
    final FragmentManager this$0;

    public FragmentManager$1(FragmentManager this$0, boolean flag) {
        super(flag);
        this.this$0 = this$0;
    }

    public void handleOnBackPressed() {
        this.this$0.handleOnBackPressed();
    }
}

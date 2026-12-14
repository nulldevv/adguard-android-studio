package androidx.fragment.app;

/** FragmentManager.java */
class FragmentManager$7 implements androidx.fragment.app.FragmentOnAttachListener {
    final androidx.fragment.app.FragmentManager this$0;
    final androidx.fragment.app.Fragment val$parent;

    public FragmentManager$7(androidx.fragment.app.FragmentManager fragmentManager, androidx.fragment.app.Fragment fragment) {
        this.this$0 = fragmentManager;
        this.val$parent = fragment;
    }

    public void onAttachFragment(androidx.fragment.app.FragmentManager fragmentManager, androidx.fragment.app.Fragment fragment) {
        androidx.fragment.app.Fragment fragment2 = this.val$parent;
        fragment2.onAttachFragment(fragment);
    }
}

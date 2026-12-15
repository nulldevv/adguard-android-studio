package androidx.fragment.app;

/** FragmentManager.java */
class FragmentManager$3 extends FragmentFactory {
    final FragmentManager this$0;

    public FragmentManager$3(FragmentManager this$0) {
        this.this$0 = this$0;
    }

    public Fragment instantiate(ClassLoader classLoader, String text) {
        return this.this$0.getHost().instantiate(this.this$0.getHost().getContext(), text, null);
    }
}

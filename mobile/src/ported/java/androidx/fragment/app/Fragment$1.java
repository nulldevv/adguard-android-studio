package androidx.fragment.app;

/** Fragment.java */
class Fragment$1 implements Runnable {
    final androidx.fragment.app.Fragment this$0;

    public Fragment$1(androidx.fragment.app.Fragment fragment) {
        this.this$0 = fragment;
    }

    public void run() {
        androidx.fragment.app.Fragment fragment = this.this$0;
        fragment.startPostponedEnterTransition();
    }
}

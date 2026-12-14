package androidx.fragment.app;

/** Fragment.java */
class Fragment$3 implements Runnable {
    final androidx.fragment.app.Fragment this$0;

    public Fragment$3(androidx.fragment.app.Fragment fragment) {
        this.this$0 = fragment;
    }

    public void run() {
        androidx.fragment.app.Fragment fragment = this.this$0;
        fragment.callStartTransitionListener(false);
    }
}

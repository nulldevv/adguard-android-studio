package androidx.fragment.app;

/** FragmentManager.java */
class FragmentManager$5 implements Runnable {
    final androidx.fragment.app.FragmentManager this$0;

    public FragmentManager$5(androidx.fragment.app.FragmentManager fragmentManager) {
        this.this$0 = fragmentManager;
    }

    public void run() {
        androidx.fragment.app.FragmentManager fragmentManager = this.this$0;
        fragmentManager.execPendingActions(true);
    }
}

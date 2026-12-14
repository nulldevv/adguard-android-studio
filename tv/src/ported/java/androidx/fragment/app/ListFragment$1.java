package androidx.fragment.app;

/** ListFragment.java */
class ListFragment$1 implements Runnable {
    final androidx.fragment.app.ListFragment this$0;

    public ListFragment$1(androidx.fragment.app.ListFragment listFragment) {
        this.this$0 = listFragment;
    }

    public void run() {
        androidx.fragment.app.ListFragment listFragment = this.this$0;
        android.widget.ListView listView = listFragment.mList;
        ((android.view.ViewGroup) listView).focusableViewAvailable((android.view.View) listView);
    }
}

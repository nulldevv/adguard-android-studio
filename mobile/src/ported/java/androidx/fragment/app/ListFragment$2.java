package androidx.fragment.app;

/** ListFragment.java */
class ListFragment$2 implements android.widget.AdapterView.OnItemClickListener {
    final androidx.fragment.app.ListFragment this$0;

    public ListFragment$2(androidx.fragment.app.ListFragment listFragment) {
        this.this$0 = listFragment;
    }

    public void onItemClick(android.widget.AdapterView adapterView, android.view.View view, int value, long value2) {
        androidx.fragment.app.ListFragment listFragment = this.this$0;
        android.widget.ListView listView = (android.widget.ListView) adapterView;
        listFragment.onListItemClick(listView, view, value, value2);
    }
}

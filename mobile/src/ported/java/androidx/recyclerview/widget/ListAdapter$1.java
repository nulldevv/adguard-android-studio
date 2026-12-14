package androidx.recyclerview.widget;

/** ListAdapter.java */
class ListAdapter$1 implements androidx.recyclerview.widget.AsyncListDiffer$ListListener {
    final androidx.recyclerview.widget.ListAdapter this$0;

    public ListAdapter$1(androidx.recyclerview.widget.ListAdapter listAdapter) {
        this.this$0 = listAdapter;
    }

    public void onCurrentListChanged(java.util.List list, java.util.List list2) {
        androidx.recyclerview.widget.ListAdapter listAdapter = this.this$0;
        listAdapter.onCurrentListChanged(list, list2);
    }
}

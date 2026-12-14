package androidx.recyclerview.widget;

/** ListAdapter.java */
public abstract class ListAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    final androidx.recyclerview.widget.AsyncListDiffer mDiffer;
    private final androidx.recyclerview.widget.AsyncListDiffer$ListListener mListener;

    public ListAdapter(androidx.recyclerview.widget.AsyncDifferConfig asyncDifferConfig) {
        super();
        androidx.recyclerview.widget.ListAdapter$1 item = new androidx.recyclerview.widget.ListAdapter$1(this);
        this.mListener = item;
        androidx.recyclerview.widget.AdapterListUpdateCallback adapterListUpdateCallback = new androidx.recyclerview.widget.AdapterListUpdateCallback((androidx.recyclerview.widget.RecyclerView$Adapter) this);
        androidx.recyclerview.widget.AsyncListDiffer asyncListDiffer = new androidx.recyclerview.widget.AsyncListDiffer((androidx.recyclerview.widget.ListUpdateCallback) adapterListUpdateCallback, asyncDifferConfig);
        this.mDiffer = asyncListDiffer;
        asyncListDiffer.addListListener((androidx.recyclerview.widget.AsyncListDiffer$ListListener) item);
    }

    public ListAdapter(androidx.recyclerview.widget.DiffUtil$ItemCallback itemCallback) {
        super();
        androidx.recyclerview.widget.ListAdapter$1 item = new androidx.recyclerview.widget.ListAdapter$1(this);
        this.mListener = item;
        androidx.recyclerview.widget.AdapterListUpdateCallback adapterListUpdateCallback = new androidx.recyclerview.widget.AdapterListUpdateCallback((androidx.recyclerview.widget.RecyclerView$Adapter) this);
        androidx.recyclerview.widget.AsyncDifferConfig$Builder builder = new androidx.recyclerview.widget.AsyncDifferConfig$Builder(itemCallback);
        androidx.recyclerview.widget.AsyncDifferConfig asyncDifferConfig = builder.build();
        androidx.recyclerview.widget.AsyncListDiffer asyncListDiffer = new androidx.recyclerview.widget.AsyncListDiffer((androidx.recyclerview.widget.ListUpdateCallback) adapterListUpdateCallback, asyncDifferConfig);
        this.mDiffer = asyncListDiffer;
        asyncListDiffer.addListListener((androidx.recyclerview.widget.AsyncListDiffer$ListListener) item);
    }

    public java.util.List getCurrentList() {
        androidx.recyclerview.widget.AsyncListDiffer asyncListDiffer = this.mDiffer;
        return asyncListDiffer.getCurrentList();
    }

    public Object getItem(int value) {
        androidx.recyclerview.widget.AsyncListDiffer asyncListDiffer = this.mDiffer;
        java.util.List list = asyncListDiffer.getCurrentList();
        return list.get(value);
    }

    public int getItemCount() {
        androidx.recyclerview.widget.AsyncListDiffer asyncListDiffer = this.mDiffer;
        java.util.List list = asyncListDiffer.getCurrentList();
        return list.size();
    }

    public void onCurrentListChanged(java.util.List list, java.util.List list2) {

    }

    public void submitList(java.util.List list) {
        androidx.recyclerview.widget.AsyncListDiffer asyncListDiffer = this.mDiffer;
        asyncListDiffer.submitList(list);
    }

    public void submitList(java.util.List list, Runnable runnable) {
        androidx.recyclerview.widget.AsyncListDiffer asyncListDiffer = this.mDiffer;
        asyncListDiffer.submitList(list, runnable);
    }
}

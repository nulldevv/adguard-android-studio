package androidx.recyclerview.widget;

/** SortedList.java */
public abstract class SortedList$Callback implements java.util.Comparator, androidx.recyclerview.widget.ListUpdateCallback {
    public SortedList$Callback() {}

    public abstract boolean areContentsTheSame(Object object, Object object2);

    public abstract boolean areItemsTheSame(Object object, Object object2);

    public abstract int compare(Object object, Object object2);

    public Object getChangePayload(Object object, Object object2) {
        return null;
    }

    public abstract void onChanged(int value, int value2);

    public void onChanged(int value, int value2, Object object) {
        this.onChanged(value, value2);
    }
}

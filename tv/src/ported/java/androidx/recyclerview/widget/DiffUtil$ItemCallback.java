package androidx.recyclerview.widget;

/** DiffUtil.java */
public abstract class DiffUtil$ItemCallback {
    public DiffUtil$ItemCallback() {}

    public abstract boolean areContentsTheSame(Object object, Object object2);

    public abstract boolean areItemsTheSame(Object object, Object object2);

    public Object getChangePayload(Object object, Object object2) {
        return null;
    }
}

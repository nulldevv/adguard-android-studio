package androidx.recyclerview.widget;

/** DiffUtil.java */
public abstract class DiffUtil$Callback {
    public DiffUtil$Callback() {}

    public abstract boolean areContentsTheSame(int value, int value2);

    public abstract boolean areItemsTheSame(int value, int value2);

    public Object getChangePayload(int value, int value2) {
        return null;
    }

    public abstract int getNewListSize();

    public abstract int getOldListSize();
}

package androidx.recyclerview.widget;

/** TileList.java */
public class TileList$Tile {
    public int mItemCount;
    public final Object[] mItems;
    androidx.recyclerview.widget.TileList$Tile mNext;
    public int mStartPosition;

    public TileList$Tile(Class type, int value) {
        Object object = java.lang.reflect.Array.newInstance(type, value);
        Object[] array = (Object[]) object;
        this.mItems = array;
    }

    public boolean containsPosition(int value) {
        int value2 = this.mStartPosition;
        if (value2 > value) {
            return false;
        }
        int value3 = this.mItemCount;
        int value4 = (value2 + value3);
        if (value >= value4) {
            return false;
        }
        return true;
    }

    public Object getByPosition(int value) {
        Object[] array = this.mItems;
        int value2 = this.mStartPosition;
        int value3 = (value - value2);
        return array[value3];
    }
}

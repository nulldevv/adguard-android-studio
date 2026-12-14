package androidx.recyclerview.widget;

/** AsyncListUtil.java */
public abstract class AsyncListUtil$DataCallback {
    public AsyncListUtil$DataCallback() {}

    public abstract void fillData(Object[] array, int value, int value2);

    public int getMaxCachedTiles() {
        return 10;
    }

    public void recycleData(Object[] array, int value) {

    }

    public abstract int refreshData();
}

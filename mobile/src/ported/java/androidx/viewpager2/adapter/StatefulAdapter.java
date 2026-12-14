package androidx.viewpager2.adapter;

/** StatefulAdapter.java */
public interface StatefulAdapter {
    void restoreState(android.os.Parcelable parcelable);

    android.os.Parcelable saveState();
}

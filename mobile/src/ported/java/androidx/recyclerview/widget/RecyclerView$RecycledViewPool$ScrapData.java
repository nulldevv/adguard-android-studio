package androidx.recyclerview.widget;

/** RecyclerView.java */
class RecyclerView$RecycledViewPool$ScrapData {
    long mBindRunningAverageNs;
    long mCreateRunningAverageNs;
    int mMaxScrap;
    final java.util.ArrayList mScrapHeap;

    public RecyclerView$RecycledViewPool$ScrapData() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.mScrapHeap = arrayList;
        this.mMaxScrap = 5;
        this.mCreateRunningAverageNs = 0L;
        this.mBindRunningAverageNs = 0L;
    }
}

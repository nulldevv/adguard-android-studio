package androidx.recyclerview.widget;

import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$ViewHolder;
import androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData;
import java.util.ArrayList;

/** RecyclerView.java */
public class RecyclerView$RecycledViewPool {
    private static final int DEFAULT_MAX_SCRAP = 5;
    private int mAttachCount;
    SparseArray mScrap = new SparseArray();

    public RecyclerView$RecycledViewPool() {
        this.mAttachCount = 0;
    }

    private RecyclerView$RecycledViewPool$ScrapData getScrapDataForType(int number) {
        RecyclerView$RecycledViewPool$ScrapData scrapData = (RecyclerView$RecycledViewPool$ScrapData)this.mScrap.get(number);
        RecyclerView$RecycledViewPool$ScrapData scrapData2 = scrapData;
        if (scrapData == null) {
            scrapData2 = new RecyclerView$RecycledViewPool$ScrapData();
            this.mScrap.put(number, scrapData2);
        }

        return scrapData2;
    }

    public void attach() {
        this.mAttachCount++;
    }

    public void clear() {
        for (int index = 0; index < this.mScrap.size(); index++) {
            ((RecyclerView$RecycledViewPool$ScrapData)this.mScrap.valueAt(index)).mScrapHeap.clear();
        }
    }

    public void detach() {
        this.mAttachCount--;
    }

    public void factorInBindTime(int number, long number2) {
        RecyclerView$RecycledViewPool$ScrapData scrapDataForType = this.getScrapDataForType(number);
        scrapDataForType.mBindRunningAverageNs = this.runningAverage(scrapDataForType.mBindRunningAverageNs, number2);
    }

    public void factorInCreateTime(int number, long number2) {
        RecyclerView$RecycledViewPool$ScrapData scrapDataForType = this.getScrapDataForType(number);
        scrapDataForType.mCreateRunningAverageNs = this.runningAverage(scrapDataForType.mCreateRunningAverageNs, number2);
    }

    public RecyclerView$ViewHolder getRecycledView(int number) {
        RecyclerView$RecycledViewPool$ScrapData scrapData = (RecyclerView$RecycledViewPool$ScrapData)this.mScrap.get(number);
        if (scrapData != null && !scrapData.mScrapHeap.isEmpty()) {
            ArrayList arrayList = scrapData.mScrapHeap;

            for (int index = arrayList.size() - 1; index >= 0; index--) {
                if (!((RecyclerView$ViewHolder)arrayList.get(index)).isAttachedToTransitionOverlay()) {
                    return (RecyclerView$ViewHolder)arrayList.remove(index);
                }
            }
        }

        return null;
    }

    public int getRecycledViewCount(int number) {
        return this.getScrapDataForType(number).mScrapHeap.size();
    }

    public void onAdapterChanged(RecyclerView$Adapter adapter, RecyclerView$Adapter adapter2, boolean flag) {
        if (adapter != null) {
            this.detach();
        }

        if (!flag && this.mAttachCount == 0) {
            this.clear();
        }

        if (adapter2 != null) {
            this.attach();
        }
    }

    public void putRecycledView(RecyclerView$ViewHolder viewHolder) {
        int itemViewType = viewHolder.getItemViewType();
        ArrayList scrapDataForType = this.getScrapDataForType(itemViewType).mScrapHeap;
        if (((RecyclerView$RecycledViewPool$ScrapData)this.mScrap.get(itemViewType)).mMaxScrap > scrapDataForType.size()) {
            viewHolder.resetInternal();
            scrapDataForType.add(viewHolder);
        }
    }

    public long runningAverage(long number, long number2) {
        return number == 0L ? number2 : number / 4L * 3L + number2 / 4L;
    }

    public void setMaxRecycledViews(int number, int number2) {
        RecyclerView$RecycledViewPool$ScrapData scrapDataForType = this.getScrapDataForType(number);
        scrapDataForType.mMaxScrap = number2;
        ArrayList arrayList = scrapDataForType.mScrapHeap;

        while (arrayList.size() > number2) {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public int size() {
        int number = 0;
        int number2 = 0;

        while (number < this.mScrap.size()) {
            ArrayList arrayList = ((RecyclerView$RecycledViewPool$ScrapData)this.mScrap.valueAt(number)).mScrapHeap;
            int number3 = number2;
            if (arrayList != null) {
                number3 = number2 + arrayList.size();
            }

            number++;
            number2 = number3;
        }

        return number2;
    }

    public boolean willBindInTime(int number, long number2, long number3) {
        long scrapDataForType = this.getScrapDataForType(number).mBindRunningAverageNs;
        boolean flag;
        if (scrapDataForType != 0L && number2 + scrapDataForType >= number3) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public boolean willCreateInTime(int number, long number2, long number3) {
        long scrapDataForType = this.getScrapDataForType(number).mCreateRunningAverageNs;
        boolean flag;
        if (scrapDataForType != 0L && number2 + scrapDataForType >= number3) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }
}

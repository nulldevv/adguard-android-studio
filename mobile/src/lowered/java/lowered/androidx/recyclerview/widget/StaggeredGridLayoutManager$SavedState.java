package lowered.androidx.recyclerview.widget;

/** StaggeredGridLayoutManager.java (androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) */
public final class StaggeredGridLayoutManager$SavedState {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    public boolean mAnchorLayoutFromEnd;
    public int mAnchorPosition;
    /** Ljava/util/List; */
    public Object mFullSpanItems;
    public boolean mLastLayoutRTL;
    public boolean mReverseLayout;
    /** [I */
    public int[] mSpanLookup;
    public int mSpanLookupSize;
    /** [I */
    public int[] mSpanOffsets;
    public int mSpanOffsetsSize;
    public int mVisibleAnchorPosition;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState$1.$allocate();
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState$1) o0).$init();
        api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState.CREATOR = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Landroid/os/Parcel;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mAnchorPosition = i0;
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mVisibleAnchorPosition = i0;
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanOffsetsSize = i0;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = new int[i0];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanOffsets = o0;
                    ((api.android.os.Parcel) arg1).readIntArray(o0);
                case 2:
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanLookupSize = i0;
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    o0 = new int[i0];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanLookup = o0;
                    ((api.android.os.Parcel) arg1).readIntArray(o0);
                case 4:
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != i2) { block = 6; continue; }
                case 5:
                    i0 = i2;
                    block = 7; continue;
                case 6:
                    i0 = i1;
                case 7:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mReverseLayout = i0;
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    if (i0 != i2) { block = 9; continue; }
                case 8:
                    i0 = i2;
                    block = 10; continue;
                case 9:
                    i0 = i1;
                case 10:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mAnchorLayoutFromEnd = i0;
                    i0 = ((api.android.os.Parcel) arg1).readInt();
                    if (i0 != i2) { block = 12; continue; }
                case 11:
                    i1 = i2;
                case 12:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mLastLayoutRTL = i1;
                    o0 = api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class;
                    o0 = ((api.java.lang.Class) o0).getClassLoader();
                    arg1 = ((api.android.os.Parcel) arg1).readArrayList(o0);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mFullSpanItems = arg1;
                    return;
            }
        }
    }

    /** <init>(Landroidx/recyclerview/widget/StaggeredGridLayoutManager$SavedState;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) arg1).mSpanOffsetsSize;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanOffsetsSize = i0;
        i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) arg1).mAnchorPosition;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mAnchorPosition = i0;
        i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) arg1).mVisibleAnchorPosition;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mVisibleAnchorPosition = i0;
        o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) arg1).mSpanOffsets;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanOffsets = o0;
        i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) arg1).mSpanLookupSize;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanLookupSize = i0;
        o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) arg1).mSpanLookup;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanLookup = o0;
        i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) arg1).mReverseLayout;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mReverseLayout = i0;
        i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) arg1).mAnchorLayoutFromEnd;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mAnchorLayoutFromEnd = i0;
        i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) arg1).mLastLayoutRTL;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mLastLayoutRTL = i0;
        arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) arg1).mFullSpanItems;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mFullSpanItems = arg1;
        return;
    }

    /** describeContents()I */
    public static int describeContents(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** invalidateAnchorPositionInfo()V */
    public static void invalidateAnchorPositionInfo(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanOffsets = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanOffsetsSize = i0;
        i0 = -1;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mAnchorPosition = i0;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mVisibleAnchorPosition = i0;
        return;
    }

    /** invalidateSpanInfo()V */
    public static void invalidateSpanInfo(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanOffsets = o0;
        i1 = 0;
        o1 = null;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanOffsetsSize = i1;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanLookupSize = i1;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanLookup = o0;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mFullSpanItems = o0;
        return;
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mAnchorPosition;
                    ((api.android.os.Parcel) arg1).writeInt(arg2);
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mVisibleAnchorPosition;
                    ((api.android.os.Parcel) arg1).writeInt(arg2);
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanOffsetsSize;
                    ((api.android.os.Parcel) arg1).writeInt(arg2);
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanOffsetsSize;
                    if (arg2 <= 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanOffsets;
                    ((api.android.os.Parcel) arg1).writeIntArray(oA2);
                case 2:
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanLookupSize;
                    ((api.android.os.Parcel) arg1).writeInt(arg2);
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanLookupSize;
                    if (arg2 <= 0) { block = 4; continue; }
                case 3:
                    oA2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mSpanLookup;
                    ((api.android.os.Parcel) arg1).writeIntArray(oA2);
                case 4:
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mReverseLayout;
                    ((api.android.os.Parcel) arg1).writeInt(arg2);
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mAnchorLayoutFromEnd;
                    ((api.android.os.Parcel) arg1).writeInt(arg2);
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mLastLayoutRTL;
                    ((api.android.os.Parcel) arg1).writeInt(arg2);
                    oA2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) self).mFullSpanItems;
                    ((api.android.os.Parcel) arg1).writeList(oA2);
                    return;
            }
        }
    }
}

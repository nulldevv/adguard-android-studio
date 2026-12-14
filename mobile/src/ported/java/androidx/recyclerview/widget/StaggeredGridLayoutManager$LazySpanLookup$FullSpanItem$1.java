package androidx.recyclerview.widget;

/** StaggeredGridLayoutManager.java */
final class StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem$1 implements android.os.Parcelable.Creator {
    public StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem$1() {}

    public androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem fullSpanItem = this.createFromParcelTyped(parcel);
        return fullSpanItem;
    }

    public androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem[] newArrayTyped(int value) {
        return new androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem[value];
    }

    public Object[] newArray(int value) {
        androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem[] array = this.newArrayTyped(value);
        return array;
    }
}

package com.adguard.mobile.multikit.common.ui.behavior;

/** SuperBottomSheetBehavior.kt */
final class SuperBottomSheetBehavior$SavedState implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator CREATOR;
    public static final com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$SavedState$b i;
    public final int e;

    static {
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$SavedState$b item = new com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$SavedState$b((kotlin.jvm.internal.h) null);
        i = item;
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$SavedState$a item2 = new com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$SavedState$a();
        CREATOR = item2;
    }

    public SuperBottomSheetBehavior$SavedState(int value) {
        this.e = value;
    }

    public final int a() {
        return this.e;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(android.os.Parcel out, int value) {
        kotlin.jvm.internal.p.f((Object) out, "out");
        int value2 = this.e;
        out.writeInt(value2);
    }
}

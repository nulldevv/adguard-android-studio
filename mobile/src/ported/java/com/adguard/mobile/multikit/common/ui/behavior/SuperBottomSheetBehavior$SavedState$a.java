package com.adguard.mobile.multikit.common.ui.behavior;

/** SuperBottomSheetBehavior.kt */
public final class SuperBottomSheetBehavior$SavedState$a implements android.os.Parcelable.Creator {
    public SuperBottomSheetBehavior$SavedState$a() {}

    public com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$SavedState a(android.os.Parcel source) {
        kotlin.jvm.internal.p.g((Object) source, "source");
        int value = source.readInt();
        return new com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$SavedState(value);
    }

    public com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$SavedState[] b(int value) {
        return new com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$SavedState[value];
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$SavedState savedState = this.a(parcel);
        return savedState;
    }

    public Object[] newArray(int value) {
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$SavedState[] array = this.b(value);
        return array;
    }
}

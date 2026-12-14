package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructCTI.kt */
public final class ConstructCTI$SavedState$a implements android.os.Parcelable.Creator {
    public ConstructCTI$SavedState$a() {}

    public com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI$SavedState a(android.os.Parcel source) {
        kotlin.jvm.internal.p.g((Object) source, "source");
        return new com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI$SavedState(source);
    }

    public com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI$SavedState[] b(int value) {
        return new com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI$SavedState[value];
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI$SavedState savedState = this.a(parcel);
        return savedState;
    }

    public Object[] newArray(int value) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI$SavedState[] array = this.b(value);
        return array;
    }
}

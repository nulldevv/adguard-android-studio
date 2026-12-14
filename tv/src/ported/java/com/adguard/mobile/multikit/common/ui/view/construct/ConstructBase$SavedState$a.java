package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructBase.kt */
public final class ConstructBase$SavedState$a implements android.os.Parcelable.Creator {
    public ConstructBase$SavedState$a() {}

    public com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState a(android.os.Parcel source) {
        kotlin.jvm.internal.p.f((Object) source, "source");
        return new com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState(source);
    }

    public com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState[] b(int value) {
        return new com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState[value];
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState savedState = this.a(parcel);
        return savedState;
    }

    public Object[] newArray(int value) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState[] array = this.b(value);
        return array;
    }
}

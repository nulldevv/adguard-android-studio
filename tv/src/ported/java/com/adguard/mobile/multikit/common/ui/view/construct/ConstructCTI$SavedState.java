package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructCTI.kt */
public final class ConstructCTI$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    public static final com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI$SavedState$b i;
    public final boolean e;

    static {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI$SavedState$b item = new com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI$SavedState$b((kotlin.jvm.internal.h) null);
        i = item;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI$SavedState$a item2 = new com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI$SavedState$a();
        CREATOR = item2;
    }

    public ConstructCTI$SavedState(android.os.Parcel source) {
        super(source);
        kotlin.jvm.internal.p.f((Object) source, "source");
        int value = source.readInt();
        if (value != 1) {
            this.e = false;
            return;
        }
        this.e = true;
    }

    public ConstructCTI$SavedState(android.os.Parcelable superState, boolean flag) {
        super(superState);
        kotlin.jvm.internal.p.f((Object) superState, "superState");
        this.e = flag;
    }

    public final boolean a() {
        return this.e;
    }

    public void writeToParcel(android.os.Parcel dest, int value) {
        kotlin.jvm.internal.p.f((Object) dest, "dest");
        super.writeToParcel(dest, value);
        boolean flag = this.e;
        dest.writeInt((flag ? 1 : 0));
    }
}

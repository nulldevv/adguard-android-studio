package com.adguard.mobile.multikit.common.ui.view.construct;

/** ConstructBase.kt */
public final class ConstructBase$SavedState extends androidx.customview.view.AbsSavedState {
    public static final android.os.Parcelable.Creator CREATOR;
    public static final com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState$b j;
    public final String e;
    public final Integer i;

    static {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState$b item = new com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState$b((kotlin.jvm.internal.h) null);
        j = item;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState$a item2 = new com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase$SavedState$a();
        CREATOR = item2;
    }

    public ConstructBase$SavedState(android.os.Parcel source) {
        super(source);
        kotlin.jvm.internal.p.g((Object) source, "source");
        String text = source.readString();
        if (text != null) {
            this.e = text;
            int value = source.readInt();
            Integer integer = Integer.valueOf(value);
            int value2 = ((Number) integer).intValue();
            if (value2 < 0) {
                this.i = null;
                return;
            }
            this.i = integer;
            return;
        }
        this.e = "";
        int value3 = source.readInt();
        Integer integer2 = Integer.valueOf(value3);
        int value4 = ((Number) integer2).intValue();
        if (value4 < 0) {
            this.i = null;
            return;
        }
        this.i = integer2;
    }

    public ConstructBase$SavedState(android.os.Parcelable superState, String text, Integer integer) {
        super(superState);
        kotlin.jvm.internal.p.g((Object) superState, "superState");
        kotlin.jvm.internal.p.g((Object) text, "text");
        this.e = text;
        this.i = integer;
    }

    public final Integer a() {
        return this.i;
    }

    public final String b() {
        return this.e;
    }

    public void writeToParcel(android.os.Parcel dest, int value) {
        kotlin.jvm.internal.p.g((Object) dest, "dest");
        super.writeToParcel(dest, value);
        String text = this.e;
        dest.writeString(text);
        Integer integer = this.i;
        if (integer == null) {
            dest.writeInt(-1);
            return;
        }
        int value2 = integer.intValue();
        dest.writeInt(value2);
    }
}

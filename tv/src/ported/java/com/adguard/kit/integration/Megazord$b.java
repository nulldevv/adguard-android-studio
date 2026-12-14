package com.adguard.kit.integration;

/** Megazord.java */
public class Megazord$b {
    public Megazord$b() {}

    public static Object a(android.os.Parcel parcel, android.os.Parcelable.Creator creator) {
        return com.adguard.kit.integration.Megazord$b.c(parcel, creator);
    }

    public static void b(android.os.Parcel parcel, android.os.Parcelable parcelable, int value) {
        com.adguard.kit.integration.Megazord$b.d(parcel, parcelable, value);
    }

    public static Object c(android.os.Parcel parcel, android.os.Parcelable.Creator creator) {
        int value = parcel.readInt();
        if (value == 0) {
            return null;
        }
        return creator.createFromParcel(parcel);
    }

    public static void d(android.os.Parcel parcel, android.os.Parcelable parcelable, int value) {
        if (parcelable == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcelable.writeToParcel(parcel, value);
    }
}

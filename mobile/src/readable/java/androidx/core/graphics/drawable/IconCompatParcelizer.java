package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.VersionedParcel;

public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.mType = versionedParcel.readInt(iconCompat.mType, 1);
        iconCompat.mData = versionedParcel.readByteArray(iconCompat.mData, 2);
        iconCompat.mParcelable = versionedParcel.readParcelable(iconCompat.mParcelable, 3);
        iconCompat.mInt1 = versionedParcel.readInt(iconCompat.mInt1, 4);
        iconCompat.mInt2 = versionedParcel.readInt(iconCompat.mInt2, 5);
        iconCompat.mTintList = (ColorStateList)versionedParcel.readParcelable(iconCompat.mTintList, 6);
        iconCompat.mTintModeStr = versionedParcel.readString(iconCompat.mTintModeStr, 7);
        iconCompat.mString1 = versionedParcel.readString(iconCompat.mString1, 8);
        iconCompat.onPostParceling();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.setSerializationFlags(true, true);
        iconCompat.onPreParceling(versionedParcel.isStream());
        int number = iconCompat.mType;
        if (-1 != number) {
            versionedParcel.writeInt(number, 1);
        }

        byte[] bytes = iconCompat.mData;
        if (bytes != null) {
            versionedParcel.writeByteArray(bytes, 2);
        }

        Parcelable parcelable = iconCompat.mParcelable;
        if (parcelable != null) {
            versionedParcel.writeParcelable(parcelable, 3);
        }

        number = iconCompat.mInt1;
        if (number != 0) {
            versionedParcel.writeInt(number, 4);
        }

        number = iconCompat.mInt2;
        if (number != 0) {
            versionedParcel.writeInt(number, 5);
        }

        ColorStateList colorStateList = iconCompat.mTintList;
        if (colorStateList != null) {
            versionedParcel.writeParcelable(colorStateList, 6);
        }

        String text = iconCompat.mTintModeStr;
        if (text != null) {
            versionedParcel.writeString(text, 7);
        }

        String text2 = iconCompat.mString1;
        if (text2 != null) {
            versionedParcel.writeString(text2, 8);
        }
    }
}

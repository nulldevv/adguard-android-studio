package androidx.core.app;

/** RemoteActionCompatParcelizer.java */
public class RemoteActionCompatParcelizer {
    public RemoteActionCompatParcelizer() {}

    public static androidx.core.app.RemoteActionCompat read(androidx.versionedparcelable.VersionedParcel versionedParcel) {
        androidx.core.app.RemoteActionCompat remoteActionCompat = new androidx.core.app.RemoteActionCompat();
        androidx.core.graphics.drawable.IconCompat iconCompat = remoteActionCompat.mIcon;
        androidx.versionedparcelable.VersionedParcelable versionedParcelable = versionedParcel.readVersionedParcelable((androidx.versionedparcelable.VersionedParcelable) iconCompat, 1);
        androidx.core.graphics.drawable.IconCompat iconCompat2 = (androidx.core.graphics.drawable.IconCompat) versionedParcelable;
        remoteActionCompat.mIcon = iconCompat2;
        CharSequence charSequence = remoteActionCompat.mTitle;
        CharSequence charSequence2 = versionedParcel.readCharSequence(charSequence, 2);
        remoteActionCompat.mTitle = charSequence2;
        CharSequence charSequence3 = remoteActionCompat.mContentDescription;
        CharSequence charSequence4 = versionedParcel.readCharSequence(charSequence3, 3);
        remoteActionCompat.mContentDescription = charSequence4;
        android.app.PendingIntent pendingIntent = remoteActionCompat.mActionIntent;
        android.os.Parcelable parcelable = versionedParcel.readParcelable((android.os.Parcelable) pendingIntent, 4);
        android.app.PendingIntent pendingIntent2 = (android.app.PendingIntent) parcelable;
        remoteActionCompat.mActionIntent = pendingIntent2;
        boolean flag = remoteActionCompat.mEnabled;
        boolean flag2 = versionedParcel.readBoolean(flag, 5);
        remoteActionCompat.mEnabled = flag2;
        boolean flag3 = remoteActionCompat.mShouldShowIcon;
        boolean flag4 = versionedParcel.readBoolean(flag3, 6);
        remoteActionCompat.mShouldShowIcon = flag4;
        return remoteActionCompat;
    }

    public static void write(androidx.core.app.RemoteActionCompat remoteActionCompat, androidx.versionedparcelable.VersionedParcel versionedParcel) {
        versionedParcel.setSerializationFlags(false, false);
        androidx.core.graphics.drawable.IconCompat iconCompat = remoteActionCompat.mIcon;
        versionedParcel.writeVersionedParcelable((androidx.versionedparcelable.VersionedParcelable) iconCompat, 1);
        CharSequence charSequence = remoteActionCompat.mTitle;
        versionedParcel.writeCharSequence(charSequence, 2);
        CharSequence charSequence2 = remoteActionCompat.mContentDescription;
        versionedParcel.writeCharSequence(charSequence2, 3);
        android.app.PendingIntent pendingIntent = remoteActionCompat.mActionIntent;
        versionedParcel.writeParcelable((android.os.Parcelable) pendingIntent, 4);
        boolean flag = remoteActionCompat.mEnabled;
        versionedParcel.writeBoolean(flag, 5);
        boolean flag2 = remoteActionCompat.mShouldShowIcon;
        versionedParcel.writeBoolean(flag2, 6);
    }
}

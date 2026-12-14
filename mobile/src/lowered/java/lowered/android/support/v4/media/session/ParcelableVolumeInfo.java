package lowered.android.support.v4.media.session;

/** android.support.v4.media.session.ParcelableVolumeInfo */
public final class ParcelableVolumeInfo {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    public int e;
    public int i;
    public int j;
    public int k;
    public int l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.support.v4.media.session.ParcelableVolumeInfo$a.$allocate();
        ((api.android.support.v4.media.session.ParcelableVolumeInfo$a) o0).$init();
        api.android.support.v4.media.session.ParcelableVolumeInfo.CREATOR = o0;
        return;
    }

    /** <init>(Landroid/os/Parcel;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = ((api.android.os.Parcel) arg1).readInt();
        ((api.android.support.v4.media.session.ParcelableVolumeInfo) self).e = i0;
        i0 = ((api.android.os.Parcel) arg1).readInt();
        ((api.android.support.v4.media.session.ParcelableVolumeInfo) self).j = i0;
        i0 = ((api.android.os.Parcel) arg1).readInt();
        ((api.android.support.v4.media.session.ParcelableVolumeInfo) self).k = i0;
        i0 = ((api.android.os.Parcel) arg1).readInt();
        ((api.android.support.v4.media.session.ParcelableVolumeInfo) self).l = i0;
        iA1 = ((api.android.os.Parcel) arg1).readInt();
        ((api.android.support.v4.media.session.ParcelableVolumeInfo) self).i = iA1;
        return;
    }

    /** describeContents()I */
    public static int describeContents(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        arg2 = ((api.android.support.v4.media.session.ParcelableVolumeInfo) self).e;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        arg2 = ((api.android.support.v4.media.session.ParcelableVolumeInfo) self).j;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        arg2 = ((api.android.support.v4.media.session.ParcelableVolumeInfo) self).k;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        arg2 = ((api.android.support.v4.media.session.ParcelableVolumeInfo) self).l;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        arg2 = ((api.android.support.v4.media.session.ParcelableVolumeInfo) self).i;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        return;
    }
}

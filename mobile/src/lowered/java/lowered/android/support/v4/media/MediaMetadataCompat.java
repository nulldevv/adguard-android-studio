package lowered.android.support.v4.media;

/** MediaMetadataCompat.java (android.support.v4.media.MediaMetadataCompat) */
public final class MediaMetadataCompat {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    /** Landroidx/collection/ArrayMap; */
    public static Object j;
    /** [Ljava/lang/String; */
    public static String[] k;
    /** [Ljava/lang/String; */
    public static String[] l;
    /** [Ljava/lang/String; */
    public static String[] m;
    /** Landroid/os/Bundle; */
    public Object e;
    /** Landroid/media/MediaMetadata; */
    public Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i8 = 0;
        o0 = api.androidx.collection.ArrayMap.$allocate();
        ((api.androidx.collection.ArrayMap) o0).$init();
        api.android.support.v4.media.MediaMetadataCompat.j = o0;
        i1 = 1;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = "android.media.metadata.TITLE";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o2, o1);
        o2 = "android.media.metadata.ARTIST";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o2, o1);
        i2 = 0;
        o2 = null;
        o2 = api.java.lang.Integer.valueOf(i2);
        o3 = "android.media.metadata.DURATION";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o3, o2);
        o3 = "android.media.metadata.ALBUM";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o3, o1);
        o3 = "android.media.metadata.AUTHOR";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o3, o1);
        o3 = "android.media.metadata.WRITER";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o3, o1);
        o3 = "android.media.metadata.COMPOSER";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o3, o1);
        o3 = "android.media.metadata.COMPILATION";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o3, o1);
        o3 = "android.media.metadata.DATE";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o3, o1);
        o3 = "android.media.metadata.YEAR";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o3, o2);
        o3 = "android.media.metadata.GENRE";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o3, o1);
        o3 = "android.media.metadata.TRACK_NUMBER";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o3, o2);
        o3 = "android.media.metadata.NUM_TRACKS";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o3, o2);
        o3 = "android.media.metadata.DISC_NUMBER";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o3, o2);
        o3 = "android.media.metadata.ALBUM_ARTIST";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o3, o1);
        i3 = 2;
        o3 = api.java.lang.Integer.valueOf(i3);
        o4 = "android.media.metadata.ART";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o4, o3);
        o5 = "android.media.metadata.ART_URI";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o5, o1);
        o6 = "android.media.metadata.ALBUM_ART";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o6, o3);
        o7 = "android.media.metadata.ALBUM_ART_URI";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o7, o1);
        i8 = 3;
        o8 = api.java.lang.Integer.valueOf(i8);
        o9 = "android.media.metadata.USER_RATING";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o9, o8);
        o9 = "android.media.metadata.RATING";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o9, o8);
        o8 = "android.media.metadata.DISPLAY_TITLE";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o8, o1);
        o8 = "android.media.metadata.DISPLAY_SUBTITLE";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o8, o1);
        o8 = "android.media.metadata.DISPLAY_DESCRIPTION";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o8, o1);
        o8 = "android.media.metadata.DISPLAY_ICON";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o8, o3);
        o3 = "android.media.metadata.DISPLAY_ICON_URI";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o3, o1);
        o9 = "android.media.metadata.MEDIA_ID";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o9, o1);
        o9 = "android.media.metadata.BT_FOLDER_TYPE";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o9, o2);
        o9 = "android.media.metadata.MEDIA_URI";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o9, o1);
        o1 = "android.media.metadata.ADVERTISEMENT";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o1, o2);
        o1 = "android.media.metadata.DOWNLOAD_STATUS";
        ((api.androidx.collection.SimpleArrayMap) o0).put(o1, o2);
        o14 = "android.media.metadata.AUTHOR";
        o15 = "android.media.metadata.COMPOSER";
        o9 = "android.media.metadata.TITLE";
        o10 = "android.media.metadata.ARTIST";
        o11 = "android.media.metadata.ALBUM";
        o12 = "android.media.metadata.ALBUM_ARTIST";
        o13 = "android.media.metadata.WRITER";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15};
        api.android.support.v4.media.MediaMetadataCompat.k = o0;
        o0 = new api.java.lang.String[] {(api.java.lang.String) o8, (api.java.lang.String) o4, (api.java.lang.String) o6};
        api.android.support.v4.media.MediaMetadataCompat.l = o0;
        o0 = new api.java.lang.String[] {(api.java.lang.String) o3, (api.java.lang.String) o5, (api.java.lang.String) o7};
        api.android.support.v4.media.MediaMetadataCompat.m = o0;
        o0 = api.android.support.v4.media.MediaMetadataCompat$a.$allocate();
        ((api.android.support.v4.media.MediaMetadataCompat$a) o0).$init();
        api.android.support.v4.media.MediaMetadataCompat.CREATOR = o0;
        return;
    }

    /** <init>(Landroid/os/Bundle;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init(arg1);
        ((api.android.support.v4.media.MediaMetadataCompat) self).e = o0;
        api.android.support.v4.media.session.MediaSessionCompat.b(o0);
        return;
    }

    /** <init>(Landroid/os/Parcel;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.support.v4.media.session.MediaSessionCompat.class;
        o0 = ((api.java.lang.Class) o0).getClassLoader();
        arg1 = ((api.android.os.Parcel) arg1).readBundle(o0);
        ((api.android.support.v4.media.MediaMetadataCompat) self).e = arg1;
        return;
    }

    /** b(Ljava/lang/Object;)Landroid/support/v4/media/MediaMetadataCompat; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.android.os.Parcel.obtain();
                    arg1 = bridge.Runtime.cast(arg1, api.android.media.MediaMetadata.class);
                    i1 = 0;
                    o1 = null;
                    ((api.android.media.MediaMetadata) arg1).writeToParcel(o0, i1);
                    ((api.android.os.Parcel) o0).setDataPosition(i1);
                    o1 = api.android.support.v4.media.MediaMetadataCompat.CREATOR;
                    o1 = ((api.android.os.Parcelable$Creator) o1).createFromParcel(o0);
                    o1 = bridge.Runtime.cast(o1, api.android.support.v4.media.MediaMetadataCompat.class);
                    ((api.android.os.Parcel) o0).recycle();
                    ((api.android.support.v4.media.MediaMetadataCompat) o1).i = arg1;
                    return o1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** a(Ljava/lang/String;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.android.support.v4.media.MediaMetadataCompat) self).e;
        iA1 = ((api.android.os.BaseBundle) o0).containsKey(arg1);
        return iA1;
    }

    /** d(Ljava/lang/String;)J */
    public static long d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        long l0 = 0L, l1 = 0L;
        o0 = ((api.android.support.v4.media.MediaMetadataCompat) self).e;
        l1 = 0L;
        l0 = ((api.android.os.BaseBundle) o0).getLong(arg1, l1);
        return l0;
    }

    /** describeContents()I */
    public static int describeContents(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** e()Ljava/lang/Object; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.MediaMetadataCompat) self).i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.os.Parcel.obtain();
                    i1 = 0;
                    o1 = null;
                    ((api.android.support.v4.media.MediaMetadataCompat) self).writeToParcel(o0, i1);
                    ((api.android.os.Parcel) o0).setDataPosition(i1);
                    o1 = api.android.media.MediaMetadata.CREATOR;
                    o1 = ((api.android.os.Parcelable$Creator) o1).createFromParcel(o0);
                    o1 = bridge.Runtime.cast(o1, api.android.media.MediaMetadata.class);
                    ((api.android.support.v4.media.MediaMetadataCompat) self).i = o1;
                    ((api.android.os.Parcel) o0).recycle();
                case 2:
                    o0 = ((api.android.support.v4.media.MediaMetadataCompat) self).i;
                    return o0;
            }
        }
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        oA2 = ((api.android.support.v4.media.MediaMetadataCompat) self).e;
        ((api.android.os.Parcel) arg1).writeBundle(oA2);
        return;
    }
}

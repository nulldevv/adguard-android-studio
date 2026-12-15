package lowered.android.support.v4.media;

/** MediaBrowserCompat.java (android.support.v4.media.MediaBrowserCompat$MediaItem) */
public final class MediaBrowserCompat$MediaItem {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    public int e;
    /** Landroid/support/v4/media/MediaDescriptionCompat; */
    public Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.support.v4.media.MediaBrowserCompat$MediaItem$a.$allocate();
        ((api.android.support.v4.media.MediaBrowserCompat$MediaItem$a) o0).$init();
        api.android.support.v4.media.MediaBrowserCompat$MediaItem.CREATOR = o0;
        return;
    }

    /** <init>(Landroid/os/Parcel;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = ((api.android.os.Parcel) arg1).readInt();
        ((api.android.support.v4.media.MediaBrowserCompat$MediaItem) self).e = i0;
        o0 = api.android.support.v4.media.MediaDescriptionCompat.CREATOR;
        arg1 = ((api.android.os.Parcelable$Creator) o0).createFromParcel(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.support.v4.media.MediaDescriptionCompat.class);
        ((api.android.support.v4.media.MediaBrowserCompat$MediaItem) self).i = arg1;
        return;
    }

    /** <init>(Landroid/support/v4/media/MediaDescriptionCompat;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.android.support.v4.media.MediaDescriptionCompat) arg1).c();
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.android.support.v4.media.MediaBrowserCompat$MediaItem) self).e = arg2;
                    ((api.android.support.v4.media.MediaBrowserCompat$MediaItem) self).i = arg1;
                    return;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "description must have a non-empty media id";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "description cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(Ljava/lang/Object;)Landroid/support/v4/media/MediaBrowserCompat$MediaItem; */
    public static Object a(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.media.browse.MediaBrowser$MediaItem.class);
                    i0 = ((api.android.media.browse.MediaBrowser$MediaItem) arg1).getFlags();
                    arg1 = ((api.android.media.browse.MediaBrowser$MediaItem) arg1).getDescription();
                    arg1 = api.android.support.v4.media.MediaDescriptionCompat.a(arg1);
                    o1 = api.android.support.v4.media.MediaBrowserCompat$MediaItem.$allocate();
                    ((api.android.support.v4.media.MediaBrowserCompat$MediaItem) o1).$init(arg1, i0);
                    return o1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** b(Ljava/util/List;)Ljava/util/List; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.List) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = api.android.support.v4.media.MediaBrowserCompat$MediaItem.a(o1);
                    ((api.java.util.List) o0).add(o1);
                    block = 2; continue;
                case 4:
                    return o0;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** describeContents()I */
    public static int describeContents(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        o1 = "MediaItem{";
        ((api.java.lang.StringBuilder) o0).$init$2(o1);
        o1 = "mFlags=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.android.support.v4.media.MediaBrowserCompat$MediaItem) self).e;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", mDescription=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.android.support.v4.media.MediaBrowserCompat$MediaItem) self).i;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 125;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.android.support.v4.media.MediaBrowserCompat$MediaItem) self).e;
        ((api.android.os.Parcel) arg1).writeInt(i0);
        o0 = ((api.android.support.v4.media.MediaBrowserCompat$MediaItem) self).i;
        ((api.android.support.v4.media.MediaDescriptionCompat) o0).writeToParcel(arg1, arg2);
        return;
    }
}

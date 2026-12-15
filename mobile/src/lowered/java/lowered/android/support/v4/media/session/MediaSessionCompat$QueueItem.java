package lowered.android.support.v4.media.session;

/** MediaSessionCompat.java (android.support.v4.media.session.MediaSessionCompat$QueueItem) */
public final class MediaSessionCompat$QueueItem {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    /** Landroid/support/v4/media/MediaDescriptionCompat; */
    public Object e;
    public long i;
    /** Landroid/media/session/MediaSession$QueueItem; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.support.v4.media.session.MediaSessionCompat$QueueItem$a.$allocate();
        ((api.android.support.v4.media.session.MediaSessionCompat$QueueItem$a) o0).$init();
        api.android.support.v4.media.session.MediaSessionCompat$QueueItem.CREATOR = o0;
        return;
    }

    /** <init>(Landroid/media/session/MediaSession$QueueItem;Landroid/support/v4/media/MediaDescriptionCompat;J)V */
    public static void initialize(Object self, Object arg1, Object arg2, long arg3) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    l0 = -1L;
                    i0 = Long.compare(arg3, l0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.android.support.v4.media.session.MediaSessionCompat$QueueItem) self).e = arg2;
                    ((api.android.support.v4.media.session.MediaSessionCompat$QueueItem) self).i = arg3;
                    ((api.android.support.v4.media.session.MediaSessionCompat$QueueItem) self).j = arg1;
                    return;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Id cannot be QueueItem.UNKNOWN_ID";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Description cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** <init>(Landroid/os/Parcel;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.support.v4.media.MediaDescriptionCompat.CREATOR;
        o0 = ((api.android.os.Parcelable$Creator) o0).createFromParcel(arg1);
        o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.MediaDescriptionCompat.class);
        ((api.android.support.v4.media.session.MediaSessionCompat$QueueItem) self).e = o0;
        l0 = ((api.android.os.Parcel) arg1).readLong();
        ((api.android.support.v4.media.session.MediaSessionCompat$QueueItem) self).i = l0;
        return;
    }

    /** a(Ljava/lang/Object;)Landroid/support/v4/media/session/MediaSessionCompat$QueueItem; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int iA0 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.media.session.MediaSession$QueueItem.class);
                    o0 = ((api.android.media.session.MediaSession$QueueItem) arg1).getDescription();
                    o0 = api.android.support.v4.media.MediaDescriptionCompat.a(o0);
                    l1 = ((api.android.media.session.MediaSession$QueueItem) arg1).getQueueId();
                    o3 = api.android.support.v4.media.session.MediaSessionCompat$QueueItem.$allocate();
                    ((api.android.support.v4.media.session.MediaSessionCompat$QueueItem) o3).$init(arg1, o0, l1);
                    return o3;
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
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = api.android.support.v4.media.session.MediaSessionCompat$QueueItem.a(o1);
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

    /** d()Landroid/support/v4/media/MediaDescriptionCompat; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat$QueueItem) self).e;
        return o0;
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
        long l1 = 0L;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "MediaSession.QueueItem {Description=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.android.support.v4.media.session.MediaSessionCompat$QueueItem) self).e;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", Id=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.android.support.v4.media.session.MediaSessionCompat$QueueItem) self).i;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = " }";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat$QueueItem) self).e;
        ((api.android.support.v4.media.MediaDescriptionCompat) o0).writeToParcel(arg1, arg2);
        l0 = ((api.android.support.v4.media.session.MediaSessionCompat$QueueItem) self).i;
        ((api.android.os.Parcel) arg1).writeLong(l0);
        return;
    }
}

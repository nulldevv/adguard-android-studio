package lowered.androidx.media;

/** MediaBrowserServiceCompat.java (androidx.media.MediaBrowserServiceCompat$ResultWrapper) */
public final class MediaBrowserServiceCompat$ResultWrapper {
    /** Landroid/service/media/MediaBrowserService$Result; */
    public Object mResultFwk;

    /** <init>(Landroid/service/media/MediaBrowserService$Result;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.media.MediaBrowserServiceCompat$ResultWrapper) self).mResultFwk = arg1;
        return;
    }

    /** detach()V */
    public static void detach(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.media.MediaBrowserServiceCompat$ResultWrapper) self).mResultFwk;
        ((api.android.service.media.MediaBrowserService$Result) o0).detach();
        return;
    }

    /** parcelListToItemList(Ljava/util/List;)Ljava/util/List; */
    public static Object parcelListToItemList(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.android.os.Parcel.class);
                    i2 = 0;
                    o2 = null;
                    ((api.android.os.Parcel) o1).setDataPosition(i2);
                    o2 = api.android.media.browse.MediaBrowser$MediaItem.CREATOR;
                    o2 = ((api.android.os.Parcelable$Creator) o2).createFromParcel(o1);
                    o2 = bridge.Runtime.cast(o2, api.android.media.browse.MediaBrowser$MediaItem.class);
                    ((api.java.util.List) o0).add(o2);
                    ((api.android.os.Parcel) o1).recycle();
                    block = 3; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** sendResult(Ljava/lang/Object;)V */
    public static void sendResult(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$ResultWrapper) self).mResultFwk;
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    arg1 = ((api.androidx.media.MediaBrowserServiceCompat$ResultWrapper) self).parcelListToItemList(arg1);
                    ((api.android.service.media.MediaBrowserService$Result) o0).sendResult(arg1);
                    block = 5; continue;
                case 2:
                    i0 = (arg1 instanceof api.android.os.Parcel ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.android.os.Parcel.class);
                    i0 = 0;
                    o0 = null;
                    ((api.android.os.Parcel) arg1).setDataPosition(i0);
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$ResultWrapper) self).mResultFwk;
                    o1 = api.android.media.browse.MediaBrowser$MediaItem.CREATOR;
                    o1 = ((api.android.os.Parcelable$Creator) o1).createFromParcel(arg1);
                    ((api.android.service.media.MediaBrowserService$Result) o0).sendResult(o1);
                    ((api.android.os.Parcel) arg1).recycle();
                    block = 5; continue;
                case 4:
                    arg1 = ((api.androidx.media.MediaBrowserServiceCompat$ResultWrapper) self).mResultFwk;
                    i0 = 0;
                    o0 = null;
                    ((api.android.service.media.MediaBrowserService$Result) arg1).sendResult(o0);
                case 5:
                    return;
            }
        }
    }
}

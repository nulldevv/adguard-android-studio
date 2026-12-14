package lowered.androidx.media;

/** androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$3 */
public final class MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$3 {
    /** Landroidx/media/MediaBrowserServiceCompat$MediaBrowserServiceImplApi21; */
    public Object this$1;
    /** Landroid/os/Bundle; */
    public Object val$options;
    public String val$parentId;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat$MediaBrowserServiceImplApi21;Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$3) self).this$1 = arg1;
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$3) self).val$parentId = arg2;
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$3) self).val$options = arg3;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$3) self).this$1;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) o0).this$0;
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat) o0).mConnections;
                    o0 = ((api.androidx.collection.ArrayMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.os.IBinder.class);
                    o2 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$3) self).this$1;
                    o2 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) o2).this$0;
                    o2 = ((api.androidx.media.MediaBrowserServiceCompat) o2).mConnections;
                    o1 = ((api.androidx.collection.SimpleArrayMap) o2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord.class);
                    o2 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$3) self).this$1;
                    o3 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$3) self).val$parentId;
                    o4 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$3) self).val$options;
                    ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21) o2).notifyChildrenChangedForCompatOnHandler(o1, o3, o4);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}

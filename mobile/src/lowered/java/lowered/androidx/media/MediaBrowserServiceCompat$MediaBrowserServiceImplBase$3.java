package lowered.androidx.media;

/** androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$3 */
public final class MediaBrowserServiceCompat$MediaBrowserServiceImplBase$3 {
    /** Landroidx/media/MediaBrowserServiceCompat$MediaBrowserServiceImplBase; */
    public Object this$1;
    /** Landroid/os/Bundle; */
    public Object val$options;
    public String val$parentId;
    /** Landroidx/media/MediaSessionManager$RemoteUserInfo; */
    public Object val$remoteUserInfo;

    /** <init>(Landroidx/media/MediaBrowserServiceCompat$MediaBrowserServiceImplBase;Landroidx/media/MediaSessionManager$RemoteUserInfo;Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$3) self).this$1 = arg1;
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$3) self).val$remoteUserInfo = arg2;
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$3) self).val$parentId = arg3;
        ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$3) self).val$options = arg4;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$3) self).this$1;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase) o1).this$0;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat) o1).mConnections;
                    i1 = ((api.androidx.collection.SimpleArrayMap) o1).size();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$3) self).this$1;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase) o1).this$0;
                    o1 = ((api.androidx.media.MediaBrowserServiceCompat) o1).mConnections;
                    o1 = ((api.androidx.collection.SimpleArrayMap) o1).valueAt(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord.class);
                    o2 = ((api.androidx.media.MediaBrowserServiceCompat$ConnectionRecord) o1).browserInfo;
                    o3 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$3) self).val$remoteUserInfo;
                    i2 = ((api.androidx.media.MediaSessionManager$RemoteUserInfo) o2).$equals(o3);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$3) self).this$1;
                    o2 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$3) self).val$parentId;
                    o3 = ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$3) self).val$options;
                    ((api.androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase) o0).notifyChildrenChangedOnHandler(o1, o2, o3);
                    block = 5; continue;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }
}

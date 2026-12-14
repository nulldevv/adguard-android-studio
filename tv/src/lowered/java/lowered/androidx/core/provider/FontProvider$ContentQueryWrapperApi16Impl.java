package lowered.androidx.core.provider;

/** androidx.core.provider.FontProvider$ContentQueryWrapperApi16Impl */
public final class FontProvider$ContentQueryWrapperApi16Impl {
    /** Landroid/content/ContentProviderClient; */
    public Object mClient;

    /** <init>(Landroid/content/Context;Landroid/net/Uri;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        arg1 = ((api.android.content.Context) arg1).getContentResolver();
        arg1 = ((api.android.content.ContentResolver) arg1).acquireUnstableContentProviderClient(arg2);
        ((api.androidx.core.provider.FontProvider$ContentQueryWrapperApi16Impl) self).mClient = arg1;
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.provider.FontProvider$ContentQueryWrapperApi16Impl) self).mClient;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.content.ContentProviderClient) o0).release();
                case 2:
                    return;
            }
        }
    }

    /** query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor; */
    public static Object query(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.provider.FontProvider$ContentQueryWrapperApi16Impl) self).mClient;
                    i7 = 0;
                    o7 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o7;
                case 2:
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                case 3:
                    try {
                        arg1 = ((api.android.content.ContentProviderClient) o0).query(o1, o2, o3, o4, o5, o6);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    arg1 = caughtError;
                    arg2 = "FontsProvider";
                    arg3 = "Unable to query the content provider";
                    api.io.sentry.android.core.w0.g(arg2, arg3, arg1);
                    return o7;
            }
        }
    }
}

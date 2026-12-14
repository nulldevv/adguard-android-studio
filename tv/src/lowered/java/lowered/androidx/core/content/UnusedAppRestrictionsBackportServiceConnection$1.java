package lowered.androidx.core.content;

/** androidx.core.content.UnusedAppRestrictionsBackportServiceConnection$1 */
public final class UnusedAppRestrictionsBackportServiceConnection$1 {
    /** Landroidx/core/content/UnusedAppRestrictionsBackportServiceConnection; */
    public Object this$0;

    /** <init>(Landroidx/core/content/UnusedAppRestrictionsBackportServiceConnection;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection$1) self).this$0 = arg1;
        ((api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub) self).$init();
        return;
    }

    /** onIsPermissionRevocationEnabledForAppResult(ZZ)V */
    public static void onIsPermissionRevocationEnabledForAppResult(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection$1) self).this$0;
                    oA1 = ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) oA1).mResultFuture;
                    arg2 = 3;
                    oA2 = api.java.lang.Integer.valueOf(arg2);
                    ((api.androidx.concurrent.futures.ResolvableFuture) oA1).set(oA2);
                    block = 5; continue;
                case 3:
                    oA1 = ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection$1) self).this$0;
                    oA1 = ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) oA1).mResultFuture;
                    arg2 = 2;
                    oA2 = api.java.lang.Integer.valueOf(arg2);
                    ((api.androidx.concurrent.futures.ResolvableFuture) oA1).set(oA2);
                    block = 5; continue;
                case 4:
                    oA1 = ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection$1) self).this$0;
                    oA1 = ((api.androidx.core.content.UnusedAppRestrictionsBackportServiceConnection) oA1).mResultFuture;
                    arg2 = 0;
                    oA2 = null;
                    oA2 = api.java.lang.Integer.valueOf(arg2);
                    ((api.androidx.concurrent.futures.ResolvableFuture) oA1).set(oA2);
                    oA1 = "PackageManagerCompat";
                    oA2 = "Unable to retrieve the permission revocation setting from the backport";
                    api.io.sentry.android.core.w0.d(oA1, oA2);
                case 5:
                    return;
            }
        }
    }
}

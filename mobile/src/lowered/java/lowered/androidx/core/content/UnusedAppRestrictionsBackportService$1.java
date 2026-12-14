package lowered.androidx.core.content;

/** androidx.core.content.UnusedAppRestrictionsBackportService$1 */
public final class UnusedAppRestrictionsBackportService$1 {
    /** Landroidx/core/content/UnusedAppRestrictionsBackportService; */
    public Object this$0;

    /** <init>(Landroidx/core/content/UnusedAppRestrictionsBackportService;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.content.UnusedAppRestrictionsBackportService$1) self).this$0 = arg1;
        ((api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub) self).$init();
        return;
    }

    /** isPermissionRevocationEnabledForApp(Landroidx/core/app/unusedapprestrictions/IUnusedAppRestrictionsBackportCallback;)V */
    public static void isPermissionRevocationEnabledForApp(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.androidx.core.content.UnusedAppRestrictionsBackportCallback.$allocate();
                    ((api.androidx.core.content.UnusedAppRestrictionsBackportCallback) o0).$init(arg1);
                    arg1 = ((api.androidx.core.content.UnusedAppRestrictionsBackportService$1) self).this$0;
                    ((api.androidx.core.content.UnusedAppRestrictionsBackportService) arg1).isPermissionRevocationEnabled(o0);
                    return;
            }
        }
    }
}

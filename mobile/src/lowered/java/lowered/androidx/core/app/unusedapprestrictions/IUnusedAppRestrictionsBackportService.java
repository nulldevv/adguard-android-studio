package lowered.androidx.core.app.unusedapprestrictions;

/** androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService */
public abstract class IUnusedAppRestrictionsBackportService {
    public static String DESCRIPTOR;

    /** isPermissionRevocationEnabledForApp(Landroidx/core/app/unusedapprestrictions/IUnusedAppRestrictionsBackportCallback;)V */
    public abstract void isPermissionRevocationEnabledForApp(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        i0 = 36;
        i1 = 46;
        o2 = "androidx$core$app$unusedapprestrictions$IUnusedAppRestrictionsBackportService";
        o0 = ((api.java.lang.String) o2).replace(i0, i1);
        api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService.DESCRIPTOR = o0;
        return;
    }
}

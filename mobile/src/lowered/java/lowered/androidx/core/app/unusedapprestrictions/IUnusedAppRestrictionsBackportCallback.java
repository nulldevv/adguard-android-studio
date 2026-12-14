package lowered.androidx.core.app.unusedapprestrictions;

/** androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback */
public abstract class IUnusedAppRestrictionsBackportCallback {
    public static String DESCRIPTOR;

    /** onIsPermissionRevocationEnabledForAppResult(ZZ)V */
    public abstract void onIsPermissionRevocationEnabledForAppResult(boolean arg1, boolean arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        i0 = 36;
        i1 = 46;
        o2 = "androidx$core$app$unusedapprestrictions$IUnusedAppRestrictionsBackportCallback";
        o0 = ((api.java.lang.String) o2).replace(i0, i1);
        api.androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback.DESCRIPTOR = o0;
        return;
    }
}

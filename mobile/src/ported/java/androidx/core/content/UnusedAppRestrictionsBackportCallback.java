package androidx.core.content;

/** UnusedAppRestrictionsBackportCallback.java */
public class UnusedAppRestrictionsBackportCallback {
    private androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback mCallback;

    public UnusedAppRestrictionsBackportCallback(androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback iUnusedAppRestrictionsBackportCallback) {
        this.mCallback = iUnusedAppRestrictionsBackportCallback;
    }

    public void onResult(boolean flag, boolean flag2) {
        androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback iUnusedAppRestrictionsBackportCallback = this.mCallback;
        iUnusedAppRestrictionsBackportCallback.onIsPermissionRevocationEnabledForAppResult(flag, flag2);
    }
}

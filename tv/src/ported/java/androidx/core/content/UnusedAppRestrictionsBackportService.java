package androidx.core.content;

/** UnusedAppRestrictionsBackportService.java */
public abstract class UnusedAppRestrictionsBackportService extends android.app.Service {
    public static final String ACTION_UNUSED_APP_RESTRICTIONS_BACKPORT_CONNECTION = "android.support.unusedapprestrictions.action.CustomUnusedAppRestrictionsBackportService";
    private androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub mBinder;

    public UnusedAppRestrictionsBackportService() {
        super();
        androidx.core.content.UnusedAppRestrictionsBackportService$1 item = new androidx.core.content.UnusedAppRestrictionsBackportService$1(this);
        this.mBinder = item;
    }

    public abstract void isPermissionRevocationEnabled(androidx.core.content.UnusedAppRestrictionsBackportCallback unusedAppRestrictionsBackportCallback);

    public android.os.IBinder onBind(android.content.Intent intent) {
        androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub stub = this.mBinder;
        return stub;
    }
}

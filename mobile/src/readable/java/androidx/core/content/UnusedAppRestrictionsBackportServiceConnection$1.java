package androidx.core.content;

import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub;
import io.sentry.android.core.w0;

/** UnusedAppRestrictionsBackportServiceConnection.java */
class UnusedAppRestrictionsBackportServiceConnection$1 extends IUnusedAppRestrictionsBackportCallback$Stub {
    final UnusedAppRestrictionsBackportServiceConnection this$0;

    public UnusedAppRestrictionsBackportServiceConnection$1(UnusedAppRestrictionsBackportServiceConnection this$0) {
        this.this$0 = this$0;
    }

    public void onIsPermissionRevocationEnabledForAppResult(boolean flag, boolean flag2) {
        if (flag) {
            if (flag2) {
                this.this$0.mResultFuture.set(3);
            } else {
                this.this$0.mResultFuture.set(2);
            }
        } else {
            this.this$0.mResultFuture.set(0);
            w0.d("PackageManagerCompat", "Unable to retrieve the permission revocation setting from the backport");
        }
    }
}

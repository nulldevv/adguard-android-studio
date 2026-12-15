package androidx.core.content;

import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback;
import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub;

/** UnusedAppRestrictionsBackportService.java */
class UnusedAppRestrictionsBackportService$1 extends IUnusedAppRestrictionsBackportService$Stub {
    final UnusedAppRestrictionsBackportService this$0;

    public UnusedAppRestrictionsBackportService$1(UnusedAppRestrictionsBackportService this$0) {
        this.this$0 = this$0;
    }

    public void isPermissionRevocationEnabledForApp(IUnusedAppRestrictionsBackportCallback iUnusedAppRestrictionsBackportCallback) {
        if (iUnusedAppRestrictionsBackportCallback != null) {
            UnusedAppRestrictionsBackportCallback unusedAppRestrictionsBackportCallback = new UnusedAppRestrictionsBackportCallback(iUnusedAppRestrictionsBackportCallback);
            this.this$0.isPermissionRevocationEnabled(unusedAppRestrictionsBackportCallback);
        }
    }
}

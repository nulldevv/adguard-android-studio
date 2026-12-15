package androidx.core.app.unusedapprestrictions;

import android.os.IInterface;

public interface IUnusedAppRestrictionsBackportService extends IInterface {
    String DESCRIPTOR = "androidx$core$app$unusedapprestrictions$IUnusedAppRestrictionsBackportService".replace('$', '.');

    void isPermissionRevocationEnabledForApp(IUnusedAppRestrictionsBackportCallback iUnusedAppRestrictionsBackportCallback);
}

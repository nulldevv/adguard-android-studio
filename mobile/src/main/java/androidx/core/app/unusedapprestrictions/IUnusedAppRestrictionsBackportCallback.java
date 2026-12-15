package androidx.core.app.unusedapprestrictions;

import android.os.IInterface;

public interface IUnusedAppRestrictionsBackportCallback extends IInterface {
    String DESCRIPTOR = "androidx$core$app$unusedapprestrictions$IUnusedAppRestrictionsBackportCallback".replace('$', '.');

    void onIsPermissionRevocationEnabledForAppResult(boolean flag, boolean flag2);
}

package androidx.appcompat.app;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import androidx.appcompat.app.AppLocalesMetadataHolderService$Api24Impl;

public final class AppLocalesMetadataHolderService extends Service {
    public static ServiceInfo getServiceInfo(Context context) throws android.content.pm.PackageManager.NameNotFoundException {
        int disabledComponentFlag = AppLocalesMetadataHolderService$Api24Impl.getDisabledComponentFlag();
        return context.getPackageManager().getServiceInfo(new ComponentName(context, AppLocalesMetadataHolderService.class), disabledComponentFlag | 128);
    }

    public IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }
}

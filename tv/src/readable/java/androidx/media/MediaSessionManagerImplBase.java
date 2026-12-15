package androidx.media;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.provider.Settings.Secure;
import android.util.Log;
import androidx.media.MediaSessionManager$MediaSessionManagerImpl;
import androidx.media.MediaSessionManager$RemoteUserInfoImpl;

class MediaSessionManagerImplBase implements MediaSessionManager$MediaSessionManagerImpl {
    private static final boolean DEBUG = MediaSessionManager.DEBUG;
    private static final String ENABLED_NOTIFICATION_LISTENERS = "enabled_notification_listeners";
    private static final String PERMISSION_MEDIA_CONTENT_CONTROL = "android.permission.MEDIA_CONTENT_CONTROL";
    private static final String PERMISSION_STATUS_BAR_SERVICE = "android.permission.STATUS_BAR_SERVICE";
    private static final String TAG = "MediaSessionManager";
    ContentResolver mContentResolver;
    Context mContext;

    public MediaSessionManagerImplBase(Context mContext) {
        this.mContext = mContext;
        this.mContentResolver = mContext.getContentResolver();
    }

    private boolean isPermissionGranted(MediaSessionManager$RemoteUserInfoImpl remoteUserInfoImpl, String text) {
        int pid = remoteUserInfoImpl.getPid();
        boolean flag = false;
        boolean flag2 = false;
        if (pid < 0) {
            if (this.mContext.getPackageManager().checkPermission(text, remoteUserInfoImpl.getPackageName()) == 0) {
                flag2 = true;
            }

            return flag2;
        } else {
            flag2 = flag;
            if (this.mContext.checkPermission(text, remoteUserInfoImpl.getPid(), remoteUserInfoImpl.getUid()) == 0) {
                flag2 = true;
            }

            return flag2;
        }
    }

    public Context getContext() {
        return this.mContext;
    }

    public boolean isEnabledNotificationListener(MediaSessionManager$RemoteUserInfoImpl remoteUserInfoImpl) {
        String string = Secure.getString(this.mContentResolver, "enabled_notification_listeners");
        if (string != null) {
            String[] strings = string.split(":");

            for (int index = 0; index < strings.length; index++) {
                ComponentName componentName = ComponentName.unflattenFromString(strings[index]);
                if (componentName != null && componentName.getPackageName().equals(remoteUserInfoImpl.getPackageName())) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean isTrustedForMediaControl(MediaSessionManager$RemoteUserInfoImpl remoteUserInfoImpl) {
        boolean flag = false;

        ApplicationInfo packageManager;
        try {
            packageManager = this.mContext.getPackageManager().getApplicationInfo(remoteUserInfoImpl.getPackageName(), 0);
        } catch (NameNotFoundException nameNotFoundException) {
            if (DEBUG) {
                StringBuilder builder = new StringBuilder();
                builder.append("Package ");
                builder.append(remoteUserInfoImpl.getPackageName());
                builder.append(" doesn't exist");
                Log.d("MediaSessionManager", builder.toString());
            }

            return false;
        }

        if (packageManager == null) {
            return false;
        } else {
            if (this.isPermissionGranted(remoteUserInfoImpl, "android.permission.STATUS_BAR_SERVICE")
                || this.isPermissionGranted(remoteUserInfoImpl, "android.permission.MEDIA_CONTENT_CONTROL")
                || remoteUserInfoImpl.getUid() == 1000
                || this.isEnabledNotificationListener(remoteUserInfoImpl)) {
                flag = true;
            }

            return flag;
        }
    }
}

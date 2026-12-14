package androidx.media.session;

/** MediaButtonReceiver.java */
public class MediaButtonReceiver extends android.content.BroadcastReceiver {
    private static final String TAG = "MediaButtonReceiver";

    public MediaButtonReceiver() {
        super();
    }

    public static android.app.PendingIntent buildMediaButtonPendingIntent(android.content.Context context, long value) {
        android.content.ComponentName componentName = androidx.media.session.MediaButtonReceiver.getMediaButtonReceiverComponent(context);
        if (componentName != null) {
            return androidx.media.session.MediaButtonReceiver.buildMediaButtonPendingIntent(context, componentName, value);
        }
        io.sentry.android.core.w0.f("MediaButtonReceiver", "A unique media button receiver could not be found in the given context, so couldn\'t build a pending intent.");
        return null;
    }

    public static android.app.PendingIntent buildMediaButtonPendingIntent(android.content.Context context, android.content.ComponentName componentName, long value) {
        if (componentName != null) {
            int value2 = android.support.v4.media.session.PlaybackStateCompat.i(value);
            if (value2 != 0) {
                android.content.Intent intent = new android.content.Intent("android.intent.action.MEDIA_BUTTON");
                intent.setComponent(componentName);
                android.view.KeyEvent keyEvent = new android.view.KeyEvent(0, value2);
                intent.putExtra("android.intent.extra.KEY_EVENT", (android.os.Parcelable) keyEvent);
                return android.app.PendingIntent.getBroadcast(context, value2, intent, 0);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot build a media button pending intent with the given action: ");
            stringBuilder.append(value);
            String text = stringBuilder.toString();
            io.sentry.android.core.w0.f("MediaButtonReceiver", text);
            return null;
        }
        io.sentry.android.core.w0.f("MediaButtonReceiver", "The component name of media button receiver should be provided.");
        return null;
    }

    public static android.content.ComponentName getMediaButtonReceiverComponent(android.content.Context context) {
        android.content.Intent intent = new android.content.Intent("android.intent.action.MEDIA_BUTTON");
        String text = context.getPackageName();
        intent.setPackage(text);
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        java.util.List list = packageManager.queryBroadcastReceivers(intent, 0);
        int value = list.size();
        if (value != 1) {
            int value2 = list.size();
            if (value2 <= 1) {
                return null;
            }
            io.sentry.android.core.w0.f("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            return null;
        }
        Object object = list.get(0);
        android.content.pm.ResolveInfo resolveInfo = (android.content.pm.ResolveInfo) object;
        android.content.pm.ActivityInfo activityInfo = resolveInfo.activityInfo;
        String text2 = activityInfo.packageName;
        String text3 = activityInfo.name;
        return new android.content.ComponentName(text2, text3);
    }

    private static android.content.ComponentName getServiceComponentByAction(android.content.Context context, String text) {
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        android.content.Intent intent = new android.content.Intent(text);
        String text2 = context.getPackageName();
        intent.setPackage(text2);
        java.util.List list = packageManager.queryIntentServices(intent, 0);
        int value = list.size();
        if (value != 1) {
            boolean flag = list.isEmpty();
            if (!flag) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Expected 1 service that handles ");
                stringBuilder.append(text);
                stringBuilder.append(", found ");
                int value2 = list.size();
                stringBuilder.append(value2);
                String text3 = stringBuilder.toString();
                IllegalStateException illegalStateException = new IllegalStateException(text3);
                throw illegalStateException;
            }
            return null;
        }
        Object object = list.get(0);
        android.content.pm.ResolveInfo resolveInfo = (android.content.pm.ResolveInfo) object;
        android.content.pm.ServiceInfo serviceInfo = resolveInfo.serviceInfo;
        String text4 = serviceInfo.packageName;
        String text5 = serviceInfo.name;
        return new android.content.ComponentName(text4, text5);
    }

    public static android.view.KeyEvent handleIntent(android.support.v4.media.session.MediaSessionCompat mediaSessionCompat, android.content.Intent intent) {
        if (mediaSessionCompat == null) {
            return null;
        }
        if (intent == null) {
            return null;
        }
        String text = intent.getAction();
        boolean flag = "android.intent.action.MEDIA_BUTTON".equals((Object) text);
        if (!flag) {
            return null;
        }
        boolean flag2 = intent.hasExtra("android.intent.extra.KEY_EVENT");
        if (flag2) {
            android.os.Parcelable parcelable = intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
            android.view.KeyEvent keyEvent = (android.view.KeyEvent) parcelable;
            android.support.v4.media.session.MediaControllerCompat mediaControllerCompat = mediaSessionCompat.c();
            mediaControllerCompat.a(keyEvent);
            return keyEvent;
        }
        return null;
    }

    private static void startForegroundService(android.content.Context context, android.content.Intent intent) {
        context.startForegroundService(intent);
    }

    public void onReceive(android.content.Context context, android.content.Intent intent) {
        if (intent == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ignore unsupported intent: ");
            stringBuilder.append((Object) intent);
            String text = stringBuilder.toString();
            android.util.Log.d("MediaButtonReceiver", text);
            return;
        }
        String text2 = intent.getAction();
        boolean flag = "android.intent.action.MEDIA_BUTTON".equals((Object) text2);
        if (!flag) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Ignore unsupported intent: ");
            stringBuilder2.append((Object) intent);
            String text3 = stringBuilder2.toString();
            android.util.Log.d("MediaButtonReceiver", text3);
            return;
        }
        boolean flag2 = intent.hasExtra("android.intent.extra.KEY_EVENT");
        if (flag2) {
            android.content.ComponentName componentName = androidx.media.session.MediaButtonReceiver.getServiceComponentByAction(context, "android.intent.action.MEDIA_BUTTON");
            if (componentName == null) {
                android.content.ComponentName componentName2 = androidx.media.session.MediaButtonReceiver.getServiceComponentByAction(context, "android.media.browse.MediaBrowserService");
                if (componentName2 == null) {
                    IllegalStateException illegalStateException = new IllegalStateException("Could not find any Service that handles android.intent.action.MEDIA_BUTTON or implements a media browser service.");
                    throw illegalStateException;
                }
                android.content.BroadcastReceiver.PendingResult pendingResult = this.goAsync();
                android.content.Context context2 = context.getApplicationContext();
                androidx.media.session.MediaButtonReceiver$MediaButtonConnectionCallback mediaButtonConnectionCallback = new androidx.media.session.MediaButtonReceiver$MediaButtonConnectionCallback(context2, intent, pendingResult);
                android.support.v4.media.MediaBrowserCompat mediaBrowserCompat = new android.support.v4.media.MediaBrowserCompat(context2, componentName2, (android.support.v4.media.MediaBrowserCompat$b) mediaButtonConnectionCallback, (android.os.Bundle) null);
                mediaButtonConnectionCallback.setMediaBrowser(mediaBrowserCompat);
                mediaBrowserCompat.a();
                return;
            }
            intent.setComponent(componentName);
            androidx.media.session.MediaButtonReceiver.startForegroundService(context, intent);
            return;
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("Ignore unsupported intent: ");
        stringBuilder3.append((Object) intent);
        String text4 = stringBuilder3.toString();
        android.util.Log.d("MediaButtonReceiver", text4);
    }
}

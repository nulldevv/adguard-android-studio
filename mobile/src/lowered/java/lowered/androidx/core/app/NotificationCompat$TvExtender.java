package lowered.androidx.core.app;

/** androidx.core.app.NotificationCompat$TvExtender */
public final class NotificationCompat$TvExtender {
    public static final String EXTRA_CHANNEL_ID = "channel_id";
    public static final String EXTRA_CONTENT_INTENT = "content_intent";
    public static final String EXTRA_DELETE_INTENT = "delete_intent";
    public static final String EXTRA_FLAGS = "flags";
    public static final String EXTRA_SUPPRESS_SHOW_OVER_APPS = "suppressShowOverApps";
    public static final String EXTRA_TV_EXTENDER = "android.tv.EXTENSIONS";
    public static final int FLAG_AVAILABLE_ON_TV = 1;
    public static final String TAG = "TvExtender";
    public String mChannelId;
    /** Landroid/app/PendingIntent; */
    public Object mContentIntent;
    /** Landroid/app/PendingIntent; */
    public Object mDeleteIntent;
    public int mFlags;
    public boolean mSuppressShowOverApps;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 1;
        ((api.androidx.core.app.NotificationCompat$TvExtender) self).mFlags = i0;
        return;
    }

    /** <init>(Landroid/app/Notification;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    arg1 = ((api.android.app.Notification) arg1).extras;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o0 = "android.tv.EXTENSIONS";
                    arg1 = ((api.android.os.Bundle) arg1).getBundle(o0);
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = "flags";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0);
                    ((api.androidx.core.app.NotificationCompat$TvExtender) self).mFlags = i0;
                    o0 = "channel_id";
                    o0 = ((api.android.os.BaseBundle) arg1).getString(o0);
                    ((api.androidx.core.app.NotificationCompat$TvExtender) self).mChannelId = o0;
                    o0 = "suppressShowOverApps";
                    i0 = ((api.android.os.BaseBundle) arg1).getBoolean(o0);
                    ((api.androidx.core.app.NotificationCompat$TvExtender) self).mSuppressShowOverApps = i0;
                    o0 = "content_intent";
                    o0 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.app.PendingIntent.class);
                    ((api.androidx.core.app.NotificationCompat$TvExtender) self).mContentIntent = o0;
                    o0 = "delete_intent";
                    arg1 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.PendingIntent.class);
                    ((api.androidx.core.app.NotificationCompat$TvExtender) self).mDeleteIntent = arg1;
                case 5:
                    return;
            }
        }
    }

    /** extend(Landroidx/core/app/NotificationCompat$Builder;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object extend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = "flags";
                    i2 = ((api.androidx.core.app.NotificationCompat$TvExtender) self).mFlags;
                    ((api.android.os.BaseBundle) o0).putInt(o1, i2);
                    o1 = "channel_id";
                    o2 = ((api.androidx.core.app.NotificationCompat$TvExtender) self).mChannelId;
                    ((api.android.os.BaseBundle) o0).putString(o1, o2);
                    o1 = "suppressShowOverApps";
                    i2 = ((api.androidx.core.app.NotificationCompat$TvExtender) self).mSuppressShowOverApps;
                    ((api.android.os.BaseBundle) o0).putBoolean(o1, i2);
                    o1 = ((api.androidx.core.app.NotificationCompat$TvExtender) self).mContentIntent;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = "content_intent";
                    ((api.android.os.Bundle) o0).putParcelable(o2, o1);
                case 2:
                    o1 = ((api.androidx.core.app.NotificationCompat$TvExtender) self).mDeleteIntent;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = "delete_intent";
                    ((api.android.os.Bundle) o0).putParcelable(o2, o1);
                case 4:
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).getExtras();
                    o2 = "android.tv.EXTENSIONS";
                    ((api.android.os.Bundle) o1).putBundle(o2, o0);
                    return arg1;
            }
        }
    }

    /** getChannelId()Ljava/lang/String; */
    public static Object getChannelId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$TvExtender) self).mChannelId;
        return o0;
    }

    /** getContentIntent()Landroid/app/PendingIntent; */
    public static Object getContentIntent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$TvExtender) self).mContentIntent;
        return o0;
    }

    /** getDeleteIntent()Landroid/app/PendingIntent; */
    public static Object getDeleteIntent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$TvExtender) self).mDeleteIntent;
        return o0;
    }

    /** isAvailableOnTv()Z */
    public static int isAvailableOnTv(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.NotificationCompat$TvExtender) self).mFlags;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** isSuppressShowOverApps()Z */
    public static int isSuppressShowOverApps(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationCompat$TvExtender) self).mSuppressShowOverApps;
        return i0;
    }

    /** setChannelId(Ljava/lang/String;)Landroidx/core/app/NotificationCompat$TvExtender; */
    public static Object setChannelId(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$TvExtender) self).mChannelId = arg1;
        return self;
    }

    /** setContentIntent(Landroid/app/PendingIntent;)Landroidx/core/app/NotificationCompat$TvExtender; */
    public static Object setContentIntent(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$TvExtender) self).mContentIntent = arg1;
        return self;
    }

    /** setDeleteIntent(Landroid/app/PendingIntent;)Landroidx/core/app/NotificationCompat$TvExtender; */
    public static Object setDeleteIntent(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$TvExtender) self).mDeleteIntent = arg1;
        return self;
    }

    /** setSuppressShowOverApps(Z)Landroidx/core/app/NotificationCompat$TvExtender; */
    public static Object setSuppressShowOverApps(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$TvExtender) self).mSuppressShowOverApps = arg1;
        return self;
    }
}

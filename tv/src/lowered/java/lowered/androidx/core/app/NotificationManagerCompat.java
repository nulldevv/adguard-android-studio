package lowered.androidx.core.app;

/** NotificationManagerCompat.java (androidx.core.app.NotificationManagerCompat) */
public final class NotificationManagerCompat {
    public static final String ACTION_BIND_SIDE_CHANNEL = "android.support.BIND_NOTIFICATION_SIDE_CHANNEL";
    public static final String CHECK_OP_NO_THROW = "checkOpNoThrow";
    public static final String EXTRA_USE_SIDE_CHANNEL = "android.support.useSideChannel";
    public static final int IMPORTANCE_DEFAULT = 3;
    public static final int IMPORTANCE_HIGH = 4;
    public static final int IMPORTANCE_LOW = 2;
    public static final int IMPORTANCE_MAX = 5;
    public static final int IMPORTANCE_MIN = 1;
    public static final int IMPORTANCE_NONE = 0;
    public static final int IMPORTANCE_UNSPECIFIED = -1000;
    public static final int INTERRUPTION_FILTER_ALARMS = 4;
    public static final int INTERRUPTION_FILTER_ALL = 1;
    public static final int INTERRUPTION_FILTER_NONE = 3;
    public static final int INTERRUPTION_FILTER_PRIORITY = 2;
    public static final int INTERRUPTION_FILTER_UNKNOWN = 0;
    public static final int MAX_SIDE_CHANNEL_SDK_VERSION = 19;
    public static final String OP_POST_NOTIFICATION = "OP_POST_NOTIFICATION";
    public static final String SETTING_ENABLED_NOTIFICATION_LISTENERS = "enabled_notification_listeners";
    public static final int SIDE_CHANNEL_RETRY_BASE_INTERVAL_MS = 1000;
    public static final int SIDE_CHANNEL_RETRY_MAX_COUNT = 6;
    public static final String TAG = "NotifManCompat";
    /** Ljava/util/Set; */
    public static Object sEnabledNotificationListenerPackages;
    public static String sEnabledNotificationListeners;
    /** Ljava/lang/Object; */
    public static Object sEnabledNotificationListenersLock;
    /** Ljava/lang/Object; */
    public static Object sLock;
    /** Landroidx/core/app/NotificationManagerCompat$SideChannelManager; */
    public static Object sSideChannelManager;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/app/NotificationManager; */
    public Object mNotificationManager;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.core.app.NotificationManagerCompat.sEnabledNotificationListenersLock = o0;
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        api.androidx.core.app.NotificationManagerCompat.sEnabledNotificationListenerPackages = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.core.app.NotificationManagerCompat.sLock = o0;
        return;
    }

    /** <init>(Landroid/app/NotificationManager;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.app.NotificationManagerCompat) self).mContext = arg2;
        ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager = arg1;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.app.NotificationManagerCompat) self).mContext = arg1;
        o0 = "notification";
        arg1 = ((api.android.content.Context) arg1).getSystemService(o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.app.NotificationManager.class);
        ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager = arg1;
        return;
    }

    /** from(Landroid/content/Context;)Landroidx/core/app/NotificationManagerCompat; */
    public static Object from(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.app.NotificationManagerCompat.$allocate();
        ((api.androidx.core.app.NotificationManagerCompat) o0).$init(arg1);
        return o0;
    }

    /** getEnabledListenerPackages(Landroid/content/Context;)Ljava/util/Set; */
    public static Object getEnabledListenerPackages(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.Context) arg1).getContentResolver();
                    o0 = "enabled_notification_listeners";
                    arg1 = api.android.provider.Settings$Secure.getString(arg1, o0);
                    o0 = api.androidx.core.app.NotificationManagerCompat.sEnabledNotificationListenersLock;
                    bridge.Runtime.lock(o0);
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    try {
                        o1 = api.androidx.core.app.NotificationManagerCompat.sEnabledNotificationListeners;
                        i1 = ((api.java.lang.String) arg1).$equals(o1);
                        if (i1 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o1 = ":";
                        i2 = -1;
                        o1 = ((api.java.lang.String) arg1).split(o1, i2);
                        o2 = api.java.util.HashSet.$allocate();
                        i3 = java.lang.reflect.Array.getLength(o1);
                        ((api.java.util.HashSet) o2).$init(i3);
                        i3 = java.lang.reflect.Array.getLength(o1);
                        i4 = 0;
                        o4 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        if (i4 >= i3) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o5 = ((Object[]) o1)[i4];
                        o5 = api.android.content.ComponentName.unflattenFromString(o5);
                        if (o5 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o5 = ((api.android.content.ComponentName) o5).getPackageName();
                        ((api.java.util.Set) o2).add(o5);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        i4 = i4 + 1;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        api.androidx.core.app.NotificationManagerCompat.sEnabledNotificationListenerPackages = o2;
                        api.androidx.core.app.NotificationManagerCompat.sEnabledNotificationListeners = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        arg1 = api.androidx.core.app.NotificationManagerCompat.sEnabledNotificationListenerPackages;
                        bridge.Runtime.unlock(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    throw (Throwable) arg1;
            }
        }
    }

    /** pushSideChannelQueue(Landroidx/core/app/NotificationManagerCompat$Task;)V */
    public static void pushSideChannelQueue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.NotificationManagerCompat.sLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.core.app.NotificationManagerCompat.sSideChannelManager;
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.androidx.core.app.NotificationManagerCompat$SideChannelManager.$allocate();
                        o2 = ((api.androidx.core.app.NotificationManagerCompat) self).mContext;
                        o2 = ((api.android.content.Context) o2).getApplicationContext();
                        ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) o1).$init(o2);
                        api.androidx.core.app.NotificationManagerCompat.sSideChannelManager = o1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = api.androidx.core.app.NotificationManagerCompat.sSideChannelManager;
                        ((api.androidx.core.app.NotificationManagerCompat$SideChannelManager) o1).queueTask(arg1);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** useSideChannelForNotification(Landroid/app/Notification;)Z */
    public static int useSideChannelForNotification(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.core.app.NotificationCompat.getExtras(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = "android.support.useSideChannel";
                    iA0 = ((api.android.os.BaseBundle) arg1).getBoolean(o0);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** areNotificationsEnabled()Z */
    public static int areNotificationsEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
        i0 = api.androidx.core.app.NotificationManagerCompat$Api24Impl.areNotificationsEnabled(o0);
        return i0;
    }

    /** canUseFullScreenIntent()Z */
    public static int canUseFullScreenIntent(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    i2 = 1;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    i1 = 34;
                    if (i0 >= i1) { block = 7; continue; }
                case 3:
                    o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mContext;
                    o1 = "android.permission.USE_FULL_SCREEN_INTENT";
                    i0 = ((api.android.content.Context) o0).checkSelfPermission(o1);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = 0;
                    o2 = null;
                case 6:
                    return i2;
                case 7:
                    o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
                    i0 = api.androidx.core.app.NotificationManagerCompat$Api34Impl.canUseFullScreenIntent(o0);
                    return i0;
            }
        }
    }

    /** cancel(I)V */
    public static void cancel(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.app.NotificationManagerCompat) self).cancel(o0, arg1);
        return;
    }

    /** cancel(Ljava/lang/String;I)V */
    public static void cancel$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
        ((api.android.app.NotificationManager) o0).cancel(arg1, arg2);
        return;
    }

    /** cancelAll()V */
    public static void cancelAll(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
        ((api.android.app.NotificationManager) o0).cancelAll();
        return;
    }

    /** createNotificationChannel(Landroid/app/NotificationChannel;)V */
    public static void createNotificationChannel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
        api.androidx.core.app.NotificationManagerCompat$Api26Impl.createNotificationChannel(o0, arg1);
        return;
    }

    /** createNotificationChannel(Landroidx/core/app/NotificationChannelCompat;)V */
    public static void createNotificationChannel$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.core.app.NotificationChannelCompat) arg1).getNotificationChannel();
        ((api.androidx.core.app.NotificationManagerCompat) self).createNotificationChannel(arg1);
        return;
    }

    /** createNotificationChannelGroup(Landroid/app/NotificationChannelGroup;)V */
    public static void createNotificationChannelGroup(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
        api.androidx.core.app.NotificationManagerCompat$Api26Impl.createNotificationChannelGroup(o0, arg1);
        return;
    }

    /** createNotificationChannelGroup(Landroidx/core/app/NotificationChannelGroupCompat;)V */
    public static void createNotificationChannelGroup$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.core.app.NotificationChannelGroupCompat) arg1).getNotificationChannelGroup();
        ((api.androidx.core.app.NotificationManagerCompat) self).createNotificationChannelGroup(arg1);
        return;
    }

    /** createNotificationChannelGroups(Ljava/util/List;)V */
    public static void createNotificationChannelGroups(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
        api.androidx.core.app.NotificationManagerCompat$Api26Impl.createNotificationChannelGroups(o0, arg1);
        return;
    }

    /** createNotificationChannelGroupsCompat(Ljava/util/List;)V */
    public static void createNotificationChannelGroupsCompat(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.List) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.app.NotificationChannelGroupCompat.class);
                    o1 = ((api.androidx.core.app.NotificationChannelGroupCompat) o1).getNotificationChannelGroup();
                    ((api.java.util.List) o0).add(o1);
                    block = 2; continue;
                case 4:
                    arg1 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
                    api.androidx.core.app.NotificationManagerCompat$Api26Impl.createNotificationChannelGroups(arg1, o0);
                case 5:
                    return;
            }
        }
    }

    /** createNotificationChannels(Ljava/util/List;)V */
    public static void createNotificationChannels(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
        api.androidx.core.app.NotificationManagerCompat$Api26Impl.createNotificationChannels(o0, arg1);
        return;
    }

    /** createNotificationChannelsCompat(Ljava/util/List;)V */
    public static void createNotificationChannelsCompat(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.List) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.app.NotificationChannelCompat.class);
                    o1 = ((api.androidx.core.app.NotificationChannelCompat) o1).getNotificationChannel();
                    ((api.java.util.List) o0).add(o1);
                    block = 2; continue;
                case 4:
                    arg1 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
                    api.androidx.core.app.NotificationManagerCompat$Api26Impl.createNotificationChannels(arg1, o0);
                case 5:
                    return;
            }
        }
    }

    /** deleteNotificationChannel(Ljava/lang/String;)V */
    public static void deleteNotificationChannel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
        api.androidx.core.app.NotificationManagerCompat$Api26Impl.deleteNotificationChannel(o0, arg1);
        return;
    }

    /** deleteNotificationChannelGroup(Ljava/lang/String;)V */
    public static void deleteNotificationChannelGroup(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
        api.androidx.core.app.NotificationManagerCompat$Api26Impl.deleteNotificationChannelGroup(o0, arg1);
        return;
    }

    /** deleteUnlistedNotificationChannels(Ljava/util/Collection;)V */
    public static void deleteUnlistedNotificationChannels(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
                    o0 = api.androidx.core.app.NotificationManagerCompat$Api26Impl.getNotificationChannels(o0);
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.app.NotificationChannel.class);
                    o2 = api.androidx.core.app.NotificationManagerCompat$Api26Impl.getId(o1);
                    i2 = ((api.java.util.Collection) arg1).contains(o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    i2 = api.android.os.Build$VERSION.SDK_INT;
                    i3 = 30;
                    if (i2 < i3) { block = 7; continue; }
                case 5:
                    o2 = api.androidx.core.app.NotificationManagerCompat$Api30Impl.getParentChannelId(o1);
                    i2 = ((api.java.util.Collection) arg1).contains(o2);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    o2 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
                    o1 = api.androidx.core.app.NotificationManagerCompat$Api26Impl.getId(o1);
                    api.androidx.core.app.NotificationManagerCompat$Api26Impl.deleteNotificationChannel(o2, o1);
                    block = 1; continue;
                case 8:
                    return;
            }
        }
    }

    /** getActiveNotifications()Ljava/util/List; */
    public static Object getActiveNotifications(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
        o0 = api.androidx.core.app.NotificationManagerCompat$Api23Impl.getActiveNotifications(o0);
        return o0;
    }

    /** getCurrentInterruptionFilter()I */
    public static int getCurrentInterruptionFilter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
        i0 = api.androidx.core.app.NotificationManagerCompat$Api23Impl.getCurrentInterruptionFilter(o0);
        return i0;
    }

    /** getImportance()I */
    public static int getImportance(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
        i0 = api.androidx.core.app.NotificationManagerCompat$Api24Impl.getImportance(o0);
        return i0;
    }

    /** getNotificationChannel(Ljava/lang/String;)Landroid/app/NotificationChannel; */
    public static Object getNotificationChannel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
        arg1 = api.androidx.core.app.NotificationManagerCompat$Api26Impl.getNotificationChannel(o0, arg1);
        return arg1;
    }

    /** getNotificationChannel(Ljava/lang/String;Ljava/lang/String;)Landroid/app/NotificationChannel; */
    public static Object getNotificationChannel$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
                    arg1 = api.androidx.core.app.NotificationManagerCompat$Api30Impl.getNotificationChannel(o0, arg1, arg2);
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.core.app.NotificationManagerCompat) self).getNotificationChannel(arg1);
                    return arg1;
            }
        }
    }

    /** getNotificationChannelCompat(Ljava/lang/String;)Landroidx/core/app/NotificationChannelCompat; */
    public static Object getNotificationChannelCompat(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.core.app.NotificationManagerCompat) self).getNotificationChannel(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.app.NotificationChannelCompat.$allocate();
                    ((api.androidx.core.app.NotificationChannelCompat) o0).$init(arg1);
                    return o0;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getNotificationChannelCompat(Ljava/lang/String;Ljava/lang/String;)Landroidx/core/app/NotificationChannelCompat; */
    public static Object getNotificationChannelCompat$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.core.app.NotificationManagerCompat) self).getNotificationChannel(arg1, arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.core.app.NotificationChannelCompat.$allocate();
                    ((api.androidx.core.app.NotificationChannelCompat) arg2).$init(arg1);
                    return arg2;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getNotificationChannelGroup(Ljava/lang/String;)Landroid/app/NotificationChannelGroup; */
    public static Object getNotificationChannelGroup(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
        arg1 = api.androidx.core.app.NotificationManagerCompat$Api28Impl.getNotificationChannelGroup(o0, arg1);
        return arg1;
    }

    /** getNotificationChannelGroupCompat(Ljava/lang/String;)Landroidx/core/app/NotificationChannelGroupCompat; */
    public static Object getNotificationChannelGroupCompat(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.core.app.NotificationManagerCompat) self).getNotificationChannelGroup(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.app.NotificationChannelGroupCompat.$allocate();
                    ((api.androidx.core.app.NotificationChannelGroupCompat) o0).$init$2(arg1);
                    return o0;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getNotificationChannelGroups()Ljava/util/List; */
    public static Object getNotificationChannelGroups(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
        o0 = api.androidx.core.app.NotificationManagerCompat$Api26Impl.getNotificationChannelGroups(o0);
        return o0;
    }

    /** getNotificationChannelGroupsCompat()Ljava/util/List; */
    public static Object getNotificationChannelGroupsCompat(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationManagerCompat) self).getNotificationChannelGroups();
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    api.java.util.Collections.emptyList();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.List) o0).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.util.List) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.android.app.NotificationChannelGroup.class);
                    o3 = api.androidx.core.app.NotificationChannelGroupCompat.$allocate();
                    ((api.androidx.core.app.NotificationChannelGroupCompat) o3).$init$2(o2);
                    ((api.java.util.List) o1).add(o3);
                    block = 2; continue;
                case 4:
                    return o1;
                case 5:
                    o0 = api.java.util.Collections.emptyList();
                    return o0;
            }
        }
    }

    /** getNotificationChannels()Ljava/util/List; */
    public static Object getNotificationChannels(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
        o0 = api.androidx.core.app.NotificationManagerCompat$Api26Impl.getNotificationChannels(o0);
        return o0;
    }

    /** getNotificationChannelsCompat()Ljava/util/List; */
    public static Object getNotificationChannelsCompat(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationManagerCompat) self).getNotificationChannels();
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.List) o0).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.util.List) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.android.app.NotificationChannel.class);
                    o3 = api.androidx.core.app.NotificationChannelCompat.$allocate();
                    ((api.androidx.core.app.NotificationChannelCompat) o3).$init(o2);
                    ((api.java.util.List) o1).add(o3);
                    block = 2; continue;
                case 4:
                    return o1;
                case 5:
                    o0 = api.java.util.Collections.emptyList();
                    return o0;
            }
        }
    }

    /** notify(ILandroid/app/Notification;)V */
    public static void $notify(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.app.NotificationManagerCompat) self).$notify(o0, arg1, arg2);
        return;
    }

    /** notify(Ljava/lang/String;ILandroid/app/Notification;)V */
    public static void $notify$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.app.NotificationManagerCompat.useSideChannelForNotification(arg3);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.app.NotificationManagerCompat$NotifyTask.$allocate();
                    o1 = ((api.androidx.core.app.NotificationManagerCompat) self).mContext;
                    o1 = ((api.android.content.Context) o1).getPackageName();
                    ((api.androidx.core.app.NotificationManagerCompat$NotifyTask) o0).$init(o1, arg2, arg1, arg3);
                    ((api.androidx.core.app.NotificationManagerCompat) self).pushSideChannelQueue(o0);
                    arg3 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
                    ((api.android.app.NotificationManager) arg3).cancel(arg1, arg2);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.core.app.NotificationManagerCompat) self).mNotificationManager;
                    ((api.android.app.NotificationManager) o0).$notify(arg1, arg2, arg3);
                case 3:
                    return;
            }
        }
    }

    /** notify(Ljava/util/List;)V */
    public static void $notify$3(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.List) arg1).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.core.app.NotificationManagerCompat$NotificationWithIdAndTag.class);
                    o3 = ((api.androidx.core.app.NotificationManagerCompat$NotificationWithIdAndTag) o2).mTag;
                    i4 = ((api.androidx.core.app.NotificationManagerCompat$NotificationWithIdAndTag) o2).mId;
                    o2 = ((api.androidx.core.app.NotificationManagerCompat$NotificationWithIdAndTag) o2).mNotification;
                    ((api.androidx.core.app.NotificationManagerCompat) self).$notify(o3, i4, o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}

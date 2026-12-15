package lowered.androidx.core.app;

/** NotificationChannelGroupCompat.java (androidx.core.app.NotificationChannelGroupCompat) */
public final class NotificationChannelGroupCompat {
    public boolean mBlocked;
    /** Ljava/util/List; */
    public Object mChannels;
    public String mDescription;
    public String mId;
    /** Ljava/lang/CharSequence; */
    public Object mName;

    /** <init>(Landroid/app/NotificationChannelGroup;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Collections.emptyList();
        ((api.androidx.core.app.NotificationChannelGroupCompat) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/app/NotificationChannelGroup;Ljava/util/List;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        arg2 = api.androidx.core.app.NotificationChannelGroupCompat$Api26Impl.getId(arg1);
        ((api.androidx.core.app.NotificationChannelGroupCompat) self).$init(arg2);
        arg2 = api.androidx.core.app.NotificationChannelGroupCompat$Api26Impl.getName(arg1);
        ((api.androidx.core.app.NotificationChannelGroupCompat) self).mName = arg2;
        arg2 = api.androidx.core.app.NotificationChannelGroupCompat$Api28Impl.getDescription(arg1);
        ((api.androidx.core.app.NotificationChannelGroupCompat) self).mDescription = arg2;
        iA2 = api.androidx.core.app.NotificationChannelGroupCompat$Api28Impl.isBlocked(arg1);
        ((api.androidx.core.app.NotificationChannelGroupCompat) self).mBlocked = iA2;
        arg1 = api.androidx.core.app.NotificationChannelGroupCompat$Api26Impl.getChannels(arg1);
        arg1 = ((api.androidx.core.app.NotificationChannelGroupCompat) self).getChannelsCompat(arg1);
        ((api.androidx.core.app.NotificationChannelGroupCompat) self).mChannels = arg1;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.Collections.emptyList();
        ((api.androidx.core.app.NotificationChannelGroupCompat) self).mChannels = o0;
        arg1 = api.androidx.core.util.Preconditions.checkNotNull(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        ((api.androidx.core.app.NotificationChannelGroupCompat) self).mId = arg1;
        return;
    }

    /** getChannelsCompat(Ljava/util/List;)Ljava/util/List; */
    public static Object getChannelsCompat(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.android.app.NotificationChannel.class);
                    o2 = ((api.androidx.core.app.NotificationChannelGroupCompat) self).mId;
                    o3 = api.androidx.core.app.NotificationChannelGroupCompat$Api26Impl.getGroup(o1);
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o2 = api.androidx.core.app.NotificationChannelCompat.$allocate();
                    ((api.androidx.core.app.NotificationChannelCompat) o2).$init(o1);
                    ((api.java.util.List) o0).add(o2);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** getChannels()Ljava/util/List; */
    public static Object getChannels(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationChannelGroupCompat) self).mChannels;
        return o0;
    }

    /** getDescription()Ljava/lang/String; */
    public static Object getDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationChannelGroupCompat) self).mDescription;
        return o0;
    }

    /** getId()Ljava/lang/String; */
    public static Object getId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationChannelGroupCompat) self).mId;
        return o0;
    }

    /** getName()Ljava/lang/CharSequence; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationChannelGroupCompat) self).mName;
        return o0;
    }

    /** getNotificationChannelGroup()Landroid/app/NotificationChannelGroup; */
    public static Object getNotificationChannelGroup(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.app.NotificationChannelGroupCompat) self).mId;
        o1 = ((api.androidx.core.app.NotificationChannelGroupCompat) self).mName;
        o0 = api.androidx.core.app.NotificationChannelGroupCompat$Api26Impl.createNotificationChannelGroup(o0, o1);
        o1 = ((api.androidx.core.app.NotificationChannelGroupCompat) self).mDescription;
        api.androidx.core.app.NotificationChannelGroupCompat$Api28Impl.setDescription(o0, o1);
        return o0;
    }

    /** isBlocked()Z */
    public static int isBlocked(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationChannelGroupCompat) self).mBlocked;
        return i0;
    }

    /** toBuilder()Landroidx/core/app/NotificationChannelGroupCompat$Builder; */
    public static Object toBuilder(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.core.app.NotificationChannelGroupCompat$Builder.$allocate();
        o1 = ((api.androidx.core.app.NotificationChannelGroupCompat) self).mId;
        ((api.androidx.core.app.NotificationChannelGroupCompat$Builder) o0).$init(o1);
        o1 = ((api.androidx.core.app.NotificationChannelGroupCompat) self).mName;
        o0 = ((api.androidx.core.app.NotificationChannelGroupCompat$Builder) o0).setName(o1);
        o1 = ((api.androidx.core.app.NotificationChannelGroupCompat) self).mDescription;
        o0 = ((api.androidx.core.app.NotificationChannelGroupCompat$Builder) o0).setDescription(o1);
        return o0;
    }
}

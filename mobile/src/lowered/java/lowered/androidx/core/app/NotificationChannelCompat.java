package lowered.androidx.core.app;

/** androidx.core.app.NotificationChannelCompat */
public final class NotificationChannelCompat {
    public static final String DEFAULT_CHANNEL_ID = "miscellaneous";
    public static final int DEFAULT_LIGHT_COLOR = 0;
    public static final boolean DEFAULT_SHOW_BADGE = true;
    /** Landroid/media/AudioAttributes; */
    public Object mAudioAttributes;
    public boolean mBypassDnd;
    public boolean mCanBubble;
    public String mConversationId;
    public String mDescription;
    public String mGroupId;
    public String mId;
    public int mImportance;
    public boolean mImportantConversation;
    public int mLightColor;
    public boolean mLights;
    public int mLockscreenVisibility;
    /** Ljava/lang/CharSequence; */
    public Object mName;
    public String mParentId;
    public boolean mShowBadge;
    /** Landroid/net/Uri; */
    public Object mSound;
    public boolean mVibrationEnabled;
    /** [J */
    public long[] mVibrationPattern;

    /** <init>(Landroid/app/NotificationChannel;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.NotificationChannelCompat$Api26Impl.getId(arg1);
                    i1 = api.androidx.core.app.NotificationChannelCompat$Api26Impl.getImportance(arg1);
                    ((api.androidx.core.app.NotificationChannelCompat) self).$init(o0, i1);
                    o0 = api.androidx.core.app.NotificationChannelCompat$Api26Impl.getName(arg1);
                    ((api.androidx.core.app.NotificationChannelCompat) self).mName = o0;
                    o0 = api.androidx.core.app.NotificationChannelCompat$Api26Impl.getDescription(arg1);
                    ((api.androidx.core.app.NotificationChannelCompat) self).mDescription = o0;
                    o0 = api.androidx.core.app.NotificationChannelCompat$Api26Impl.getGroup(arg1);
                    ((api.androidx.core.app.NotificationChannelCompat) self).mGroupId = o0;
                    i0 = api.androidx.core.app.NotificationChannelCompat$Api26Impl.canShowBadge(arg1);
                    ((api.androidx.core.app.NotificationChannelCompat) self).mShowBadge = i0;
                    o0 = api.androidx.core.app.NotificationChannelCompat$Api26Impl.getSound(arg1);
                    ((api.androidx.core.app.NotificationChannelCompat) self).mSound = o0;
                    o0 = api.androidx.core.app.NotificationChannelCompat$Api26Impl.getAudioAttributes(arg1);
                    ((api.androidx.core.app.NotificationChannelCompat) self).mAudioAttributes = o0;
                    i0 = api.androidx.core.app.NotificationChannelCompat$Api26Impl.shouldShowLights(arg1);
                    ((api.androidx.core.app.NotificationChannelCompat) self).mLights = i0;
                    i0 = api.androidx.core.app.NotificationChannelCompat$Api26Impl.getLightColor(arg1);
                    ((api.androidx.core.app.NotificationChannelCompat) self).mLightColor = i0;
                    i0 = api.androidx.core.app.NotificationChannelCompat$Api26Impl.shouldVibrate(arg1);
                    ((api.androidx.core.app.NotificationChannelCompat) self).mVibrationEnabled = i0;
                    o0 = api.androidx.core.app.NotificationChannelCompat$Api26Impl.getVibrationPattern(arg1);
                    ((api.androidx.core.app.NotificationChannelCompat) self).mVibrationPattern = o0;
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o2 = api.androidx.core.app.NotificationChannelCompat$Api30Impl.getParentChannelId(arg1);
                    ((api.androidx.core.app.NotificationChannelCompat) self).mParentId = o2;
                    o2 = api.androidx.core.app.NotificationChannelCompat$Api30Impl.getConversationId(arg1);
                    ((api.androidx.core.app.NotificationChannelCompat) self).mConversationId = o2;
                case 2:
                    i2 = api.androidx.core.app.NotificationChannelCompat$Api26Impl.canBypassDnd(arg1);
                    ((api.androidx.core.app.NotificationChannelCompat) self).mBypassDnd = i2;
                    i2 = api.androidx.core.app.NotificationChannelCompat$Api26Impl.getLockscreenVisibility(arg1);
                    ((api.androidx.core.app.NotificationChannelCompat) self).mLockscreenVisibility = i2;
                    i2 = 29;
                    if (i0 < i2) { block = 4; continue; }
                case 3:
                    i2 = api.androidx.core.app.NotificationChannelCompat$Api29Impl.canBubble(arg1);
                    ((api.androidx.core.app.NotificationChannelCompat) self).mCanBubble = i2;
                case 4:
                    if (i0 < i1) { block = 6; continue; }
                case 5:
                    iA1 = api.androidx.core.app.NotificationChannelCompat$Api30Impl.isImportantConversation(arg1);
                    ((api.androidx.core.app.NotificationChannelCompat) self).mImportantConversation = iA1;
                case 6:
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 1;
        ((api.androidx.core.app.NotificationChannelCompat) self).mShowBadge = i0;
        o0 = api.android.provider.Settings$System.DEFAULT_NOTIFICATION_URI;
        ((api.androidx.core.app.NotificationChannelCompat) self).mSound = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.app.NotificationChannelCompat) self).mLightColor = i0;
        arg1 = api.androidx.core.util.Preconditions.checkNotNull(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        ((api.androidx.core.app.NotificationChannelCompat) self).mId = arg1;
        ((api.androidx.core.app.NotificationChannelCompat) self).mImportance = arg2;
        arg1 = api.android.app.Notification.AUDIO_ATTRIBUTES_DEFAULT;
        ((api.androidx.core.app.NotificationChannelCompat) self).mAudioAttributes = arg1;
        return;
    }

    /** canBubble()Z */
    public static int canBubble(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationChannelCompat) self).mCanBubble;
        return i0;
    }

    /** canBypassDnd()Z */
    public static int canBypassDnd(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationChannelCompat) self).mBypassDnd;
        return i0;
    }

    /** canShowBadge()Z */
    public static int canShowBadge(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationChannelCompat) self).mShowBadge;
        return i0;
    }

    /** getAudioAttributes()Landroid/media/AudioAttributes; */
    public static Object getAudioAttributes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationChannelCompat) self).mAudioAttributes;
        return o0;
    }

    /** getConversationId()Ljava/lang/String; */
    public static Object getConversationId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationChannelCompat) self).mConversationId;
        return o0;
    }

    /** getDescription()Ljava/lang/String; */
    public static Object getDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationChannelCompat) self).mDescription;
        return o0;
    }

    /** getGroup()Ljava/lang/String; */
    public static Object getGroup(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationChannelCompat) self).mGroupId;
        return o0;
    }

    /** getId()Ljava/lang/String; */
    public static Object getId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationChannelCompat) self).mId;
        return o0;
    }

    /** getImportance()I */
    public static int getImportance(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationChannelCompat) self).mImportance;
        return i0;
    }

    /** getLightColor()I */
    public static int getLightColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationChannelCompat) self).mLightColor;
        return i0;
    }

    /** getLockscreenVisibility()I */
    public static int getLockscreenVisibility(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationChannelCompat) self).mLockscreenVisibility;
        return i0;
    }

    /** getName()Ljava/lang/CharSequence; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationChannelCompat) self).mName;
        return o0;
    }

    /** getNotificationChannel()Landroid/app/NotificationChannel; */
    public static Object getNotificationChannel(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    o1 = ((api.androidx.core.app.NotificationChannelCompat) self).mId;
                    o2 = ((api.androidx.core.app.NotificationChannelCompat) self).mName;
                    i3 = ((api.androidx.core.app.NotificationChannelCompat) self).mImportance;
                    o1 = api.androidx.core.app.NotificationChannelCompat$Api26Impl.createNotificationChannel(o1, o2, i3);
                    o2 = ((api.androidx.core.app.NotificationChannelCompat) self).mDescription;
                    api.androidx.core.app.NotificationChannelCompat$Api26Impl.setDescription(o1, o2);
                    o2 = ((api.androidx.core.app.NotificationChannelCompat) self).mGroupId;
                    api.androidx.core.app.NotificationChannelCompat$Api26Impl.setGroup(o1, o2);
                    i2 = ((api.androidx.core.app.NotificationChannelCompat) self).mShowBadge;
                    api.androidx.core.app.NotificationChannelCompat$Api26Impl.setShowBadge(o1, i2);
                    o2 = ((api.androidx.core.app.NotificationChannelCompat) self).mSound;
                    o3 = ((api.androidx.core.app.NotificationChannelCompat) self).mAudioAttributes;
                    api.androidx.core.app.NotificationChannelCompat$Api26Impl.setSound(o1, o2, o3);
                    i2 = ((api.androidx.core.app.NotificationChannelCompat) self).mLights;
                    api.androidx.core.app.NotificationChannelCompat$Api26Impl.enableLights(o1, i2);
                    i2 = ((api.androidx.core.app.NotificationChannelCompat) self).mLightColor;
                    api.androidx.core.app.NotificationChannelCompat$Api26Impl.setLightColor(o1, i2);
                    o2 = ((api.androidx.core.app.NotificationChannelCompat) self).mVibrationPattern;
                    api.androidx.core.app.NotificationChannelCompat$Api26Impl.setVibrationPattern(o1, o2);
                    i2 = ((api.androidx.core.app.NotificationChannelCompat) self).mVibrationEnabled;
                    api.androidx.core.app.NotificationChannelCompat$Api26Impl.enableVibration(o1, i2);
                    i2 = 30;
                    if (i0 < i2) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.NotificationChannelCompat) self).mParentId;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o2 = ((api.androidx.core.app.NotificationChannelCompat) self).mConversationId;
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    api.androidx.core.app.NotificationChannelCompat$Api30Impl.setConversationId(o1, o0, o2);
                case 4:
                    return o1;
            }
        }
    }

    /** getParentChannelId()Ljava/lang/String; */
    public static Object getParentChannelId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationChannelCompat) self).mParentId;
        return o0;
    }

    /** getSound()Landroid/net/Uri; */
    public static Object getSound(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationChannelCompat) self).mSound;
        return o0;
    }

    /** getVibrationPattern()[J */
    public static Object getVibrationPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationChannelCompat) self).mVibrationPattern;
        return o0;
    }

    /** isImportantConversation()Z */
    public static int isImportantConversation(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationChannelCompat) self).mImportantConversation;
        return i0;
    }

    /** shouldShowLights()Z */
    public static int shouldShowLights(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationChannelCompat) self).mLights;
        return i0;
    }

    /** shouldVibrate()Z */
    public static int shouldVibrate(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationChannelCompat) self).mVibrationEnabled;
        return i0;
    }

    /** toBuilder()Landroidx/core/app/NotificationChannelCompat$Builder; */
    public static Object toBuilder(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.androidx.core.app.NotificationChannelCompat$Builder.$allocate();
        o1 = ((api.androidx.core.app.NotificationChannelCompat) self).mId;
        i2 = ((api.androidx.core.app.NotificationChannelCompat) self).mImportance;
        ((api.androidx.core.app.NotificationChannelCompat$Builder) o0).$init(o1, i2);
        o1 = ((api.androidx.core.app.NotificationChannelCompat) self).mName;
        o0 = ((api.androidx.core.app.NotificationChannelCompat$Builder) o0).setName(o1);
        o1 = ((api.androidx.core.app.NotificationChannelCompat) self).mDescription;
        o0 = ((api.androidx.core.app.NotificationChannelCompat$Builder) o0).setDescription(o1);
        o1 = ((api.androidx.core.app.NotificationChannelCompat) self).mGroupId;
        o0 = ((api.androidx.core.app.NotificationChannelCompat$Builder) o0).setGroup(o1);
        i1 = ((api.androidx.core.app.NotificationChannelCompat) self).mShowBadge;
        o0 = ((api.androidx.core.app.NotificationChannelCompat$Builder) o0).setShowBadge(i1);
        o1 = ((api.androidx.core.app.NotificationChannelCompat) self).mSound;
        o2 = ((api.androidx.core.app.NotificationChannelCompat) self).mAudioAttributes;
        o0 = ((api.androidx.core.app.NotificationChannelCompat$Builder) o0).setSound(o1, o2);
        i1 = ((api.androidx.core.app.NotificationChannelCompat) self).mLights;
        o0 = ((api.androidx.core.app.NotificationChannelCompat$Builder) o0).setLightsEnabled(i1);
        i1 = ((api.androidx.core.app.NotificationChannelCompat) self).mLightColor;
        o0 = ((api.androidx.core.app.NotificationChannelCompat$Builder) o0).setLightColor(i1);
        i1 = ((api.androidx.core.app.NotificationChannelCompat) self).mVibrationEnabled;
        o0 = ((api.androidx.core.app.NotificationChannelCompat$Builder) o0).setVibrationEnabled(i1);
        o1 = ((api.androidx.core.app.NotificationChannelCompat) self).mVibrationPattern;
        o0 = ((api.androidx.core.app.NotificationChannelCompat$Builder) o0).setVibrationPattern(o1);
        o1 = ((api.androidx.core.app.NotificationChannelCompat) self).mParentId;
        o2 = ((api.androidx.core.app.NotificationChannelCompat) self).mConversationId;
        o0 = ((api.androidx.core.app.NotificationChannelCompat$Builder) o0).setConversationId(o1, o2);
        return o0;
    }
}

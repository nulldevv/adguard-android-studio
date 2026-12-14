package lowered.androidx.core.app;

/** androidx.core.app.NotificationCompat$CarExtender */
public final class NotificationCompat$CarExtender {
    public static final String EXTRA_CAR_EXTENDER = "android.car.EXTENSIONS";
    public static final String EXTRA_COLOR = "app_color";
    public static final String EXTRA_CONVERSATION = "car_conversation";
    public static final String EXTRA_INVISIBLE_ACTIONS = "invisible_actions";
    public static final String EXTRA_LARGE_ICON = "large_icon";
    public static final String KEY_AUTHOR = "author";
    public static final String KEY_MESSAGES = "messages";
    public static final String KEY_ON_READ = "on_read";
    public static final String KEY_ON_REPLY = "on_reply";
    public static final String KEY_PARTICIPANTS = "participants";
    public static final String KEY_REMOTE_INPUT = "remote_input";
    public static final String KEY_TEXT = "text";
    public static final String KEY_TIMESTAMP = "timestamp";
    public int mColor;
    /** Landroid/graphics/Bitmap; */
    public Object mLargeIcon;
    /** Landroidx/core/app/NotificationCompat$CarExtender$UnreadConversation; */
    public Object mUnreadConversation;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.core.app.NotificationCompat$CarExtender) self).mColor = i0;
        return;
    }

    /** <init>(Landroid/app/Notification;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.app.NotificationCompat$CarExtender) self).mColor = i0;
                    o1 = api.androidx.core.app.NotificationCompat.getExtras(arg1);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = api.androidx.core.app.NotificationCompat.getExtras(arg1);
                    o1 = "android.car.EXTENSIONS";
                    arg1 = ((api.android.os.Bundle) arg1).getBundle(o1);
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o1 = "large_icon";
                    o1 = ((api.android.os.Bundle) arg1).getParcelable(o1);
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.Bitmap.class);
                    ((api.androidx.core.app.NotificationCompat$CarExtender) self).mLargeIcon = o1;
                    o1 = "app_color";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o1, i0);
                    ((api.androidx.core.app.NotificationCompat$CarExtender) self).mColor = i0;
                    o0 = "car_conversation";
                    arg1 = ((api.android.os.Bundle) arg1).getBundle(o0);
                    arg1 = api.androidx.core.app.NotificationCompat$CarExtender.getUnreadConversationFromBundle(arg1);
                    ((api.androidx.core.app.NotificationCompat$CarExtender) self).mUnreadConversation = arg1;
                case 5:
                    return;
            }
        }
    }

    /** getBundleForUnreadConversation(Landroidx/core/app/NotificationCompat$CarExtender$UnreadConversation;)Landroid/os/Bundle; */
    public static Object getBundleForUnreadConversation(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = ((api.androidx.core.app.NotificationCompat$CarExtender$UnreadConversation) arg1).getParticipants();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.core.app.NotificationCompat$CarExtender$UnreadConversation) arg1).getParticipants();
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i3 = 1;
                    if (i1 <= i3) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.core.app.NotificationCompat$CarExtender$UnreadConversation) arg1).getParticipants();
                    o1 = ((Object[]) o1)[i2];
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    o3 = ((api.androidx.core.app.NotificationCompat$CarExtender$UnreadConversation) arg1).getMessages();
                    i3 = java.lang.reflect.Array.getLength(o3);
                    o4 = new api.android.os.Parcelable[i3];
                case 5:
                    if (i2 >= i3) { block = 7; continue; }
                case 6:
                    o5 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o5).$init();
                    o6 = ((api.androidx.core.app.NotificationCompat$CarExtender$UnreadConversation) arg1).getMessages();
                    o6 = ((Object[]) o6)[i2];
                    o7 = "text";
                    ((api.android.os.BaseBundle) o5).putString(o7, o6);
                    o6 = "author";
                    ((api.android.os.BaseBundle) o5).putString(o6, o1);
                    ((Object[]) o4)[i2] = o5;
                    i2 = i2 + 1;
                    block = 5; continue;
                case 7:
                    o1 = "messages";
                    ((api.android.os.Bundle) o0).putParcelableArray(o1, o4);
                    o1 = ((api.androidx.core.app.NotificationCompat$CarExtender$UnreadConversation) arg1).getRemoteInput();
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o2 = ((api.androidx.core.app.RemoteInput) o1).getResultKey();
                    o2 = api.androidx.core.app.NotificationCompat$CarExtender$Api20Impl.createBuilder(o2);
                    o3 = ((api.androidx.core.app.RemoteInput) o1).getLabel();
                    api.androidx.core.app.NotificationCompat$CarExtender$Api20Impl.setLabel(o2, o3);
                    o3 = ((api.androidx.core.app.RemoteInput) o1).getChoices();
                    api.androidx.core.app.NotificationCompat$CarExtender$Api20Impl.setChoices(o2, o3);
                    i3 = ((api.androidx.core.app.RemoteInput) o1).getAllowFreeFormInput();
                    api.androidx.core.app.NotificationCompat$CarExtender$Api20Impl.setAllowFreeFormInput(o2, i3);
                    o1 = ((api.androidx.core.app.RemoteInput) o1).getExtras();
                    api.androidx.core.app.NotificationCompat$CarExtender$Api20Impl.addExtras(o2, o1);
                    o1 = api.androidx.core.app.NotificationCompat$CarExtender$Api20Impl.build(o2);
                    o2 = "remote_input";
                    o1 = api.androidx.core.app.NotificationCompat$CarExtender$Api20Impl.castToParcelable(o1);
                    ((api.android.os.Bundle) o0).putParcelable(o2, o1);
                case 9:
                    o1 = "on_reply";
                    o2 = ((api.androidx.core.app.NotificationCompat$CarExtender$UnreadConversation) arg1).getReplyPendingIntent();
                    ((api.android.os.Bundle) o0).putParcelable(o1, o2);
                    o1 = "on_read";
                    o2 = ((api.androidx.core.app.NotificationCompat$CarExtender$UnreadConversation) arg1).getReadPendingIntent();
                    ((api.android.os.Bundle) o0).putParcelable(o1, o2);
                    o1 = "participants";
                    o2 = ((api.androidx.core.app.NotificationCompat$CarExtender$UnreadConversation) arg1).getParticipants();
                    ((api.android.os.BaseBundle) o0).putStringArray(o1, o2);
                    o1 = "timestamp";
                    l2 = ((api.androidx.core.app.NotificationCompat$CarExtender$UnreadConversation) arg1).getLatestTimestamp();
                    ((api.android.os.BaseBundle) o0).putLong(o1, l2);
                    return o0;
            }
        }
    }

    /** getUnreadConversationFromBundle(Landroid/os/Bundle;)Landroidx/core/app/NotificationCompat$CarExtender$UnreadConversation; */
    public static Object getUnreadConversationFromBundle(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o19 = null, o20 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i17 = 0, i18 = 0, i20 = 0;
        long l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = "messages";
                    o2 = ((api.android.os.Bundle) o0).getParcelableArray(o2);
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 11; continue; }
                case 3:
                    i4 = java.lang.reflect.Array.getLength(o2);
                    o5 = new api.java.lang.String[i4];
                    i6 = i3;
                case 4:
                    if (i6 >= i4) { block = 10; continue; }
                case 5:
                    o7 = ((Object[]) o2)[i6];
                    i8 = (o7 instanceof api.android.os.Bundle ? 1 : 0);
                    if (i8 != 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o7 = bridge.Runtime.cast(o7, api.android.os.Bundle.class);
                    o8 = "text";
                    o7 = ((api.android.os.BaseBundle) o7).getString(o8);
                    ((Object[]) o5)[i6] = o7;
                    if (o7 != null) { block = 9; continue; }
                case 8:
                    return o1;
                case 9:
                    i6 = i6 + 1;
                    block = 4; continue;
                case 10:
                    o8 = o5;
                    block = 12; continue;
                case 11:
                    o8 = o1;
                case 12:
                    o2 = "on_read";
                    o2 = ((api.android.os.Bundle) o0).getParcelable(o2);
                    o11 = o2;
                    o11 = bridge.Runtime.cast(o11, api.android.app.PendingIntent.class);
                    o2 = "on_reply";
                    o2 = ((api.android.os.Bundle) o0).getParcelable(o2);
                    o10 = o2;
                    o10 = bridge.Runtime.cast(o10, api.android.app.PendingIntent.class);
                    o2 = "remote_input";
                    o2 = ((api.android.os.Bundle) o0).getParcelable(o2);
                    o2 = bridge.Runtime.cast(o2, api.android.app.RemoteInput.class);
                    o4 = "participants";
                    o12 = ((api.android.os.BaseBundle) o0).getStringArray(o4);
                    if (o12 == null) { block = 20; continue; }
                case 13:
                    i4 = java.lang.reflect.Array.getLength(o12);
                    i5 = 1;
                    if (i4 == i5) { block = 15; continue; }
                case 14:
                    block = 20; continue;
                case 15:
                    if (o2 == null) { block = 19; continue; }
                case 16:
                    o1 = api.androidx.core.app.RemoteInput.$allocate();
                    o14 = api.androidx.core.app.NotificationCompat$CarExtender$Api20Impl.getResultKey(o2);
                    o15 = api.androidx.core.app.NotificationCompat$CarExtender$Api20Impl.getLabel(o2);
                    o16 = api.androidx.core.app.NotificationCompat$CarExtender$Api20Impl.getChoices(o2);
                    i17 = api.androidx.core.app.NotificationCompat$CarExtender$Api20Impl.getAllowFreeFormInput(o2);
                    i4 = api.android.os.Build$VERSION.SDK_INT;
                    i5 = 29;
                    if (i4 < i5) { block = 18; continue; }
                case 17:
                    i3 = api.androidx.core.app.NotificationCompat$CarExtender$Api29Impl.getEditChoicesBeforeSending(o2);
                case 18:
                    i18 = i3;
                    o19 = api.androidx.core.app.NotificationCompat$CarExtender$Api20Impl.getExtras(o2);
                    i20 = 0;
                    o20 = null;
                    o13 = o1;
                    ((api.androidx.core.app.RemoteInput) o13).$init(o14, o15, o16, i17, i18, o19, o20);
                case 19:
                    o9 = o1;
                    o1 = api.androidx.core.app.NotificationCompat$CarExtender$UnreadConversation.$allocate();
                    o2 = "timestamp";
                    l13 = ((api.android.os.BaseBundle) o0).getLong(o2);
                    o7 = o1;
                    ((api.androidx.core.app.NotificationCompat$CarExtender$UnreadConversation) o7).$init(o8, o9, o10, o11, o12, l13);
                case 20:
                    return o1;
            }
        }
    }

    /** extend(Landroidx/core/app/NotificationCompat$Builder;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object extend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = ((api.androidx.core.app.NotificationCompat$CarExtender) self).mLargeIcon;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = "large_icon";
                    ((api.android.os.Bundle) o0).putParcelable(o2, o1);
                case 2:
                    i1 = ((api.androidx.core.app.NotificationCompat$CarExtender) self).mColor;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o2 = "app_color";
                    ((api.android.os.BaseBundle) o0).putInt(o2, i1);
                case 4:
                    o1 = ((api.androidx.core.app.NotificationCompat$CarExtender) self).mUnreadConversation;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o1 = api.androidx.core.app.NotificationCompat$CarExtender.getBundleForUnreadConversation(o1);
                    o2 = "car_conversation";
                    ((api.android.os.Bundle) o0).putBundle(o2, o1);
                case 6:
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).getExtras();
                    o2 = "android.car.EXTENSIONS";
                    ((api.android.os.Bundle) o1).putBundle(o2, o0);
                    return arg1;
            }
        }
    }

    /** getColor()I */
    public static int getColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationCompat$CarExtender) self).mColor;
        return i0;
    }

    /** getLargeIcon()Landroid/graphics/Bitmap; */
    public static Object getLargeIcon(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$CarExtender) self).mLargeIcon;
        return o0;
    }

    /** getUnreadConversation()Landroidx/core/app/NotificationCompat$CarExtender$UnreadConversation; */
    public static Object getUnreadConversation(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$CarExtender) self).mUnreadConversation;
        return o0;
    }

    /** setColor(I)Landroidx/core/app/NotificationCompat$CarExtender; */
    public static Object setColor(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$CarExtender) self).mColor = arg1;
        return self;
    }

    /** setLargeIcon(Landroid/graphics/Bitmap;)Landroidx/core/app/NotificationCompat$CarExtender; */
    public static Object setLargeIcon(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$CarExtender) self).mLargeIcon = arg1;
        return self;
    }

    /** setUnreadConversation(Landroidx/core/app/NotificationCompat$CarExtender$UnreadConversation;)Landroidx/core/app/NotificationCompat$CarExtender; */
    public static Object setUnreadConversation(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$CarExtender) self).mUnreadConversation = arg1;
        return self;
    }
}

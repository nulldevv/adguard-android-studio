package lowered.androidx.core.app;

/** androidx.core.app.NotificationCompat */
public final class NotificationCompat {
    public static final int BADGE_ICON_LARGE = 2;
    public static final int BADGE_ICON_NONE = 0;
    public static final int BADGE_ICON_SMALL = 1;
    public static final String CATEGORY_ALARM = "alarm";
    public static final String CATEGORY_CALL = "call";
    public static final String CATEGORY_EMAIL = "email";
    public static final String CATEGORY_ERROR = "err";
    public static final String CATEGORY_EVENT = "event";
    public static final String CATEGORY_LOCATION_SHARING = "location_sharing";
    public static final String CATEGORY_MESSAGE = "msg";
    public static final String CATEGORY_MISSED_CALL = "missed_call";
    public static final String CATEGORY_NAVIGATION = "navigation";
    public static final String CATEGORY_PROGRESS = "progress";
    public static final String CATEGORY_PROMO = "promo";
    public static final String CATEGORY_RECOMMENDATION = "recommendation";
    public static final String CATEGORY_REMINDER = "reminder";
    public static final String CATEGORY_SERVICE = "service";
    public static final String CATEGORY_SOCIAL = "social";
    public static final String CATEGORY_STATUS = "status";
    public static final String CATEGORY_STOPWATCH = "stopwatch";
    public static final String CATEGORY_SYSTEM = "sys";
    public static final String CATEGORY_TRANSPORT = "transport";
    public static final String CATEGORY_WORKOUT = "workout";
    public static final int COLOR_DEFAULT = 0;
    public static final int DEFAULT_ALL = -1;
    public static final int DEFAULT_LIGHTS = 4;
    public static final int DEFAULT_SOUND = 1;
    public static final int DEFAULT_VIBRATE = 2;
    public static final String EXTRA_ANSWER_COLOR = "android.answerColor";
    public static final String EXTRA_ANSWER_INTENT = "android.answerIntent";
    public static final String EXTRA_AUDIO_CONTENTS_URI = "android.audioContents";
    public static final String EXTRA_BACKGROUND_IMAGE_URI = "android.backgroundImageUri";
    public static final String EXTRA_BIG_TEXT = "android.bigText";
    public static final String EXTRA_CALL_IS_VIDEO = "android.callIsVideo";
    public static final String EXTRA_CALL_PERSON = "android.callPerson";
    public static final String EXTRA_CALL_PERSON_COMPAT = "android.callPersonCompat";
    public static final String EXTRA_CALL_TYPE = "android.callType";
    public static final String EXTRA_CHANNEL_GROUP_ID = "android.intent.extra.CHANNEL_GROUP_ID";
    public static final String EXTRA_CHANNEL_ID = "android.intent.extra.CHANNEL_ID";
    public static final String EXTRA_CHRONOMETER_COUNT_DOWN = "android.chronometerCountDown";
    public static final String EXTRA_COLORIZED = "android.colorized";
    public static final String EXTRA_COMPACT_ACTIONS = "android.compactActions";
    public static final String EXTRA_COMPAT_TEMPLATE = "androidx.core.app.extra.COMPAT_TEMPLATE";
    public static final String EXTRA_CONVERSATION_TITLE = "android.conversationTitle";
    public static final String EXTRA_DECLINE_COLOR = "android.declineColor";
    public static final String EXTRA_DECLINE_INTENT = "android.declineIntent";
    public static final String EXTRA_HANG_UP_INTENT = "android.hangUpIntent";
    public static final String EXTRA_HIDDEN_CONVERSATION_TITLE = "android.hiddenConversationTitle";
    public static final String EXTRA_HISTORIC_MESSAGES = "android.messages.historic";
    public static final String EXTRA_INFO_TEXT = "android.infoText";
    public static final String EXTRA_IS_GROUP_CONVERSATION = "android.isGroupConversation";
    public static final String EXTRA_LARGE_ICON = "android.largeIcon";
    public static final String EXTRA_LARGE_ICON_BIG = "android.largeIcon.big";
    public static final String EXTRA_MEDIA_SESSION = "android.mediaSession";
    public static final String EXTRA_MESSAGES = "android.messages";
    public static final String EXTRA_MESSAGING_STYLE_USER = "android.messagingStyleUser";
    public static final String EXTRA_NOTIFICATION_ID = "android.intent.extra.NOTIFICATION_ID";
    public static final String EXTRA_NOTIFICATION_TAG = "android.intent.extra.NOTIFICATION_TAG";
    public static final String EXTRA_PEOPLE = "android.people";
    public static final String EXTRA_PEOPLE_LIST = "android.people.list";
    public static final String EXTRA_PICTURE = "android.picture";
    public static final String EXTRA_PICTURE_CONTENT_DESCRIPTION = "android.pictureContentDescription";
    public static final String EXTRA_PICTURE_ICON = "android.pictureIcon";
    public static final String EXTRA_PROGRESS = "android.progress";
    public static final String EXTRA_PROGRESS_INDETERMINATE = "android.progressIndeterminate";
    public static final String EXTRA_PROGRESS_MAX = "android.progressMax";
    public static final String EXTRA_REMOTE_INPUT_HISTORY = "android.remoteInputHistory";
    public static final String EXTRA_SELF_DISPLAY_NAME = "android.selfDisplayName";
    public static final String EXTRA_SHOW_BIG_PICTURE_WHEN_COLLAPSED = "android.showBigPictureWhenCollapsed";
    public static final String EXTRA_SHOW_CHRONOMETER = "android.showChronometer";
    public static final String EXTRA_SHOW_WHEN = "android.showWhen";
    public static final String EXTRA_SMALL_ICON = "android.icon";
    public static final String EXTRA_SUB_TEXT = "android.subText";
    public static final String EXTRA_SUMMARY_TEXT = "android.summaryText";
    public static final String EXTRA_TEMPLATE = "android.template";
    public static final String EXTRA_TEXT = "android.text";
    public static final String EXTRA_TEXT_LINES = "android.textLines";
    public static final String EXTRA_TITLE = "android.title";
    public static final String EXTRA_TITLE_BIG = "android.title.big";
    public static final String EXTRA_VERIFICATION_ICON = "android.verificationIcon";
    public static final String EXTRA_VERIFICATION_ICON_COMPAT = "android.verificationIconCompat";
    public static final String EXTRA_VERIFICATION_TEXT = "android.verificationText";
    public static final int FLAG_AUTO_CANCEL = 16;
    public static final int FLAG_BUBBLE = 4096;
    public static final int FLAG_FOREGROUND_SERVICE = 64;
    public static final int FLAG_GROUP_SUMMARY = 512;
    public static final int FLAG_HIGH_PRIORITY = 128;
    public static final int FLAG_INSISTENT = 4;
    public static final int FLAG_LOCAL_ONLY = 256;
    public static final int FLAG_NO_CLEAR = 32;
    public static final int FLAG_ONGOING_EVENT = 2;
    public static final int FLAG_ONLY_ALERT_ONCE = 8;
    public static final int FLAG_SHOW_LIGHTS = 1;
    public static final int FOREGROUND_SERVICE_DEFAULT = 0;
    public static final int FOREGROUND_SERVICE_DEFERRED = 2;
    public static final int FOREGROUND_SERVICE_IMMEDIATE = 1;
    public static final int GROUP_ALERT_ALL = 0;
    public static final int GROUP_ALERT_CHILDREN = 2;
    public static final int GROUP_ALERT_SUMMARY = 1;
    public static final String GROUP_KEY_SILENT = "silent";
    public static final String INTENT_CATEGORY_NOTIFICATION_PREFERENCES = "android.intent.category.NOTIFICATION_PREFERENCES";
    public static final int MAX_ACTION_BUTTONS = 3;
    public static final int PRIORITY_DEFAULT = 0;
    public static final int PRIORITY_HIGH = 1;
    public static final int PRIORITY_LOW = -1;
    public static final int PRIORITY_MAX = 2;
    public static final int PRIORITY_MIN = -2;
    public static final int STREAM_DEFAULT = -1;
    public static final String TAG = "NotifCompat";
    public static final int VISIBILITY_PRIVATE = 0;
    public static final int VISIBILITY_PUBLIC = 1;
    public static final int VISIBILITY_SECRET = -1;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getAction(Landroid/app/Notification;I)Landroidx/core/app/NotificationCompat$Action; */
    public static Object getAction(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.android.app.Notification) arg1).actions;
        arg1 = ((Object[]) arg1)[arg2];
        arg1 = api.androidx.core.app.NotificationCompat.getActionCompatFromAction(arg1);
        return arg1;
    }

    /** getActionCompatFromAction(Landroid/app/Notification$Action;)Landroidx/core/app/NotificationCompat$Action; */
    public static Object getActionCompatFromAction(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = api.androidx.core.app.NotificationCompat$Api20Impl.getRemoteInputs(arg1);
                    i2 = 29;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o12 = o3;
                    block = 9; continue;
                case 2:
                    i5 = java.lang.reflect.Array.getLength(o1);
                    o5 = new api.androidx.core.app.RemoteInput[i5];
                    i6 = i4;
                case 3:
                    i7 = java.lang.reflect.Array.getLength(o1);
                    if (i6 >= i7) { block = 8; continue; }
                case 4:
                    o7 = ((Object[]) o1)[i6];
                    o16 = api.androidx.core.app.RemoteInput.$allocate();
                    o9 = api.androidx.core.app.NotificationCompat$Api20Impl.getResultKey(o7);
                    o10 = api.androidx.core.app.NotificationCompat$Api20Impl.getLabel(o7);
                    o11 = api.androidx.core.app.NotificationCompat$Api20Impl.getChoices(o7);
                    i12 = api.androidx.core.app.NotificationCompat$Api20Impl.getAllowFreeFormInput(o7);
                    i8 = api.android.os.Build$VERSION.SDK_INT;
                    if (i8 < i2) { block = 6; continue; }
                case 5:
                    i8 = api.androidx.core.app.NotificationCompat$Api29Impl.getEditChoicesBeforeSending(o7);
                    i13 = i8;
                    block = 7; continue;
                case 6:
                    i13 = i4;
                case 7:
                    o14 = api.androidx.core.app.NotificationCompat$Api20Impl.getExtras(o7);
                    i15 = 0;
                    o15 = null;
                    o8 = o16;
                    ((api.androidx.core.app.RemoteInput) o8).$init(o9, o10, o11, i12, i13, o14, o15);
                    ((Object[]) o5)[i6] = o16;
                    i6 = i6 + 1;
                    block = 3; continue;
                case 8:
                    o12 = o5;
                case 9:
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    o5 = api.androidx.core.app.NotificationCompat$Api20Impl.getExtras$2(arg1);
                    o6 = "android.support.allowGeneratedReplies";
                    i5 = ((api.android.os.BaseBundle) o5).getBoolean(o6);
                    i6 = 1;
                    if (i5 != 0) { block = 13; continue; }
                case 10:
                    i5 = api.androidx.core.app.NotificationCompat$Api24Impl.getAllowGeneratedReplies(arg1);
                    if (i5 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i14 = i4;
                    block = 14; continue;
                case 13:
                    i14 = i6;
                case 14:
                    o5 = api.androidx.core.app.NotificationCompat$Api20Impl.getExtras$2(arg1);
                    o7 = "android.support.action.showsUserInterface";
                    i16 = ((api.android.os.BaseBundle) o5).getBoolean(o7, i6);
                    i15 = api.androidx.core.app.NotificationCompat$Api28Impl.getSemanticAction(arg1);
                    if (i1 < i2) { block = 16; continue; }
                case 15:
                    i2 = api.androidx.core.app.NotificationCompat$Api29Impl.isContextual(arg1);
                    i17 = i2;
                    block = 17; continue;
                case 16:
                    i17 = i4;
                case 17:
                    i2 = 31;
                    if (i1 < i2) { block = 19; continue; }
                case 18:
                    i4 = api.androidx.core.app.NotificationCompat$Api31Impl.isAuthenticationRequired(arg1);
                case 19:
                    i18 = i4;
                    o1 = api.androidx.core.app.NotificationCompat$Api23Impl.getIcon(arg1);
                    if (o1 != null) { block = 22; continue; }
                case 20:
                    i8 = ((api.android.app.Notification$Action) o0).icon;
                    if (i8 == 0) { block = 22; continue; }
                case 21:
                    o1 = api.androidx.core.app.NotificationCompat$Action.$allocate();
                    o9 = ((api.android.app.Notification$Action) o0).title;
                    o10 = ((api.android.app.Notification$Action) o0).actionIntent;
                    o11 = api.androidx.core.app.NotificationCompat$Api20Impl.getExtras$2(arg1);
                    i13 = 0;
                    o13 = null;
                    o7 = o1;
                    ((api.androidx.core.app.NotificationCompat$Action) o7).$init(i8, o9, o10, o11, o12, o13, i14, i15, i16, i17, i18);
                    return o1;
                case 22:
                    o1 = api.androidx.core.app.NotificationCompat$Api23Impl.getIcon(arg1);
                    if (o1 != null) { block = 24; continue; }
                case 23:
                    o8 = o3;
                    block = 25; continue;
                case 24:
                    o1 = api.androidx.core.app.NotificationCompat$Api23Impl.getIcon(arg1);
                    o3 = api.androidx.core.graphics.drawable.IconCompat.createFromIconOrNullIfZeroResId(o1);
                    block = 23; continue;
                case 25:
                    o1 = api.androidx.core.app.NotificationCompat$Action.$allocate();
                    o9 = ((api.android.app.Notification$Action) o0).title;
                    o10 = ((api.android.app.Notification$Action) o0).actionIntent;
                    o11 = api.androidx.core.app.NotificationCompat$Api20Impl.getExtras$2(arg1);
                    i13 = 0;
                    o13 = null;
                    o7 = o1;
                    ((api.androidx.core.app.NotificationCompat$Action) o7).$init(o8, o9, o10, o11, o12, o13, i14, i15, i16, i17, i18);
                    return o1;
            }
        }
    }

    /** getActionCount(Landroid/app/Notification;)I */
    public static int getActionCount(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.app.Notification) arg1).actions;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = java.lang.reflect.Array.getLength(arg1);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** getAllowSystemGeneratedContextualActions(Landroid/app/Notification;)Z */
    public static int getAllowSystemGeneratedContextualActions(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    iA0 = api.androidx.core.app.NotificationCompat$Api29Impl.getAllowSystemGeneratedContextualActions(arg1);
                    return iA0;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** getAutoCancel(Landroid/app/Notification;)Z */
    public static int getAutoCancel(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.app.Notification) arg1).flags;
                    iA0 = iA0 & 16;
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** getBadgeIconType(Landroid/app/Notification;)I */
    public static int getBadgeIconType(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.app.NotificationCompat$Api26Impl.getBadgeIconType(arg1);
        return iA0;
    }

    /** getBubbleMetadata(Landroid/app/Notification;)Landroidx/core/app/NotificationCompat$BubbleMetadata; */
    public static Object getBubbleMetadata(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.app.NotificationCompat$Api29Impl.getBubbleMetadata(arg1);
                    arg1 = api.androidx.core.app.NotificationCompat$BubbleMetadata.fromPlatform(arg1);
                    return arg1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getCategory(Landroid/app/Notification;)Ljava/lang/String; */
    public static Object getCategory(Object arg1) throws Throwable {
        arg1 = ((api.android.app.Notification) arg1).category;
        return arg1;
    }

    /** getChannelId(Landroid/app/Notification;)Ljava/lang/String; */
    public static Object getChannelId(Object arg1) throws Throwable {
        arg1 = api.androidx.core.app.NotificationCompat$Api26Impl.getChannelId(arg1);
        return arg1;
    }

    /** getColor(Landroid/app/Notification;)I */
    public static int getColor(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.app.Notification) arg1).color;
        return iA0;
    }

    /** getContentInfo(Landroid/app/Notification;)Ljava/lang/CharSequence; */
    public static Object getContentInfo(Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.android.app.Notification) arg1).extras;
        o0 = "android.infoText";
        arg1 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
        return arg1;
    }

    /** getContentText(Landroid/app/Notification;)Ljava/lang/CharSequence; */
    public static Object getContentText(Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.android.app.Notification) arg1).extras;
        o0 = "android.text";
        arg1 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
        return arg1;
    }

    /** getContentTitle(Landroid/app/Notification;)Ljava/lang/CharSequence; */
    public static Object getContentTitle(Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.android.app.Notification) arg1).extras;
        o0 = "android.title";
        arg1 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
        return arg1;
    }

    /** getExtras(Landroid/app/Notification;)Landroid/os/Bundle; */
    public static Object getExtras(Object arg1) throws Throwable {
        arg1 = ((api.android.app.Notification) arg1).extras;
        return arg1;
    }

    /** getGroup(Landroid/app/Notification;)Ljava/lang/String; */
    public static Object getGroup(Object arg1) throws Throwable {
        arg1 = api.androidx.core.app.NotificationCompat$Api20Impl.getGroup(arg1);
        return arg1;
    }

    /** getGroupAlertBehavior(Landroid/app/Notification;)I */
    public static int getGroupAlertBehavior(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.app.NotificationCompat$Api26Impl.getGroupAlertBehavior(arg1);
        return iA0;
    }

    /** getHighPriority(Landroid/app/Notification;)Z */
    public static int getHighPriority(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.app.Notification) arg1).flags;
                    iA0 = iA0 & 128;
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** getInvisibleActions(Landroid/app/Notification;)Ljava/util/List; */
    public static Object getInvisibleActions(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.android.app.Notification) arg1).extras;
                    o1 = "android.car.EXTENSIONS";
                    arg1 = ((api.android.os.Bundle) arg1).getBundle(o1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = "invisible_actions";
                    arg1 = ((api.android.os.Bundle) arg1).getBundle(o1);
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    i2 = ((api.android.os.BaseBundle) arg1).size();
                    if (i1 >= i2) { block = 6; continue; }
                case 5:
                    o2 = api.java.lang.Integer.$toString(i1);
                    o2 = ((api.android.os.Bundle) arg1).getBundle(o2);
                    o2 = api.androidx.core.app.NotificationCompatJellybean.getActionFromBundle(o2);
                    ((api.java.util.ArrayList) o0).add(o2);
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** getLocalOnly(Landroid/app/Notification;)Z */
    public static int getLocalOnly(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.app.Notification) arg1).flags;
                    iA0 = iA0 & 256;
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** getLocusId(Landroid/app/Notification;)Landroidx/core/content/LocusIdCompat; */
    public static Object getLocusId(Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    i2 = 0;
                    o2 = null;
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    arg1 = api.androidx.core.app.NotificationCompat$Api29Impl.getLocusId(arg1);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o2 = api.androidx.core.content.LocusIdCompat.toLocusIdCompat(arg1);
                case 4:
                    return o2;
            }
        }
    }

    /** getNotificationArrayFromBundle(Landroid/os/Bundle;Ljava/lang/String;)[Landroid/app/Notification; */
    public static Object getNotificationArrayFromBundle(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.os.Bundle) arg1).getParcelableArray(arg2);
                    i1 = (o0 instanceof api.android.app.Notification[] ? 1 : 0);
                    if (i1 != 0) { block = 7; continue; }
                case 1:
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o1 = new api.android.app.Notification[i1];
                    i2 = 0;
                    o2 = null;
                case 4:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    if (i2 >= i3) { block = 6; continue; }
                case 5:
                    o3 = ((Object[]) o0)[i2];
                    o3 = bridge.Runtime.cast(o3, api.android.app.Notification.class);
                    ((Object[]) o1)[i2] = o3;
                    i2 = i2 + 1;
                    block = 4; continue;
                case 6:
                    ((api.android.os.Bundle) arg1).putParcelableArray(arg2, o1);
                    return o1;
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.android.app.Notification[].class);
                    return o0;
            }
        }
    }

    /** getOngoing(Landroid/app/Notification;)Z */
    public static int getOngoing(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.app.Notification) arg1).flags;
                    iA0 = iA0 & 2;
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** getOnlyAlertOnce(Landroid/app/Notification;)Z */
    public static int getOnlyAlertOnce(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.app.Notification) arg1).flags;
                    iA0 = iA0 & 8;
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** getPeople(Landroid/app/Notification;)Ljava/util/List; */
    public static Object getPeople(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.android.app.Notification) arg1).extras;
                    o1 = "android.people.list";
                    arg1 = ((api.android.os.Bundle) arg1).getParcelableArrayList(o1);
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    i1 = ((api.java.util.ArrayList) arg1).isEmpty();
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    arg1 = ((api.java.util.ArrayList) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.android.app.Person.class);
                    o1 = api.androidx.core.app.Person.fromAndroidPerson(o1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 3; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** getPublicVersion(Landroid/app/Notification;)Landroid/app/Notification; */
    public static Object getPublicVersion(Object arg1) throws Throwable {
        arg1 = ((api.android.app.Notification) arg1).publicVersion;
        return arg1;
    }

    /** getSettingsText(Landroid/app/Notification;)Ljava/lang/CharSequence; */
    public static Object getSettingsText(Object arg1) throws Throwable {
        arg1 = api.androidx.core.app.NotificationCompat$Api26Impl.getSettingsText(arg1);
        return arg1;
    }

    /** getShortcutId(Landroid/app/Notification;)Ljava/lang/String; */
    public static Object getShortcutId(Object arg1) throws Throwable {
        arg1 = api.androidx.core.app.NotificationCompat$Api26Impl.getShortcutId(arg1);
        return arg1;
    }

    /** getShowWhen(Landroid/app/Notification;)Z */
    public static int getShowWhen(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        arg1 = ((api.android.app.Notification) arg1).extras;
        o0 = "android.showWhen";
        iA0 = ((api.android.os.BaseBundle) arg1).getBoolean(o0);
        return iA0;
    }

    /** getSortKey(Landroid/app/Notification;)Ljava/lang/String; */
    public static Object getSortKey(Object arg1) throws Throwable {
        arg1 = api.androidx.core.app.NotificationCompat$Api20Impl.getSortKey(arg1);
        return arg1;
    }

    /** getSubText(Landroid/app/Notification;)Ljava/lang/CharSequence; */
    public static Object getSubText(Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.android.app.Notification) arg1).extras;
        o0 = "android.subText";
        arg1 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
        return arg1;
    }

    /** getTimeoutAfter(Landroid/app/Notification;)J */
    public static long getTimeoutAfter(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = api.androidx.core.app.NotificationCompat$Api26Impl.getTimeoutAfter(arg1);
        return l0;
    }

    /** getUsesChronometer(Landroid/app/Notification;)Z */
    public static int getUsesChronometer(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        arg1 = ((api.android.app.Notification) arg1).extras;
        o0 = "android.showChronometer";
        iA0 = ((api.android.os.BaseBundle) arg1).getBoolean(o0);
        return iA0;
    }

    /** getVisibility(Landroid/app/Notification;)I */
    public static int getVisibility(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.app.Notification) arg1).visibility;
        return iA0;
    }

    /** isGroupSummary(Landroid/app/Notification;)Z */
    public static int isGroupSummary(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.android.app.Notification) arg1).flags;
                    iA0 = iA0 & 512;
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** reduceLargeIconSize(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap; */
    public static Object reduceLargeIconSize(Object arg1, Object arg2) throws Throwable {
        return arg2;
    }
}

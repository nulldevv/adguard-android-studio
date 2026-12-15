package androidx.core.app;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Build.VERSION;
import androidx.core.app.NotificationCompat$Action;
import androidx.core.app.NotificationCompat$Api20Impl;
import androidx.core.app.NotificationCompat$Api23Impl;
import androidx.core.app.NotificationCompat$Api24Impl;
import androidx.core.app.NotificationCompat$Api26Impl;
import androidx.core.app.NotificationCompat$Api28Impl;
import androidx.core.app.NotificationCompat$Api29Impl;
import androidx.core.app.NotificationCompat$Api31Impl;
import androidx.core.app.NotificationCompat$BubbleMetadata;
import androidx.core.content.LocusIdCompat;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class NotificationCompat {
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
    private static final String TAG = "NotifCompat";
    public static final int VISIBILITY_PRIVATE = 0;
    public static final int VISIBILITY_PUBLIC = 1;
    public static final int VISIBILITY_SECRET = -1;

    public static NotificationCompat$Action getAction(Notification notification, int number) {
        return getActionCompatFromAction(notification.actions[number]);
    }

    public static NotificationCompat$Action getActionCompatFromAction(android.app.Notification.Action action) {
        RemoteInput[] remoteInputs = NotificationCompat$Api20Impl.getRemoteInputs(action);
        IconCompat iconCompat = null;
        boolean flag = false;
        androidx.core.app.RemoteInput[] values;
        if (remoteInputs == null) {
            values = null;
        } else {
            values = new androidx.core.app.RemoteInput[remoteInputs.length];

            for (int index = 0; index < remoteInputs.length; index++) {
                RemoteInput remoteInput = remoteInputs[index];
                String resultKey = NotificationCompat$Api20Impl.getResultKey(remoteInput);
                CharSequence label = NotificationCompat$Api20Impl.getLabel(remoteInput);
                CharSequence[] choices = NotificationCompat$Api20Impl.getChoices(remoteInput);
                boolean allowFreeFormInput = NotificationCompat$Api20Impl.getAllowFreeFormInput(remoteInput);
                int editChoicesBeforeSending;
                if (VERSION.SDK_INT >= 29) {
                    editChoicesBeforeSending = NotificationCompat$Api29Impl.getEditChoicesBeforeSending(remoteInput);
                } else {
                    editChoicesBeforeSending = 0;
                }

                values[index] = new androidx.core.app.RemoteInput(resultKey, label, choices, allowFreeFormInput, editChoicesBeforeSending, NotificationCompat$Api20Impl.getExtras(remoteInput), null);
            }
        }

        int number = VERSION.SDK_INT;
        boolean flag2;
        if (!NotificationCompat$Api20Impl.getExtras(action).getBoolean("android.support.allowGeneratedReplies") && !NotificationCompat$Api24Impl.getAllowGeneratedReplies(action)) {
            flag2 = false;
        } else {
            flag2 = true;
        }

        boolean extras = NotificationCompat$Api20Impl.getExtras(action).getBoolean("android.support.action.showsUserInterface", true);
        int semanticAction = NotificationCompat$Api28Impl.getSemanticAction(action);
        boolean flag3;
        if (number >= 29) {
            flag3 = NotificationCompat$Api29Impl.isContextual(action);
        } else {
            flag3 = false;
        }

        if (number >= 31) {
            flag = NotificationCompat$Api31Impl.isAuthenticationRequired(action);
        }

        if (NotificationCompat$Api23Impl.getIcon(action) == null) {
            number = action.icon;
            if (number != 0) {
                return new NotificationCompat$Action(number, action.title, action.actionIntent, NotificationCompat$Api20Impl.getExtras(action), values, null, flag2, semanticAction, extras, flag3, flag);
            }
        }

        if (NotificationCompat$Api23Impl.getIcon(action) != null) {
            iconCompat = IconCompat.createFromIconOrNullIfZeroResId(NotificationCompat$Api23Impl.getIcon(action));
        }

        return new NotificationCompat$Action(iconCompat, action.title, action.actionIntent, NotificationCompat$Api20Impl.getExtras(action), values, null, flag2, semanticAction, extras, flag3, flag);
    }

    public static int getActionCount(Notification notification) {
        android.app.Notification.Action[] values = notification.actions;
        int number;
        if (values != null) {
            number = values.length;
        } else {
            number = 0;
        }

        return number;
    }

    public static boolean getAllowSystemGeneratedContextualActions(Notification notification) {
        return VERSION.SDK_INT >= 29 ? NotificationCompat$Api29Impl.getAllowSystemGeneratedContextualActions(notification) : false;
    }

    public static boolean getAutoCancel(Notification notification) {
        boolean flag = (notification.flags & 16) != 0;

        return flag;
    }

    public static int getBadgeIconType(Notification notification) {
        return NotificationCompat$Api26Impl.getBadgeIconType(notification);
    }

    public static NotificationCompat$BubbleMetadata getBubbleMetadata(Notification notification) {
        return VERSION.SDK_INT >= 29 ? NotificationCompat$BubbleMetadata.fromPlatform(NotificationCompat$Api29Impl.getBubbleMetadata(notification)) : null;
    }

    public static String getCategory(Notification notification) {
        return notification.category;
    }

    public static String getChannelId(Notification notification) {
        return NotificationCompat$Api26Impl.getChannelId(notification);
    }

    public static int getColor(Notification notification) {
        return notification.color;
    }

    public static CharSequence getContentInfo(Notification notification) {
        return notification.extras.getCharSequence("android.infoText");
    }

    public static CharSequence getContentText(Notification notification) {
        return notification.extras.getCharSequence("android.text");
    }

    public static CharSequence getContentTitle(Notification notification) {
        return notification.extras.getCharSequence("android.title");
    }

    public static Bundle getExtras(Notification notification) {
        return notification.extras;
    }

    public static String getGroup(Notification notification) {
        return NotificationCompat$Api20Impl.getGroup(notification);
    }

    public static int getGroupAlertBehavior(Notification notification) {
        return NotificationCompat$Api26Impl.getGroupAlertBehavior(notification);
    }

    public static boolean getHighPriority(Notification notification) {
        boolean flag = (notification.flags & 128) != 0;

        return flag;
    }

    public static List getInvisibleActions(Notification notification) {
        ArrayList arrayList = new ArrayList();
        Bundle bundle = notification.extras.getBundle("android.car.EXTENSIONS");
        if (bundle == null) {
            return arrayList;
        } else {
            Bundle bundle2 = bundle.getBundle("invisible_actions");
            if (bundle2 != null) {
                for (int index = 0; index < bundle2.size(); index++) {
                    arrayList.add(NotificationCompatJellybean.getActionFromBundle(bundle2.getBundle(Integer.toString(index))));
                }
            }

            return arrayList;
        }
    }

    public static boolean getLocalOnly(Notification notification) {
        boolean flag = (notification.flags & 256) != 0;

        return flag;
    }

    public static LocusIdCompat getLocusId(Notification notification) {
        int number = VERSION.SDK_INT;
        Object value = null;
        LocusIdCompat locusIdCompat = (LocusIdCompat)value;
        if (number >= 29) {
            LocusId locusId = NotificationCompat$Api29Impl.getLocusId(notification);
            if (locusId == null) {
                locusIdCompat = (LocusIdCompat)value;
            } else {
                locusIdCompat = LocusIdCompat.toLocusIdCompat(locusId);
            }
        }

        return locusIdCompat;
    }

    public static Notification[] getNotificationArrayFromBundle(Bundle bundle, String text) {
        Parcelable[] parcelableArray = bundle.getParcelableArray(text);
        if (!(parcelableArray instanceof Notification[]) && parcelableArray != null) {
            Notification[] values = new Notification[parcelableArray.length];

            for (int index = 0; index < parcelableArray.length; index++) {
                values[index] = (Notification)parcelableArray[index];
            }

            bundle.putParcelableArray(text, values);
            return values;
        } else {
            return (Notification[])parcelableArray;
        }
    }

    public static boolean getOngoing(Notification notification) {
        boolean flag = (notification.flags & 2) != 0;

        return flag;
    }

    public static boolean getOnlyAlertOnce(Notification notification) {
        boolean flag = (notification.flags & 8) != 0;

        return flag;
    }

    public static List getPeople(Notification notification) {
        ArrayList arrayList = new ArrayList();
        ArrayList parcelableArrayList = notification.extras.getParcelableArrayList("android.people.list");
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            Iterator iterator = parcelableArrayList.iterator();

            while (iterator.hasNext()) {
                arrayList.add(Person.fromAndroidPerson((android.app.Person)iterator.next()));
            }
        }

        return arrayList;
    }

    public static Notification getPublicVersion(Notification notification) {
        return notification.publicVersion;
    }

    public static CharSequence getSettingsText(Notification notification) {
        return NotificationCompat$Api26Impl.getSettingsText(notification);
    }

    public static String getShortcutId(Notification notification) {
        return NotificationCompat$Api26Impl.getShortcutId(notification);
    }

    public static boolean getShowWhen(Notification notification) {
        return notification.extras.getBoolean("android.showWhen");
    }

    public static String getSortKey(Notification notification) {
        return NotificationCompat$Api20Impl.getSortKey(notification);
    }

    public static CharSequence getSubText(Notification notification) {
        return notification.extras.getCharSequence("android.subText");
    }

    public static long getTimeoutAfter(Notification notification) {
        return NotificationCompat$Api26Impl.getTimeoutAfter(notification);
    }

    public static boolean getUsesChronometer(Notification notification) {
        return notification.extras.getBoolean("android.showChronometer");
    }

    public static int getVisibility(Notification notification) {
        return notification.visibility;
    }

    public static boolean isGroupSummary(Notification notification) {
        boolean flag = (notification.flags & 512) != 0;

        return flag;
    }

    public static Bitmap reduceLargeIconSize(Context context, Bitmap bitmap) {
        return bitmap;
    }
}

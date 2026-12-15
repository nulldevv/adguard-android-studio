package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput.Builder;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Build.VERSION;
import androidx.core.app.NotificationCompat$Extender;
import androidx.core.app.NotificationCompat$CarExtender$Api20Impl;
import androidx.core.app.NotificationCompat$CarExtender$Api29Impl;
import androidx.core.app.NotificationCompat$CarExtender$UnreadConversation;

/** NotificationCompat.java */
public final class NotificationCompat$CarExtender implements NotificationCompat$Extender {
    static final String EXTRA_CAR_EXTENDER = "android.car.EXTENSIONS";
    private static final String EXTRA_COLOR = "app_color";
    private static final String EXTRA_CONVERSATION = "car_conversation";
    static final String EXTRA_INVISIBLE_ACTIONS = "invisible_actions";
    private static final String EXTRA_LARGE_ICON = "large_icon";
    private static final String KEY_AUTHOR = "author";
    private static final String KEY_MESSAGES = "messages";
    private static final String KEY_ON_READ = "on_read";
    private static final String KEY_ON_REPLY = "on_reply";
    private static final String KEY_PARTICIPANTS = "participants";
    private static final String KEY_REMOTE_INPUT = "remote_input";
    private static final String KEY_TEXT = "text";
    private static final String KEY_TIMESTAMP = "timestamp";
    private int mColor = 0;
    private Bitmap mLargeIcon;
    private NotificationCompat$CarExtender$UnreadConversation mUnreadConversation;

    public NotificationCompat$CarExtender() {
    }

    public NotificationCompat$CarExtender(Notification notification) {
        Bundle extras;
        if (NotificationCompat.getExtras(notification) == null) {
            extras = null;
        } else {
            extras = NotificationCompat.getExtras(notification).getBundle("android.car.EXTENSIONS");
        }

        if (extras != null) {
            this.mLargeIcon = (Bitmap)extras.getParcelable("large_icon");
            this.mColor = extras.getInt("app_color", 0);
            this.mUnreadConversation = getUnreadConversationFromBundle(extras.getBundle("car_conversation"));
        }
    }

    private static Bundle getBundleForUnreadConversation(NotificationCompat$CarExtender$UnreadConversation unreadConversation) {
        Bundle bundle = new Bundle();
        String[] participants = unreadConversation.getParticipants();
        int number = 0;
        String participants2;
        if (participants != null && unreadConversation.getParticipants().length > 1) {
            participants2 = unreadConversation.getParticipants()[0];
        } else {
            participants2 = null;
        }

        int messages = unreadConversation.getMessages().length;

        Parcelable[] values;
        for (values = new Parcelable[messages]; number < messages; number++) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("text", unreadConversation.getMessages()[number]);
            bundle2.putString("author", participants2);
            values[number] = bundle2;
        }

        bundle.putParcelableArray("messages", values);
        RemoteInput remoteInput = unreadConversation.getRemoteInput();
        if (remoteInput != null) {
            Builder builder = NotificationCompat$CarExtender$Api20Impl.createBuilder(remoteInput.getResultKey());
            NotificationCompat$CarExtender$Api20Impl.setLabel(builder, remoteInput.getLabel());
            NotificationCompat$CarExtender$Api20Impl.setChoices(builder, remoteInput.getChoices());
            NotificationCompat$CarExtender$Api20Impl.setAllowFreeFormInput(builder, remoteInput.getAllowFreeFormInput());
            NotificationCompat$CarExtender$Api20Impl.addExtras(builder, remoteInput.getExtras());
            bundle.putParcelable("remote_input", NotificationCompat$CarExtender$Api20Impl.castToParcelable(NotificationCompat$CarExtender$Api20Impl.build(builder)));
        }

        bundle.putParcelable("on_reply", unreadConversation.getReplyPendingIntent());
        bundle.putParcelable("on_read", unreadConversation.getReadPendingIntent());
        bundle.putStringArray("participants", unreadConversation.getParticipants());
        bundle.putLong("timestamp", unreadConversation.getLatestTimestamp());
        return bundle;
    }

    private static NotificationCompat$CarExtender$UnreadConversation getUnreadConversationFromBundle(Bundle bundle) {
        Object resultKey = null;
        Object choices = null;
        if (bundle == null) {
            return null;
        } else {
            Parcelable[] parcelableArray = bundle.getParcelableArray("messages");
            byte octet = 0;
            String[] strings;
            if (parcelableArray != null) {
                int number = parcelableArray.length;
                strings = new String[number];
                int number2 = 0;

                while (number2 < number) {
                    Parcelable parcelable = parcelableArray[number2];
                    if (parcelable instanceof Bundle) {
                        String text = ((Bundle)parcelable).getString("text");
                        strings[number2] = text;
                        if (text != null) {
                            number2++;
                            continue;
                        }
                    }

                    return null;
                }
            } else {
                strings = null;
            }

            PendingIntent pendingIntent = (PendingIntent)bundle.getParcelable("on_read");
            PendingIntent pendingIntent2 = (PendingIntent)bundle.getParcelable("on_reply");
            android.app.RemoteInput remoteInput = (android.app.RemoteInput)bundle.getParcelable("remote_input");
            String[] stringArray = bundle.getStringArray("participants");
            NotificationCompat$CarExtender$UnreadConversation unreadConversation = (NotificationCompat$CarExtender$UnreadConversation)resultKey;
            if (stringArray != null) {
                if (stringArray.length != 1) {
                    unreadConversation = (NotificationCompat$CarExtender$UnreadConversation)resultKey;
                } else {
                    RemoteInput remoteInput2 = (RemoteInput)choices;
                    if (remoteInput != null) {
                        resultKey = NotificationCompat$CarExtender$Api20Impl.getResultKey(remoteInput);
                        CharSequence label = NotificationCompat$CarExtender$Api20Impl.getLabel(remoteInput);
                        choices = NotificationCompat$CarExtender$Api20Impl.getChoices(remoteInput);
                        boolean allowFreeFormInput = NotificationCompat$CarExtender$Api20Impl.getAllowFreeFormInput(remoteInput);
                        int editChoicesBeforeSending = octet;
                        if (VERSION.SDK_INT >= 29) {
                            editChoicesBeforeSending = NotificationCompat$CarExtender$Api29Impl.getEditChoicesBeforeSending(remoteInput);
                        }

                        remoteInput2 = new RemoteInput((String)resultKey, label, (CharSequence[])choices, allowFreeFormInput, editChoicesBeforeSending, NotificationCompat$CarExtender$Api20Impl.getExtras(remoteInput), null);
                    }

                    unreadConversation = new NotificationCompat$CarExtender$UnreadConversation(strings, remoteInput2, pendingIntent2, pendingIntent, stringArray, bundle.getLong("timestamp"));
                }
            }

            return unreadConversation;
        }
    }

    public androidx.core.app.NotificationCompat$Builder extend(androidx.core.app.NotificationCompat$Builder builder) {
        Bundle bundle = new Bundle();
        Bitmap mLargeIcon = this.mLargeIcon;
        if (mLargeIcon != null) {
            bundle.putParcelable("large_icon", mLargeIcon);
        }

        int mColor = this.mColor;
        if (mColor != 0) {
            bundle.putInt("app_color", mColor);
        }

        NotificationCompat$CarExtender$UnreadConversation mUnreadConversation = this.mUnreadConversation;
        if (mUnreadConversation != null) {
            bundle.putBundle("car_conversation", getBundleForUnreadConversation(mUnreadConversation));
        }

        builder.getExtras().putBundle("android.car.EXTENSIONS", bundle);
        return builder;
    }

    public int getColor() {
        return this.mColor;
    }

    public Bitmap getLargeIcon() {
        return this.mLargeIcon;
    }

    public NotificationCompat$CarExtender$UnreadConversation getUnreadConversation() {
        return this.mUnreadConversation;
    }

    public NotificationCompat$CarExtender setColor(int mColor) {
        this.mColor = mColor;
        return this;
    }

    public NotificationCompat$CarExtender setLargeIcon(Bitmap mLargeIcon) {
        this.mLargeIcon = mLargeIcon;
        return this;
    }

    public NotificationCompat$CarExtender setUnreadConversation(NotificationCompat$CarExtender$UnreadConversation mUnreadConversation) {
        this.mUnreadConversation = mUnreadConversation;
        return this;
    }
}

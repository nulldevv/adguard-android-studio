package androidx.core.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build.VERSION;
import android.provider.Settings.System;
import androidx.core.app.NotificationChannelCompat$Api26Impl;
import androidx.core.app.NotificationChannelCompat$Api29Impl;
import androidx.core.app.NotificationChannelCompat$Api30Impl;
import androidx.core.app.NotificationChannelCompat$Builder;
import androidx.core.util.Preconditions;

public class NotificationChannelCompat {
    public static final String DEFAULT_CHANNEL_ID = "miscellaneous";
    private static final int DEFAULT_LIGHT_COLOR = 0;
    private static final boolean DEFAULT_SHOW_BADGE = true;
    AudioAttributes mAudioAttributes;
    private boolean mBypassDnd;
    private boolean mCanBubble;
    String mConversationId;
    String mDescription;
    String mGroupId;
    final String mId;
    int mImportance;
    private boolean mImportantConversation;
    int mLightColor;
    boolean mLights;
    private int mLockscreenVisibility;
    CharSequence mName;
    String mParentId;
    boolean mShowBadge = true;
    Uri mSound = System.DEFAULT_NOTIFICATION_URI;
    boolean mVibrationEnabled;
    long[] mVibrationPattern;

    public NotificationChannelCompat(NotificationChannel notificationChannel) {
        this(NotificationChannelCompat$Api26Impl.getId(notificationChannel), NotificationChannelCompat$Api26Impl.getImportance(notificationChannel));
        this.mName = NotificationChannelCompat$Api26Impl.getName(notificationChannel);
        this.mDescription = NotificationChannelCompat$Api26Impl.getDescription(notificationChannel);
        this.mGroupId = NotificationChannelCompat$Api26Impl.getGroup(notificationChannel);
        this.mShowBadge = NotificationChannelCompat$Api26Impl.canShowBadge(notificationChannel);
        this.mSound = NotificationChannelCompat$Api26Impl.getSound(notificationChannel);
        this.mAudioAttributes = NotificationChannelCompat$Api26Impl.getAudioAttributes(notificationChannel);
        this.mLights = NotificationChannelCompat$Api26Impl.shouldShowLights(notificationChannel);
        this.mLightColor = NotificationChannelCompat$Api26Impl.getLightColor(notificationChannel);
        this.mVibrationEnabled = NotificationChannelCompat$Api26Impl.shouldVibrate(notificationChannel);
        this.mVibrationPattern = NotificationChannelCompat$Api26Impl.getVibrationPattern(notificationChannel);
        int number = VERSION.SDK_INT;
        if (number >= 30) {
            this.mParentId = NotificationChannelCompat$Api30Impl.getParentChannelId(notificationChannel);
            this.mConversationId = NotificationChannelCompat$Api30Impl.getConversationId(notificationChannel);
        }

        this.mBypassDnd = NotificationChannelCompat$Api26Impl.canBypassDnd(notificationChannel);
        this.mLockscreenVisibility = NotificationChannelCompat$Api26Impl.getLockscreenVisibility(notificationChannel);
        if (number >= 29) {
            this.mCanBubble = NotificationChannelCompat$Api29Impl.canBubble(notificationChannel);
        }

        if (number >= 30) {
            this.mImportantConversation = NotificationChannelCompat$Api30Impl.isImportantConversation(notificationChannel);
        }
    }

    public NotificationChannelCompat(String text, int mImportance) {
        this.mLightColor = 0;
        this.mId = (String)Preconditions.checkNotNull(text);
        this.mImportance = mImportance;
        this.mAudioAttributes = Notification.AUDIO_ATTRIBUTES_DEFAULT;
    }

    public boolean canBubble() {
        return this.mCanBubble;
    }

    public boolean canBypassDnd() {
        return this.mBypassDnd;
    }

    public boolean canShowBadge() {
        return this.mShowBadge;
    }

    public AudioAttributes getAudioAttributes() {
        return this.mAudioAttributes;
    }

    public String getConversationId() {
        return this.mConversationId;
    }

    public String getDescription() {
        return this.mDescription;
    }

    public String getGroup() {
        return this.mGroupId;
    }

    public String getId() {
        return this.mId;
    }

    public int getImportance() {
        return this.mImportance;
    }

    public int getLightColor() {
        return this.mLightColor;
    }

    public int getLockscreenVisibility() {
        return this.mLockscreenVisibility;
    }

    public CharSequence getName() {
        return this.mName;
    }

    public NotificationChannel getNotificationChannel() {
        int number = VERSION.SDK_INT;
        NotificationChannel notificationChannel = NotificationChannelCompat$Api26Impl.createNotificationChannel(this.mId, this.mName, this.mImportance);
        NotificationChannelCompat$Api26Impl.setDescription(notificationChannel, this.mDescription);
        NotificationChannelCompat$Api26Impl.setGroup(notificationChannel, this.mGroupId);
        NotificationChannelCompat$Api26Impl.setShowBadge(notificationChannel, this.mShowBadge);
        NotificationChannelCompat$Api26Impl.setSound(notificationChannel, this.mSound, this.mAudioAttributes);
        NotificationChannelCompat$Api26Impl.enableLights(notificationChannel, this.mLights);
        NotificationChannelCompat$Api26Impl.setLightColor(notificationChannel, this.mLightColor);
        NotificationChannelCompat$Api26Impl.setVibrationPattern(notificationChannel, this.mVibrationPattern);
        NotificationChannelCompat$Api26Impl.enableVibration(notificationChannel, this.mVibrationEnabled);
        if (number >= 30) {
            String mParentId = this.mParentId;
            if (mParentId != null) {
                String mConversationId = this.mConversationId;
                if (mConversationId != null) {
                    NotificationChannelCompat$Api30Impl.setConversationId(notificationChannel, mParentId, mConversationId);
                }
            }
        }

        return notificationChannel;
    }

    public String getParentChannelId() {
        return this.mParentId;
    }

    public Uri getSound() {
        return this.mSound;
    }

    public long[] getVibrationPattern() {
        return this.mVibrationPattern;
    }

    public boolean isImportantConversation() {
        return this.mImportantConversation;
    }

    public boolean shouldShowLights() {
        return this.mLights;
    }

    public boolean shouldVibrate() {
        return this.mVibrationEnabled;
    }

    public NotificationChannelCompat$Builder toBuilder() {
        return new NotificationChannelCompat$Builder(this.mId, this.mImportance)
            .setName(this.mName)
            .setDescription(this.mDescription)
            .setGroup(this.mGroupId)
            .setShowBadge(this.mShowBadge)
            .setSound(this.mSound, this.mAudioAttributes)
            .setLightsEnabled(this.mLights)
            .setLightColor(this.mLightColor)
            .setVibrationEnabled(this.mVibrationEnabled)
            .setVibrationPattern(this.mVibrationPattern)
            .setConversationId(this.mParentId, this.mConversationId);
    }
}

package androidx.media.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Notification.MediaStyle;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.widget.RemoteViews;
import androidx.core.app.NotificationBuilderWithBuilderAccessor;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationCompat$Action;
import androidx.core.app.NotificationCompat$Builder;
import androidx.core.app.NotificationCompat$Style;
import androidx.media.R.id;
import androidx.media.R.integer;
import androidx.media.R.layout;

/** NotificationCompat.java */
public class NotificationCompat$MediaStyle extends NotificationCompat$Style {
    private static final int MAX_MEDIA_BUTTONS = 5;
    private static final int MAX_MEDIA_BUTTONS_IN_COMPACT = 3;
    int[] mActionsToShowInCompact = null;
    PendingIntent mCancelButtonIntent;
    boolean mShowCancelButton;
    MediaSessionCompat$Token mToken;

    public NotificationCompat$MediaStyle() {
    }

    public NotificationCompat$MediaStyle(NotificationCompat$Builder builder) {
        this.setBuilder(builder);
    }

    private RemoteViews generateMediaActionButton(NotificationCompat$Action action) {
        boolean flag = action.getActionIntent() == null;

        RemoteViews remoteViews = new RemoteViews(super.mBuilder.mContext.getPackageName(), layout.notification_media_action);
        remoteViews.setImageViewResource(id.action0, action.getIcon());
        if (!flag) {
            remoteViews.setOnClickPendingIntent(id.action0, action.getActionIntent());
        }

        remoteViews.setContentDescription(id.action0, action.getTitle());
        return remoteViews;
    }

    public static MediaSessionCompat$Token getMediaSession(Notification notification) {
        Bundle extras = NotificationCompat.getExtras(notification);
        if (extras != null) {
            Parcelable parcelable = extras.getParcelable("android.mediaSession");
            if (parcelable != null) {
                return MediaSessionCompat$Token.a(parcelable);
            }
        }

        return null;
    }

    public void apply(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
        notificationBuilderWithBuilderAccessor.getBuilder().setStyle(this.fillInMediaStyle(new MediaStyle()));
    }

    public MediaStyle fillInMediaStyle(MediaStyle mediaStyle) {
        int[] mActionsToShowInCompact = this.mActionsToShowInCompact;
        if (mActionsToShowInCompact != null) {
            mediaStyle.setShowActionsInCompactView(mActionsToShowInCompact);
        }

        MediaSessionCompat$Token mToken = this.mToken;
        if (mToken != null) {
            mediaStyle.setMediaSession((android.media.session.MediaSession.Token)mToken.e());
        }

        return mediaStyle;
    }

    public RemoteViews generateBigContentView() {
        int number = Math.min(super.mBuilder.mActions.size(), 5);
        RemoteViews remoteViews = this.applyStandardTemplate(false, this.getBigContentViewLayoutResource(number), false);
        remoteViews.removeAllViews(id.media_actions);
        if (number > 0) {
            for (int index = 0; index < number; index++) {
                RemoteViews remoteViews2 = this.generateMediaActionButton((NotificationCompat$Action)super.mBuilder.mActions.get(index));
                remoteViews.addView(id.media_actions, remoteViews2);
            }
        }

        if (this.mShowCancelButton) {
            remoteViews.setViewVisibility(id.cancel_action, 0);
            remoteViews.setInt(id.cancel_action, "setAlpha", super.mBuilder.mContext.getResources().getInteger(integer.cancel_button_image_alpha));
            remoteViews.setOnClickPendingIntent(id.cancel_action, this.mCancelButtonIntent);
        } else {
            remoteViews.setViewVisibility(id.cancel_action, 8);
        }

        return remoteViews;
    }

    public RemoteViews generateContentView() {
        RemoteViews remoteViews = this.applyStandardTemplate(false, this.getContentViewLayoutResource(), true);
        int number = super.mBuilder.mActions.size();
        int[] mActionsToShowInCompact = this.mActionsToShowInCompact;
        int number2;
        if (mActionsToShowInCompact == null) {
            number2 = 0;
        } else {
            number2 = Math.min(mActionsToShowInCompact.length, 3);
        }

        remoteViews.removeAllViews(id.media_actions);
        if (number2 > 0) {
            for (int index = 0; index < number2; index++) {
                if (index >= number) {
                    throw new IllegalArgumentException(String.format("setShowActionsInCompactView: action %d out of bounds (max %d)", index, number - 1));
                }

                RemoteViews remoteViews2 = this.generateMediaActionButton((NotificationCompat$Action)super.mBuilder.mActions.get(this.mActionsToShowInCompact[index]));
                remoteViews.addView(id.media_actions, remoteViews2);
            }
        }

        if (this.mShowCancelButton) {
            remoteViews.setViewVisibility(id.end_padder, 8);
            remoteViews.setViewVisibility(id.cancel_action, 0);
            remoteViews.setOnClickPendingIntent(id.cancel_action, this.mCancelButtonIntent);
            remoteViews.setInt(id.cancel_action, "setAlpha", super.mBuilder.mContext.getResources().getInteger(integer.cancel_button_image_alpha));
        } else {
            remoteViews.setViewVisibility(id.end_padder, 0);
            remoteViews.setViewVisibility(id.cancel_action, 8);
        }

        return remoteViews;
    }

    public int getBigContentViewLayoutResource(int number) {
        if (number <= 3) {
            number = layout.notification_template_big_media_narrow;
        } else {
            number = layout.notification_template_big_media;
        }

        return number;
    }

    public int getContentViewLayoutResource() {
        return layout.notification_template_media;
    }

    public RemoteViews makeBigContentView(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
        return null;
    }

    public RemoteViews makeContentView(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor) {
        return null;
    }

    public NotificationCompat$MediaStyle setCancelButtonIntent(PendingIntent mCancelButtonIntent) {
        this.mCancelButtonIntent = mCancelButtonIntent;
        return this;
    }

    public NotificationCompat$MediaStyle setMediaSession(MediaSessionCompat$Token mToken) {
        this.mToken = mToken;
        return this;
    }

    public NotificationCompat$MediaStyle setShowActionsInCompactView(int... mActionsToShowInCompact) {
        this.mActionsToShowInCompact = mActionsToShowInCompact;
        return this;
    }

    public NotificationCompat$MediaStyle setShowCancelButton(boolean flag) {
        return this;
    }
}

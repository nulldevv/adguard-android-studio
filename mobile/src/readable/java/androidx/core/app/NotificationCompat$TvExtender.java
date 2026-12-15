package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.app.NotificationCompat$Builder;
import androidx.core.app.NotificationCompat$Extender;

/** NotificationCompat.java */
public final class NotificationCompat$TvExtender implements NotificationCompat$Extender {
    static final String EXTRA_CHANNEL_ID = "channel_id";
    static final String EXTRA_CONTENT_INTENT = "content_intent";
    static final String EXTRA_DELETE_INTENT = "delete_intent";
    private static final String EXTRA_FLAGS = "flags";
    static final String EXTRA_SUPPRESS_SHOW_OVER_APPS = "suppressShowOverApps";
    static final String EXTRA_TV_EXTENDER = "android.tv.EXTENSIONS";
    private static final int FLAG_AVAILABLE_ON_TV = 1;
    private static final String TAG = "TvExtender";
    private String mChannelId;
    private PendingIntent mContentIntent;
    private PendingIntent mDeleteIntent;
    private int mFlags;
    private boolean mSuppressShowOverApps;

    public NotificationCompat$TvExtender() {
        this.mFlags = 1;
    }

    public NotificationCompat$TvExtender(Notification notification) {
        Bundle bundle = notification.extras;
        Bundle bundle2;
        if (bundle == null) {
            bundle2 = null;
        } else {
            bundle2 = bundle.getBundle("android.tv.EXTENSIONS");
        }

        if (bundle2 != null) {
            this.mFlags = bundle2.getInt("flags");
            this.mChannelId = bundle2.getString("channel_id");
            this.mSuppressShowOverApps = bundle2.getBoolean("suppressShowOverApps");
            this.mContentIntent = (PendingIntent)bundle2.getParcelable("content_intent");
            this.mDeleteIntent = (PendingIntent)bundle2.getParcelable("delete_intent");
        }
    }

    public NotificationCompat$Builder extend(NotificationCompat$Builder builder) {
        Bundle bundle = new Bundle();
        bundle.putInt("flags", this.mFlags);
        bundle.putString("channel_id", this.mChannelId);
        bundle.putBoolean("suppressShowOverApps", this.mSuppressShowOverApps);
        PendingIntent mContentIntent = this.mContentIntent;
        if (mContentIntent != null) {
            bundle.putParcelable("content_intent", mContentIntent);
        }

        mContentIntent = this.mDeleteIntent;
        if (mContentIntent != null) {
            bundle.putParcelable("delete_intent", mContentIntent);
        }

        builder.getExtras().putBundle("android.tv.EXTENSIONS", bundle);
        return builder;
    }

    public String getChannelId() {
        return this.mChannelId;
    }

    public PendingIntent getContentIntent() {
        return this.mContentIntent;
    }

    public PendingIntent getDeleteIntent() {
        return this.mDeleteIntent;
    }

    public boolean isAvailableOnTv() {
        int mFlags = this.mFlags;
        boolean flag = true;
        if ((mFlags & 1) == 0) {
            flag = false;
        }

        return flag;
    }

    public boolean isSuppressShowOverApps() {
        return this.mSuppressShowOverApps;
    }

    public NotificationCompat$TvExtender setChannelId(String mChannelId) {
        this.mChannelId = mChannelId;
        return this;
    }

    public NotificationCompat$TvExtender setContentIntent(PendingIntent mContentIntent) {
        this.mContentIntent = mContentIntent;
        return this;
    }

    public NotificationCompat$TvExtender setDeleteIntent(PendingIntent mDeleteIntent) {
        this.mDeleteIntent = mDeleteIntent;
        return this;
    }

    public NotificationCompat$TvExtender setSuppressShowOverApps(boolean mSuppressShowOverApps) {
        this.mSuppressShowOverApps = mSuppressShowOverApps;
        return this;
    }
}

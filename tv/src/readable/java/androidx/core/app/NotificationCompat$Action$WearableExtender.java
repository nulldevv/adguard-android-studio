package androidx.core.app;

import android.os.Bundle;
import androidx.core.app.NotificationCompat$Action;
import androidx.core.app.NotificationCompat$Action$Builder;
import androidx.core.app.NotificationCompat$Action$Extender;

/** NotificationCompat.java */
public final class NotificationCompat$Action$WearableExtender implements NotificationCompat$Action$Extender {
    private static final int DEFAULT_FLAGS = 1;
    private static final String EXTRA_WEARABLE_EXTENSIONS = "android.wearable.EXTENSIONS";
    private static final int FLAG_AVAILABLE_OFFLINE = 1;
    private static final int FLAG_HINT_DISPLAY_INLINE = 4;
    private static final int FLAG_HINT_LAUNCHES_ACTIVITY = 2;
    private static final String KEY_CANCEL_LABEL = "cancelLabel";
    private static final String KEY_CONFIRM_LABEL = "confirmLabel";
    private static final String KEY_FLAGS = "flags";
    private static final String KEY_IN_PROGRESS_LABEL = "inProgressLabel";
    private CharSequence mCancelLabel;
    private CharSequence mConfirmLabel;
    private int mFlags = 1;
    private CharSequence mInProgressLabel;

    public NotificationCompat$Action$WearableExtender() {
    }

    public NotificationCompat$Action$WearableExtender(NotificationCompat$Action action) {
        Bundle extras = action.getExtras().getBundle("android.wearable.EXTENSIONS");
        if (extras != null) {
            this.mFlags = extras.getInt("flags", 1);
            this.mInProgressLabel = extras.getCharSequence("inProgressLabel");
            this.mConfirmLabel = extras.getCharSequence("confirmLabel");
            this.mCancelLabel = extras.getCharSequence("cancelLabel");
        }
    }

    private void setFlag(int number, boolean flag) {
        if (flag) {
            this.mFlags |= number;
        } else {
            this.mFlags &= ~number;
        }
    }

    public NotificationCompat$Action$WearableExtender clone() {
        NotificationCompat$Action$WearableExtender wearableExtender = new NotificationCompat$Action$WearableExtender();
        wearableExtender.mFlags = this.mFlags;
        wearableExtender.mInProgressLabel = this.mInProgressLabel;
        wearableExtender.mConfirmLabel = this.mConfirmLabel;
        wearableExtender.mCancelLabel = this.mCancelLabel;
        return wearableExtender;
    }

    public NotificationCompat$Action$Builder extend(NotificationCompat$Action$Builder builder) {
        Bundle bundle = new Bundle();
        int mFlags = this.mFlags;
        if (mFlags != 1) {
            bundle.putInt("flags", mFlags);
        }

        CharSequence mInProgressLabel = this.mInProgressLabel;
        if (mInProgressLabel != null) {
            bundle.putCharSequence("inProgressLabel", mInProgressLabel);
        }

        mInProgressLabel = this.mConfirmLabel;
        if (mInProgressLabel != null) {
            bundle.putCharSequence("confirmLabel", mInProgressLabel);
        }

        mInProgressLabel = this.mCancelLabel;
        if (mInProgressLabel != null) {
            bundle.putCharSequence("cancelLabel", mInProgressLabel);
        }

        builder.getExtras().putBundle("android.wearable.EXTENSIONS", bundle);
        return builder;
    }

    public CharSequence getCancelLabel() {
        return this.mCancelLabel;
    }

    public CharSequence getConfirmLabel() {
        return this.mConfirmLabel;
    }

    public boolean getHintDisplayActionInline() {
        boolean flag = (this.mFlags & 4) != 0;

        return flag;
    }

    public boolean getHintLaunchesActivity() {
        boolean flag = (this.mFlags & 2) != 0;

        return flag;
    }

    public CharSequence getInProgressLabel() {
        return this.mInProgressLabel;
    }

    public boolean isAvailableOffline() {
        int mFlags = this.mFlags;
        boolean flag = true;
        if ((mFlags & 1) == 0) {
            flag = false;
        }

        return flag;
    }

    public NotificationCompat$Action$WearableExtender setAvailableOffline(boolean flag) {
        this.setFlag(1, flag);
        return this;
    }

    public NotificationCompat$Action$WearableExtender setCancelLabel(CharSequence mCancelLabel) {
        this.mCancelLabel = mCancelLabel;
        return this;
    }

    public NotificationCompat$Action$WearableExtender setConfirmLabel(CharSequence mConfirmLabel) {
        this.mConfirmLabel = mConfirmLabel;
        return this;
    }

    public NotificationCompat$Action$WearableExtender setHintDisplayActionInline(boolean flag) {
        this.setFlag(4, flag);
        return this;
    }

    public NotificationCompat$Action$WearableExtender setHintLaunchesActivity(boolean flag) {
        this.setFlag(2, flag);
        return this;
    }

    public NotificationCompat$Action$WearableExtender setInProgressLabel(CharSequence mInProgressLabel) {
        this.mInProgressLabel = mInProgressLabel;
        return this;
    }
}

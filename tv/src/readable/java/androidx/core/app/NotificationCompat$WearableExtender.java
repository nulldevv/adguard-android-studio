package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Notification.Action.Builder;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Build.VERSION;
import androidx.core.app.NotificationCompat$Action;
import androidx.core.app.NotificationCompat$Extender;
import androidx.core.app.NotificationCompat$WearableExtender$Api20Impl;
import androidx.core.app.NotificationCompat$WearableExtender$Api23Impl;
import androidx.core.app.NotificationCompat$WearableExtender$Api24Impl;
import androidx.core.app.NotificationCompat$WearableExtender$Api31Impl;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/** NotificationCompat.java */
public final class NotificationCompat$WearableExtender implements NotificationCompat$Extender {
    private static final int DEFAULT_CONTENT_ICON_GRAVITY = 8388613;
    private static final int DEFAULT_FLAGS = 1;
    private static final int DEFAULT_GRAVITY = 80;
    private static final String EXTRA_WEARABLE_EXTENSIONS = "android.wearable.EXTENSIONS";
    private static final int FLAG_BIG_PICTURE_AMBIENT = 32;
    private static final int FLAG_CONTENT_INTENT_AVAILABLE_OFFLINE = 1;
    private static final int FLAG_HINT_AVOID_BACKGROUND_CLIPPING = 16;
    private static final int FLAG_HINT_CONTENT_INTENT_LAUNCHES_ACTIVITY = 64;
    private static final int FLAG_HINT_HIDE_ICON = 2;
    private static final int FLAG_HINT_SHOW_BACKGROUND_ONLY = 4;
    private static final int FLAG_START_SCROLL_BOTTOM = 8;
    private static final String KEY_ACTIONS = "actions";
    private static final String KEY_BACKGROUND = "background";
    private static final String KEY_BRIDGE_TAG = "bridgeTag";
    private static final String KEY_CONTENT_ACTION_INDEX = "contentActionIndex";
    private static final String KEY_CONTENT_ICON = "contentIcon";
    private static final String KEY_CONTENT_ICON_GRAVITY = "contentIconGravity";
    private static final String KEY_CUSTOM_CONTENT_HEIGHT = "customContentHeight";
    private static final String KEY_CUSTOM_SIZE_PRESET = "customSizePreset";
    private static final String KEY_DISMISSAL_ID = "dismissalId";
    private static final String KEY_DISPLAY_INTENT = "displayIntent";
    private static final String KEY_FLAGS = "flags";
    private static final String KEY_GRAVITY = "gravity";
    private static final String KEY_HINT_SCREEN_TIMEOUT = "hintScreenTimeout";
    private static final String KEY_PAGES = "pages";
    public static final int SCREEN_TIMEOUT_LONG = -1;
    public static final int SCREEN_TIMEOUT_SHORT = 0;
    public static final int SIZE_DEFAULT = 0;
    public static final int SIZE_FULL_SCREEN = 5;
    public static final int SIZE_LARGE = 4;
    public static final int SIZE_MEDIUM = 3;
    public static final int SIZE_SMALL = 2;
    public static final int SIZE_XSMALL = 1;
    public static final int UNSET_ACTION_INDEX = -1;
    private ArrayList mActions = new ArrayList();
    private Bitmap mBackground;
    private String mBridgeTag;
    private int mContentActionIndex;
    private int mContentIcon;
    private int mContentIconGravity;
    private int mCustomContentHeight;
    private int mCustomSizePreset;
    private String mDismissalId;
    private PendingIntent mDisplayIntent;
    private int mFlags = 1;
    private int mGravity;
    private int mHintScreenTimeout;
    private ArrayList mPages = new ArrayList();

    public NotificationCompat$WearableExtender() {
        this.mContentIconGravity = 8388613;
        this.mContentActionIndex = -1;
        this.mCustomSizePreset = 0;
        this.mGravity = 80;
    }

    public NotificationCompat$WearableExtender(Notification notification) {
        this.mContentIconGravity = 8388613;
        this.mContentActionIndex = -1;
        this.mCustomSizePreset = 0;
        this.mGravity = 80;
        Bundle extras = NotificationCompat.getExtras(notification);
        Bundle bundle;
        if (extras != null) {
            bundle = extras.getBundle("android.wearable.EXTENSIONS");
        } else {
            bundle = null;
        }

        if (bundle != null) {
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("actions");
            if (parcelableArrayList != null) {
                int number = parcelableArrayList.size();
                NotificationCompat$Action[] values = new NotificationCompat$Action[number];

                for (int index = 0; index < number; index++) {
                    values[index] = NotificationCompat$WearableExtender$Api20Impl.getActionCompatFromAction(parcelableArrayList, index);
                }

                Collections.addAll(this.mActions, values);
            }

            this.mFlags = bundle.getInt("flags", 1);
            this.mDisplayIntent = (PendingIntent)bundle.getParcelable("displayIntent");
            Notification[] notificationArrayFromBundle = NotificationCompat.getNotificationArrayFromBundle(bundle, "pages");
            if (notificationArrayFromBundle != null) {
                Collections.addAll(this.mPages, notificationArrayFromBundle);
            }

            this.mBackground = (Bitmap)bundle.getParcelable("background");
            this.mContentIcon = bundle.getInt("contentIcon");
            this.mContentIconGravity = bundle.getInt("contentIconGravity", 8388613);
            this.mContentActionIndex = bundle.getInt("contentActionIndex", -1);
            this.mCustomSizePreset = bundle.getInt("customSizePreset", 0);
            this.mCustomContentHeight = bundle.getInt("customContentHeight");
            this.mGravity = bundle.getInt("gravity", 80);
            this.mHintScreenTimeout = bundle.getInt("hintScreenTimeout");
            this.mDismissalId = bundle.getString("dismissalId");
            this.mBridgeTag = bundle.getString("bridgeTag");
        }
    }

    private static android.app.Notification.Action getActionFromActionCompat(NotificationCompat$Action action) {
        int number = VERSION.SDK_INT;
        IconCompat iconCompat = action.getIconCompat();
        Icon icon;
        if (iconCompat == null) {
            icon = null;
        } else {
            icon = iconCompat.toIcon();
        }

        Builder builder = NotificationCompat$WearableExtender$Api23Impl.createBuilder(icon, action.getTitle(), action.getActionIntent());
        Bundle bundle;
        if (action.getExtras() != null) {
            bundle = new Bundle(action.getExtras());
        } else {
            bundle = new Bundle();
        }

        bundle.putBoolean("android.support.allowGeneratedReplies", action.getAllowGeneratedReplies());
        NotificationCompat$WearableExtender$Api24Impl.setAllowGeneratedReplies(builder, action.getAllowGeneratedReplies());
        if (number >= 31) {
            NotificationCompat$WearableExtender$Api31Impl.setAuthenticationRequired(builder, action.isAuthenticationRequired());
        }

        NotificationCompat$WearableExtender$Api20Impl.addExtras(builder, bundle);
        RemoteInput[] remoteInputs = action.getRemoteInputs();
        if (remoteInputs != null) {
            android.app.RemoteInput[] values = RemoteInput.fromCompat(remoteInputs);
            int number2 = values.length;

            for (int index = 0; index < number2; index++) {
                NotificationCompat$WearableExtender$Api20Impl.addRemoteInput(builder, values[index]);
            }
        }

        return NotificationCompat$WearableExtender$Api20Impl.build(builder);
    }

    private void setFlag(int number, boolean flag) {
        if (flag) {
            this.mFlags |= number;
        } else {
            this.mFlags &= ~number;
        }
    }

    public NotificationCompat$WearableExtender addAction(NotificationCompat$Action action) {
        this.mActions.add(action);
        return this;
    }

    public NotificationCompat$WearableExtender addActions(List list) {
        this.mActions.addAll(list);
        return this;
    }

    public NotificationCompat$WearableExtender addPage(Notification notification) {
        this.mPages.add(notification);
        return this;
    }

    public NotificationCompat$WearableExtender addPages(List list) {
        this.mPages.addAll(list);
        return this;
    }

    public NotificationCompat$WearableExtender clearActions() {
        this.mActions.clear();
        return this;
    }

    public NotificationCompat$WearableExtender clearPages() {
        this.mPages.clear();
        return this;
    }

    public NotificationCompat$WearableExtender clone() {
        NotificationCompat$WearableExtender wearableExtender = new NotificationCompat$WearableExtender();
        wearableExtender.mActions = new ArrayList(this.mActions);
        wearableExtender.mFlags = this.mFlags;
        wearableExtender.mDisplayIntent = this.mDisplayIntent;
        wearableExtender.mPages = new ArrayList(this.mPages);
        wearableExtender.mBackground = this.mBackground;
        wearableExtender.mContentIcon = this.mContentIcon;
        wearableExtender.mContentIconGravity = this.mContentIconGravity;
        wearableExtender.mContentActionIndex = this.mContentActionIndex;
        wearableExtender.mCustomSizePreset = this.mCustomSizePreset;
        wearableExtender.mCustomContentHeight = this.mCustomContentHeight;
        wearableExtender.mGravity = this.mGravity;
        wearableExtender.mHintScreenTimeout = this.mHintScreenTimeout;
        wearableExtender.mDismissalId = this.mDismissalId;
        wearableExtender.mBridgeTag = this.mBridgeTag;
        return wearableExtender;
    }

    public androidx.core.app.NotificationCompat$Builder extend(androidx.core.app.NotificationCompat$Builder builder) {
        Bundle bundle = new Bundle();
        if (!this.mActions.isEmpty()) {
            ArrayList arrayList = new ArrayList(this.mActions.size());
            Iterator iterator = this.mActions.iterator();

            while (iterator.hasNext()) {
                arrayList.add(getActionFromActionCompat((NotificationCompat$Action)iterator.next()));
            }

            bundle.putParcelableArrayList("actions", arrayList);
        }

        int mFlags = this.mFlags;
        if (mFlags != 1) {
            bundle.putInt("flags", mFlags);
        }

        PendingIntent mDisplayIntent = this.mDisplayIntent;
        if (mDisplayIntent != null) {
            bundle.putParcelable("displayIntent", mDisplayIntent);
        }

        if (!this.mPages.isEmpty()) {
            ArrayList mPages = this.mPages;
            bundle.putParcelableArray("pages", (Parcelable[])mPages.toArray(new Notification[mPages.size()]));
        }

        Bitmap mBackground = this.mBackground;
        if (mBackground != null) {
            bundle.putParcelable("background", mBackground);
        }

        mFlags = this.mContentIcon;
        if (mFlags != 0) {
            bundle.putInt("contentIcon", mFlags);
        }

        mFlags = this.mContentIconGravity;
        if (mFlags != 8388613) {
            bundle.putInt("contentIconGravity", mFlags);
        }

        mFlags = this.mContentActionIndex;
        if (mFlags != -1) {
            bundle.putInt("contentActionIndex", mFlags);
        }

        mFlags = this.mCustomSizePreset;
        if (mFlags != 0) {
            bundle.putInt("customSizePreset", mFlags);
        }

        mFlags = this.mCustomContentHeight;
        if (mFlags != 0) {
            bundle.putInt("customContentHeight", mFlags);
        }

        mFlags = this.mGravity;
        if (mFlags != 80) {
            bundle.putInt("gravity", mFlags);
        }

        mFlags = this.mHintScreenTimeout;
        if (mFlags != 0) {
            bundle.putInt("hintScreenTimeout", mFlags);
        }

        String mDismissalId = this.mDismissalId;
        if (mDismissalId != null) {
            bundle.putString("dismissalId", mDismissalId);
        }

        String mBridgeTag = this.mBridgeTag;
        if (mBridgeTag != null) {
            bundle.putString("bridgeTag", mBridgeTag);
        }

        builder.getExtras().putBundle("android.wearable.EXTENSIONS", bundle);
        return builder;
    }

    public List getActions() {
        return this.mActions;
    }

    public Bitmap getBackground() {
        return this.mBackground;
    }

    public String getBridgeTag() {
        return this.mBridgeTag;
    }

    public int getContentAction() {
        return this.mContentActionIndex;
    }

    public int getContentIcon() {
        return this.mContentIcon;
    }

    public int getContentIconGravity() {
        return this.mContentIconGravity;
    }

    public boolean getContentIntentAvailableOffline() {
        int mFlags = this.mFlags;
        boolean flag = true;
        if ((mFlags & 1) == 0) {
            flag = false;
        }

        return flag;
    }

    public int getCustomContentHeight() {
        return this.mCustomContentHeight;
    }

    public int getCustomSizePreset() {
        return this.mCustomSizePreset;
    }

    public String getDismissalId() {
        return this.mDismissalId;
    }

    public PendingIntent getDisplayIntent() {
        return this.mDisplayIntent;
    }

    public int getGravity() {
        return this.mGravity;
    }

    public boolean getHintAmbientBigPicture() {
        boolean flag = (this.mFlags & 32) != 0;

        return flag;
    }

    public boolean getHintAvoidBackgroundClipping() {
        boolean flag = (this.mFlags & 16) != 0;

        return flag;
    }

    public boolean getHintContentIntentLaunchesActivity() {
        boolean flag = (this.mFlags & 64) != 0;

        return flag;
    }

    public boolean getHintHideIcon() {
        boolean flag = (this.mFlags & 2) != 0;

        return flag;
    }

    public int getHintScreenTimeout() {
        return this.mHintScreenTimeout;
    }

    public boolean getHintShowBackgroundOnly() {
        boolean flag = (this.mFlags & 4) != 0;

        return flag;
    }

    public List getPages() {
        return this.mPages;
    }

    public boolean getStartScrollBottom() {
        boolean flag = (this.mFlags & 8) != 0;

        return flag;
    }

    public NotificationCompat$WearableExtender setBackground(Bitmap mBackground) {
        this.mBackground = mBackground;
        return this;
    }

    public NotificationCompat$WearableExtender setBridgeTag(String mBridgeTag) {
        this.mBridgeTag = mBridgeTag;
        return this;
    }

    public NotificationCompat$WearableExtender setContentAction(int mContentActionIndex) {
        this.mContentActionIndex = mContentActionIndex;
        return this;
    }

    public NotificationCompat$WearableExtender setContentIcon(int mContentIcon) {
        this.mContentIcon = mContentIcon;
        return this;
    }

    public NotificationCompat$WearableExtender setContentIconGravity(int mContentIconGravity) {
        this.mContentIconGravity = mContentIconGravity;
        return this;
    }

    public NotificationCompat$WearableExtender setContentIntentAvailableOffline(boolean flag) {
        this.setFlag(1, flag);
        return this;
    }

    public NotificationCompat$WearableExtender setCustomContentHeight(int mCustomContentHeight) {
        this.mCustomContentHeight = mCustomContentHeight;
        return this;
    }

    public NotificationCompat$WearableExtender setCustomSizePreset(int mCustomSizePreset) {
        this.mCustomSizePreset = mCustomSizePreset;
        return this;
    }

    public NotificationCompat$WearableExtender setDismissalId(String mDismissalId) {
        this.mDismissalId = mDismissalId;
        return this;
    }

    public NotificationCompat$WearableExtender setDisplayIntent(PendingIntent mDisplayIntent) {
        this.mDisplayIntent = mDisplayIntent;
        return this;
    }

    public NotificationCompat$WearableExtender setGravity(int mGravity) {
        this.mGravity = mGravity;
        return this;
    }

    public NotificationCompat$WearableExtender setHintAmbientBigPicture(boolean flag) {
        this.setFlag(32, flag);
        return this;
    }

    public NotificationCompat$WearableExtender setHintAvoidBackgroundClipping(boolean flag) {
        this.setFlag(16, flag);
        return this;
    }

    public NotificationCompat$WearableExtender setHintContentIntentLaunchesActivity(boolean flag) {
        this.setFlag(64, flag);
        return this;
    }

    public NotificationCompat$WearableExtender setHintHideIcon(boolean flag) {
        this.setFlag(2, flag);
        return this;
    }

    public NotificationCompat$WearableExtender setHintScreenTimeout(int mHintScreenTimeout) {
        this.mHintScreenTimeout = mHintScreenTimeout;
        return this;
    }

    public NotificationCompat$WearableExtender setHintShowBackgroundOnly(boolean flag) {
        this.setFlag(4, flag);
        return this;
    }

    public NotificationCompat$WearableExtender setStartScrollBottom(boolean flag) {
        this.setFlag(8, flag);
        return this;
    }
}

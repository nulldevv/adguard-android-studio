package lowered.androidx.core.app;

/** androidx.core.app.NotificationCompat$WearableExtender */
public final class NotificationCompat$WearableExtender {
    public static final int DEFAULT_CONTENT_ICON_GRAVITY = 8388613;
    public static final int DEFAULT_FLAGS = 1;
    public static final int DEFAULT_GRAVITY = 80;
    public static final String EXTRA_WEARABLE_EXTENSIONS = "android.wearable.EXTENSIONS";
    public static final int FLAG_BIG_PICTURE_AMBIENT = 32;
    public static final int FLAG_CONTENT_INTENT_AVAILABLE_OFFLINE = 1;
    public static final int FLAG_HINT_AVOID_BACKGROUND_CLIPPING = 16;
    public static final int FLAG_HINT_CONTENT_INTENT_LAUNCHES_ACTIVITY = 64;
    public static final int FLAG_HINT_HIDE_ICON = 2;
    public static final int FLAG_HINT_SHOW_BACKGROUND_ONLY = 4;
    public static final int FLAG_START_SCROLL_BOTTOM = 8;
    public static final String KEY_ACTIONS = "actions";
    public static final String KEY_BACKGROUND = "background";
    public static final String KEY_BRIDGE_TAG = "bridgeTag";
    public static final String KEY_CONTENT_ACTION_INDEX = "contentActionIndex";
    public static final String KEY_CONTENT_ICON = "contentIcon";
    public static final String KEY_CONTENT_ICON_GRAVITY = "contentIconGravity";
    public static final String KEY_CUSTOM_CONTENT_HEIGHT = "customContentHeight";
    public static final String KEY_CUSTOM_SIZE_PRESET = "customSizePreset";
    public static final String KEY_DISMISSAL_ID = "dismissalId";
    public static final String KEY_DISPLAY_INTENT = "displayIntent";
    public static final String KEY_FLAGS = "flags";
    public static final String KEY_GRAVITY = "gravity";
    public static final String KEY_HINT_SCREEN_TIMEOUT = "hintScreenTimeout";
    public static final String KEY_PAGES = "pages";
    public static final int SCREEN_TIMEOUT_LONG = -1;
    public static final int SCREEN_TIMEOUT_SHORT = 0;
    public static final int SIZE_DEFAULT = 0;
    public static final int SIZE_FULL_SCREEN = 5;
    public static final int SIZE_LARGE = 4;
    public static final int SIZE_MEDIUM = 3;
    public static final int SIZE_SMALL = 2;
    public static final int SIZE_XSMALL = 1;
    public static final int UNSET_ACTION_INDEX = -1;
    /** Ljava/util/ArrayList; */
    public Object mActions;
    /** Landroid/graphics/Bitmap; */
    public Object mBackground;
    public String mBridgeTag;
    public int mContentActionIndex;
    public int mContentIcon;
    public int mContentIconGravity;
    public int mCustomContentHeight;
    public int mCustomSizePreset;
    public String mDismissalId;
    /** Landroid/app/PendingIntent; */
    public Object mDisplayIntent;
    public int mFlags;
    public int mGravity;
    public int mHintScreenTimeout;
    /** Ljava/util/ArrayList; */
    public Object mPages;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mActions = o0;
        i0 = 1;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mFlags = i0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mPages = o0;
        i0 = 0x800005;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mContentIconGravity = i0;
        i0 = -1;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mContentActionIndex = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mCustomSizePreset = i0;
        i0 = 80;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mGravity = i0;
        return;
    }

    /** <init>(Landroid/app/Notification;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mActions = o0;
                    i0 = 1;
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mFlags = i0;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mPages = o1;
                    i1 = 0x800005;
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mContentIconGravity = i1;
                    i2 = -1;
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mContentActionIndex = i2;
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mCustomSizePreset = i3;
                    i4 = 80;
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mGravity = i4;
                    arg1 = api.androidx.core.app.NotificationCompat.getExtras(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o5 = "android.wearable.EXTENSIONS";
                    arg1 = ((api.android.os.Bundle) arg1).getBundle(o5);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 12; continue; }
                case 4:
                    o5 = "actions";
                    o5 = ((api.android.os.Bundle) arg1).getParcelableArrayList(o5);
                    if (o5 == null) { block = 9; continue; }
                case 5:
                    i6 = ((api.java.util.ArrayList) o5).size();
                    o7 = new api.androidx.core.app.NotificationCompat$Action[i6];
                    i8 = i3;
                case 6:
                    if (i8 >= i6) { block = 8; continue; }
                case 7:
                    o9 = api.androidx.core.app.NotificationCompat$WearableExtender$Api20Impl.getActionCompatFromAction(o5, i8);
                    ((Object[]) o7)[i8] = o9;
                    i8 = i8 + 1;
                    block = 6; continue;
                case 8:
                    o5 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mActions;
                    api.java.util.Collections.addAll(o5, o7);
                case 9:
                    o5 = "flags";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o5, i0);
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mFlags = i0;
                    o0 = "displayIntent";
                    o0 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.app.PendingIntent.class);
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mDisplayIntent = o0;
                    o0 = "pages";
                    o0 = api.androidx.core.app.NotificationCompat.getNotificationArrayFromBundle(arg1, o0);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o5 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mPages;
                    api.java.util.Collections.addAll(o5, o0);
                case 11:
                    o0 = "background";
                    o0 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.Bitmap.class);
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mBackground = o0;
                    o0 = "contentIcon";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0);
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mContentIcon = i0;
                    o0 = "contentIconGravity";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0, i1);
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mContentIconGravity = i0;
                    o0 = "contentActionIndex";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0, i2);
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mContentActionIndex = i0;
                    o0 = "customSizePreset";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0, i3);
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mCustomSizePreset = i0;
                    o0 = "customContentHeight";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0);
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mCustomContentHeight = i0;
                    o0 = "gravity";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0, i4);
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mGravity = i0;
                    o0 = "hintScreenTimeout";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0);
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mHintScreenTimeout = i0;
                    o0 = "dismissalId";
                    o0 = ((api.android.os.BaseBundle) arg1).getString(o0);
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mDismissalId = o0;
                    o0 = "bridgeTag";
                    arg1 = ((api.android.os.BaseBundle) arg1).getString(o0);
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mBridgeTag = arg1;
                case 12:
                    return;
            }
        }
    }

    /** getActionFromActionCompat(Landroidx/core/app/NotificationCompat$Action;)Landroid/app/Notification$Action; */
    public static Object getActionFromActionCompat(Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    o1 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getIconCompat();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) o1).toIcon();
                case 3:
                    o2 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getTitle();
                    o3 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getActionIntent();
                    o1 = api.androidx.core.app.NotificationCompat$WearableExtender$Api23Impl.createBuilder(o1, o2, o3);
                    o2 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getExtras();
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o2 = api.android.os.Bundle.$allocate();
                    o3 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getExtras();
                    ((api.android.os.Bundle) o2).$init(o3);
                    block = 6; continue;
                case 5:
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                case 6:
                    o3 = "android.support.allowGeneratedReplies";
                    i4 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getAllowGeneratedReplies();
                    ((api.android.os.BaseBundle) o2).putBoolean(o3, i4);
                    i3 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getAllowGeneratedReplies();
                    api.androidx.core.app.NotificationCompat$WearableExtender$Api24Impl.setAllowGeneratedReplies(o1, i3);
                    i3 = 31;
                    if (i0 < i3) { block = 8; continue; }
                case 7:
                    i0 = ((api.androidx.core.app.NotificationCompat$Action) arg1).isAuthenticationRequired();
                    api.androidx.core.app.NotificationCompat$WearableExtender$Api31Impl.setAuthenticationRequired(o1, i0);
                case 8:
                    api.androidx.core.app.NotificationCompat$WearableExtender$Api20Impl.addExtras(o1, o2);
                    arg1 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getRemoteInputs();
                    if (arg1 == null) { block = 12; continue; }
                case 9:
                    arg1 = api.androidx.core.app.RemoteInput.fromCompat(arg1);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 10:
                    if (i2 >= i0) { block = 12; continue; }
                case 11:
                    o3 = ((Object[]) arg1)[i2];
                    api.androidx.core.app.NotificationCompat$WearableExtender$Api20Impl.addRemoteInput(o1, o3);
                    i2 = i2 + 1;
                    block = 10; continue;
                case 12:
                    arg1 = api.androidx.core.app.NotificationCompat$WearableExtender$Api20Impl.build(o1);
                    return arg1;
            }
        }
    }

    /** setFlag(IZ)V */
    public static void setFlag(Object self, int arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mFlags;
                    arg1 = arg1 | arg2;
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mFlags = arg1;
                    block = 3; continue;
                case 2:
                    arg2 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mFlags;
                    arg1 = ~arg1;
                    arg1 = arg1 & arg2;
                    ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mFlags = arg1;
                case 3:
                    return;
            }
        }
    }

    /** addAction(Landroidx/core/app/NotificationCompat$Action;)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object addAction(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mActions;
        ((api.java.util.ArrayList) o0).add(arg1);
        return self;
    }

    /** addActions(Ljava/util/List;)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object addActions(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mActions;
        ((api.java.util.ArrayList) o0).addAll(arg1);
        return self;
    }

    /** addPage(Landroid/app/Notification;)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object addPage(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mPages;
        ((api.java.util.ArrayList) o0).add(arg1);
        return self;
    }

    /** addPages(Ljava/util/List;)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object addPages(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mPages;
        ((api.java.util.ArrayList) o0).addAll(arg1);
        return self;
    }

    /** clearActions()Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object clearActions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mActions;
        ((api.java.util.ArrayList) o0).clear();
        return self;
    }

    /** clearPages()Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object clearPages(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mPages;
        ((api.java.util.ArrayList) o0).clear();
        return self;
    }

    /** clone()Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.androidx.core.app.NotificationCompat$WearableExtender.$allocate();
        ((api.androidx.core.app.NotificationCompat$WearableExtender) o0).$init();
        o1 = api.java.util.ArrayList.$allocate();
        o2 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mActions;
        ((api.java.util.ArrayList) o1).$init(o2);
        ((api.androidx.core.app.NotificationCompat$WearableExtender) o0).mActions = o1;
        i1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mFlags;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) o0).mFlags = i1;
        o1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mDisplayIntent;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) o0).mDisplayIntent = o1;
        o1 = api.java.util.ArrayList.$allocate();
        o2 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mPages;
        ((api.java.util.ArrayList) o1).$init(o2);
        ((api.androidx.core.app.NotificationCompat$WearableExtender) o0).mPages = o1;
        o1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mBackground;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) o0).mBackground = o1;
        i1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mContentIcon;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) o0).mContentIcon = i1;
        i1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mContentIconGravity;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) o0).mContentIconGravity = i1;
        i1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mContentActionIndex;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) o0).mContentActionIndex = i1;
        i1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mCustomSizePreset;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) o0).mCustomSizePreset = i1;
        i1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mCustomContentHeight;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) o0).mCustomContentHeight = i1;
        i1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mGravity;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) o0).mGravity = i1;
        i1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mHintScreenTimeout;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) o0).mHintScreenTimeout = i1;
        o1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mDismissalId;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) o0).mDismissalId = o1;
        o1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mBridgeTag;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) o0).mBridgeTag = o1;
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).$clone();
        return o0;
    }

    /** extend(Landroidx/core/app/NotificationCompat$Builder;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object extend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mActions;
                    i1 = ((api.java.util.ArrayList) o1).isEmpty();
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    o1 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mActions;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o2 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mActions;
                    o2 = ((api.java.util.ArrayList) o2).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.core.app.NotificationCompat$Action.class);
                    o3 = api.androidx.core.app.NotificationCompat$WearableExtender.getActionFromActionCompat(o3);
                    ((api.java.util.ArrayList) o1).add(o3);
                    block = 2; continue;
                case 4:
                    o2 = "actions";
                    ((api.android.os.Bundle) o0).putParcelableArrayList(o2, o1);
                case 5:
                    i1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mFlags;
                    i2 = 1;
                    if (i1 == i2) { block = 7; continue; }
                case 6:
                    o2 = "flags";
                    ((api.android.os.BaseBundle) o0).putInt(o2, i1);
                case 7:
                    o1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mDisplayIntent;
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o2 = "displayIntent";
                    ((api.android.os.Bundle) o0).putParcelable(o2, o1);
                case 9:
                    o1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mPages;
                    i1 = ((api.java.util.ArrayList) o1).isEmpty();
                    if (i1 != 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mPages;
                    i2 = ((api.java.util.ArrayList) o1).size();
                    o2 = new api.android.app.Notification[i2];
                    o1 = ((api.java.util.ArrayList) o1).toArray(o2);
                    o1 = bridge.Runtime.cast(o1, api.android.os.Parcelable[].class);
                    o2 = "pages";
                    ((api.android.os.Bundle) o0).putParcelableArray(o2, o1);
                case 11:
                    o1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mBackground;
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    o2 = "background";
                    ((api.android.os.Bundle) o0).putParcelable(o2, o1);
                case 13:
                    i1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mContentIcon;
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    o2 = "contentIcon";
                    ((api.android.os.BaseBundle) o0).putInt(o2, i1);
                case 15:
                    i1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mContentIconGravity;
                    i2 = 0x800005;
                    if (i1 == i2) { block = 17; continue; }
                case 16:
                    o2 = "contentIconGravity";
                    ((api.android.os.BaseBundle) o0).putInt(o2, i1);
                case 17:
                    i1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mContentActionIndex;
                    i2 = -1;
                    if (i1 == i2) { block = 19; continue; }
                case 18:
                    o2 = "contentActionIndex";
                    ((api.android.os.BaseBundle) o0).putInt(o2, i1);
                case 19:
                    i1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mCustomSizePreset;
                    if (i1 == 0) { block = 21; continue; }
                case 20:
                    o2 = "customSizePreset";
                    ((api.android.os.BaseBundle) o0).putInt(o2, i1);
                case 21:
                    i1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mCustomContentHeight;
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    o2 = "customContentHeight";
                    ((api.android.os.BaseBundle) o0).putInt(o2, i1);
                case 23:
                    i1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mGravity;
                    i2 = 80;
                    if (i1 == i2) { block = 25; continue; }
                case 24:
                    o2 = "gravity";
                    ((api.android.os.BaseBundle) o0).putInt(o2, i1);
                case 25:
                    i1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mHintScreenTimeout;
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    o2 = "hintScreenTimeout";
                    ((api.android.os.BaseBundle) o0).putInt(o2, i1);
                case 27:
                    o1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mDismissalId;
                    if (o1 == null) { block = 29; continue; }
                case 28:
                    o2 = "dismissalId";
                    ((api.android.os.BaseBundle) o0).putString(o2, o1);
                case 29:
                    o1 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mBridgeTag;
                    if (o1 == null) { block = 31; continue; }
                case 30:
                    o2 = "bridgeTag";
                    ((api.android.os.BaseBundle) o0).putString(o2, o1);
                case 31:
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).getExtras();
                    o2 = "android.wearable.EXTENSIONS";
                    ((api.android.os.Bundle) o1).putBundle(o2, o0);
                    return arg1;
            }
        }
    }

    /** getActions()Ljava/util/List; */
    public static Object getActions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mActions;
        return o0;
    }

    /** getBackground()Landroid/graphics/Bitmap; */
    public static Object getBackground(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mBackground;
        return o0;
    }

    /** getBridgeTag()Ljava/lang/String; */
    public static Object getBridgeTag(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mBridgeTag;
        return o0;
    }

    /** getContentAction()I */
    public static int getContentAction(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mContentActionIndex;
        return i0;
    }

    /** getContentIcon()I */
    public static int getContentIcon(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mContentIcon;
        return i0;
    }

    /** getContentIconGravity()I */
    public static int getContentIconGravity(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mContentIconGravity;
        return i0;
    }

    /** getContentIntentAvailableOffline()Z */
    public static int getContentIntentAvailableOffline(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mFlags;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** getCustomContentHeight()I */
    public static int getCustomContentHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mCustomContentHeight;
        return i0;
    }

    /** getCustomSizePreset()I */
    public static int getCustomSizePreset(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mCustomSizePreset;
        return i0;
    }

    /** getDismissalId()Ljava/lang/String; */
    public static Object getDismissalId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mDismissalId;
        return o0;
    }

    /** getDisplayIntent()Landroid/app/PendingIntent; */
    public static Object getDisplayIntent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mDisplayIntent;
        return o0;
    }

    /** getGravity()I */
    public static int getGravity(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mGravity;
        return i0;
    }

    /** getHintAmbientBigPicture()Z */
    public static int getHintAmbientBigPicture(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mFlags;
                    i0 = i0 & 32;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getHintAvoidBackgroundClipping()Z */
    public static int getHintAvoidBackgroundClipping(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mFlags;
                    i0 = i0 & 16;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getHintContentIntentLaunchesActivity()Z */
    public static int getHintContentIntentLaunchesActivity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mFlags;
                    i0 = i0 & 64;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getHintHideIcon()Z */
    public static int getHintHideIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mFlags;
                    i0 = i0 & 2;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getHintScreenTimeout()I */
    public static int getHintScreenTimeout(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mHintScreenTimeout;
        return i0;
    }

    /** getHintShowBackgroundOnly()Z */
    public static int getHintShowBackgroundOnly(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mFlags;
                    i0 = i0 & 4;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getPages()Ljava/util/List; */
    public static Object getPages(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mPages;
        return o0;
    }

    /** getStartScrollBottom()Z */
    public static int getStartScrollBottom(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mFlags;
                    i0 = i0 & 8;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** setBackground(Landroid/graphics/Bitmap;)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object setBackground(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mBackground = arg1;
        return self;
    }

    /** setBridgeTag(Ljava/lang/String;)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object setBridgeTag(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mBridgeTag = arg1;
        return self;
    }

    /** setContentAction(I)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object setContentAction(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mContentActionIndex = arg1;
        return self;
    }

    /** setContentIcon(I)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object setContentIcon(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mContentIcon = arg1;
        return self;
    }

    /** setContentIconGravity(I)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object setContentIconGravity(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mContentIconGravity = arg1;
        return self;
    }

    /** setContentIntentAvailableOffline(Z)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object setContentIntentAvailableOffline(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).setFlag(i0, arg1);
        return self;
    }

    /** setCustomContentHeight(I)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object setCustomContentHeight(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mCustomContentHeight = arg1;
        return self;
    }

    /** setCustomSizePreset(I)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object setCustomSizePreset(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mCustomSizePreset = arg1;
        return self;
    }

    /** setDismissalId(Ljava/lang/String;)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object setDismissalId(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mDismissalId = arg1;
        return self;
    }

    /** setDisplayIntent(Landroid/app/PendingIntent;)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object setDisplayIntent(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mDisplayIntent = arg1;
        return self;
    }

    /** setGravity(I)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object setGravity(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mGravity = arg1;
        return self;
    }

    /** setHintAmbientBigPicture(Z)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object setHintAmbientBigPicture(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 32;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).setFlag(i0, arg1);
        return self;
    }

    /** setHintAvoidBackgroundClipping(Z)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object setHintAvoidBackgroundClipping(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 16;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).setFlag(i0, arg1);
        return self;
    }

    /** setHintContentIntentLaunchesActivity(Z)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object setHintContentIntentLaunchesActivity(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 64;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).setFlag(i0, arg1);
        return self;
    }

    /** setHintHideIcon(Z)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object setHintHideIcon(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).setFlag(i0, arg1);
        return self;
    }

    /** setHintScreenTimeout(I)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object setHintScreenTimeout(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).mHintScreenTimeout = arg1;
        return self;
    }

    /** setHintShowBackgroundOnly(Z)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object setHintShowBackgroundOnly(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 4;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).setFlag(i0, arg1);
        return self;
    }

    /** setStartScrollBottom(Z)Landroidx/core/app/NotificationCompat$WearableExtender; */
    public static Object setStartScrollBottom(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 8;
        ((api.androidx.core.app.NotificationCompat$WearableExtender) self).setFlag(i0, arg1);
        return self;
    }
}

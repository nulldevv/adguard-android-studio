package lowered.androidx.core.app;

/** NotificationCompat.java (androidx.core.app.NotificationCompat$Builder) */
public final class NotificationCompat$Builder {
    public static final int MAX_CHARSEQUENCE_LENGTH = 5120;
    /** Ljava/util/ArrayList; */
    public Object mActions;
    public boolean mAllowSystemGeneratedContextualActions;
    public int mBadgeIcon;
    /** Landroid/widget/RemoteViews; */
    public Object mBigContentView;
    /** Landroidx/core/app/NotificationCompat$BubbleMetadata; */
    public Object mBubbleMetadata;
    public String mCategory;
    public String mChannelId;
    public boolean mChronometerCountDown;
    public int mColor;
    public boolean mColorized;
    public boolean mColorizedSet;
    /** Ljava/lang/CharSequence; */
    public Object mContentInfo;
    /** Landroid/app/PendingIntent; */
    public Object mContentIntent;
    /** Ljava/lang/CharSequence; */
    public Object mContentText;
    /** Ljava/lang/CharSequence; */
    public Object mContentTitle;
    /** Landroid/widget/RemoteViews; */
    public Object mContentView;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/os/Bundle; */
    public Object mExtras;
    public int mFgsDeferBehavior;
    /** Landroid/app/PendingIntent; */
    public Object mFullScreenIntent;
    public int mGroupAlertBehavior;
    public String mGroupKey;
    public boolean mGroupSummary;
    /** Landroid/widget/RemoteViews; */
    public Object mHeadsUpContentView;
    /** Ljava/util/ArrayList; */
    public Object mInvisibleActions;
    /** Landroidx/core/graphics/drawable/IconCompat; */
    public Object mLargeIcon;
    public boolean mLocalOnly;
    /** Landroidx/core/content/LocusIdCompat; */
    public Object mLocusId;
    /** Landroid/app/Notification; */
    public Object mNotification;
    public int mNumber;
    /** Ljava/util/ArrayList; */
    public Object mPeople;
    /** Ljava/util/ArrayList; */
    public Object mPersonList;
    public int mPriority;
    public int mProgress;
    public boolean mProgressIndeterminate;
    public int mProgressMax;
    /** Landroid/app/Notification; */
    public Object mPublicVersion;
    /** [Ljava/lang/CharSequence; */
    public Object[] mRemoteInputHistory;
    /** Ljava/lang/CharSequence; */
    public Object mSettingsText;
    public String mShortcutId;
    public boolean mShowWhen;
    public boolean mSilent;
    /** Ljava/lang/Object; */
    public Object mSmallIcon;
    public String mSortKey;
    /** Landroidx/core/app/NotificationCompat$Style; */
    public Object mStyle;
    /** Ljava/lang/CharSequence; */
    public Object mSubText;
    /** Landroid/widget/RemoteViews; */
    public Object mTickerView;
    public long mTimeout;
    public boolean mUseChronometer;
    public int mVisibility;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.app.NotificationCompat$Builder) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/app/Notification;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.NotificationCompat.getChannelId(arg2);
                    ((api.androidx.core.app.NotificationCompat$Builder) self).$init(arg1, o0);
                    arg1 = ((api.android.app.Notification) arg2).extras;
                    o0 = api.androidx.core.app.NotificationCompat$Style.extractStyleFromNotification(arg2);
                    o1 = api.androidx.core.app.NotificationCompat.getContentTitle(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) self).setContentTitle(o1);
                    o2 = api.androidx.core.app.NotificationCompat.getContentText(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setContentText(o2);
                    o2 = api.androidx.core.app.NotificationCompat.getContentInfo(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setContentInfo(o2);
                    o2 = api.androidx.core.app.NotificationCompat.getSubText(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setSubText(o2);
                    o2 = api.androidx.core.app.NotificationCompat.getSettingsText(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setSettingsText(o2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setStyle(o0);
                    o2 = api.androidx.core.app.NotificationCompat.getGroup(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setGroup(o2);
                    i2 = api.androidx.core.app.NotificationCompat.isGroupSummary(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setGroupSummary(i2);
                    o2 = api.androidx.core.app.NotificationCompat.getLocusId(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setLocusId(o2);
                    l2 = ((api.android.app.Notification) arg2).when;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setWhen(l2);
                    i2 = api.androidx.core.app.NotificationCompat.getShowWhen(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setShowWhen(i2);
                    i2 = api.androidx.core.app.NotificationCompat.getUsesChronometer(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setUsesChronometer(i2);
                    i2 = api.androidx.core.app.NotificationCompat.getAutoCancel(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setAutoCancel(i2);
                    i2 = api.androidx.core.app.NotificationCompat.getOnlyAlertOnce(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setOnlyAlertOnce(i2);
                    i2 = api.androidx.core.app.NotificationCompat.getOngoing(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setOngoing(i2);
                    i2 = api.androidx.core.app.NotificationCompat.getLocalOnly(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setLocalOnly(i2);
                    o2 = ((api.android.app.Notification) arg2).largeIcon;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setLargeIcon(o2);
                    i2 = api.androidx.core.app.NotificationCompat.getBadgeIconType(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setBadgeIconType(i2);
                    o2 = api.androidx.core.app.NotificationCompat.getCategory(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setCategory(o2);
                    o2 = api.androidx.core.app.NotificationCompat.getBubbleMetadata(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setBubbleMetadata(o2);
                    i2 = ((api.android.app.Notification) arg2).number;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setNumber(i2);
                    o2 = ((api.android.app.Notification) arg2).tickerText;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setTicker(o2);
                    o2 = ((api.android.app.Notification) arg2).contentIntent;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setContentIntent(o2);
                    o2 = ((api.android.app.Notification) arg2).deleteIntent;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setDeleteIntent(o2);
                    o2 = ((api.android.app.Notification) arg2).fullScreenIntent;
                    i3 = api.androidx.core.app.NotificationCompat.getHighPriority(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setFullScreenIntent(o2, i3);
                    o2 = ((api.android.app.Notification) arg2).sound;
                    i3 = ((api.android.app.Notification) arg2).audioStreamType;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setSound(o2, i3);
                    o2 = ((api.android.app.Notification) arg2).vibrate;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setVibrate(o2);
                    i2 = ((api.android.app.Notification) arg2).ledARGB;
                    i3 = ((api.android.app.Notification) arg2).ledOnMS;
                    i4 = ((api.android.app.Notification) arg2).ledOffMS;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setLights(i2, i3, i4);
                    i2 = ((api.android.app.Notification) arg2).defaults;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setDefaults(i2);
                    i2 = ((api.android.app.Notification) arg2).priority;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setPriority(i2);
                    i2 = api.androidx.core.app.NotificationCompat.getColor(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setColor(i2);
                    i2 = api.androidx.core.app.NotificationCompat.getVisibility(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setVisibility(i2);
                    o2 = api.androidx.core.app.NotificationCompat.getPublicVersion(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setPublicVersion(o2);
                    o2 = api.androidx.core.app.NotificationCompat.getSortKey(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setSortKey(o2);
                    l2 = api.androidx.core.app.NotificationCompat.getTimeoutAfter(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setTimeoutAfter(l2);
                    o2 = api.androidx.core.app.NotificationCompat.getShortcutId(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setShortcutId(o2);
                    o2 = "android.progressMax";
                    i2 = ((api.android.os.BaseBundle) arg1).getInt(o2);
                    o3 = "android.progress";
                    i3 = ((api.android.os.BaseBundle) arg1).getInt(o3);
                    o4 = "android.progressIndeterminate";
                    i4 = ((api.android.os.BaseBundle) arg1).getBoolean(o4);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setProgress(i2, i3, i4);
                    i2 = api.androidx.core.app.NotificationCompat.getAllowSystemGeneratedContextualActions(arg2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setAllowSystemGeneratedContextualActions(i2);
                    i2 = ((api.android.app.Notification) arg2).icon;
                    i3 = ((api.android.app.Notification) arg2).iconLevel;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).setSmallIcon(i2, i3);
                    o0 = api.androidx.core.app.NotificationCompat$Builder.getExtrasWithoutDuplicateData(arg2, o0);
                    ((api.androidx.core.app.NotificationCompat$Builder) o1).addExtras(o0);
                    o0 = api.androidx.core.app.NotificationCompat$Builder$Api23Impl.getSmallIcon(arg2);
                    ((api.androidx.core.app.NotificationCompat$Builder) self).mSmallIcon = o0;
                    o0 = api.androidx.core.app.NotificationCompat$Builder$Api23Impl.getLargeIcon(arg2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.graphics.drawable.IconCompat.createFromIcon(o0);
                    ((api.androidx.core.app.NotificationCompat$Builder) self).mLargeIcon = o0;
                case 2:
                    o0 = ((api.android.app.Notification) arg2).actions;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = i1;
                case 5:
                    if (i3 >= i2) { block = 7; continue; }
                case 6:
                    o4 = ((Object[]) o0)[i3];
                    o4 = api.androidx.core.app.NotificationCompat$Action$Builder.fromAndroidAction(o4);
                    o4 = ((api.androidx.core.app.NotificationCompat$Action$Builder) o4).build();
                    ((api.androidx.core.app.NotificationCompat$Builder) self).addAction(o4);
                    i3 = i3 + 1;
                    block = 5; continue;
                case 7:
                    o0 = api.androidx.core.app.NotificationCompat.getInvisibleActions(arg2);
                    i2 = ((api.java.util.List) o0).isEmpty();
                    if (i2 != 0) { block = 11; continue; }
                case 8:
                    o0 = ((api.java.util.List) o0).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.core.app.NotificationCompat$Action.class);
                    ((api.androidx.core.app.NotificationCompat$Builder) self).addInvisibleAction(o2);
                    block = 9; continue;
                case 11:
                    o0 = ((api.android.app.Notification) arg2).extras;
                    o2 = "android.people";
                    o0 = ((api.android.os.BaseBundle) o0).getStringArray(o2);
                    if (o0 == null) { block = 16; continue; }
                case 12:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i2 == 0) { block = 16; continue; }
                case 13:
                    i2 = java.lang.reflect.Array.getLength(o0);
                case 14:
                    if (i1 >= i2) { block = 16; continue; }
                case 15:
                    o3 = ((Object[]) o0)[i1];
                    ((api.androidx.core.app.NotificationCompat$Builder) self).addPerson(o3);
                    i1 = i1 + 1;
                    block = 14; continue;
                case 16:
                    arg2 = ((api.android.app.Notification) arg2).extras;
                    o0 = "android.people.list";
                    arg2 = ((api.android.os.Bundle) arg2).getParcelableArrayList(o0);
                    if (arg2 == null) { block = 21; continue; }
                case 17:
                    i0 = ((api.java.util.ArrayList) arg2).isEmpty();
                    if (i0 != 0) { block = 21; continue; }
                case 18:
                    arg2 = ((api.java.util.ArrayList) arg2).iterator();
                case 19:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.android.app.Person.class);
                    o0 = api.androidx.core.app.Person.fromAndroidPerson(o0);
                    ((api.androidx.core.app.NotificationCompat$Builder) self).addPerson$2(o0);
                    block = 19; continue;
                case 21:
                    arg2 = "android.chronometerCountDown";
                    i0 = ((api.android.os.BaseBundle) arg1).containsKey(arg2);
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    iA2 = ((api.android.os.BaseBundle) arg1).getBoolean(arg2);
                    ((api.androidx.core.app.NotificationCompat$Builder) self).setChronometerCountDown(iA2);
                case 23:
                    arg2 = "android.colorized";
                    i0 = ((api.android.os.BaseBundle) arg1).containsKey(arg2);
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    iA1 = ((api.android.os.BaseBundle) arg1).getBoolean(arg2);
                    ((api.androidx.core.app.NotificationCompat$Builder) self).setColorized(iA1);
                case 25:
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        long lA1 = 0L;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.core.app.NotificationCompat$Builder) self).mActions = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.core.app.NotificationCompat$Builder) self).mPersonList = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.core.app.NotificationCompat$Builder) self).mInvisibleActions = o0;
        i0 = 1;
        ((api.androidx.core.app.NotificationCompat$Builder) self).mShowWhen = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.core.app.NotificationCompat$Builder) self).mLocalOnly = i1;
        ((api.androidx.core.app.NotificationCompat$Builder) self).mColor = i1;
        ((api.androidx.core.app.NotificationCompat$Builder) self).mVisibility = i1;
        ((api.androidx.core.app.NotificationCompat$Builder) self).mBadgeIcon = i1;
        ((api.androidx.core.app.NotificationCompat$Builder) self).mGroupAlertBehavior = i1;
        ((api.androidx.core.app.NotificationCompat$Builder) self).mFgsDeferBehavior = i1;
        o2 = api.android.app.Notification.$allocate();
        ((api.android.app.Notification) o2).$init();
        ((api.androidx.core.app.NotificationCompat$Builder) self).mNotification = o2;
        ((api.androidx.core.app.NotificationCompat$Builder) self).mContext = arg1;
        ((api.androidx.core.app.NotificationCompat$Builder) self).mChannelId = arg2;
        lA1 = api.java.lang.System.currentTimeMillis();
        ((api.android.app.Notification) o2).when = lA1;
        arg1 = ((api.androidx.core.app.NotificationCompat$Builder) self).mNotification;
        iA2 = -1;
        ((api.android.app.Notification) arg1).audioStreamType = iA2;
        ((api.androidx.core.app.NotificationCompat$Builder) self).mPriority = i1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.androidx.core.app.NotificationCompat$Builder) self).mPeople = arg1;
        ((api.androidx.core.app.NotificationCompat$Builder) self).mAllowSystemGeneratedContextualActions = i0;
        return;
    }

    /** getExtrasWithoutDuplicateData(Landroid/app/Notification;Landroidx/core/app/NotificationCompat$Style;)Landroid/os/Bundle; */
    public static Object getExtrasWithoutDuplicateData(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.app.Notification) arg1).extras;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.android.os.Bundle.$allocate();
                    arg1 = ((api.android.app.Notification) arg1).extras;
                    ((api.android.os.Bundle) o0).$init(arg1);
                    arg1 = "android.title";
                    ((api.android.os.Bundle) o0).remove(arg1);
                    arg1 = "android.text";
                    ((api.android.os.Bundle) o0).remove(arg1);
                    arg1 = "android.infoText";
                    ((api.android.os.Bundle) o0).remove(arg1);
                    arg1 = "android.subText";
                    ((api.android.os.Bundle) o0).remove(arg1);
                    arg1 = "android.intent.extra.CHANNEL_ID";
                    ((api.android.os.Bundle) o0).remove(arg1);
                    arg1 = "android.intent.extra.CHANNEL_GROUP_ID";
                    ((api.android.os.Bundle) o0).remove(arg1);
                    arg1 = "android.showWhen";
                    ((api.android.os.Bundle) o0).remove(arg1);
                    arg1 = "android.progress";
                    ((api.android.os.Bundle) o0).remove(arg1);
                    arg1 = "android.progressMax";
                    ((api.android.os.Bundle) o0).remove(arg1);
                    arg1 = "android.progressIndeterminate";
                    ((api.android.os.Bundle) o0).remove(arg1);
                    arg1 = "android.chronometerCountDown";
                    ((api.android.os.Bundle) o0).remove(arg1);
                    arg1 = "android.colorized";
                    ((api.android.os.Bundle) o0).remove(arg1);
                    arg1 = "android.people.list";
                    ((api.android.os.Bundle) o0).remove(arg1);
                    arg1 = "android.people";
                    ((api.android.os.Bundle) o0).remove(arg1);
                    arg1 = "android.support.sortKey";
                    ((api.android.os.Bundle) o0).remove(arg1);
                    arg1 = "android.support.groupKey";
                    ((api.android.os.Bundle) o0).remove(arg1);
                    arg1 = "android.support.isGroupSummary";
                    ((api.android.os.Bundle) o0).remove(arg1);
                    arg1 = "android.support.localOnly";
                    ((api.android.os.Bundle) o0).remove(arg1);
                    arg1 = "android.support.actionExtras";
                    ((api.android.os.Bundle) o0).remove(arg1);
                    arg1 = "android.car.EXTENSIONS";
                    o1 = ((api.android.os.Bundle) o0).getBundle(arg1);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init(o1);
                    o1 = "invisible_actions";
                    ((api.android.os.Bundle) o2).remove(o1);
                    ((api.android.os.Bundle) o0).putBundle(arg1, o2);
                case 4:
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.core.app.NotificationCompat$Style) arg2).clearCompatExtraKeys(o0);
                case 6:
                    return o0;
            }
        }
    }

    /** limitCharSequenceLength(Ljava/lang/CharSequence;)Ljava/lang/CharSequence; */
    public static Object limitCharSequenceLength(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 5120;
                    if (i0 <= i1) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.java.lang.CharSequence) arg1).subSequence(i0, i1);
                case 4:
                    return arg1;
            }
        }
    }

    /** setFlag(IZ)V */
    public static void setFlag(Object self, int arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.androidx.core.app.NotificationCompat$Builder) self).mNotification;
                    i0 = ((api.android.app.Notification) oA2).flags;
                    arg1 = arg1 | i0;
                    ((api.android.app.Notification) oA2).flags = arg1;
                    block = 3; continue;
                case 2:
                    oA2 = ((api.androidx.core.app.NotificationCompat$Builder) self).mNotification;
                    i0 = ((api.android.app.Notification) oA2).flags;
                    arg1 = ~arg1;
                    arg1 = arg1 & i0;
                    ((api.android.app.Notification) oA2).flags = arg1;
                case 3:
                    return;
            }
        }
    }

    /** useExistingRemoteView()Z */
    public static int useExistingRemoteView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mStyle;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.core.app.NotificationCompat$Style) o0).displayCustomViewInline();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** addAction(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object addAction(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mActions;
        o1 = api.androidx.core.app.NotificationCompat$Action.$allocate();
        ((api.androidx.core.app.NotificationCompat$Action) o1).$init(arg1, arg2, arg3);
        ((api.java.util.ArrayList) o0).add(o1);
        return self;
    }

    /** addAction(Landroidx/core/app/NotificationCompat$Action;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object addAction$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mActions;
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 2:
                    return self;
            }
        }
    }

    /** addExtras(Landroid/os/Bundle;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object addExtras(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mExtras;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init(arg1);
                    ((api.androidx.core.app.NotificationCompat$Builder) self).mExtras = o0;
                    block = 4; continue;
                case 3:
                    ((api.android.os.Bundle) o0).putAll(arg1);
                case 4:
                    return self;
            }
        }
    }

    /** addInvisibleAction(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object addInvisibleAction(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mInvisibleActions;
        o1 = api.androidx.core.app.NotificationCompat$Action.$allocate();
        ((api.androidx.core.app.NotificationCompat$Action) o1).$init(arg1, arg2, arg3);
        ((api.java.util.ArrayList) o0).add(o1);
        return self;
    }

    /** addInvisibleAction(Landroidx/core/app/NotificationCompat$Action;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object addInvisibleAction$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mInvisibleActions;
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 2:
                    return self;
            }
        }
    }

    /** addPerson(Landroidx/core/app/Person;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object addPerson(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mPersonList;
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 2:
                    return self;
            }
        }
    }

    /** addPerson(Ljava/lang/String;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object addPerson$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mPeople;
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 3:
                    return self;
            }
        }
    }

    /** build()Landroid/app/Notification; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.app.NotificationCompatBuilder.$allocate();
        ((api.androidx.core.app.NotificationCompatBuilder) o0).$init(self);
        o0 = ((api.androidx.core.app.NotificationCompatBuilder) o0).build();
        return o0;
    }

    /** clearActions()Landroidx/core/app/NotificationCompat$Builder; */
    public static Object clearActions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mActions;
        ((api.java.util.ArrayList) o0).clear();
        return self;
    }

    /** clearInvisibleActions()Landroidx/core/app/NotificationCompat$Builder; */
    public static Object clearInvisibleActions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mInvisibleActions;
                    ((api.java.util.ArrayList) o0).clear();
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mExtras;
                    o1 = "android.car.EXTENSIONS";
                    o0 = ((api.android.os.Bundle) o0).getBundle(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init(o0);
                    o0 = "invisible_actions";
                    ((api.android.os.Bundle) o2).remove(o0);
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mExtras;
                    ((api.android.os.Bundle) o0).putBundle(o1, o2);
                case 2:
                    return self;
            }
        }
    }

    /** clearPeople()Landroidx/core/app/NotificationCompat$Builder; */
    public static Object clearPeople(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mPersonList;
        ((api.java.util.ArrayList) o0).clear();
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mPeople;
        ((api.java.util.ArrayList) o0).clear();
        return self;
    }

    /** createBigContentView()Landroid/widget/RemoteViews; */
    public static Object createBigContentView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mBigContentView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.core.app.NotificationCompat$Builder) self).useExistingRemoteView();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mBigContentView;
                    return o0;
                case 3:
                    o0 = api.androidx.core.app.NotificationCompatBuilder.$allocate();
                    ((api.androidx.core.app.NotificationCompatBuilder) o0).$init(self);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) self).mStyle;
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) o1).makeBigContentView(o0);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) o0).build();
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) self).mContext;
                    o0 = api.androidx.core.app.NotificationCompat$Builder$Api24Impl.recoverBuilder(o1, o0);
                    o0 = api.androidx.core.app.NotificationCompat$Builder$Api24Impl.createBigContentView(o0);
                    return o0;
            }
        }
    }

    /** createContentView()Landroid/widget/RemoteViews; */
    public static Object createContentView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mContentView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.core.app.NotificationCompat$Builder) self).useExistingRemoteView();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mContentView;
                    return o0;
                case 3:
                    o0 = api.androidx.core.app.NotificationCompatBuilder.$allocate();
                    ((api.androidx.core.app.NotificationCompatBuilder) o0).$init(self);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) self).mStyle;
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) o1).makeContentView(o0);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) o0).build();
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) self).mContext;
                    o0 = api.androidx.core.app.NotificationCompat$Builder$Api24Impl.recoverBuilder(o1, o0);
                    o0 = api.androidx.core.app.NotificationCompat$Builder$Api24Impl.createContentView(o0);
                    return o0;
            }
        }
    }

    /** createHeadsUpContentView()Landroid/widget/RemoteViews; */
    public static Object createHeadsUpContentView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mHeadsUpContentView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.core.app.NotificationCompat$Builder) self).useExistingRemoteView();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mHeadsUpContentView;
                    return o0;
                case 3:
                    o0 = api.androidx.core.app.NotificationCompatBuilder.$allocate();
                    ((api.androidx.core.app.NotificationCompatBuilder) o0).$init(self);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) self).mStyle;
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) o1).makeHeadsUpContentView(o0);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) o0).build();
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) self).mContext;
                    o0 = api.androidx.core.app.NotificationCompat$Builder$Api24Impl.recoverBuilder(o1, o0);
                    o0 = api.androidx.core.app.NotificationCompat$Builder$Api24Impl.createHeadsUpContentView(o0);
                    return o0;
            }
        }
    }

    /** extend(Landroidx/core/app/NotificationCompat$Extender;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object extend(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Extender) arg1).extend(self);
        return self;
    }

    /** getBigContentView()Landroid/widget/RemoteViews; */
    public static Object getBigContentView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mBigContentView;
        return o0;
    }

    /** getBubbleMetadata()Landroidx/core/app/NotificationCompat$BubbleMetadata; */
    public static Object getBubbleMetadata(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mBubbleMetadata;
        return o0;
    }

    /** getColor()I */
    public static int getColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mColor;
        return i0;
    }

    /** getContentView()Landroid/widget/RemoteViews; */
    public static Object getContentView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mContentView;
        return o0;
    }

    /** getExtras()Landroid/os/Bundle; */
    public static Object getExtras(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mExtras;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    ((api.androidx.core.app.NotificationCompat$Builder) self).mExtras = o0;
                case 2:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mExtras;
                    return o0;
            }
        }
    }

    /** getForegroundServiceBehavior()I */
    public static int getForegroundServiceBehavior(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mFgsDeferBehavior;
        return i0;
    }

    /** getHeadsUpContentView()Landroid/widget/RemoteViews; */
    public static Object getHeadsUpContentView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mHeadsUpContentView;
        return o0;
    }

    /** getNotification()Landroid/app/Notification; */
    public static Object getNotification(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).build();
        return o0;
    }

    /** getPriority()I */
    public static int getPriority(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mPriority;
        return i0;
    }

    /** getWhenIfShowing()J */
    public static long getWhenIfShowing(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mShowWhen;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mNotification;
                    l0 = ((api.android.app.Notification) o0).when;
                    block = 3; continue;
                case 2:
                    l0 = 0L;
                case 3:
                    return l0;
            }
        }
    }

    /** setAllowSystemGeneratedContextualActions(Z)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setAllowSystemGeneratedContextualActions(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mAllowSystemGeneratedContextualActions = arg1;
        return self;
    }

    /** setAutoCancel(Z)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setAutoCancel(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 16;
        ((api.androidx.core.app.NotificationCompat$Builder) self).setFlag(i0, arg1);
        return self;
    }

    /** setBadgeIconType(I)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setBadgeIconType(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mBadgeIcon = arg1;
        return self;
    }

    /** setBubbleMetadata(Landroidx/core/app/NotificationCompat$BubbleMetadata;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setBubbleMetadata(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mBubbleMetadata = arg1;
        return self;
    }

    /** setCategory(Ljava/lang/String;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setCategory(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mCategory = arg1;
        return self;
    }

    /** setChannelId(Ljava/lang/String;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setChannelId(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mChannelId = arg1;
        return self;
    }

    /** setChronometerCountDown(Z)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setChronometerCountDown(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.androidx.core.app.NotificationCompat$Builder) self).mChronometerCountDown = arg1;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).getExtras();
        o1 = "android.chronometerCountDown";
        ((api.android.os.BaseBundle) o0).putBoolean(o1, arg1);
        return self;
    }

    /** setColor(I)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setColor(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mColor = arg1;
        return self;
    }

    /** setColorized(Z)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setColorized(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mColorized = arg1;
        arg1 = 1;
        ((api.androidx.core.app.NotificationCompat$Builder) self).mColorizedSet = arg1;
        return self;
    }

    /** setContent(Landroid/widget/RemoteViews;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setContent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mNotification;
        ((api.android.app.Notification) o0).contentView = arg1;
        return self;
    }

    /** setContentInfo(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setContentInfo(Object self, Object arg1) throws Throwable {
        arg1 = api.androidx.core.app.NotificationCompat$Builder.limitCharSequenceLength(arg1);
        ((api.androidx.core.app.NotificationCompat$Builder) self).mContentInfo = arg1;
        return self;
    }

    /** setContentIntent(Landroid/app/PendingIntent;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setContentIntent(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mContentIntent = arg1;
        return self;
    }

    /** setContentText(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setContentText(Object self, Object arg1) throws Throwable {
        arg1 = api.androidx.core.app.NotificationCompat$Builder.limitCharSequenceLength(arg1);
        ((api.androidx.core.app.NotificationCompat$Builder) self).mContentText = arg1;
        return self;
    }

    /** setContentTitle(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setContentTitle(Object self, Object arg1) throws Throwable {
        arg1 = api.androidx.core.app.NotificationCompat$Builder.limitCharSequenceLength(arg1);
        ((api.androidx.core.app.NotificationCompat$Builder) self).mContentTitle = arg1;
        return self;
    }

    /** setCustomBigContentView(Landroid/widget/RemoteViews;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setCustomBigContentView(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mBigContentView = arg1;
        return self;
    }

    /** setCustomContentView(Landroid/widget/RemoteViews;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setCustomContentView(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mContentView = arg1;
        return self;
    }

    /** setCustomHeadsUpContentView(Landroid/widget/RemoteViews;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setCustomHeadsUpContentView(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mHeadsUpContentView = arg1;
        return self;
    }

    /** setDefaults(I)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setDefaults(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mNotification;
                    ((api.android.app.Notification) o0).defaults = arg1;
                    arg1 = arg1 & 4;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.app.Notification) o0).flags;
                    arg1 = arg1 | 1;
                    ((api.android.app.Notification) o0).flags = arg1;
                case 2:
                    return self;
            }
        }
    }

    /** setDeleteIntent(Landroid/app/PendingIntent;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setDeleteIntent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mNotification;
        ((api.android.app.Notification) o0).deleteIntent = arg1;
        return self;
    }

    /** setExtras(Landroid/os/Bundle;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setExtras(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mExtras = arg1;
        return self;
    }

    /** setForegroundServiceBehavior(I)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setForegroundServiceBehavior(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mFgsDeferBehavior = arg1;
        return self;
    }

    /** setFullScreenIntent(Landroid/app/PendingIntent;Z)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setFullScreenIntent(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.core.app.NotificationCompat$Builder) self).mFullScreenIntent = arg1;
        iA1 = 128;
        ((api.androidx.core.app.NotificationCompat$Builder) self).setFlag(iA1, arg2);
        return self;
    }

    /** setGroup(Ljava/lang/String;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setGroup(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mGroupKey = arg1;
        return self;
    }

    /** setGroupAlertBehavior(I)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setGroupAlertBehavior(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mGroupAlertBehavior = arg1;
        return self;
    }

    /** setGroupSummary(Z)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setGroupSummary(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mGroupSummary = arg1;
        return self;
    }

    /** setLargeIcon(Landroid/graphics/Bitmap;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setLargeIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mContext;
                    arg1 = api.androidx.core.app.NotificationCompat.reduceLargeIconSize(o0, arg1);
                    arg1 = api.androidx.core.graphics.drawable.IconCompat.createWithBitmap(arg1);
                case 3:
                    ((api.androidx.core.app.NotificationCompat$Builder) self).mLargeIcon = arg1;
                    return self;
            }
        }
    }

    /** setLargeIcon(Landroid/graphics/drawable/Icon;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setLargeIcon$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = api.androidx.core.graphics.drawable.IconCompat.createFromIcon(arg1);
                case 3:
                    ((api.androidx.core.app.NotificationCompat$Builder) self).mLargeIcon = arg1;
                    return self;
            }
        }
    }

    /** setLights(III)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setLights(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mNotification;
                    ((api.android.app.Notification) o0).ledARGB = arg1;
                    ((api.android.app.Notification) o0).ledOnMS = arg2;
                    ((api.android.app.Notification) o0).ledOffMS = arg3;
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    arg2 = ((api.android.app.Notification) o0).flags;
                    arg2 = arg2 & -2;
                    arg1 = arg1 | arg2;
                    ((api.android.app.Notification) o0).flags = arg1;
                    return self;
            }
        }
    }

    /** setLocalOnly(Z)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setLocalOnly(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mLocalOnly = arg1;
        return self;
    }

    /** setLocusId(Landroidx/core/content/LocusIdCompat;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setLocusId(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mLocusId = arg1;
        return self;
    }

    /** setNotificationSilent()Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setNotificationSilent(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.core.app.NotificationCompat$Builder) self).mSilent = i0;
        return self;
    }

    /** setNumber(I)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setNumber(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mNumber = arg1;
        return self;
    }

    /** setOngoing(Z)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setOngoing(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.androidx.core.app.NotificationCompat$Builder) self).setFlag(i0, arg1);
        return self;
    }

    /** setOnlyAlertOnce(Z)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setOnlyAlertOnce(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 8;
        ((api.androidx.core.app.NotificationCompat$Builder) self).setFlag(i0, arg1);
        return self;
    }

    /** setPriority(I)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setPriority(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mPriority = arg1;
        return self;
    }

    /** setProgress(IIZ)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setProgress(Object self, int arg1, int arg2, int arg3) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mProgressMax = arg1;
        ((api.androidx.core.app.NotificationCompat$Builder) self).mProgress = arg2;
        ((api.androidx.core.app.NotificationCompat$Builder) self).mProgressIndeterminate = arg3;
        return self;
    }

    /** setPublicVersion(Landroid/app/Notification;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setPublicVersion(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mPublicVersion = arg1;
        return self;
    }

    /** setRemoteInputHistory([Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setRemoteInputHistory(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mRemoteInputHistory = arg1;
        return self;
    }

    /** setSettingsText(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setSettingsText(Object self, Object arg1) throws Throwable {
        arg1 = api.androidx.core.app.NotificationCompat$Builder.limitCharSequenceLength(arg1);
        ((api.androidx.core.app.NotificationCompat$Builder) self).mSettingsText = arg1;
        return self;
    }

    /** setShortcutId(Ljava/lang/String;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setShortcutId(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mShortcutId = arg1;
        return self;
    }

    /** setShortcutInfo(Landroidx/core/content/pm/ShortcutInfoCompat;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setShortcutInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).getId();
                    ((api.androidx.core.app.NotificationCompat$Builder) self).mShortcutId = o0;
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mLocusId;
                    if (o0 != null) { block = 7; continue; }
                case 3:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).getLocusId();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).getLocusId();
                    ((api.androidx.core.app.NotificationCompat$Builder) self).mLocusId = o0;
                    block = 7; continue;
                case 5:
                    o0 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).getId();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o0 = api.androidx.core.content.LocusIdCompat.$allocate();
                    o1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).getId();
                    ((api.androidx.core.content.LocusIdCompat) o0).$init(o1);
                    ((api.androidx.core.app.NotificationCompat$Builder) self).mLocusId = o0;
                case 7:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mContentTitle;
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    arg1 = ((api.androidx.core.content.pm.ShortcutInfoCompat) arg1).getShortLabel();
                    ((api.androidx.core.app.NotificationCompat$Builder) self).setContentTitle(arg1);
                case 9:
                    return self;
            }
        }
    }

    /** setShowWhen(Z)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setShowWhen(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mShowWhen = arg1;
        return self;
    }

    /** setSilent(Z)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setSilent(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mSilent = arg1;
        return self;
    }

    /** setSmallIcon(I)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setSmallIcon(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mNotification;
        ((api.android.app.Notification) o0).icon = arg1;
        return self;
    }

    /** setSmallIcon(II)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setSmallIcon$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mNotification;
        ((api.android.app.Notification) o0).icon = arg1;
        ((api.android.app.Notification) o0).iconLevel = arg2;
        return self;
    }

    /** setSmallIcon(Landroidx/core/graphics/drawable/IconCompat;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setSmallIcon$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mContext;
        arg1 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).toIcon(o0);
        ((api.androidx.core.app.NotificationCompat$Builder) self).mSmallIcon = arg1;
        return self;
    }

    /** setSortKey(Ljava/lang/String;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setSortKey(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mSortKey = arg1;
        return self;
    }

    /** setSound(Landroid/net/Uri;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setSound(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mNotification;
        ((api.android.app.Notification) o0).sound = arg1;
        iA1 = -1;
        ((api.android.app.Notification) o0).audioStreamType = iA1;
        arg1 = api.androidx.core.app.NotificationCompat$Builder$Api21Impl.createBuilder();
        i0 = 4;
        arg1 = api.androidx.core.app.NotificationCompat$Builder$Api21Impl.setContentType(arg1, i0);
        i0 = 5;
        arg1 = api.androidx.core.app.NotificationCompat$Builder$Api21Impl.setUsage(arg1, i0);
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mNotification;
        arg1 = api.androidx.core.app.NotificationCompat$Builder$Api21Impl.build(arg1);
        ((api.android.app.Notification) o0).audioAttributes = arg1;
        return self;
    }

    /** setSound(Landroid/net/Uri;I)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setSound$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mNotification;
        ((api.android.app.Notification) o0).sound = arg1;
        ((api.android.app.Notification) o0).audioStreamType = arg2;
        arg1 = api.androidx.core.app.NotificationCompat$Builder$Api21Impl.createBuilder();
        i0 = 4;
        arg1 = api.androidx.core.app.NotificationCompat$Builder$Api21Impl.setContentType(arg1, i0);
        arg1 = api.androidx.core.app.NotificationCompat$Builder$Api21Impl.setLegacyStreamType(arg1, arg2);
        oA2 = ((api.androidx.core.app.NotificationCompat$Builder) self).mNotification;
        arg1 = api.androidx.core.app.NotificationCompat$Builder$Api21Impl.build(arg1);
        ((api.android.app.Notification) oA2).audioAttributes = arg1;
        return self;
    }

    /** setStyle(Landroidx/core/app/NotificationCompat$Style;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setStyle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mStyle;
                    if (o0 == arg1) { block = 3; continue; }
                case 1:
                    ((api.androidx.core.app.NotificationCompat$Builder) self).mStyle = arg1;
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.core.app.NotificationCompat$Style) arg1).setBuilder(self);
                case 3:
                    return self;
            }
        }
    }

    /** setSubText(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setSubText(Object self, Object arg1) throws Throwable {
        arg1 = api.androidx.core.app.NotificationCompat$Builder.limitCharSequenceLength(arg1);
        ((api.androidx.core.app.NotificationCompat$Builder) self).mSubText = arg1;
        return self;
    }

    /** setTicker(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setTicker(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mNotification;
        arg1 = api.androidx.core.app.NotificationCompat$Builder.limitCharSequenceLength(arg1);
        ((api.android.app.Notification) o0).tickerText = arg1;
        return self;
    }

    /** setTicker(Ljava/lang/CharSequence;Landroid/widget/RemoteViews;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setTicker$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mNotification;
        arg1 = api.androidx.core.app.NotificationCompat$Builder.limitCharSequenceLength(arg1);
        ((api.android.app.Notification) o0).tickerText = arg1;
        ((api.androidx.core.app.NotificationCompat$Builder) self).mTickerView = arg2;
        return self;
    }

    /** setTimeoutAfter(J)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setTimeoutAfter(Object self, long arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mTimeout = arg1;
        return self;
    }

    /** setUsesChronometer(Z)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setUsesChronometer(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mUseChronometer = arg1;
        return self;
    }

    /** setVibrate([J)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setVibrate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mNotification;
        ((api.android.app.Notification) o0).vibrate = arg1;
        return self;
    }

    /** setVisibility(I)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setVisibility(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Builder) self).mVisibility = arg1;
        return self;
    }

    /** setWhen(J)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object setWhen(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Builder) self).mNotification;
        ((api.android.app.Notification) o0).when = arg1;
        return self;
    }
}

package lowered.androidx.core.app;

/** NotificationCompatBuilder.java (androidx.core.app.NotificationCompatBuilder) */
public final class NotificationCompatBuilder {
    /** Ljava/util/List; */
    public Object mActionExtrasList;
    /** Landroid/widget/RemoteViews; */
    public Object mBigContentView;
    /** Landroid/app/Notification$Builder; */
    public Object mBuilder;
    /** Landroidx/core/app/NotificationCompat$Builder; */
    public Object mBuilderCompat;
    /** Landroid/widget/RemoteViews; */
    public Object mContentView;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/os/Bundle; */
    public Object mExtras;
    public int mGroupAlertBehavior;
    /** Landroid/widget/RemoteViews; */
    public Object mHeadsUpContentView;

    /** <init>(Landroidx/core/app/NotificationCompat$Builder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        long l3 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.core.app.NotificationCompatBuilder) self).mActionExtrasList = o0;
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    ((api.androidx.core.app.NotificationCompatBuilder) self).mExtras = o0;
                    ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilderCompat = arg1;
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mContext;
                    ((api.androidx.core.app.NotificationCompatBuilder) self).mContext = o0;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mChannelId;
                    o1 = api.androidx.core.app.NotificationCompatBuilder$Api26Impl.createBuilder(o0, o1);
                    ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder = o1;
                    o2 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mNotification;
                    l3 = ((api.android.app.Notification) o2).when;
                    o3 = ((api.android.app.Notification$Builder) o1).setWhen(l3);
                    i4 = ((api.android.app.Notification) o2).icon;
                    i5 = ((api.android.app.Notification) o2).iconLevel;
                    o3 = ((api.android.app.Notification$Builder) o3).setSmallIcon(i4, i5);
                    o4 = ((api.android.app.Notification) o2).contentView;
                    o3 = ((api.android.app.Notification$Builder) o3).setContent(o4);
                    o4 = ((api.android.app.Notification) o2).tickerText;
                    o5 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mTickerView;
                    o3 = ((api.android.app.Notification$Builder) o3).setTicker(o4, o5);
                    o4 = ((api.android.app.Notification) o2).vibrate;
                    o3 = ((api.android.app.Notification$Builder) o3).setVibrate(o4);
                    i4 = ((api.android.app.Notification) o2).ledARGB;
                    i5 = ((api.android.app.Notification) o2).ledOnMS;
                    i6 = ((api.android.app.Notification) o2).ledOffMS;
                    o3 = ((api.android.app.Notification$Builder) o3).setLights(i4, i5, i6);
                    i4 = ((api.android.app.Notification) o2).flags;
                    i5 = 2;
                    i4 = i4 & i5;
                    i6 = 1;
                    i7 = 0;
                    o7 = null;
                    if (i4 == 0) { block = 2; continue; }
                case 1:
                    i4 = i6;
                    block = 3; continue;
                case 2:
                    i4 = i7;
                case 3:
                    o3 = ((api.android.app.Notification$Builder) o3).setOngoing(i4);
                    i4 = ((api.android.app.Notification) o2).flags;
                    i4 = i4 & 8;
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    i4 = i6;
                    block = 6; continue;
                case 5:
                    i4 = i7;
                case 6:
                    o3 = ((api.android.app.Notification$Builder) o3).setOnlyAlertOnce(i4);
                    i4 = ((api.android.app.Notification) o2).flags;
                    i4 = i4 & 16;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    i4 = i6;
                    block = 9; continue;
                case 8:
                    i4 = i7;
                case 9:
                    o3 = ((api.android.app.Notification$Builder) o3).setAutoCancel(i4);
                    i4 = ((api.android.app.Notification) o2).defaults;
                    o3 = ((api.android.app.Notification$Builder) o3).setDefaults(i4);
                    o4 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mContentTitle;
                    o3 = ((api.android.app.Notification$Builder) o3).setContentTitle(o4);
                    o4 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mContentText;
                    o3 = ((api.android.app.Notification$Builder) o3).setContentText(o4);
                    o4 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mContentInfo;
                    o3 = ((api.android.app.Notification$Builder) o3).setContentInfo(o4);
                    o4 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mContentIntent;
                    o3 = ((api.android.app.Notification$Builder) o3).setContentIntent(o4);
                    o4 = ((api.android.app.Notification) o2).deleteIntent;
                    o3 = ((api.android.app.Notification$Builder) o3).setDeleteIntent(o4);
                    o4 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mFullScreenIntent;
                    i8 = ((api.android.app.Notification) o2).flags;
                    i8 = i8 & 128;
                    if (i8 == 0) { block = 11; continue; }
                case 10:
                    i8 = i6;
                    block = 12; continue;
                case 11:
                    i8 = i7;
                case 12:
                    o3 = ((api.android.app.Notification$Builder) o3).setFullScreenIntent(o4, i8);
                    i4 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mNumber;
                    o3 = ((api.android.app.Notification$Builder) o3).setNumber(i4);
                    i4 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mProgressMax;
                    i8 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mProgress;
                    i9 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mProgressIndeterminate;
                    ((api.android.app.Notification$Builder) o3).setProgress(i4, i8, i9);
                    o3 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mLargeIcon;
                    i4 = 0;
                    o4 = null;
                    if (o3 != null) { block = 14; continue; }
                case 13:
                    o0 = o4;
                    block = 15; continue;
                case 14:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) o3).toIcon(o0);
                case 15:
                    api.androidx.core.app.NotificationCompatBuilder$Api23Impl.setLargeIcon(o1, o0);
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mSubText;
                    o0 = ((api.android.app.Notification$Builder) o1).setSubText(o0);
                    i1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mUseChronometer;
                    o0 = ((api.android.app.Notification$Builder) o0).setUsesChronometer(i1);
                    i1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mPriority;
                    ((api.android.app.Notification$Builder) o0).setPriority(i1);
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mStyle;
                    i1 = (o0 instanceof api.androidx.core.app.NotificationCompat$CallStyle ? 1 : 0);
                    if (i1 == 0) { block = 19; continue; }
                case 16:
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.app.NotificationCompat$CallStyle.class);
                    o0 = ((api.androidx.core.app.NotificationCompat$CallStyle) o0).getActionsListWithSystemActions();
                    o0 = ((api.java.util.List) o0).iterator();
                case 17:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 22; continue; }
                case 18:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.app.NotificationCompat$Action.class);
                    ((api.androidx.core.app.NotificationCompatBuilder) self).addAction(o1);
                    block = 17; continue;
                case 19:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mActions;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 20:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.app.NotificationCompat$Action.class);
                    ((api.androidx.core.app.NotificationCompatBuilder) self).addAction(o1);
                    block = 20; continue;
                case 22:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mExtras;
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    o1 = ((api.androidx.core.app.NotificationCompatBuilder) self).mExtras;
                    ((api.android.os.Bundle) o1).putAll(o0);
                case 24:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mContentView;
                    ((api.androidx.core.app.NotificationCompatBuilder) self).mContentView = o0;
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mBigContentView;
                    ((api.androidx.core.app.NotificationCompatBuilder) self).mBigContentView = o0;
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    i1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mShowWhen;
                    ((api.android.app.Notification$Builder) o0).setShowWhen(i1);
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    i1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mLocalOnly;
                    api.androidx.core.app.NotificationCompatBuilder$Api20Impl.setLocalOnly(o0, i1);
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mGroupKey;
                    api.androidx.core.app.NotificationCompatBuilder$Api20Impl.setGroup(o0, o1);
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mSortKey;
                    api.androidx.core.app.NotificationCompatBuilder$Api20Impl.setSortKey(o0, o1);
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    i1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mGroupSummary;
                    api.androidx.core.app.NotificationCompatBuilder$Api20Impl.setGroupSummary(o0, i1);
                    i0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mGroupAlertBehavior;
                    ((api.androidx.core.app.NotificationCompatBuilder) self).mGroupAlertBehavior = i0;
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mCategory;
                    api.androidx.core.app.NotificationCompatBuilder$Api21Impl.setCategory(o0, o1);
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    i1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mColor;
                    api.androidx.core.app.NotificationCompatBuilder$Api21Impl.setColor(o0, i1);
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    i1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mVisibility;
                    api.androidx.core.app.NotificationCompatBuilder$Api21Impl.setVisibility(o0, i1);
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mPublicVersion;
                    api.androidx.core.app.NotificationCompatBuilder$Api21Impl.setPublicVersion(o0, o1);
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    o1 = ((api.android.app.Notification) o2).sound;
                    o3 = ((api.android.app.Notification) o2).audioAttributes;
                    api.androidx.core.app.NotificationCompatBuilder$Api21Impl.setSound(o0, o1, o3);
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mPeople;
                    if (o0 == null) { block = 29; continue; }
                case 25:
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 != 0) { block = 29; continue; }
                case 26:
                    o0 = ((api.java.util.List) o0).iterator();
                case 27:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 29; continue; }
                case 28:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o3 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    api.androidx.core.app.NotificationCompatBuilder$Api21Impl.addPerson(o3, o1);
                    block = 27; continue;
                case 29:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mHeadsUpContentView;
                    ((api.androidx.core.app.NotificationCompatBuilder) self).mHeadsUpContentView = o0;
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mInvisibleActions;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 <= 0) { block = 36; continue; }
                case 30:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).getExtras();
                    o1 = "android.car.EXTENSIONS";
                    o0 = ((api.android.os.Bundle) o0).getBundle(o1);
                    if (o0 != null) { block = 32; continue; }
                case 31:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                case 32:
                    o3 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o3).$init(o0);
                    o8 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o8).$init();
                    i9 = i7;
                case 33:
                    o10 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mInvisibleActions;
                    i10 = ((api.java.util.ArrayList) o10).size();
                    if (i9 >= i10) { block = 35; continue; }
                case 34:
                    o10 = api.java.lang.Integer.$toString(i9);
                    o11 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mInvisibleActions;
                    o11 = ((api.java.util.ArrayList) o11).get(i9);
                    o11 = bridge.Runtime.cast(o11, api.androidx.core.app.NotificationCompat$Action.class);
                    o11 = api.androidx.core.app.NotificationCompatJellybean.getBundleForAction(o11);
                    ((api.android.os.Bundle) o8).putBundle(o10, o11);
                    i9 = i9 + 1;
                    block = 33; continue;
                case 35:
                    o9 = "invisible_actions";
                    ((api.android.os.Bundle) o0).putBundle(o9, o8);
                    ((api.android.os.Bundle) o3).putBundle(o9, o8);
                    o8 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).getExtras();
                    ((api.android.os.Bundle) o8).putBundle(o1, o0);
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mExtras;
                    ((api.android.os.Bundle) o0).putBundle(o1, o3);
                case 36:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mSmallIcon;
                    if (o0 == null) { block = 38; continue; }
                case 37:
                    o1 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    api.androidx.core.app.NotificationCompatBuilder$Api23Impl.setSmallIcon(o1, o0);
                case 38:
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mExtras;
                    ((api.android.app.Notification$Builder) o0).setExtras(o1);
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mRemoteInputHistory;
                    api.androidx.core.app.NotificationCompatBuilder$Api24Impl.setRemoteInputHistory(o0, o1);
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mContentView;
                    if (o0 == null) { block = 40; continue; }
                case 39:
                    o1 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    api.androidx.core.app.NotificationCompatBuilder$Api24Impl.setCustomContentView(o1, o0);
                case 40:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mBigContentView;
                    if (o0 == null) { block = 42; continue; }
                case 41:
                    o1 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    api.androidx.core.app.NotificationCompatBuilder$Api24Impl.setCustomBigContentView(o1, o0);
                case 42:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mHeadsUpContentView;
                    if (o0 == null) { block = 44; continue; }
                case 43:
                    o1 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    api.androidx.core.app.NotificationCompatBuilder$Api24Impl.setCustomHeadsUpContentView(o1, o0);
                case 44:
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    i1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mBadgeIcon;
                    api.androidx.core.app.NotificationCompatBuilder$Api26Impl.setBadgeIconType(o0, i1);
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mSettingsText;
                    api.androidx.core.app.NotificationCompatBuilder$Api26Impl.setSettingsText(o0, o1);
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mShortcutId;
                    api.androidx.core.app.NotificationCompatBuilder$Api26Impl.setShortcutId(o0, o1);
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    l8 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mTimeout;
                    api.androidx.core.app.NotificationCompatBuilder$Api26Impl.setTimeoutAfter(o0, l8);
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    i1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mGroupAlertBehavior;
                    api.androidx.core.app.NotificationCompatBuilder$Api26Impl.setGroupAlertBehavior(o0, i1);
                    i0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mColorizedSet;
                    if (i0 == 0) { block = 46; continue; }
                case 45:
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    i1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mColorized;
                    api.androidx.core.app.NotificationCompatBuilder$Api26Impl.setColorized(o0, i1);
                case 46:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mChannelId;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 != 0) { block = 48; continue; }
                case 47:
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    o0 = ((api.android.app.Notification$Builder) o0).setSound(o4);
                    o0 = ((api.android.app.Notification$Builder) o0).setDefaults(i7);
                    o0 = ((api.android.app.Notification$Builder) o0).setLights(i7, i7, i7);
                    ((api.android.app.Notification$Builder) o0).setVibrate(o4);
                case 48:
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mPersonList;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 49:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 51; continue; }
                case 50:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.app.Person.class);
                    o3 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    o1 = ((api.androidx.core.app.Person) o1).toAndroidPerson();
                    api.androidx.core.app.NotificationCompatBuilder$Api28Impl.addPerson(o3, o1);
                    block = 49; continue;
                case 51:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 54; continue; }
                case 52:
                    o1 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    i3 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mAllowSystemGeneratedContextualActions;
                    api.androidx.core.app.NotificationCompatBuilder$Api29Impl.setAllowSystemGeneratedContextualActions(o1, i3);
                    o1 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    o3 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mBubbleMetadata;
                    o3 = api.androidx.core.app.NotificationCompat$BubbleMetadata.toPlatform(o3);
                    api.androidx.core.app.NotificationCompatBuilder$Api29Impl.setBubbleMetadata(o1, o3);
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mLocusId;
                    if (o1 == null) { block = 54; continue; }
                case 53:
                    o3 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    o1 = ((api.androidx.core.content.LocusIdCompat) o1).toLocusId();
                    api.androidx.core.app.NotificationCompatBuilder$Api29Impl.setLocusId(o3, o1);
                case 54:
                    i1 = 31;
                    if (i0 < i1) { block = 57; continue; }
                case 55:
                    i0 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mFgsDeferBehavior;
                    if (i0 == 0) { block = 57; continue; }
                case 56:
                    o1 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    api.androidx.core.app.NotificationCompatBuilder$Api31Impl.setForegroundServiceBehavior(o1, i0);
                case 57:
                    iA1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mSilent;
                    if (iA1 == 0) { block = 64; continue; }
                case 58:
                    arg1 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilderCompat;
                    iA1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mGroupSummary;
                    if (iA1 == 0) { block = 60; continue; }
                case 59:
                    ((api.androidx.core.app.NotificationCompatBuilder) self).mGroupAlertBehavior = i5;
                    block = 61; continue;
                case 60:
                    ((api.androidx.core.app.NotificationCompatBuilder) self).mGroupAlertBehavior = i6;
                case 61:
                    arg1 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    ((api.android.app.Notification$Builder) arg1).setVibrate(o4);
                    arg1 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    ((api.android.app.Notification$Builder) arg1).setSound(o4);
                    iA1 = ((api.android.app.Notification) o2).defaults;
                    iA1 = iA1 & -4;
                    ((api.android.app.Notification) o2).defaults = iA1;
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    ((api.android.app.Notification$Builder) o0).setDefaults(iA1);
                    arg1 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilderCompat;
                    arg1 = ((api.androidx.core.app.NotificationCompat$Builder) arg1).mGroupKey;
                    iA1 = api.android.text.TextUtils.isEmpty(arg1);
                    if (iA1 == 0) { block = 63; continue; }
                case 62:
                    arg1 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    o0 = "silent";
                    api.androidx.core.app.NotificationCompatBuilder$Api20Impl.setGroup(arg1, o0);
                case 63:
                    arg1 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    i0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mGroupAlertBehavior;
                    api.androidx.core.app.NotificationCompatBuilder$Api26Impl.setGroupAlertBehavior(arg1, i0);
                case 64:
                    return;
            }
        }
    }

    /** addAction(Landroidx/core/app/NotificationCompat$Action;)V */
    public static void addAction(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getIconCompat();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) o0).toIcon();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getTitle();
                    o2 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getActionIntent();
                    o0 = api.androidx.core.app.NotificationCompatBuilder$Api23Impl.createBuilder(o0, o1, o2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getRemoteInputs();
                    if (o1 == null) { block = 7; continue; }
                case 4:
                    o1 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getRemoteInputs();
                    o1 = api.androidx.core.app.RemoteInput.fromCompat(o1);
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                case 5:
                    if (i3 >= i2) { block = 7; continue; }
                case 6:
                    o4 = ((Object[]) o1)[i3];
                    api.androidx.core.app.NotificationCompatBuilder$Api20Impl.addRemoteInput(o0, o4);
                    i3 = i3 + 1;
                    block = 5; continue;
                case 7:
                    o1 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getExtras();
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o1 = api.android.os.Bundle.$allocate();
                    o2 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getExtras();
                    ((api.android.os.Bundle) o1).$init(o2);
                    block = 10; continue;
                case 9:
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                case 10:
                    o2 = "android.support.allowGeneratedReplies";
                    i3 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getAllowGeneratedReplies();
                    ((api.android.os.BaseBundle) o1).putBoolean(o2, i3);
                    i2 = api.android.os.Build$VERSION.SDK_INT;
                    i3 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getAllowGeneratedReplies();
                    api.androidx.core.app.NotificationCompatBuilder$Api24Impl.setAllowGeneratedReplies(o0, i3);
                    o3 = "android.support.action.semanticAction";
                    i4 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getSemanticAction();
                    ((api.android.os.BaseBundle) o1).putInt(o3, i4);
                    i3 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getSemanticAction();
                    api.androidx.core.app.NotificationCompatBuilder$Api28Impl.setSemanticAction(o0, i3);
                    i3 = 29;
                    if (i2 < i3) { block = 12; continue; }
                case 11:
                    i3 = ((api.androidx.core.app.NotificationCompat$Action) arg1).isContextual();
                    api.androidx.core.app.NotificationCompatBuilder$Api29Impl.setContextual(o0, i3);
                case 12:
                    i3 = 31;
                    if (i2 < i3) { block = 14; continue; }
                case 13:
                    i2 = ((api.androidx.core.app.NotificationCompat$Action) arg1).isAuthenticationRequired();
                    api.androidx.core.app.NotificationCompatBuilder$Api31Impl.setAuthenticationRequired(o0, i2);
                case 14:
                    o2 = "android.support.action.showsUserInterface";
                    iA1 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getShowsUserInterface();
                    ((api.android.os.BaseBundle) o1).putBoolean(o2, iA1);
                    api.androidx.core.app.NotificationCompatBuilder$Api20Impl.addExtras(o0, o1);
                    arg1 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
                    o0 = api.androidx.core.app.NotificationCompatBuilder$Api20Impl.build(o0);
                    api.androidx.core.app.NotificationCompatBuilder$Api20Impl.addAction(arg1, o0);
                    return;
            }
        }
    }

    /** combineLists(Ljava/util/List;Ljava/util/List;)Ljava/util/List; */
    public static Object combineLists(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o0 = api.androidx.collection.ArraySet.$allocate();
                    i1 = ((api.java.util.List) arg1).size();
                    i2 = ((api.java.util.List) arg2).size();
                    i1 = i1 + i2;
                    ((api.androidx.collection.ArraySet) o0).$init(i1);
                    ((api.androidx.collection.ArraySet) o0).addAll$2(arg1);
                    ((api.androidx.collection.ArraySet) o0).addAll$2(arg2);
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init(o0);
                    return arg1;
            }
        }
    }

    /** getPeople(Ljava/util/List;)Ljava/util/List; */
    public static Object getPeople(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.List) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.app.Person.class);
                    o1 = ((api.androidx.core.app.Person) o1).resolveToLegacyUri();
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 3; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** removeSoundAndVibration(Landroid/app/Notification;)V */
    public static void removeSoundAndVibration(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.android.app.Notification) arg1).sound = o0;
        ((api.android.app.Notification) arg1).vibrate = o0;
        i0 = ((api.android.app.Notification) arg1).defaults;
        i0 = i0 & -4;
        ((api.android.app.Notification) arg1).defaults = i0;
        return;
    }

    /** build()Landroid/app/Notification; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilderCompat;
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) o0).mStyle;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.app.NotificationCompat$Style) o0).apply(self);
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) o0).makeContentView(self);
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o2 = ((api.androidx.core.app.NotificationCompatBuilder) self).buildInternal();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.android.app.Notification) o2).contentView = o1;
                    block = 9; continue;
                case 7:
                    o1 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilderCompat;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).mContentView;
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    ((api.android.app.Notification) o2).contentView = o1;
                case 9:
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) o0).makeBigContentView(self);
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    ((api.android.app.Notification) o2).bigContentView = o1;
                case 12:
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    o1 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilderCompat;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).mStyle;
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) o1).makeHeadsUpContentView(self);
                    if (o1 == null) { block = 15; continue; }
                case 14:
                    ((api.android.app.Notification) o2).headsUpContentView = o1;
                case 15:
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    o1 = api.androidx.core.app.NotificationCompat.getExtras(o2);
                    if (o1 == null) { block = 18; continue; }
                case 17:
                    ((api.androidx.core.app.NotificationCompat$Style) o0).addCompatExtras(o1);
                case 18:
                    return o2;
            }
        }
    }

    /** buildInternal()Landroid/app/Notification; */
    public static Object buildInternal(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
        o0 = ((api.android.app.Notification$Builder) o0).build();
        return o0;
    }

    /** getBuilder()Landroid/app/Notification$Builder; */
    public static Object getBuilder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mBuilder;
        return o0;
    }

    /** getContext()Landroid/content/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompatBuilder) self).mContext;
        return o0;
    }
}

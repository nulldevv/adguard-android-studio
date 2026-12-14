package lowered.androidx.media.app;

/** androidx.media.app.NotificationCompat$MediaStyle */
public final class NotificationCompat$MediaStyle {
    public static final int MAX_MEDIA_BUTTONS = 5;
    public static final int MAX_MEDIA_BUTTONS_IN_COMPACT = 3;
    /** [I */
    public int[] mActionsToShowInCompact;
    /** Landroid/app/PendingIntent; */
    public Object mCancelButtonIntent;
    public boolean mShowCancelButton;
    /** Landroid/support/v4/media/session/MediaSessionCompat$Token; */
    public Object mToken;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.core.app.NotificationCompat$Style) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.media.app.NotificationCompat$MediaStyle) self).mActionsToShowInCompact = o0;
        return;
    }

    /** <init>(Landroidx/core/app/NotificationCompat$Builder;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.core.app.NotificationCompat$Style) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.media.app.NotificationCompat$MediaStyle) self).mActionsToShowInCompact = o0;
        ((api.androidx.core.app.NotificationCompat$Style) self).setBuilder(arg1);
        return;
    }

    /** generateMediaActionButton(Landroidx/core/app/NotificationCompat$Action;)Landroid/widget/RemoteViews; */
    public static Object generateMediaActionButton(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getActionIntent();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = api.android.widget.RemoteViews.$allocate();
                    o2 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o2 = ((api.androidx.core.app.NotificationCompat$Builder) o2).mContext;
                    o2 = ((api.android.content.Context) o2).getPackageName();
                    i3 = api.androidx.media.R$layout.notification_media_action;
                    ((api.android.widget.RemoteViews) o1).$init(o2, i3);
                    i2 = api.androidx.media.R$id.action0;
                    i3 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getIcon();
                    ((api.android.widget.RemoteViews) o1).setImageViewResource(i2, i3);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i0 = api.androidx.media.R$id.action0;
                    o2 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getActionIntent();
                    ((api.android.widget.RemoteViews) o1).setOnClickPendingIntent(i0, o2);
                case 5:
                    i0 = api.androidx.media.R$id.action0;
                    arg1 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getTitle();
                    ((api.android.widget.RemoteViews) o1).setContentDescription(i0, arg1);
                    return o1;
            }
        }
    }

    /** getMediaSession(Landroid/app/Notification;)Landroid/support/v4/media/session/MediaSessionCompat$Token; */
    public static Object getMediaSession(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.core.app.NotificationCompat.getExtras(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = "android.mediaSession";
                    arg1 = ((api.android.os.Bundle) arg1).getParcelable(o0);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = api.android.support.v4.media.session.MediaSessionCompat$Token.a(arg1);
                    return arg1;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** apply(Landroidx/core/app/NotificationBuilderWithBuilderAccessor;)V */
    public static void apply(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.androidx.core.app.NotificationBuilderWithBuilderAccessor) arg1).getBuilder();
        o0 = api.android.app.Notification$MediaStyle.$allocate();
        ((api.android.app.Notification$MediaStyle) o0).$init();
        o0 = ((api.androidx.media.app.NotificationCompat$MediaStyle) self).fillInMediaStyle(o0);
        ((api.android.app.Notification$Builder) arg1).setStyle(o0);
        return;
    }

    /** fillInMediaStyle(Landroid/app/Notification$MediaStyle;)Landroid/app/Notification$MediaStyle; */
    public static Object fillInMediaStyle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.media.app.NotificationCompat$MediaStyle) self).mActionsToShowInCompact;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.app.Notification$MediaStyle) arg1).setShowActionsInCompactView(o0);
                case 2:
                    o0 = ((api.androidx.media.app.NotificationCompat$MediaStyle) self).mToken;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.android.support.v4.media.session.MediaSessionCompat$Token) o0).f();
                    o0 = bridge.Runtime.cast(o0, api.android.media.session.MediaSession$Token.class);
                    ((api.android.app.Notification$MediaStyle) arg1).setMediaSession(o0);
                case 4:
                    return arg1;
            }
        }
    }

    /** generateBigContentView()Landroid/widget/RemoteViews; */
    public static Object generateBigContentView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o0 = ((api.androidx.core.app.NotificationCompat$Builder) o0).mActions;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 5;
                    i0 = api.java.lang.Math.min(i0, i1);
                    i1 = ((api.androidx.media.app.NotificationCompat$MediaStyle) self).getBigContentViewLayoutResource(i0);
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) self).applyStandardTemplate(i2, i1, i2);
                    i3 = api.androidx.media.R$id.media_actions;
                    ((api.android.widget.RemoteViews) o1).removeAllViews(i3);
                    if (i0 <= 0) { block = 4; continue; }
                case 1:
                    i3 = i2;
                case 2:
                    if (i3 >= i0) { block = 4; continue; }
                case 3:
                    o4 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o4 = ((api.androidx.core.app.NotificationCompat$Builder) o4).mActions;
                    o4 = ((api.java.util.ArrayList) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.core.app.NotificationCompat$Action.class);
                    o4 = ((api.androidx.media.app.NotificationCompat$MediaStyle) self).generateMediaActionButton(o4);
                    i5 = api.androidx.media.R$id.media_actions;
                    ((api.android.widget.RemoteViews) o1).addView(i5, o4);
                    i3 = i3 + 1;
                    block = 2; continue;
                case 4:
                    i0 = ((api.androidx.media.app.NotificationCompat$MediaStyle) self).mShowCancelButton;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = api.androidx.media.R$id.cancel_action;
                    ((api.android.widget.RemoteViews) o1).setViewVisibility(i0, i2);
                    i0 = api.androidx.media.R$id.cancel_action;
                    o2 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o2 = ((api.androidx.core.app.NotificationCompat$Builder) o2).mContext;
                    o2 = ((api.android.content.Context) o2).getResources();
                    i3 = api.androidx.media.R$integer.cancel_button_image_alpha;
                    i2 = ((api.android.content.res.Resources) o2).getInteger(i3);
                    o3 = "setAlpha";
                    ((api.android.widget.RemoteViews) o1).setInt(i0, o3, i2);
                    i0 = api.androidx.media.R$id.cancel_action;
                    o2 = ((api.androidx.media.app.NotificationCompat$MediaStyle) self).mCancelButtonIntent;
                    ((api.android.widget.RemoteViews) o1).setOnClickPendingIntent(i0, o2);
                    block = 7; continue;
                case 6:
                    i0 = api.androidx.media.R$id.cancel_action;
                    i2 = 8;
                    ((api.android.widget.RemoteViews) o1).setViewVisibility(i0, i2);
                case 7:
                    return o1;
            }
        }
    }

    /** generateContentView()Landroid/widget/RemoteViews; */
    public static Object generateContentView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.media.app.NotificationCompat$MediaStyle) self).getContentViewLayoutResource();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).applyStandardTemplate(i1, i0, i2);
                    o3 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o3 = ((api.androidx.core.app.NotificationCompat$Builder) o3).mActions;
                    i3 = ((api.java.util.ArrayList) o3).size();
                    o4 = ((api.androidx.media.app.NotificationCompat$MediaStyle) self).mActionsToShowInCompact;
                    if (o4 != null) { block = 2; continue; }
                case 1:
                    i4 = i1;
                    block = 3; continue;
                case 2:
                    i4 = java.lang.reflect.Array.getLength(o4);
                    i5 = 3;
                    i4 = api.java.lang.Math.min(i4, i5);
                case 3:
                    i5 = api.androidx.media.R$id.media_actions;
                    ((api.android.widget.RemoteViews) o0).removeAllViews(i5);
                    if (i4 <= 0) { block = 9; continue; }
                case 4:
                    i5 = i1;
                case 5:
                    if (i5 >= i4) { block = 9; continue; }
                case 6:
                    if (i5 >= i3) { block = 8; continue; }
                case 7:
                    o6 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o6 = ((api.androidx.core.app.NotificationCompat$Builder) o6).mActions;
                    o7 = ((api.androidx.media.app.NotificationCompat$MediaStyle) self).mActionsToShowInCompact;
                    i7 = ((int[]) o7)[i5];
                    o6 = ((api.java.util.ArrayList) o6).get(i7);
                    o6 = bridge.Runtime.cast(o6, api.androidx.core.app.NotificationCompat$Action.class);
                    o6 = ((api.androidx.media.app.NotificationCompat$MediaStyle) self).generateMediaActionButton(o6);
                    i7 = api.androidx.media.R$id.media_actions;
                    ((api.android.widget.RemoteViews) o0).addView(i7, o6);
                    i5 = i5 + 1;
                    block = 5; continue;
                case 8:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.Integer.valueOf(i5);
                    i3 = i3 - i2;
                    o2 = api.java.lang.Integer.valueOf(i3);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o2 = "setShowActionsInCompactView: action %d out of bounds (max %d)";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 9:
                    i2 = ((api.androidx.media.app.NotificationCompat$MediaStyle) self).mShowCancelButton;
                    i3 = 8;
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    i2 = api.androidx.media.R$id.end_padder;
                    ((api.android.widget.RemoteViews) o0).setViewVisibility(i2, i3);
                    i2 = api.androidx.media.R$id.cancel_action;
                    ((api.android.widget.RemoteViews) o0).setViewVisibility(i2, i1);
                    i1 = api.androidx.media.R$id.cancel_action;
                    o2 = ((api.androidx.media.app.NotificationCompat$MediaStyle) self).mCancelButtonIntent;
                    ((api.android.widget.RemoteViews) o0).setOnClickPendingIntent(i1, o2);
                    i1 = api.androidx.media.R$id.cancel_action;
                    o2 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o2 = ((api.androidx.core.app.NotificationCompat$Builder) o2).mContext;
                    o2 = ((api.android.content.Context) o2).getResources();
                    i3 = api.androidx.media.R$integer.cancel_button_image_alpha;
                    i2 = ((api.android.content.res.Resources) o2).getInteger(i3);
                    o3 = "setAlpha";
                    ((api.android.widget.RemoteViews) o0).setInt(i1, o3, i2);
                    block = 12; continue;
                case 11:
                    i2 = api.androidx.media.R$id.end_padder;
                    ((api.android.widget.RemoteViews) o0).setViewVisibility(i2, i1);
                    i1 = api.androidx.media.R$id.cancel_action;
                    ((api.android.widget.RemoteViews) o0).setViewVisibility(i1, i3);
                case 12:
                    return o0;
            }
        }
    }

    /** getBigContentViewLayoutResource(I)I */
    public static int getBigContentViewLayoutResource(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    if (arg1 > i0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.media.R$layout.notification_template_big_media_narrow;
                    block = 3; continue;
                case 2:
                    arg1 = api.androidx.media.R$layout.notification_template_big_media;
                case 3:
                    return arg1;
            }
        }
    }

    /** getContentViewLayoutResource()I */
    public static int getContentViewLayoutResource(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.media.R$layout.notification_template_media;
        return i0;
    }

    /** makeBigContentView(Landroidx/core/app/NotificationBuilderWithBuilderAccessor;)Landroid/widget/RemoteViews; */
    public static Object makeBigContentView(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** makeContentView(Landroidx/core/app/NotificationBuilderWithBuilderAccessor;)Landroid/widget/RemoteViews; */
    public static Object makeContentView(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** setCancelButtonIntent(Landroid/app/PendingIntent;)Landroidx/media/app/NotificationCompat$MediaStyle; */
    public static Object setCancelButtonIntent(Object self, Object arg1) throws Throwable {
        ((api.androidx.media.app.NotificationCompat$MediaStyle) self).mCancelButtonIntent = arg1;
        return self;
    }

    /** setMediaSession(Landroid/support/v4/media/session/MediaSessionCompat$Token;)Landroidx/media/app/NotificationCompat$MediaStyle; */
    public static Object setMediaSession(Object self, Object arg1) throws Throwable {
        ((api.androidx.media.app.NotificationCompat$MediaStyle) self).mToken = arg1;
        return self;
    }

    /** setShowActionsInCompactView([I)Landroidx/media/app/NotificationCompat$MediaStyle; */
    public static Object setShowActionsInCompactView(Object self, Object arg1) throws Throwable {
        ((api.androidx.media.app.NotificationCompat$MediaStyle) self).mActionsToShowInCompact = arg1;
        return self;
    }

    /** setShowCancelButton(Z)Landroidx/media/app/NotificationCompat$MediaStyle; */
    public static Object setShowCancelButton(Object self, int arg1) throws Throwable {
        return self;
    }
}

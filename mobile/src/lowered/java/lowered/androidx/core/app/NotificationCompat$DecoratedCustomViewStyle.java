package lowered.androidx.core.app;

/** NotificationCompat.java (androidx.core.app.NotificationCompat$DecoratedCustomViewStyle) */
public final class NotificationCompat$DecoratedCustomViewStyle {
    public static final int MAX_ACTION_BUTTONS = 3;
    public static final String TEMPLATE_CLASS_NAME = "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Style) self).$init();
        return;
    }

    /** createRemoteViews(Landroid/widget/RemoteViews;Z)Landroid/widget/RemoteViews; */
    public static Object createRemoteViews(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.R$layout.notification_template_custom_big;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).applyStandardTemplate(i1, i0, i2);
                    i1 = api.androidx.core.R$id.actions;
                    ((api.android.widget.RemoteViews) o0).removeAllViews(i1);
                    o1 = ((api.androidx.core.app.NotificationCompat$Style) self).mBuilder;
                    o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).mActions;
                    o1 = api.androidx.core.app.NotificationCompat$DecoratedCustomViewStyle.getNonContextualActions(o1);
                    if (arg2 == 0) { block = 6; continue; }
                case 1:
                    if (o1 == null) { block = 6; continue; }
                case 2:
                    arg2 = ((api.java.util.List) o1).size();
                    i3 = 3;
                    arg2 = api.java.lang.Math.min(arg2, i3);
                    if (arg2 <= 0) { block = 6; continue; }
                case 3:
                    i3 = i2;
                case 4:
                    if (i3 >= arg2) { block = 7; continue; }
                case 5:
                    o4 = ((api.java.util.List) o1).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.core.app.NotificationCompat$Action.class);
                    o4 = ((api.androidx.core.app.NotificationCompat$DecoratedCustomViewStyle) self).generateActionButton(o4);
                    i5 = api.androidx.core.R$id.actions;
                    ((api.android.widget.RemoteViews) o0).addView(i5, o4);
                    i3 = i3 + 1;
                    block = 4; continue;
                case 6:
                    i2 = 8;
                case 7:
                    arg2 = api.androidx.core.R$id.actions;
                    ((api.android.widget.RemoteViews) o0).setViewVisibility(arg2, i2);
                    arg2 = api.androidx.core.R$id.action_divider;
                    ((api.android.widget.RemoteViews) o0).setViewVisibility(arg2, i2);
                    ((api.androidx.core.app.NotificationCompat$Style) self).buildIntoRemoteViews(o0, arg1);
                    return o0;
            }
        }
    }

    /** generateActionButton(Landroidx/core/app/NotificationCompat$Action;)Landroid/widget/RemoteViews; */
    public static Object generateActionButton(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Action) arg1).actionIntent;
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
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i3 = api.androidx.core.R$layout.notification_action_tombstone;
                    block = 6; continue;
                case 5:
                    i3 = api.androidx.core.R$layout.notification_action;
                case 6:
                    ((api.android.widget.RemoteViews) o1).$init(o2, i3);
                    o2 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getIconCompat();
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    i3 = api.androidx.core.R$id.action_image;
                    i4 = api.androidx.core.R$color.notification_action_color_filter;
                    o2 = ((api.androidx.core.app.NotificationCompat$Style) self).createColoredBitmap(o2, i4);
                    ((api.android.widget.RemoteViews) o1).setImageViewBitmap(i3, o2);
                case 8:
                    i2 = api.androidx.core.R$id.action_text;
                    o3 = ((api.androidx.core.app.NotificationCompat$Action) arg1).title;
                    ((api.android.widget.RemoteViews) o1).setTextViewText(i2, o3);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    i0 = api.androidx.core.R$id.action_container;
                    o2 = ((api.androidx.core.app.NotificationCompat$Action) arg1).actionIntent;
                    ((api.android.widget.RemoteViews) o1).setOnClickPendingIntent(i0, o2);
                case 10:
                    i0 = api.androidx.core.R$id.action_container;
                    arg1 = ((api.androidx.core.app.NotificationCompat$Action) arg1).title;
                    ((api.android.widget.RemoteViews) o1).setContentDescription(i0, arg1);
                    return o1;
            }
        }
    }

    /** getNonContextualActions(Ljava/util/List;)Ljava/util/List; */
    public static Object getNonContextualActions(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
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
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.app.NotificationCompat$Action.class);
                    i2 = ((api.androidx.core.app.NotificationCompat$Action) o1).isContextual();
                    if (i2 != 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.List) o0).add(o1);
                    block = 3; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** apply(Landroidx/core/app/NotificationBuilderWithBuilderAccessor;)V */
    public static void apply(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.androidx.core.app.NotificationBuilderWithBuilderAccessor) arg1).getBuilder();
        o0 = api.androidx.core.app.NotificationCompat$DecoratedCustomViewStyle$Api24Impl.createDecoratedCustomViewStyle();
        ((api.android.app.Notification$Builder) arg1).setStyle(o0);
        return;
    }

    /** displayCustomViewInline()Z */
    public static int displayCustomViewInline(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** getClassName()Ljava/lang/String; */
    public static Object getClassName(Object self) throws Throwable {
        Object o0 = null;
        o0 = "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
        return o0;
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

    /** makeHeadsUpContentView(Landroidx/core/app/NotificationBuilderWithBuilderAccessor;)Landroid/widget/RemoteViews; */
    public static Object makeHeadsUpContentView(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }
}

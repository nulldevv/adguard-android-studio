package lowered.androidx.core.app;

/** androidx.core.app.NotificationCompat$InboxStyle */
public final class NotificationCompat$InboxStyle {
    public static final String TEMPLATE_CLASS_NAME = "androidx.core.app.NotificationCompat$InboxStyle";
    /** Ljava/util/ArrayList; */
    public Object mTexts;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.core.app.NotificationCompat$Style) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.core.app.NotificationCompat$InboxStyle) self).mTexts = o0;
        return;
    }

    /** <init>(Landroidx/core/app/NotificationCompat$Builder;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.core.app.NotificationCompat$Style) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.core.app.NotificationCompat$InboxStyle) self).mTexts = o0;
        ((api.androidx.core.app.NotificationCompat$Style) self).setBuilder(arg1);
        return;
    }

    /** addLine(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$InboxStyle; */
    public static Object addLine(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.NotificationCompat$InboxStyle) self).mTexts;
                    arg1 = api.androidx.core.app.NotificationCompat$Builder.limitCharSequenceLength(arg1);
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 2:
                    return self;
            }
        }
    }

    /** apply(Landroidx/core/app/NotificationBuilderWithBuilderAccessor;)V */
    public static void apply(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.core.app.NotificationBuilderWithBuilderAccessor) arg1).getBuilder();
                    o0 = api.android.app.Notification$InboxStyle.$allocate();
                    ((api.android.app.Notification$InboxStyle) o0).$init(arg1);
                    arg1 = ((api.androidx.core.app.NotificationCompat$Style) self).mBigContentTitle;
                    arg1 = ((api.android.app.Notification$InboxStyle) o0).setBigContentTitle(arg1);
                    i0 = ((api.androidx.core.app.NotificationCompat$Style) self).mSummaryTextSet;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.NotificationCompat$Style) self).mSummaryText;
                    ((api.android.app.Notification$InboxStyle) arg1).setSummaryText(o0);
                case 2:
                    o0 = ((api.androidx.core.app.NotificationCompat$InboxStyle) self).mTexts;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.CharSequence.class);
                    ((api.android.app.Notification$InboxStyle) arg1).addLine(o1);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** clearCompatExtraKeys(Landroid/os/Bundle;)V */
    public static void clearCompatExtraKeys(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.core.app.NotificationCompat$Style) self).$parent$clearCompatExtraKeys(arg1);
        o0 = "android.textLines";
        ((api.android.os.Bundle) arg1).remove(o0);
        return;
    }

    /** getClassName()Ljava/lang/String; */
    public static Object getClassName(Object self) throws Throwable {
        Object o0 = null;
        o0 = "androidx.core.app.NotificationCompat$InboxStyle";
        return o0;
    }

    /** restoreFromCompatExtras(Landroid/os/Bundle;)V */
    public static void restoreFromCompatExtras(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.app.NotificationCompat$Style) self).$parent$restoreFromCompatExtras(arg1);
                    o0 = ((api.androidx.core.app.NotificationCompat$InboxStyle) self).mTexts;
                    ((api.java.util.ArrayList) o0).clear();
                    o0 = "android.textLines";
                    i1 = ((api.android.os.BaseBundle) arg1).containsKey(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.core.app.NotificationCompat$InboxStyle) self).mTexts;
                    arg1 = ((api.android.os.Bundle) arg1).getCharSequenceArray(o0);
                    api.java.util.Collections.addAll(o1, arg1);
                case 2:
                    return;
            }
        }
    }

    /** setBigContentTitle(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$InboxStyle; */
    public static Object setBigContentTitle(Object self, Object arg1) throws Throwable {
        arg1 = api.androidx.core.app.NotificationCompat$Builder.limitCharSequenceLength(arg1);
        ((api.androidx.core.app.NotificationCompat$Style) self).mBigContentTitle = arg1;
        return self;
    }

    /** setSummaryText(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$InboxStyle; */
    public static Object setSummaryText(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = api.androidx.core.app.NotificationCompat$Builder.limitCharSequenceLength(arg1);
        ((api.androidx.core.app.NotificationCompat$Style) self).mSummaryText = arg1;
        iA1 = 1;
        ((api.androidx.core.app.NotificationCompat$Style) self).mSummaryTextSet = iA1;
        return self;
    }
}

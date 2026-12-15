package lowered.P3;

/** NotificationSupportEmbryo.kt (P3.g) */
public final class NotificationSupportEmbryo {
    /** LP3/g$a; */
    public static Object b;
    /** LF2/n; */
    public static Object c;
    /** [LP3/c; */
    public Object[] channels;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.P3.NotificationSupportEmbryo$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.P3.NotificationSupportEmbryo$a) o0).$init(o1);
        api.P3.NotificationSupportEmbryo.b = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.P3.NotificationSupportEmbryo.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.P3.NotificationSupportEmbryo.c = o0;
        return;
    }

    /** <init>([LP3/c;)V */
    public static void initialize(Object self, Object channels) throws Throwable {
        Object o0 = null;
        o0 = "channels";
        api.kotlin.jvm.internal.Intrinsics.f(channels, o0);
        ((api.java.lang.Object) self).$init();
        ((api.P3.NotificationSupportEmbryo) self).channels = channels;
        return;
    }

    /** a(Landroid/content/Context;Landroidx/core/app/NotificationManagerCompat;)V */
    public static void a(Object self, Object context, Object androidManager) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i5 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    o0 = "androidManager";
                    api.kotlin.jvm.internal.Intrinsics.f(androidManager, o0);
                    o0 = api.P3.NotificationSupportEmbryo.c;
                    o1 = "Request \'create or update notification channels\' received";
                    ((api.F2.Logger) o0).debug(o1);
                    o0 = ((api.P3.NotificationSupportEmbryo) self).channels;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 7; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    o4 = api.P3.NotificationSupportEmbryo.c;
                case 3:
                    try {
                        i5 = ((api.P3.ChannelInfo) o3).getNameId();
                        o5 = ((api.android.content.Context) context).getString(i5);
                        o6 = "getString(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(o5, o6);
                        o6 = api.android.app.NotificationChannel.$allocate();
                        o7 = ((api.P3.ChannelInfo) o3).getId();
                        i8 = ((api.P3.ChannelInfo) o3).getImportance();
                        ((api.android.app.NotificationChannel) o6).$init(o7, o5, i8);
                        i5 = ((api.P3.ChannelInfo) o3).getDescriptionId();
                        o5 = ((api.android.content.Context) context).getString(i5);
                        ((api.android.app.NotificationChannel) o6).setDescription(o5);
                        i5 = ((api.P3.ChannelInfo) o3).getShowBadge();
                        ((api.android.app.NotificationChannel) o6).setShowBadge(i5);
                        i5 = 0;
                        o5 = null;
                        ((api.android.app.NotificationChannel) o6).setSound(o5, o5);
                        ((api.androidx.core.app.NotificationManagerCompat) androidManager).createNotificationChannel(o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o5 = caughtError;
                    o3 = ((api.P3.ChannelInfo) o3).getId();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Error occurred while a notification channel creating, info ID: ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.F2.Logger) o4).error(o3, o5);
                case 6:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 7:
                    return;
            }
        }
    }

    /** b(Landroidx/core/app/NotificationManagerCompat;)V */
    public static void b(Object self, Object androidManager) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i11 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "androidManager";
                    api.kotlin.jvm.internal.Intrinsics.f(androidManager, o0);
                    o0 = api.P3.NotificationSupportEmbryo.c;
                    o1 = "Request \'remove useless channels\' received";
                    ((api.F2.Logger) o0).debug(o1);
                    o0 = ((api.P3.NotificationSupportEmbryo) self).channels;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o4 = ((api.P3.ChannelInfo) o4).getId();
                    ((api.java.util.Collection) o1).add(o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.core.app.NotificationManagerCompat) androidManager).getNotificationChannels();
                    o2 = api.P3.NotificationSupportEmbryo.c;
                    i3 = ((api.java.util.List) o0).size();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Notification channels total count: ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.F2.Logger) o2).debug(o3);
                    o2 = "also(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.android.app.NotificationChannel.class);
                    o4 = ((api.android.app.NotificationChannel) o4).getId();
                    i4 = ((api.java.util.List) o1).contains(o4);
                    i4 = i4 ^ 1;
                    if (i4 == 0) { block = 4; continue; }
                case 6:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 4; continue;
                case 7:
                    o0 = api.A2.CollectionExtensions.b(o2);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 15; continue; }
                case 8:
                    o10 = api.P3.NotificationSupportEmbryo.c;
                    i11 = ((api.java.util.List) o0).size();
                    o7 = api.P3.NotificationSupportEmbryo$b.e;
                    i8 = 31;
                    i9 = 0;
                    o9 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = o0;
                    o1 = api.n6.q.v0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Useless channels found to delete them, size=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i11);
                    o3 = " IDs: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o10).debug(o1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 9:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 15; continue; }
                case 10:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.app.NotificationChannel.class);
                case 11:
                    try {
                        o2 = ((api.android.app.NotificationChannel) o1).getId();
                        o3 = "miscellaneous";
                        i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                        if (i2 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        o1 = ((api.android.app.NotificationChannel) o1).getId();
                        ((api.androidx.core.app.NotificationManagerCompat) androidManager).deleteNotificationChannel(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 9; continue;
                case 14:
                    o1 = caughtError;
                    o2 = api.P3.NotificationSupportEmbryo.c;
                    o3 = "The error occurred while \'remove useless channels\' processing";
                    ((api.F2.Logger) o2).error(o3, o1);
                    block = 9; continue;
                case 15:
                    return;
            }
        }
    }
}

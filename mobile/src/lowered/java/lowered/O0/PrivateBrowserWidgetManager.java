package lowered.O0;

/** PrivateBrowserWidgetManager.kt (O0.c) */
public final class PrivateBrowserWidgetManager {
    /** LO0/c$a; */
    public static Object b;
    /** LC3/n; */
    public static Object c;
    /** Landroid/content/Context; */
    public Object context;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.O0.PrivateBrowserWidgetManager$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.O0.PrivateBrowserWidgetManager$a) o0).$init(o1);
        api.O0.PrivateBrowserWidgetManager.b = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.O0.PrivateBrowserWidgetManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.O0.PrivateBrowserWidgetManager.c = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.java.lang.Object) self).$init();
        ((api.O0.PrivateBrowserWidgetManager) self).context = context;
        ((api.O0.PrivateBrowserWidgetManager) self).a();
        context = api.O0.PrivateBrowserWidgetManager.c;
        o0 = "Private Browser Widget Manager is initialized";
        ((api.C3.Logger) context).info(o0);
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.O0.PrivateBrowserWidgetManager.c;
                    o1 = "Request \'update private browser widget\' received";
                    ((api.C3.Logger) o0).info(o1);
                    o0 = api.android.content.Intent.$allocate();
                    o1 = ((api.O0.PrivateBrowserWidgetManager) self).context;
                    o2 = api.com.adguard.android.ui.activity.PrivateBrowserActivity.class;
                    ((api.android.content.Intent) o0).$init(o1, o2);
                    i1 = 0x80000;
                    o0 = ((api.android.content.Intent) o0).setFlags(i1);
                    o1 = "setFlags(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.android.content.ComponentName.$allocate();
                    o2 = ((api.O0.PrivateBrowserWidgetManager) self).context;
                    o3 = api.com.adguard.android.receiver.PrivateBrowserWidgetProvider.class;
                    ((api.android.content.ComponentName) o1).$init(o2, o3);
                    o2 = ((api.O0.PrivateBrowserWidgetManager) self).context;
                    o2 = api.android.appwidget.AppWidgetManager.getInstance(o2);
                    o1 = ((api.android.appwidget.AppWidgetManager) o2).getAppWidgetIds(o1);
                    o3 = "getAppWidgetIds(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                case 1:
                    if (i5 >= i3) { block = 3; continue; }
                case 2:
                    i6 = ((int[]) o1)[i5];
                    o7 = ((api.O0.PrivateBrowserWidgetManager) self).context;
                    i8 = 0xc000000;
                    o7 = api.android.app.PendingIntent.getActivity(o7, i4, o0, i8);
                    o8 = "getActivity(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o8);
                    o8 = api.android.widget.RemoteViews.$allocate();
                    o9 = ((api.O0.PrivateBrowserWidgetManager) self).context;
                    o9 = ((api.android.content.Context) o9).getPackageName();
                    i10 = api.e.g.D5;
                    ((api.android.widget.RemoteViews) o8).$init(o9, i10);
                    i9 = api.e.f.V5;
                    ((api.android.widget.RemoteViews) o8).setOnClickPendingIntent(i9, o7);
                    ((api.android.appwidget.AppWidgetManager) o2).updateAppWidget(i6, o8);
                    i5 = i5 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}

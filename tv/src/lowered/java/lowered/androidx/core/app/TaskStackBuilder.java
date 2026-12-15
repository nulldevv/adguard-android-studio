package lowered.androidx.core.app;

/** TaskStackBuilder.java (androidx.core.app.TaskStackBuilder) */
public final class TaskStackBuilder {
    public static final String TAG = "TaskStackBuilder";
    /** Ljava/util/ArrayList; */
    public Object mIntents;
    /** Landroid/content/Context; */
    public Object mSourceContext;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.core.app.TaskStackBuilder) self).mIntents = o0;
        ((api.androidx.core.app.TaskStackBuilder) self).mSourceContext = arg1;
        return;
    }

    /** create(Landroid/content/Context;)Landroidx/core/app/TaskStackBuilder; */
    public static Object create(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.app.TaskStackBuilder.$allocate();
        ((api.androidx.core.app.TaskStackBuilder) o0).$init(arg1);
        return o0;
    }

    /** from(Landroid/content/Context;)Landroidx/core/app/TaskStackBuilder; */
    public static Object from(Object arg1) throws Throwable {
        arg1 = api.androidx.core.app.TaskStackBuilder.create(arg1);
        return arg1;
    }

    /** addNextIntent(Landroid/content/Intent;)Landroidx/core/app/TaskStackBuilder; */
    public static Object addNextIntent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.TaskStackBuilder) self).mIntents;
        ((api.java.util.ArrayList) o0).add(arg1);
        return self;
    }

    /** addNextIntentWithParentStack(Landroid/content/Intent;)Landroidx/core/app/TaskStackBuilder; */
    public static Object addNextIntentWithParentStack(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Intent) arg1).getComponent();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.TaskStackBuilder) self).mSourceContext;
                    o0 = ((api.android.content.Context) o0).getPackageManager();
                    o0 = ((api.android.content.Intent) arg1).resolveActivity(o0);
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.core.app.TaskStackBuilder) self).addParentStack$2(o0);
                case 4:
                    ((api.androidx.core.app.TaskStackBuilder) self).addNextIntent(arg1);
                    return self;
            }
        }
    }

    /** addParentStack(Landroid/app/Activity;)Landroidx/core/app/TaskStackBuilder; */
    public static Object addParentStack(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.core.app.TaskStackBuilder$SupportParentable ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.app.TaskStackBuilder$SupportParentable.class);
                    o0 = ((api.androidx.core.app.TaskStackBuilder$SupportParentable) o0).getSupportParentActivityIntent();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.androidx.core.app.NavUtils.getParentActivityIntent(arg1);
                case 5:
                    if (o0 == null) { block = 9; continue; }
                case 6:
                    arg1 = ((api.android.content.Intent) o0).getComponent();
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    arg1 = ((api.androidx.core.app.TaskStackBuilder) self).mSourceContext;
                    arg1 = ((api.android.content.Context) arg1).getPackageManager();
                    arg1 = ((api.android.content.Intent) o0).resolveActivity(arg1);
                case 8:
                    ((api.androidx.core.app.TaskStackBuilder) self).addParentStack$2(arg1);
                    ((api.androidx.core.app.TaskStackBuilder) self).addNextIntent(o0);
                case 9:
                    return self;
            }
        }
    }

    /** addParentStack(Landroid/content/ComponentName;)Landroidx/core/app/TaskStackBuilder; */
    public static Object addParentStack$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.TaskStackBuilder) self).mIntents;
                    i0 = ((api.java.util.ArrayList) o0).size();
                case 1:
                    try {
                        o1 = ((api.androidx.core.app.TaskStackBuilder) self).mSourceContext;
                        arg1 = api.androidx.core.app.NavUtils.getParentActivityIntent(o1, arg1);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        if (arg1 == null) { block = 6; continue; }
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.androidx.core.app.TaskStackBuilder) self).mIntents;
                        ((api.java.util.ArrayList) o1).add(i0, arg1);
                        o1 = ((api.androidx.core.app.TaskStackBuilder) self).mSourceContext;
                        arg1 = ((api.android.content.Intent) arg1).getComponent();
                        arg1 = api.androidx.core.app.NavUtils.getParentActivityIntent(o1, arg1);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 2; continue;
                case 5:
                    arg1 = caughtError;
                    block = 7; continue;
                case 6:
                    return self;
                case 7:
                    o0 = "TaskStackBuilder";
                    o1 = "Bad ComponentName while traversing activity parent metadata";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o0, o1);
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init$2(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** addParentStack(Ljava/lang/Class;)Landroidx/core/app/TaskStackBuilder; */
    public static Object addParentStack$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.content.ComponentName.$allocate();
        o1 = ((api.androidx.core.app.TaskStackBuilder) self).mSourceContext;
        ((api.android.content.ComponentName) o0).$init$2(o1, arg1);
        arg1 = ((api.androidx.core.app.TaskStackBuilder) self).addParentStack$2(o0);
        return arg1;
    }

    /** editIntentAt(I)Landroid/content/Intent; */
    public static Object editIntentAt(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.core.app.TaskStackBuilder) self).mIntents;
        oA1 = ((api.java.util.ArrayList) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.android.content.Intent.class);
        return oA1;
    }

    /** getIntent(I)Landroid/content/Intent; */
    public static Object getIntent(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.core.app.TaskStackBuilder) self).editIntentAt(arg1);
        return oA1;
    }

    /** getIntentCount()I */
    public static int getIntentCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.app.TaskStackBuilder) self).mIntents;
        i0 = ((api.java.util.ArrayList) o0).size();
        return i0;
    }

    /** getIntents()[Landroid/content/Intent; */
    public static Object getIntents(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.TaskStackBuilder) self).mIntents;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    o1 = new api.android.content.Intent[i0];
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = api.android.content.Intent.$allocate();
                    o3 = ((api.androidx.core.app.TaskStackBuilder) self).mIntents;
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.java.util.ArrayList) o3).get(i4);
                    o3 = bridge.Runtime.cast(o3, api.android.content.Intent.class);
                    ((api.android.content.Intent) o2).$init$2(o3);
                    i3 = 0x1000c000;
                    o2 = ((api.android.content.Intent) o2).addFlags(i3);
                    ((Object[]) o1)[i4] = o2;
                    i2 = 1;
                case 3:
                    if (i2 >= i0) { block = 5; continue; }
                case 4:
                    o3 = api.android.content.Intent.$allocate();
                    o4 = ((api.androidx.core.app.TaskStackBuilder) self).mIntents;
                    o4 = ((api.java.util.ArrayList) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.android.content.Intent.class);
                    ((api.android.content.Intent) o3).$init$2(o4);
                    ((Object[]) o1)[i2] = o3;
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    return o1;
            }
        }
    }

    /** getPendingIntent(II)Landroid/app/PendingIntent; */
    public static Object getPendingIntent(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        oA1 = ((api.androidx.core.app.TaskStackBuilder) self).getPendingIntent(arg1, arg2, o0);
        return oA1;
    }

    /** getPendingIntent(IILandroid/os/Bundle;)Landroid/app/PendingIntent; */
    public static Object getPendingIntent$2(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.TaskStackBuilder) self).mIntents;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.TaskStackBuilder) self).mIntents;
                    i1 = 0;
                    o1 = null;
                    o2 = new api.android.content.Intent[i1];
                    o0 = ((api.java.util.ArrayList) o0).toArray(o2);
                    o0 = bridge.Runtime.cast(o0, api.android.content.Intent[].class);
                    o2 = api.android.content.Intent.$allocate();
                    o3 = ((Object[]) o0)[i1];
                    ((api.android.content.Intent) o2).$init$2(o3);
                    i3 = 0x1000c000;
                    o2 = ((api.android.content.Intent) o2).addFlags(i3);
                    ((Object[]) o0)[i1] = o2;
                    o1 = ((api.androidx.core.app.TaskStackBuilder) self).mSourceContext;
                    oA1 = api.android.app.PendingIntent.getActivities(o1, arg1, o0, arg2, arg3);
                    return oA1;
                case 2:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "No intents added to TaskStackBuilder; cannot getPendingIntent";
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.TaskStackBuilder) self).mIntents;
        o0 = ((api.java.util.ArrayList) o0).iterator();
        return o0;
    }

    /** startActivities()V */
    public static void startActivities(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.app.TaskStackBuilder) self).startActivities(o0);
        return;
    }

    /** startActivities(Landroid/os/Bundle;)V */
    public static void startActivities$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.TaskStackBuilder) self).mIntents;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.TaskStackBuilder) self).mIntents;
                    i1 = 0;
                    o1 = null;
                    o2 = new api.android.content.Intent[i1];
                    o0 = ((api.java.util.ArrayList) o0).toArray(o2);
                    o0 = bridge.Runtime.cast(o0, api.android.content.Intent[].class);
                    o2 = api.android.content.Intent.$allocate();
                    o3 = ((Object[]) o0)[i1];
                    ((api.android.content.Intent) o2).$init$2(o3);
                    i3 = 0x1000c000;
                    o2 = ((api.android.content.Intent) o2).addFlags(i3);
                    ((Object[]) o0)[i1] = o2;
                    o1 = ((api.androidx.core.app.TaskStackBuilder) self).mSourceContext;
                    iA1 = api.androidx.core.content.ContextCompat.startActivities(o1, o0, arg1);
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    arg1 = api.android.content.Intent.$allocate();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 + -1;
                    o0 = ((Object[]) o0)[i1];
                    ((api.android.content.Intent) arg1).$init$2(o0);
                    i0 = 0x10000000;
                    ((api.android.content.Intent) arg1).addFlags(i0);
                    o0 = ((api.androidx.core.app.TaskStackBuilder) self).mSourceContext;
                    ((api.android.content.Context) o0).startActivity(arg1);
                case 3:
                    return;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "No intents added to TaskStackBuilder; cannot startActivities";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}

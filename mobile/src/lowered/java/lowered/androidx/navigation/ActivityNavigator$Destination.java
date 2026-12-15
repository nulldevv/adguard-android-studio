package lowered.androidx.navigation;

/** ActivityNavigator.kt (androidx.navigation.ActivityNavigator$Destination) */
public final class ActivityNavigator$Destination {
    public String action;
    /** Landroid/content/ComponentName; */
    public Object component;
    /** Landroid/net/Uri; */
    public Object data;
    public String dataPattern;
    /** Landroid/content/Intent; */
    public Object intent;
    public String targetPackage;

    /** <init>(Landroidx/navigation/Navigator;)V */
    public static void initialize(Object self, Object activityNavigator) throws Throwable {
        Object o0 = null;
        o0 = "activityNavigator";
        api.kotlin.jvm.internal.Intrinsics.g(activityNavigator, o0);
        ((api.androidx.navigation.NavDestination) self).$init(activityNavigator);
        return;
    }

    /** <init>(Landroidx/navigation/NavigatorProvider;)V */
    public static void initialize$2(Object self, Object navigatorProvider) throws Throwable {
        Object o0 = null;
        o0 = "navigatorProvider";
        api.kotlin.jvm.internal.Intrinsics.g(navigatorProvider, o0);
        o0 = api.androidx.navigation.ActivityNavigator.class;
        navigatorProvider = ((api.androidx.navigation.NavigatorProvider) navigatorProvider).getNavigator(o0);
        ((api.androidx.navigation.ActivityNavigator$Destination) self).$init(navigatorProvider);
        return;
    }

    /** parseApplicationId(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String; */
    public static Object parseApplicationId(Object self, Object arg1, Object pattern) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (pattern == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.android.content.Context) arg1).getPackageName();
                    arg1 = "context.packageName";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, arg1);
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    o1 = "${applicationId}";
                    i3 = 0;
                    o3 = null;
                    o0 = pattern;
                    arg1 = api.N8.o.E(o0, o1, o2, i3, i4, o5);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (other == null) { block = 14; continue; }
                case 3:
                    i2 = (other instanceof api.androidx.navigation.ActivityNavigator$Destination ? 1 : 0);
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    block = 14; continue;
                case 5:
                    i2 = ((api.androidx.navigation.NavDestination) self).$parent$$equals(other);
                    if (i2 == 0) { block = 12; continue; }
                case 6:
                    o2 = ((api.androidx.navigation.ActivityNavigator$Destination) self).intent;
                    if (o2 == null) { block = 9; continue; }
                case 7:
                    o3 = other;
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.ActivityNavigator$Destination.class);
                    o3 = ((api.androidx.navigation.ActivityNavigator$Destination) o3).intent;
                    i2 = ((api.android.content.Intent) o2).filterEquals(o3);
                    if (i2 == 0) { block = 12; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o2 = other;
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.ActivityNavigator$Destination.class);
                    o2 = ((api.androidx.navigation.ActivityNavigator$Destination) o2).intent;
                    if (o2 != null) { block = 12; continue; }
                case 10:
                    o2 = ((api.androidx.navigation.ActivityNavigator$Destination) self).dataPattern;
                    other = bridge.Runtime.cast(other, api.androidx.navigation.ActivityNavigator$Destination.class);
                    other = ((api.androidx.navigation.ActivityNavigator$Destination) other).dataPattern;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o2, other);
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i0 = i1;
                case 13:
                    return i0;
                case 14:
                    return i1;
            }
        }
    }

    /** getAction()Ljava/lang/String; */
    public static Object getAction(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.ActivityNavigator$Destination) self).intent;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.content.Intent) o0).getAction();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getComponent()Landroid/content/ComponentName; */
    public static Object getComponent(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.ActivityNavigator$Destination) self).intent;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.content.Intent) o0).getComponent();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getData()Landroid/net/Uri; */
    public static Object getData(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.ActivityNavigator$Destination) self).intent;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.content.Intent) o0).getData();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getDataPattern()Ljava/lang/String; */
    public static Object getDataPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.ActivityNavigator$Destination) self).dataPattern;
        return o0;
    }

    /** getIntent()Landroid/content/Intent; */
    public static Object getIntent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.ActivityNavigator$Destination) self).intent;
        return o0;
    }

    /** getTargetPackage()Ljava/lang/String; */
    public static Object getTargetPackage(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.ActivityNavigator$Destination) self).intent;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.content.Intent) o0).getPackage();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.navigation.NavDestination) self).$parent$$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.androidx.navigation.ActivityNavigator$Destination) self).intent;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.android.content.Intent) o1).filterHashCode();
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.androidx.navigation.ActivityNavigator$Destination) self).dataPattern;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 5:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** onInflate(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void onInflate(Object self, Object arg1, Object attrs) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "attrs";
                    api.kotlin.jvm.internal.Intrinsics.g(attrs, o0);
                    ((api.androidx.navigation.NavDestination) self).onInflate2(arg1, attrs);
                    o0 = ((api.android.content.Context) arg1).getResources();
                    o1 = api.androidx.navigation.R$styleable.ActivityNavigator;
                    attrs = ((api.android.content.res.Resources) o0).obtainAttributes(attrs, o1);
                    o0 = "context.resources.obtain\u2026tyNavigator\n            )";
                    api.kotlin.jvm.internal.Intrinsics.f(attrs, o0);
                    i0 = api.androidx.navigation.R$styleable.ActivityNavigator_targetPackage;
                    o0 = ((api.android.content.res.TypedArray) attrs).getString(i0);
                    o0 = ((api.androidx.navigation.ActivityNavigator$Destination) self).parseApplicationId(arg1, o0);
                    ((api.androidx.navigation.ActivityNavigator$Destination) self).setTargetPackage(o0);
                    i0 = api.androidx.navigation.R$styleable.ActivityNavigator_android_name;
                    o0 = ((api.android.content.res.TypedArray) attrs).getString(i0);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    i1 = ((api.java.lang.String) o0).charAt(i1);
                    i2 = 46;
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.android.content.Context) arg1).getPackageName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                case 3:
                    o1 = api.android.content.ComponentName.$allocate();
                    ((api.android.content.ComponentName) o1).$init$2(arg1, o0);
                    ((api.androidx.navigation.ActivityNavigator$Destination) self).setComponentName(o1);
                case 4:
                    i0 = api.androidx.navigation.R$styleable.ActivityNavigator_action;
                    o0 = ((api.android.content.res.TypedArray) attrs).getString(i0);
                    ((api.androidx.navigation.ActivityNavigator$Destination) self).setAction(o0);
                    i0 = api.androidx.navigation.R$styleable.ActivityNavigator_data;
                    o0 = ((api.android.content.res.TypedArray) attrs).getString(i0);
                    o0 = ((api.androidx.navigation.ActivityNavigator$Destination) self).parseApplicationId(arg1, o0);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = api.android.net.Uri.parse(o0);
                    ((api.androidx.navigation.ActivityNavigator$Destination) self).setData(o0);
                case 6:
                    i0 = api.androidx.navigation.R$styleable.ActivityNavigator_dataPattern;
                    o0 = ((api.android.content.res.TypedArray) attrs).getString(i0);
                    arg1 = ((api.androidx.navigation.ActivityNavigator$Destination) self).parseApplicationId(arg1, o0);
                    ((api.androidx.navigation.ActivityNavigator$Destination) self).setDataPattern(arg1);
                    ((api.android.content.res.TypedArray) attrs).recycle();
                    return;
            }
        }
    }

    /** setAction(Ljava/lang/String;)Landroidx/navigation/ActivityNavigator$Destination; */
    public static Object setAction(Object self, Object action) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.ActivityNavigator$Destination) self).intent;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o0).$init();
                    ((api.androidx.navigation.ActivityNavigator$Destination) self).intent = o0;
                case 2:
                    o0 = ((api.androidx.navigation.ActivityNavigator$Destination) self).intent;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    ((api.android.content.Intent) o0).setAction(action);
                    return self;
            }
        }
    }

    /** setComponentName(Landroid/content/ComponentName;)Landroidx/navigation/ActivityNavigator$Destination; */
    public static Object setComponentName(Object self, Object name) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.ActivityNavigator$Destination) self).intent;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o0).$init();
                    ((api.androidx.navigation.ActivityNavigator$Destination) self).intent = o0;
                case 2:
                    o0 = ((api.androidx.navigation.ActivityNavigator$Destination) self).intent;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    ((api.android.content.Intent) o0).setComponent(name);
                    return self;
            }
        }
    }

    /** setData(Landroid/net/Uri;)Landroidx/navigation/ActivityNavigator$Destination; */
    public static Object setData(Object self, Object data) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.ActivityNavigator$Destination) self).intent;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o0).$init();
                    ((api.androidx.navigation.ActivityNavigator$Destination) self).intent = o0;
                case 2:
                    o0 = ((api.androidx.navigation.ActivityNavigator$Destination) self).intent;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    ((api.android.content.Intent) o0).setData(data);
                    return self;
            }
        }
    }

    /** setDataPattern(Ljava/lang/String;)Landroidx/navigation/ActivityNavigator$Destination; */
    public static Object setDataPattern(Object self, Object dataPattern) throws Throwable {
        ((api.androidx.navigation.ActivityNavigator$Destination) self).dataPattern = dataPattern;
        return self;
    }

    /** setIntent(Landroid/content/Intent;)Landroidx/navigation/ActivityNavigator$Destination; */
    public static Object setIntent(Object self, Object intent) throws Throwable {
        ((api.androidx.navigation.ActivityNavigator$Destination) self).intent = intent;
        return self;
    }

    /** setTargetPackage(Ljava/lang/String;)Landroidx/navigation/ActivityNavigator$Destination; */
    public static Object setTargetPackage(Object self, Object packageName) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.ActivityNavigator$Destination) self).intent;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o0).$init();
                    ((api.androidx.navigation.ActivityNavigator$Destination) self).intent = o0;
                case 2:
                    o0 = ((api.androidx.navigation.ActivityNavigator$Destination) self).intent;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    ((api.android.content.Intent) o0).setPackage(packageName);
                    return self;
            }
        }
    }

    /** supportsActions()Z */
    public static int supportsActions(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.ActivityNavigator$Destination) self).getComponent();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.androidx.navigation.NavDestination) self).$parent$$toString();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = " class=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = ((api.android.content.ComponentName) o0).getClassName();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    block = 4; continue;
                case 2:
                    o0 = ((api.androidx.navigation.ActivityNavigator$Destination) self).getAction();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o2 = " action=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                case 4:
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = "sb.toString()";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    return o0;
            }
        }
    }
}

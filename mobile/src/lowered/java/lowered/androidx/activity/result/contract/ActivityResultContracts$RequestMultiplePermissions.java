package lowered.androidx.activity.result.contract;

/** ActivityResultContracts.kt (androidx.activity.result.contract.ActivityResultContracts$RequestMultiplePermissions) */
public final class ActivityResultContracts$RequestMultiplePermissions {
    public static final String ACTION_REQUEST_PERMISSIONS = "androidx.activity.result.contract.action.REQUEST_PERMISSIONS";
    /** Landroidx/activity/result/contract/ActivityResultContracts$RequestMultiplePermissions$Companion; */
    public static Object Companion;
    public static final String EXTRA_PERMISSIONS = "androidx.activity.result.contract.extra.PERMISSIONS";
    public static final String EXTRA_PERMISSION_GRANT_RESULTS = "androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS";

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.activity.result.contract.ActivityResultContracts$RequestMultiplePermissions$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.activity.result.contract.ActivityResultContracts$RequestMultiplePermissions$Companion) o0).$init(o1);
        api.androidx.activity.result.contract.ActivityResultContracts$RequestMultiplePermissions.Companion = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.activity.result.contract.ActivityResultContract) self).$init();
        return;
    }

    /** createIntent(Landroid/content/Context;Ljava/lang/Object;)Landroid/content/Intent; */
    public static Object createIntent(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String[].class);
        arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$RequestMultiplePermissions) self).createIntent(arg1, arg2);
        return arg1;
    }

    /** createIntent(Landroid/content/Context;[Ljava/lang/String;)Landroid/content/Intent; */
    public static Object createIntent2(Object self, Object context, Object input) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        context = "input";
        api.kotlin.jvm.internal.Intrinsics.g(input, context);
        context = api.androidx.activity.result.contract.ActivityResultContracts$RequestMultiplePermissions.Companion;
        context = ((api.androidx.activity.result.contract.ActivityResultContracts$RequestMultiplePermissions$Companion) context).createIntent$activity_release(input);
        return context;
    }

    /** getSynchronousResult(Landroid/content/Context;Ljava/lang/Object;)Landroidx/activity/result/contract/ActivityResultContract$SynchronousResult; */
    public static Object getSynchronousResult(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String[].class);
        arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$RequestMultiplePermissions) self).getSynchronousResult(arg1, arg2);
        return arg1;
    }

    /** getSynchronousResult(Landroid/content/Context;[Ljava/lang/String;)Landroidx/activity/result/contract/ActivityResultContract$SynchronousResult; */
    public static Object getSynchronousResult2(Object self, Object context, Object input) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "input";
                    api.kotlin.jvm.internal.Intrinsics.g(input, o0);
                    i0 = java.lang.reflect.Array.getLength(input);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    context = api.androidx.activity.result.contract.ActivityResultContract$SynchronousResult.$allocate();
                    input = api.f7.L.h();
                    ((api.androidx.activity.result.contract.ActivityResultContract$SynchronousResult) context).$init(input);
                    return context;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(input);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 3:
                    if (i2 >= i0) { block = 7; continue; }
                case 4:
                    o3 = ((Object[]) input)[i2];
                    i3 = api.androidx.core.content.ContextCompat.checkSelfPermission(context, o3);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 6:
                    iA1 = 0;
                    context = null;
                    block = 11; continue;
                case 7:
                    iA1 = java.lang.reflect.Array.getLength(input);
                    iA1 = api.f7.L.d(iA1);
                    i0 = 16;
                    iA1 = api.z7.l.c(iA1, i0);
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init(iA1);
                    iA1 = java.lang.reflect.Array.getLength(input);
                case 8:
                    if (i1 >= iA1) { block = 10; continue; }
                case 9:
                    o2 = ((Object[]) input)[i1];
                    o3 = api.java.lang.Boolean.TRUE;
                    o2 = api.e7.Tuples$t.a(o2, o3);
                    o3 = ((api.e7.Tuples$n) o2).c();
                    o2 = ((api.e7.Tuples$n) o2).d();
                    ((api.java.util.Map) o0).put(o3, o2);
                    i1 = i1 + 1;
                    block = 8; continue;
                case 10:
                    context = api.androidx.activity.result.contract.ActivityResultContract$SynchronousResult.$allocate();
                    ((api.androidx.activity.result.contract.ActivityResultContract$SynchronousResult) context).$init(o0);
                case 11:
                    return context;
            }
        }
    }

    /** parseResult(ILandroid/content/Intent;)Ljava/lang/Object; */
    public static Object parseResult(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.activity.result.contract.ActivityResultContracts$RequestMultiplePermissions) self).parseResult(arg1, arg2);
        return oA1;
    }

    /** parseResult(ILandroid/content/Intent;)Ljava/util/Map; */
    public static Object parseResult2(Object self, int resultCode, Object intent) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (resultCode == i0) { block = 2; continue; }
                case 1:
                    oA1 = api.f7.L.h();
                    return oA1;
                case 2:
                    if (intent != null) { block = 4; continue; }
                case 3:
                    oA1 = api.f7.L.h();
                    return oA1;
                case 4:
                    oA1 = "androidx.activity.result.contract.extra.PERMISSIONS";
                    oA1 = ((api.android.content.Intent) intent).getStringArrayExtra(oA1);
                    o0 = "androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS";
                    intent = ((api.android.content.Intent) intent).getIntArrayExtra(o0);
                    if (intent == null) { block = 14; continue; }
                case 5:
                    if (oA1 != null) { block = 7; continue; }
                case 6:
                    block = 14; continue;
                case 7:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(intent);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(intent);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 8:
                    if (i3 >= i1) { block = 13; continue; }
                case 9:
                    i4 = ((int[]) intent)[i3];
                    if (i4 != 0) { block = 11; continue; }
                case 10:
                    i4 = 1;
                    block = 12; continue;
                case 11:
                    i4 = i2;
                case 12:
                    o4 = api.java.lang.Boolean.valueOf(i4);
                    ((api.java.util.Collection) o0).add(o4);
                    i3 = i3 + 1;
                    block = 8; continue;
                case 13:
                    oA1 = api.f7.i.G(oA1);
                    oA1 = api.f7.q.h1(oA1, o0);
                    oA1 = api.f7.L.s(oA1);
                    return oA1;
                case 14:
                    oA1 = api.f7.L.h();
                    return oA1;
            }
        }
    }
}

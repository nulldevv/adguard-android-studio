package androidx.activity.result;

/** ActivityResultCaller.kt */
public final class ActivityResultCallerKt {
    private ActivityResultCallerKt() {}

    public static void a(kotlin.jvm.functions.Function1 function1, Object object) {
        androidx.activity.result.ActivityResultCallerKt.registerForActivityResult$lambda$0(function1, object);
    }

    public static void b(kotlin.jvm.functions.Function1 function1, Object object) {
        androidx.activity.result.ActivityResultCallerKt.registerForActivityResult$lambda$1(function1, object);
    }

    public static final androidx.activity.result.ActivityResultLauncher registerForActivityResult(androidx.activity.result.ActivityResultCaller activityResultCaller, androidx.activity.result.contract.ActivityResultContract activityResultContract, Object object, androidx.activity.result.ActivityResultRegistry activityResultRegistry, kotlin.jvm.functions.Function1 function1) {
        androidx.activity.result.a item = new androidx.activity.result.a(function1);
        androidx.activity.result.ActivityResultLauncher activityResultLauncher = activityResultCaller.registerForActivityResult(activityResultContract, activityResultRegistry, (androidx.activity.result.ActivityResultCallback) item);
        androidx.activity.result.ActivityResultCallerLauncher activityResultCallerLauncher = new androidx.activity.result.ActivityResultCallerLauncher(activityResultLauncher, activityResultContract, object);
        return activityResultCallerLauncher;
    }

    public static final androidx.activity.result.ActivityResultLauncher registerForActivityResult(androidx.activity.result.ActivityResultCaller activityResultCaller, androidx.activity.result.contract.ActivityResultContract activityResultContract, Object object, kotlin.jvm.functions.Function1 function1) {
        androidx.activity.result.b item = new androidx.activity.result.b(function1);
        androidx.activity.result.ActivityResultLauncher activityResultLauncher = activityResultCaller.registerForActivityResult(activityResultContract, (androidx.activity.result.ActivityResultCallback) item);
        androidx.activity.result.ActivityResultCallerLauncher activityResultCallerLauncher = new androidx.activity.result.ActivityResultCallerLauncher(activityResultLauncher, activityResultContract, object);
        return activityResultCallerLauncher;
    }

    private static final void registerForActivityResult$lambda$0(kotlin.jvm.functions.Function1 function1, Object object) {
        function1.invoke(object);
    }

    private static final void registerForActivityResult$lambda$1(kotlin.jvm.functions.Function1 function1, Object object) {
        function1.invoke(object);
    }
}

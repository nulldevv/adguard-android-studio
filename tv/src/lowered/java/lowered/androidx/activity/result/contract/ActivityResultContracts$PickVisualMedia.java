package lowered.androidx.activity.result.contract;

/** ActivityResultContracts.kt (androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia) */
public final class ActivityResultContracts$PickVisualMedia {
    public static final String ACTION_SYSTEM_FALLBACK_PICK_IMAGES = "androidx.activity.result.contract.action.PICK_IMAGES";
    /** Landroidx/activity/result/contract/ActivityResultContracts$PickVisualMedia$Companion; */
    public static Object Companion;
    public static final String EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX = "androidx.activity.result.contract.extra.PICK_IMAGES_MAX";
    public static final String GMS_ACTION_PICK_IMAGES = "com.google.android.gms.provider.action.PICK_IMAGES";
    public static final String GMS_EXTRA_PICK_IMAGES_MAX = "com.google.android.gms.provider.extra.PICK_IMAGES_MAX";

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).$init(o1);
        api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia.Companion = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.activity.result.contract.ActivityResultContract) self).$init();
        return;
    }

    /** getGmsPicker$activity_release(Landroid/content/Context;)Landroid/content/pm/ResolveInfo; */
    public static Object getGmsPicker$activity_release(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia.Companion;
        arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).getGmsPicker(arg1);
        return arg1;
    }

    /** getSystemFallbackPicker$activity_release(Landroid/content/Context;)Landroid/content/pm/ResolveInfo; */
    public static Object getSystemFallbackPicker$activity_release(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia.Companion;
        arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).getSystemFallbackPicker(arg1);
        return arg1;
    }

    /** isGmsPickerAvailable$activity_release(Landroid/content/Context;)Z */
    public static int isGmsPickerAvailable$activity_release(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia.Companion;
        iA0 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).isGmsPickerAvailable(arg1);
        return iA0;
    }

    /** isPhotoPickerAvailable()Z */
    public static int isPhotoPickerAvailable() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia.Companion;
        i0 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).isPhotoPickerAvailable();
        return i0;
    }

    /** isPhotoPickerAvailable(Landroid/content/Context;)Z */
    public static int isPhotoPickerAvailable$2(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia.Companion;
        iA0 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).isPhotoPickerAvailable(arg1);
        return iA0;
    }

    /** isSystemFallbackPickerAvailable$activity_release(Landroid/content/Context;)Z */
    public static int isSystemFallbackPickerAvailable$activity_release(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia.Companion;
        iA0 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).isSystemFallbackPickerAvailable(arg1);
        return iA0;
    }

    /** isSystemPickerAvailable$activity_release()Z */
    public static int isSystemPickerAvailable$activity_release() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia.Companion;
        i0 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).isSystemPickerAvailable();
        return i0;
    }

    /** createIntent(Landroid/content/Context;Landroidx/activity/result/PickVisualMediaRequest;)Landroid/content/Intent; */
    public static Object createIntent(Object self, Object context, Object input) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    o0 = "input";
                    api.kotlin.jvm.internal.Intrinsics.f(input, o0);
                    o0 = api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia.Companion;
                    i1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).isSystemPickerAvailable();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    context = api.android.content.Intent.$allocate();
                    o1 = "android.provider.action.PICK_IMAGES";
                    ((api.android.content.Intent) context).$init(o1);
                    input = ((api.androidx.activity.result.PickVisualMediaRequest) input).getMediaType();
                    input = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).getVisualMimeType(input);
                    ((api.android.content.Intent) context).setType(input);
                    block = 13; continue;
                case 2:
                    i1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).isSystemFallbackPickerAvailable(context);
                    o2 = "Required value was null.";
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    context = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).getSystemFallbackPicker(context);
                    if (context == null) { block = 6; continue; }
                case 4:
                    context = ((api.android.content.pm.ResolveInfo) context).activityInfo;
                    o1 = api.android.content.Intent.$allocate();
                    o2 = "androidx.activity.result.contract.action.PICK_IMAGES";
                    ((api.android.content.Intent) o1).$init(o2);
                    o2 = ((api.android.content.pm.ActivityInfo) context).applicationInfo;
                    o2 = ((api.android.content.pm.ApplicationInfo) o2).packageName;
                    context = ((api.android.content.pm.ActivityInfo) context).name;
                    ((api.android.content.Intent) o1).setClassName(o2, context);
                    context = ((api.androidx.activity.result.PickVisualMediaRequest) input).getMediaType();
                    context = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).getVisualMimeType(context);
                    ((api.android.content.Intent) o1).setType(context);
                case 5:
                    context = o1;
                    block = 13; continue;
                case 6:
                    context = api.java.lang.IllegalStateException.$allocate();
                    input = ((api.java.lang.Object) o2).$toString();
                    ((api.java.lang.IllegalStateException) context).$init(input);
                    throw (Throwable) context;
                case 7:
                    i1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).isGmsPickerAvailable(context);
                    if (i1 == 0) { block = 11; continue; }
                case 8:
                    context = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).getGmsPicker(context);
                    if (context == null) { block = 10; continue; }
                case 9:
                    context = ((api.android.content.pm.ResolveInfo) context).activityInfo;
                    o1 = api.android.content.Intent.$allocate();
                    o2 = "com.google.android.gms.provider.action.PICK_IMAGES";
                    ((api.android.content.Intent) o1).$init(o2);
                    o2 = ((api.android.content.pm.ActivityInfo) context).applicationInfo;
                    o2 = ((api.android.content.pm.ApplicationInfo) o2).packageName;
                    context = ((api.android.content.pm.ActivityInfo) context).name;
                    ((api.android.content.Intent) o1).setClassName(o2, context);
                    context = ((api.androidx.activity.result.PickVisualMediaRequest) input).getMediaType();
                    context = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).getVisualMimeType(context);
                    ((api.android.content.Intent) o1).setType(context);
                    block = 5; continue;
                case 10:
                    context = api.java.lang.IllegalStateException.$allocate();
                    input = ((api.java.lang.Object) o2).$toString();
                    ((api.java.lang.IllegalStateException) context).$init(input);
                    throw (Throwable) context;
                case 11:
                    context = api.android.content.Intent.$allocate();
                    o1 = "android.intent.action.OPEN_DOCUMENT";
                    ((api.android.content.Intent) context).$init(o1);
                    input = ((api.androidx.activity.result.PickVisualMediaRequest) input).getMediaType();
                    input = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).getVisualMimeType(input);
                    ((api.android.content.Intent) context).setType(input);
                    input = ((api.android.content.Intent) context).getType();
                    if (input != null) { block = 13; continue; }
                case 12:
                    input = "*/*";
                    ((api.android.content.Intent) context).setType(input);
                    input = "image/*";
                    o0 = "video/*";
                    input = new api.java.lang.String[] {(api.java.lang.String) input, (api.java.lang.String) o0};
                    o0 = "android.intent.extra.MIME_TYPES";
                    ((api.android.content.Intent) context).putExtra$3(o0, input);
                case 13:
                    return context;
            }
        }
    }

    /** createIntent(Landroid/content/Context;Ljava/lang/Object;)Landroid/content/Intent; */
    public static Object createIntent$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.androidx.activity.result.PickVisualMediaRequest.class);
        arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia) self).createIntent(arg1, arg2);
        return arg1;
    }

    /** getSynchronousResult(Landroid/content/Context;Landroidx/activity/result/PickVisualMediaRequest;)Landroidx/activity/result/contract/ActivityResultContract$SynchronousResult; */
    public static Object getSynchronousResult(Object self, Object context, Object input) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        context = "input";
        api.kotlin.jvm.internal.Intrinsics.f(input, context);
        iA1 = 0;
        context = null;
        return context;
    }

    /** getSynchronousResult(Landroid/content/Context;Ljava/lang/Object;)Landroidx/activity/result/contract/ActivityResultContract$SynchronousResult; */
    public static Object getSynchronousResult$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.androidx.activity.result.PickVisualMediaRequest.class);
        arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia) self).getSynchronousResult(arg1, arg2);
        return arg1;
    }

    /** parseResult(ILandroid/content/Intent;)Landroid/net/Uri; */
    public static Object parseResult(Object self, int resultCode, Object intent) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i1 = 0;
                    o1 = null;
                    if (resultCode != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    intent = o1;
                case 3:
                    if (intent == null) { block = 7; continue; }
                case 4:
                    oA1 = ((api.android.content.Intent) intent).getData();
                    if (oA1 != null) { block = 6; continue; }
                case 5:
                    oA1 = api.androidx.activity.result.contract.ActivityResultContracts$GetMultipleContents.Companion;
                    oA1 = ((api.androidx.activity.result.contract.ActivityResultContracts$GetMultipleContents$Companion) oA1).getClipDataUris(intent);
                    oA1 = api.n6.q.o0(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.android.net.Uri.class);
                case 6:
                    o1 = oA1;
                case 7:
                    return o1;
            }
        }
    }

    /** parseResult(ILandroid/content/Intent;)Ljava/lang/Object; */
    public static Object parseResult$2(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia) self).parseResult(arg1, arg2);
        return oA1;
    }
}

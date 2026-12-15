package lowered.androidx.activity.result.contract;

/** ActivityResultContracts.kt (androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia) */
public final class ActivityResultContracts$PickMultipleVisualMedia {
    /** Landroidx/activity/result/contract/ActivityResultContracts$PickMultipleVisualMedia$Companion; */
    public static Object Companion;
    public int maxItems;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia$Companion) o0).$init(o1);
        api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia.Companion = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 1;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        ((api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia) self).$init(i2, i0, o1);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int maxItems) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.activity.result.contract.ActivityResultContract) self).$init();
                    ((api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia) self).maxItems = maxItems;
                    i0 = 1;
                    if (maxItems <= i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Max items must be higher than 1";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** <init>(IILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 & 1;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia.Companion;
                    arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia$Companion) oA1).getMaxItems$activity_release();
                case 2:
                    ((api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia) self).$init(arg1);
                    return;
            }
        }
    }

    /** createIntent(Landroid/content/Context;Landroidx/activity/result/PickVisualMediaRequest;)Landroid/content/Intent; */
    public static Object createIntent(Object self, Object context, Object input) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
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
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    context = api.android.content.Intent.$allocate();
                    o1 = "android.provider.action.PICK_IMAGES";
                    ((api.android.content.Intent) context).$init(o1);
                    input = ((api.androidx.activity.result.PickVisualMediaRequest) input).getMediaType();
                    input = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).getVisualMimeType(input);
                    ((api.android.content.Intent) context).setType(input);
                    iA2 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia) self).maxItems;
                    i0 = api.b.a.a();
                    if (iA2 > i0) { block = 3; continue; }
                case 2:
                    input = "android.provider.extra.PICK_IMAGES_MAX";
                    i0 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia) self).maxItems;
                    ((api.android.content.Intent) context).putExtra$2(input, i0);
                    block = 14; continue;
                case 3:
                    context = api.java.lang.IllegalArgumentException.$allocate();
                    input = "Max items must be less or equals MediaStore.getPickImagesMaxLimit()";
                    input = ((api.java.lang.Object) input).$toString();
                    ((api.java.lang.IllegalArgumentException) context).$init(input);
                    throw (Throwable) context;
                case 4:
                    i1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).isSystemFallbackPickerAvailable(context);
                    o2 = "com.google.android.gms.provider.extra.PICK_IMAGES_MAX";
                    o3 = "Required value was null.";
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    context = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).getSystemFallbackPicker(context);
                    if (context == null) { block = 7; continue; }
                case 6:
                    context = ((api.android.content.pm.ResolveInfo) context).activityInfo;
                    o1 = api.android.content.Intent.$allocate();
                    o3 = "androidx.activity.result.contract.action.PICK_IMAGES";
                    ((api.android.content.Intent) o1).$init(o3);
                    o3 = ((api.android.content.pm.ActivityInfo) context).applicationInfo;
                    o3 = ((api.android.content.pm.ApplicationInfo) o3).packageName;
                    context = ((api.android.content.pm.ActivityInfo) context).name;
                    ((api.android.content.Intent) o1).setClassName(o3, context);
                    context = ((api.androidx.activity.result.PickVisualMediaRequest) input).getMediaType();
                    context = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).getVisualMimeType(context);
                    ((api.android.content.Intent) o1).setType(context);
                    iA1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia) self).maxItems;
                    ((api.android.content.Intent) o1).putExtra$2(o2, iA1);
                    context = o1;
                    block = 14; continue;
                case 7:
                    context = api.java.lang.IllegalStateException.$allocate();
                    input = ((api.java.lang.Object) o3).$toString();
                    ((api.java.lang.IllegalStateException) context).$init(input);
                    throw (Throwable) context;
                case 8:
                    i1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).isGmsPickerAvailable(context);
                    if (i1 == 0) { block = 12; continue; }
                case 9:
                    context = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).getGmsPicker(context);
                    if (context == null) { block = 11; continue; }
                case 10:
                    context = ((api.android.content.pm.ResolveInfo) context).activityInfo;
                    input = api.android.content.Intent.$allocate();
                    o0 = "com.google.android.gms.provider.action.PICK_IMAGES";
                    ((api.android.content.Intent) input).$init(o0);
                    o0 = ((api.android.content.pm.ActivityInfo) context).applicationInfo;
                    o0 = ((api.android.content.pm.ApplicationInfo) o0).packageName;
                    context = ((api.android.content.pm.ActivityInfo) context).name;
                    ((api.android.content.Intent) input).setClassName(o0, context);
                    iA1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia) self).maxItems;
                    ((api.android.content.Intent) input).putExtra$2(o2, iA1);
                    context = input;
                    block = 14; continue;
                case 11:
                    context = api.java.lang.IllegalStateException.$allocate();
                    input = ((api.java.lang.Object) o3).$toString();
                    ((api.java.lang.IllegalStateException) context).$init(input);
                    throw (Throwable) context;
                case 12:
                    context = api.android.content.Intent.$allocate();
                    o1 = "android.intent.action.OPEN_DOCUMENT";
                    ((api.android.content.Intent) context).$init(o1);
                    input = ((api.androidx.activity.result.PickVisualMediaRequest) input).getMediaType();
                    input = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).getVisualMimeType(input);
                    ((api.android.content.Intent) context).setType(input);
                    input = "android.intent.extra.ALLOW_MULTIPLE";
                    i0 = 1;
                    ((api.android.content.Intent) context).putExtra(input, i0);
                    input = ((api.android.content.Intent) context).getType();
                    if (input != null) { block = 14; continue; }
                case 13:
                    input = "*/*";
                    ((api.android.content.Intent) context).setType(input);
                    input = "image/*";
                    o0 = "video/*";
                    input = new api.java.lang.String[] {(api.java.lang.String) input, (api.java.lang.String) o0};
                    o0 = "android.intent.extra.MIME_TYPES";
                    ((api.android.content.Intent) context).putExtra$3(o0, input);
                case 14:
                    return context;
            }
        }
    }

    /** createIntent(Landroid/content/Context;Ljava/lang/Object;)Landroid/content/Intent; */
    public static Object createIntent$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.androidx.activity.result.PickVisualMediaRequest.class);
        arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia) self).createIntent(arg1, arg2);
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
        arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia) self).getSynchronousResult(arg1, arg2);
        return arg1;
    }

    /** parseResult(ILandroid/content/Intent;)Ljava/lang/Object; */
    public static Object parseResult(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia) self).parseResult(arg1, arg2);
        return oA1;
    }

    /** parseResult(ILandroid/content/Intent;)Ljava/util/List; */
    public static Object parseResult2(Object self, int resultCode, Object intent) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (resultCode != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    intent = null;
                case 3:
                    if (intent == null) { block = 6; continue; }
                case 4:
                    oA1 = api.androidx.activity.result.contract.ActivityResultContracts$GetMultipleContents.Companion;
                    oA1 = ((api.androidx.activity.result.contract.ActivityResultContracts$GetMultipleContents$Companion) oA1).getClipDataUris(intent);
                    if (oA1 == null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    oA1 = api.n6.q.m();
                case 7:
                    return oA1;
            }
        }
    }
}

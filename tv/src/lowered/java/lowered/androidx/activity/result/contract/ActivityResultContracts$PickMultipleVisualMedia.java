package lowered.androidx.activity.result.contract;

/** androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia */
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
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.activity.result.contract.ActivityResultContract) self).$init();
                    ((api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia) self).maxItems = arg1;
                    i0 = 1;
                    if (arg1 <= i0) { block = 2; continue; }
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
    public static Object createIntent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "input";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia.Companion;
                    i1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).isSystemPickerAvailable$activity_release();
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    arg1 = api.android.content.Intent.$allocate();
                    o1 = "android.provider.action.PICK_IMAGES";
                    ((api.android.content.Intent) arg1).$init(o1);
                    arg2 = ((api.androidx.activity.result.PickVisualMediaRequest) arg2).getMediaType();
                    arg2 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).getVisualMimeType$activity_release(arg2);
                    ((api.android.content.Intent) arg1).setType(arg2);
                    iA2 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia) self).maxItems;
                    i0 = api.b.a.a();
                    if (iA2 > i0) { block = 3; continue; }
                case 2:
                    arg2 = "android.provider.extra.PICK_IMAGES_MAX";
                    i0 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia) self).maxItems;
                    ((api.android.content.Intent) arg1).putExtra$2(arg2, i0);
                    block = 14; continue;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Max items must be less or equals MediaStore.getPickImagesMaxLimit()";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    i1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).isSystemFallbackPickerAvailable$activity_release(arg1);
                    o2 = "com.google.android.gms.provider.extra.PICK_IMAGES_MAX";
                    o3 = "Required value was null.";
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).getSystemFallbackPicker$activity_release(arg1);
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.android.content.pm.ResolveInfo) arg1).activityInfo;
                    o1 = api.android.content.Intent.$allocate();
                    o3 = "androidx.activity.result.contract.action.PICK_IMAGES";
                    ((api.android.content.Intent) o1).$init(o3);
                    o3 = ((api.android.content.pm.ActivityInfo) arg1).applicationInfo;
                    o3 = ((api.android.content.pm.ApplicationInfo) o3).packageName;
                    arg1 = ((api.android.content.pm.ActivityInfo) arg1).name;
                    ((api.android.content.Intent) o1).setClassName(o3, arg1);
                    arg1 = ((api.androidx.activity.result.PickVisualMediaRequest) arg2).getMediaType();
                    arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).getVisualMimeType$activity_release(arg1);
                    ((api.android.content.Intent) o1).setType(arg1);
                    iA1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia) self).maxItems;
                    ((api.android.content.Intent) o1).putExtra$2(o2, iA1);
                    arg1 = o1;
                    block = 14; continue;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = ((api.java.lang.Object) o3).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 8:
                    i1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).isGmsPickerAvailable$activity_release(arg1);
                    if (i1 == 0) { block = 12; continue; }
                case 9:
                    arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).getGmsPicker$activity_release(arg1);
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    arg1 = ((api.android.content.pm.ResolveInfo) arg1).activityInfo;
                    arg2 = api.android.content.Intent.$allocate();
                    o0 = "com.google.android.gms.provider.action.PICK_IMAGES";
                    ((api.android.content.Intent) arg2).$init(o0);
                    o0 = ((api.android.content.pm.ActivityInfo) arg1).applicationInfo;
                    o0 = ((api.android.content.pm.ApplicationInfo) o0).packageName;
                    arg1 = ((api.android.content.pm.ActivityInfo) arg1).name;
                    ((api.android.content.Intent) arg2).setClassName(o0, arg1);
                    iA1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickMultipleVisualMedia) self).maxItems;
                    ((api.android.content.Intent) arg2).putExtra$2(o2, iA1);
                    arg1 = arg2;
                    block = 14; continue;
                case 11:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = ((api.java.lang.Object) o3).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 12:
                    arg1 = api.android.content.Intent.$allocate();
                    o1 = "android.intent.action.OPEN_DOCUMENT";
                    ((api.android.content.Intent) arg1).$init(o1);
                    arg2 = ((api.androidx.activity.result.PickVisualMediaRequest) arg2).getMediaType();
                    arg2 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) o0).getVisualMimeType$activity_release(arg2);
                    ((api.android.content.Intent) arg1).setType(arg2);
                    arg2 = "android.intent.extra.ALLOW_MULTIPLE";
                    i0 = 1;
                    ((api.android.content.Intent) arg1).putExtra(arg2, i0);
                    arg2 = ((api.android.content.Intent) arg1).getType();
                    if (arg2 != null) { block = 14; continue; }
                case 13:
                    arg2 = "*/*";
                    ((api.android.content.Intent) arg1).setType(arg2);
                    arg2 = "image/*";
                    o0 = "video/*";
                    arg2 = new api.java.lang.String[] {(api.java.lang.String) arg2, (api.java.lang.String) o0};
                    o0 = "android.intent.extra.MIME_TYPES";
                    ((api.android.content.Intent) arg1).putExtra$3(o0, arg2);
                case 14:
                    return arg1;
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
    public static Object getSynchronousResult(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "input";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        iA1 = 0;
        arg1 = null;
        return arg1;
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
    public static Object parseResult$2(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    if (arg2 == null) { block = 6; continue; }
                case 4:
                    oA1 = api.androidx.activity.result.contract.ActivityResultContracts$GetMultipleContents.Companion;
                    oA1 = ((api.androidx.activity.result.contract.ActivityResultContracts$GetMultipleContents$Companion) oA1).getClipDataUris$activity_release(arg2);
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

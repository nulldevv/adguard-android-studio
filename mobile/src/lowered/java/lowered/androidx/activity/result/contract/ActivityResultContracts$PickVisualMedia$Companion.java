package lowered.androidx.activity.result.contract;

/** ActivityResultContracts.kt (androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) */
public final class ActivityResultContracts$PickVisualMedia$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) self).$init();
        return;
    }

    /** getACTION_SYSTEM_FALLBACK_PICK_IMAGES$annotations()V */
    public static void getACTION_SYSTEM_FALLBACK_PICK_IMAGES$annotations() throws Throwable {
        return;
    }

    /** getEXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX$annotations()V */
    public static void getEXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX$annotations() throws Throwable {
        return;
    }

    /** getGmsPicker$activity_release(Landroid/content/Context;)Landroid/content/pm/ResolveInfo; */
    public static Object getGmsPicker(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        context = ((api.android.content.Context) context).getPackageManager();
        o0 = api.android.content.Intent.$allocate();
        o1 = "com.google.android.gms.provider.action.PICK_IMAGES";
        ((api.android.content.Intent) o0).$init(o1);
        i1 = 0x110000;
        context = ((api.android.content.pm.PackageManager) context).resolveActivity(o0, i1);
        return context;
    }

    /** getSystemFallbackPicker$activity_release(Landroid/content/Context;)Landroid/content/pm/ResolveInfo; */
    public static Object getSystemFallbackPicker(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        context = ((api.android.content.Context) context).getPackageManager();
        o0 = api.android.content.Intent.$allocate();
        o1 = "androidx.activity.result.contract.action.PICK_IMAGES";
        ((api.android.content.Intent) o0).$init(o1);
        i1 = 0x110000;
        context = ((api.android.content.pm.PackageManager) context).resolveActivity(o0, i1);
        return context;
    }

    /** getVisualMimeType$activity_release(Landroidx/activity/result/contract/ActivityResultContracts$PickVisualMedia$VisualMediaType;)Ljava/lang/String; */
    public static Object getVisualMimeType(Object self, Object input) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.Intrinsics.g(input, o0);
                    i0 = (input instanceof api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$ImageOnly ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    input = "image/*";
                    block = 8; continue;
                case 2:
                    i0 = (input instanceof api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$VideoOnly ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    input = "video/*";
                    block = 8; continue;
                case 4:
                    i0 = (input instanceof api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$SingleMimeType ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    input = bridge.Runtime.cast(input, api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$SingleMimeType.class);
                    input = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$SingleMimeType) input).getMimeType();
                    block = 8; continue;
                case 6:
                    iA1 = (input instanceof api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$ImageAndVideo ? 1 : 0);
                    if (iA1 == 0) { block = 9; continue; }
                case 7:
                    iA1 = 0;
                    input = null;
                case 8:
                    return input;
                case 9:
                    input = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) input).$init();
                    throw (Throwable) input;
            }
        }
    }

    /** isGmsPickerAvailable$activity_release(Landroid/content/Context;)Z */
    public static int isGmsPickerAvailable(Object self, Object context) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    context = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) self).getGmsPicker(context);
                    if (context == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    context = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** isPhotoPickerAvailable()Z */
    public static int isPhotoPickerAvailable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) self).isSystemPickerAvailable();
        return i0;
    }

    /** isPhotoPickerAvailable(Landroid/content/Context;)Z */
    public static int isPhotoPickerAvailable2(Object self, Object context) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    i0 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) self).isSystemPickerAvailable();
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) self).isSystemFallbackPickerAvailable(context);
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    iA1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) self).isGmsPickerAvailable(context);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    context = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }

    /** isSystemFallbackPickerAvailable$activity_release(Landroid/content/Context;)Z */
    public static int isSystemFallbackPickerAvailable(Object self, Object context) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    context = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) self).getSystemFallbackPicker(context);
                    if (context == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    context = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** isSystemPickerAvailable$activity_release()Z */
    public static int isSystemPickerAvailable(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    i2 = 1;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                    i3 = 30;
                    if (i0 < i3) { block = 5; continue; }
                case 3:
                    i0 = api.b.b.a(i3);
                    i3 = 2;
                    if (i0 < i3) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    return i2;
            }
        }
    }
}

package lowered.androidx.activity.result.contract;

/** androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion */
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
    public static Object getGmsPicker$activity_release(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.android.content.Context) arg1).getPackageManager();
        o0 = api.android.content.Intent.$allocate();
        o1 = "com.google.android.gms.provider.action.PICK_IMAGES";
        ((api.android.content.Intent) o0).$init(o1);
        i1 = 0x110000;
        arg1 = ((api.android.content.pm.PackageManager) arg1).resolveActivity(o0, i1);
        return arg1;
    }

    /** getSystemFallbackPicker$activity_release(Landroid/content/Context;)Landroid/content/pm/ResolveInfo; */
    public static Object getSystemFallbackPicker$activity_release(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.android.content.Context) arg1).getPackageManager();
        o0 = api.android.content.Intent.$allocate();
        o1 = "androidx.activity.result.contract.action.PICK_IMAGES";
        ((api.android.content.Intent) o0).$init(o1);
        i1 = 0x110000;
        arg1 = ((api.android.content.pm.PackageManager) arg1).resolveActivity(o0, i1);
        return arg1;
    }

    /** getVisualMimeType$activity_release(Landroidx/activity/result/contract/ActivityResultContracts$PickVisualMedia$VisualMediaType;)Ljava/lang/String; */
    public static Object getVisualMimeType$activity_release(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = (arg1 instanceof api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$ImageOnly ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "image/*";
                    block = 8; continue;
                case 2:
                    i0 = (arg1 instanceof api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$VideoOnly ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = "video/*";
                    block = 8; continue;
                case 4:
                    i0 = (arg1 instanceof api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$SingleMimeType ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$SingleMimeType.class);
                    arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$SingleMimeType) arg1).getMimeType();
                    block = 8; continue;
                case 6:
                    iA1 = (arg1 instanceof api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$ImageAndVideo ? 1 : 0);
                    if (iA1 == 0) { block = 9; continue; }
                case 7:
                    iA1 = 0;
                    arg1 = null;
                case 8:
                    return arg1;
                case 9:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** isGmsPickerAvailable$activity_release(Landroid/content/Context;)Z */
    public static int isGmsPickerAvailable$activity_release(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) self).getGmsPicker$activity_release(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** isPhotoPickerAvailable()Z */
    public static int isPhotoPickerAvailable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) self).isSystemPickerAvailable$activity_release();
        return i0;
    }

    /** isPhotoPickerAvailable(Landroid/content/Context;)Z */
    public static int isPhotoPickerAvailable$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) self).isSystemPickerAvailable$activity_release();
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) self).isSystemFallbackPickerAvailable$activity_release(arg1);
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    iA1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) self).isGmsPickerAvailable$activity_release(arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }

    /** isSystemFallbackPickerAvailable$activity_release(Landroid/content/Context;)Z */
    public static int isSystemFallbackPickerAvailable$activity_release(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion) self).getSystemFallbackPicker$activity_release(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** isSystemPickerAvailable$activity_release()Z */
    public static int isSystemPickerAvailable$activity_release(Object self) throws Throwable {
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

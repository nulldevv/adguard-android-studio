package lowered.androidx.activity.result.contract;

/** ActivityResultContracts.kt (androidx.activity.result.contract.ActivityResultContracts$TakePicturePreview) */
public final class ActivityResultContracts$TakePicturePreview {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.activity.result.contract.ActivityResultContract) self).$init();
        return;
    }

    /** createIntent(Landroid/content/Context;Ljava/lang/Object;)Landroid/content/Intent; */
    public static Object createIntent(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Void.class);
        arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$TakePicturePreview) self).createIntent(arg1, arg2);
        return arg1;
    }

    /** createIntent(Landroid/content/Context;Ljava/lang/Void;)Landroid/content/Intent; */
    public static Object createIntent2(Object self, Object context, Object input) throws Throwable {
        input = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, input);
        context = api.android.content.Intent.$allocate();
        input = "android.media.action.IMAGE_CAPTURE";
        ((api.android.content.Intent) context).$init(input);
        return context;
    }

    /** getSynchronousResult(Landroid/content/Context;Ljava/lang/Object;)Landroidx/activity/result/contract/ActivityResultContract$SynchronousResult; */
    public static Object getSynchronousResult(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Void.class);
        arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$TakePicturePreview) self).getSynchronousResult(arg1, arg2);
        return arg1;
    }

    /** getSynchronousResult(Landroid/content/Context;Ljava/lang/Void;)Landroidx/activity/result/contract/ActivityResultContract$SynchronousResult; */
    public static Object getSynchronousResult2(Object self, Object context, Object input) throws Throwable {
        int iA1 = 0;
        input = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, input);
        iA1 = 0;
        context = null;
        return context;
    }

    /** parseResult(ILandroid/content/Intent;)Landroid/graphics/Bitmap; */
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
                    if (intent == null) { block = 5; continue; }
                case 4:
                    oA1 = "data";
                    oA1 = ((api.android.content.Intent) intent).getParcelableExtra(oA1);
                    o1 = oA1;
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.Bitmap.class);
                case 5:
                    return o1;
            }
        }
    }

    /** parseResult(ILandroid/content/Intent;)Ljava/lang/Object; */
    public static Object parseResult$2(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.activity.result.contract.ActivityResultContracts$TakePicturePreview) self).parseResult(arg1, arg2);
        return oA1;
    }
}

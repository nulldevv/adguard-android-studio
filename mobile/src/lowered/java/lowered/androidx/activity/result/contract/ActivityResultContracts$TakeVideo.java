package lowered.androidx.activity.result.contract;

/** androidx.activity.result.contract.ActivityResultContracts$TakeVideo */
public final class ActivityResultContracts$TakeVideo {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.activity.result.contract.ActivityResultContract) self).$init();
        return;
    }

    /** createIntent(Landroid/content/Context;Landroid/net/Uri;)Landroid/content/Intent; */
    public static Object createIntent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "input";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        arg1 = api.android.content.Intent.$allocate();
        o0 = "android.media.action.VIDEO_CAPTURE";
        ((api.android.content.Intent) arg1).$init(o0);
        o0 = "output";
        arg1 = ((api.android.content.Intent) arg1).putExtra$6(o0, arg2);
        arg2 = "Intent(MediaStore.ACTION\u2026tore.EXTRA_OUTPUT, input)";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        return arg1;
    }

    /** createIntent(Landroid/content/Context;Ljava/lang/Object;)Landroid/content/Intent; */
    public static Object createIntent$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.android.net.Uri.class);
        arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$TakeVideo) self).createIntent(arg1, arg2);
        return arg1;
    }

    /** getSynchronousResult(Landroid/content/Context;Landroid/net/Uri;)Landroidx/activity/result/contract/ActivityResultContract$SynchronousResult; */
    public static Object getSynchronousResult(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "input";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** getSynchronousResult(Landroid/content/Context;Ljava/lang/Object;)Landroidx/activity/result/contract/ActivityResultContract$SynchronousResult; */
    public static Object getSynchronousResult$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.android.net.Uri.class);
        arg1 = ((api.androidx.activity.result.contract.ActivityResultContracts$TakeVideo) self).getSynchronousResult(arg1, arg2);
        return arg1;
    }

    /** parseResult(ILandroid/content/Intent;)Landroid/graphics/Bitmap; */
    public static Object parseResult(Object self, int arg1, Object arg2) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = o1;
                case 3:
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    oA1 = "data";
                    oA1 = ((api.android.content.Intent) arg2).getParcelableExtra(oA1);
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
        oA1 = ((api.androidx.activity.result.contract.ActivityResultContracts$TakeVideo) self).parseResult(arg1, arg2);
        return oA1;
    }
}

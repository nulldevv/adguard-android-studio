package lowered.androidx.core.provider;

/** androidx.core.provider.FontRequestWorker$3 */
public final class FontRequestWorker$3 {
    /** Landroid/content/Context; */
    public Object val$context;
    public String val$id;
    /** Landroidx/core/provider/FontRequest; */
    public Object val$request;
    public int val$style;

    /** <init>(Ljava/lang/String;Landroid/content/Context;Landroidx/core/provider/FontRequest;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.androidx.core.provider.FontRequestWorker$3) self).val$id = arg1;
        ((api.androidx.core.provider.FontRequestWorker$3) self).val$context = arg2;
        ((api.androidx.core.provider.FontRequestWorker$3) self).val$request = arg3;
        ((api.androidx.core.provider.FontRequestWorker$3) self).val$style = arg4;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** call()Landroidx/core/provider/FontRequestWorker$TypefaceResult; */
    public static Object call(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.core.provider.FontRequestWorker$3) self).val$id;
                        o1 = ((api.androidx.core.provider.FontRequestWorker$3) self).val$context;
                        o2 = ((api.androidx.core.provider.FontRequestWorker$3) self).val$request;
                        i3 = ((api.androidx.core.provider.FontRequestWorker$3) self).val$style;
                        o0 = api.androidx.core.provider.FontRequestWorker.getFontSync(o0, o1, o2, i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = api.androidx.core.provider.FontRequestWorker$TypefaceResult.$allocate();
                    i1 = -3;
                    ((api.androidx.core.provider.FontRequestWorker$TypefaceResult) o0).$init(i1);
                    return o0;
            }
        }
    }

    /** call()Ljava/lang/Object; */
    public static Object call$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.provider.FontRequestWorker$3) self).call();
        return o0;
    }
}

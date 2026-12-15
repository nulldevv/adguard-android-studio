package lowered.e4;

/** TextLambdaHolder.kt (e4.c) */
public final class TextLambdaHolder {
    /** Landroid/content/Context; */
    public Object context;

    /** f()Ljava/lang/CharSequence; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y4.OptionalHolder) self).b();
                    o0 = bridge.Runtime.cast(o0, api.kotlin.jvm.functions.Function1.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.e4.TextLambdaHolder) self).context;
                    o1 = ((api.android.content.Context) o1).getApplicationContext();
                    o2 = "getApplicationContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.CharSequence.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }
}

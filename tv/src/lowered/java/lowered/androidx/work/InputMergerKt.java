package lowered.androidx.work;

/** androidx.work.InputMergerKt */
public final class InputMergerKt {
    public static String TAG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "InputMerger";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        o1 = "tagWithPrefix(\"InputMerger\")";
        api.kotlin.jvm.internal.p.e(o0, o1);
        api.androidx.work.InputMergerKt.TAG = o0;
        return;
    }

    /** fromClassName(Ljava/lang/String;)Landroidx/work/InputMerger; */
    public static Object fromClassName(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "className";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.java.lang.Class.forName(arg1);
                        o1 = ((api.java.lang.Class) o1).getDeclaredConstructor(o0);
                        o1 = ((api.java.lang.reflect.Constructor) o1).newInstance(o0);
                        o2 = "null cannot be cast to non-null type androidx.work.InputMerger";
                        api.kotlin.jvm.internal.p.d(o1, o2);
                        o1 = bridge.Runtime.cast(o1, api.androidx.work.InputMerger.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o1;
                case 3:
                    o1 = caughtError;
                    o2 = api.androidx.work.Logger.get();
                    o3 = api.androidx.work.InputMergerKt.TAG;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Trouble instantiating ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.androidx.work.Logger) o2).error(o3, arg1, o1);
                    return o0;
            }
        }
    }
}

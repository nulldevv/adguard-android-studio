package lowered.B2;

/** B2.a */
public final class a {

    /** a(Landroid/content/Context;)Landroid/content/Context; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                case 1:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }
}

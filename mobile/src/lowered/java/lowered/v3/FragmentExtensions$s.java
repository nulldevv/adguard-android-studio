package lowered.v3;

/** FragmentExtensions.kt (v3.s) */
public final class FragmentExtensions$s {

    /** a(Landroidx/fragment/app/Fragment;LC3/n;Lkotlin/jvm/functions/Function1;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "logger";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                case 1:
                    try {
                        i0 = ((api.androidx.fragment.app.Fragment) arg1).isAdded();
                        if (i0 == 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.androidx.fragment.app.Fragment) arg1).getView();
                        if (o0 != null) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        return;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg3).invoke(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg3 = caughtError;
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = api.kotlin.jvm.internal.Reflection.b(arg1);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "The error occurred while performing operation with view of fragment ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) arg2).error(arg1, arg3);
                case 7:
                    return;
            }
        }
    }
}

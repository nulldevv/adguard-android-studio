package lowered.T3;

/** NavigationExtensions.kt (T3.g) */
public final class NavigationExtensions {

    /** a(Landroid/view/View;)Landroidx/navigation/NavController; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                case 1:
                    try {
                        arg1 = api.androidx.navigation.ViewKt.findNavController(arg1);
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.Commons.a();
                    o1 = "The error occurred while finding the navigation controller";
                    ((api.F2.AsyncLoggerDecorator) o0).error(o1, arg1);
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }
}

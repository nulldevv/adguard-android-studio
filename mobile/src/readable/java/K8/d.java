package K8;

import kotlin.jvm.internal.p;

/** exceptionUtils.kt */
public final class d {
    private d() {}

    public static final boolean a(Throwable error) {
        p.g(error, "<this>");
        Class type = error.getClass();

        while (!p.b(type.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            Class superclass = type.getSuperclass();
            type = superclass;
            if (superclass == null) {
                return false;
            }
        }

        return true;
    }

    public static final RuntimeException b(Throwable error) {
        p.g(error, "e");
        throw propagate(error);
    }

    // Match the Android signature while preserving the original exception object.
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException propagate(Throwable failure) throws T {
        throw (T) failure;
    }
}

package lowered.androidx.core.os;

/** Trace.kt (androidx.core.os.TraceKt) */
public final class TraceKt {

    /** trace(Ljava/lang/String;Lt7/a;)Ljava/lang/Object; */
    public static Object trace(Object sectionName, Object arg2) throws Throwable {
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.android.os.Trace.beginSection(sectionName);
                    iA0 = 1;
                case 1:
                    try {
                        arg2 = ((api.t7.Functions$a) arg2).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.kotlin.jvm.internal.o.b(iA0);
                    api.android.os.Trace.endSection();
                    api.kotlin.jvm.internal.o.a(iA0);
                    return arg2;
                case 3:
                    arg2 = caughtError;
                    api.kotlin.jvm.internal.o.b(iA0);
                    api.android.os.Trace.endSection();
                    api.kotlin.jvm.internal.o.a(iA0);
                    throw (Throwable) arg2;
            }
        }
    }
}

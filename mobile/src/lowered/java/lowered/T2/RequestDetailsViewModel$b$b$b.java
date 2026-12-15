package lowered.T2;

/** RequestDetailsViewModel.kt (T2.g$b$b$b) */
public final class RequestDetailsViewModel$b$b$b {

    /** <init>(LG/h$d;Ljava/lang/Integer;Ljava/lang/String;)V */
    public static void initialize(Object self, Object event, Object uid, Object label) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    o0 = "label";
                    api.kotlin.jvm.internal.Intrinsics.g(label, o0);
                    if (uid == null) { block = 2; continue; }
                case 1:
                    iA2 = ((api.java.lang.Integer) uid).intValue();
                    block = 3; continue;
                case 2:
                    iA2 = -1;
                case 3:
                    ((api.T2.RequestDetailsViewModel$b$b) self).$init(event, iA2, label);
                    return;
            }
        }
    }
}

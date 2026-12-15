package w8;

import J7.L;
import J7.M;
import J7.O;
import i8.c;
import kotlin.jvm.internal.p;

/** DeserializedClassDataFinder.kt */
public final class n implements h {
    public final M a;

    public n(M packageFragmentProvider) {
        p.g(packageFragmentProvider, "packageFragmentProvider");
        this.a = packageFragmentProvider;
    }

    public g a(i8.b classId) {
        p.g(classId, "classId");
        M value = this.a;
        c value2 = classId.h();
        p.f(value2, "getPackageFqName(...)");

        for (Object elementOfvar5 : O.c(value, value2)) {
            L value3 = (L) elementOfvar5;
            if (value3 instanceof o) {
                g value4 = ((o)value3).G0().a(classId);
                if (value4 != null) {
                    return value4;
                }
            }
        }

        return null;
    }
}

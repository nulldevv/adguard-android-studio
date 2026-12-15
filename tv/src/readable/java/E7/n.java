package E7;

import R6.L;
import R6.M;
import R6.O;
import kotlin.jvm.internal.p;
import q7.c;

/** DeserializedClassDataFinder.kt */
public final class n implements h {
    public final M a;

    public n(M packageFragmentProvider) {
        p.f(packageFragmentProvider, "packageFragmentProvider");
        this.a = packageFragmentProvider;
    }

    public g a(q7.b classId) {
        p.f(classId, "classId");
        M value = this.a;
        c value2 = classId.h();
        p.e(value2, "getPackageFqName(...)");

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

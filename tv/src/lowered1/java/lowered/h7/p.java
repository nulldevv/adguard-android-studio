package lowered.h7;

/** javaLoading.kt (h7.p) */
public final class p {

    /** a(Lh7/r;)Z */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.h7.r) arg1).i();
                    arg1 = api.n6.q.O0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.h7.B.class);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.h7.B) arg1).getType();
                    block = 3; continue;
                case 2:
                    arg1 = o0;
                case 3:
                    i1 = (arg1 instanceof api.h7.j ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.h7.j.class);
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    return iA0;
                case 7:
                    o0 = ((api.h7.j) o0).e();
                    i1 = (o0 instanceof api.h7.g ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 8:
                    o0 = bridge.Runtime.cast(o0, api.h7.g.class);
                    o0 = ((api.h7.g) o0).d();
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    o0 = ((api.q7.FqName) o0).b();
                    o1 = "java.lang.Object";
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    iA0 = 1;
                case 11:
                    return iA0;
            }
        }
    }

    /** b(Lh7/r;)Z */
    public static int b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h7.t) arg1).getName();
                    o0 = ((api.q7.Name) o0).e();
                    i1 = ((api.java.lang.String) o0).$hashCode();
                    i2 = -1776922004;
                    if (i1 == i2) { block = 9; continue; }
                case 1:
                    i2 = -1295482945;
                    if (i1 == i2) { block = 6; continue; }
                case 2:
                    i2 = 0x8cdac1b;
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    block = 11; continue;
                case 4:
                    o1 = "hashCode";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 10; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    o1 = "equals";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    iA0 = api.h7.p.a(arg1);
                    block = 12; continue;
                case 9:
                    o1 = "toString";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.h7.r) arg1).i();
                    iA0 = ((api.java.util.List) arg1).isEmpty();
                    block = 12; continue;
                case 11:
                    iA0 = 0;
                    arg1 = null;
                case 12:
                    return iA0;
            }
        }
    }

    /** c(Lh7/q;)Z */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.h7.q) arg1).P();
                    i0 = ((api.h7.g) o0).H();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = (arg1 instanceof api.h7.r ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.h7.r.class);
                    iA0 = api.h7.p.b(arg1);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return iA0;
            }
        }
    }
}

package A8;

import E8.g;
import E8.i;
import E8.j;
import E8.l;
import E8.o;
import kotlin.jvm.internal.p;

/** AbstractStrictEqualityTypeChecker.kt */
public final class d {
    public static final d a = new d();

    public final boolean a(o o2, j j2, j j3) {
        int n2;
        int n3;
        if (o2.m0((i)j2) == o2.m0((i)j3) && o2.n(j2) == o2.n(j3) && (n3 = o2.B0(j2) == null ? 1 : 0) == (n2 = o2.B0(j3) == null ? 1 : 0) && o2.m(o2.c(j2), o2.c(j3))) {
            if (o2.o(j2, j3)) {
                return true;
            }
            n2 = o2.m0((i)j2);
            for (n3 = 0; n3 < n2; ++n3) {
                l l2 = o2.X((i)j2, n3);
                l l3 = o2.X((i)j3, n3);
                if (o2.W(l2) != o2.W(l3)) {
                    return false;
                }
                if (o2.W(l2)) continue;
                if (o2.C(l2) != o2.C(l3)) {
                    return false;
                }
                if (this.c(o2, o2.A(l2), o2.A(l3))) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean b(o o2, i i3, i i4) {
        p.g(o2, "context");
        p.g(i3, "a");
        p.g(i4, "b");
        return this.c(o2, i3, i4);
    }

    public final boolean c(o o2, i i3, i i4) {
        boolean bl = true;
        if (i3 == i4) {
            return true;
        }
        j j2 = o2.f(i3);
        j j3 = o2.f(i4);
        if (j2 != null && j3 != null) {
            return this.a(o2, j2, j3);
        }
        i3 = o2.w(i3);
        i4 = o2.w(i4);
        if (i3 != null && i4 != null) {
            if (!this.a(o2, o2.g((g)i3), o2.g((g)i4)) || !this.a(o2, o2.b((g)i3), o2.b((g)i4))) {
                bl = false;
            }
            return bl;
        }
        return false;
    }
}

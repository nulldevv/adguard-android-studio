package I7;

import M7.g;
import M7.i;
import M7.j;
import M7.l;
import M7.o;
import kotlin.jvm.internal.p;

/** AbstractStrictEqualityTypeChecker.kt */
public final class d {
    public static final d a = new d();

    public final boolean a(o o3, j j3, j j4) {
        int n3;
        int n4;
        if (o3.W((i)j3) == o3.W((i)j4) && o3.k0(j3) == o3.k0(j4) && (n4 = o3.R(j3) == null ? 1 : 0) == (n3 = o3.R(j4) == null ? 1 : 0) && o3.z0(o3.f(j3), o3.f(j4))) {
            if (o3.X(j3, j4)) {
                return true;
            }
            n3 = o3.W((i)j3);
            for (n4 = 0; n4 < n3; ++n4) {
                l l3 = o3.q((i)j3, n4);
                l l4 = o3.q((i)j4, n4);
                if (o3.F(l3) != o3.F(l4)) {
                    return false;
                }
                if (o3.F(l3)) continue;
                if (o3.p(l3) != o3.p(l4)) {
                    return false;
                }
                if (this.c(o3, o3.H(l3), o3.H(l4))) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean b(o o3, i i3, i i4) {
        p.f(o3, "context");
        p.f(i3, "a");
        p.f(i4, "b");
        return this.c(o3, i3, i4);
    }

    public final boolean c(o o3, i i3, i i4) {
        boolean bl = true;
        if (i3 == i4) {
            return true;
        }
        j j3 = o3.c(i3);
        j j4 = o3.c(i4);
        if (j3 != null && j4 != null) {
            return this.a(o3, j3, j4);
        }
        i3 = o3.h0(i3);
        i4 = o3.h0(i4);
        if (i3 != null && i4 != null) {
            if (!this.a(o3, o3.b((g)i3), o3.b((g)i4)) || !this.a(o3, o3.a((g)i3), o3.a((g)i4))) {
                bl = false;
            }
            return bl;
        }
        return false;
    }
}

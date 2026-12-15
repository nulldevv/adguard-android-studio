package lowered.B8;

/** IntersectionType.kt (B8.d) */
public final class d {

    /** a(Ljava/util/List;)LA8/w0; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "types";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.java.util.List) arg1).size();
                    if (i0 == 0) { block = 26; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 25; continue; }
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i3 = api.f7.q.x(arg1, i2);
                    ((api.java.util.ArrayList) o0).$init(i3);
                    o3 = ((api.java.lang.Iterable) arg1).iterator();
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                    i6 = i5;
                case 3:
                    i7 = ((api.java.util.Iterator) o3).hasNext();
                    if (i7 == 0) { block = 17; continue; }
                case 4:
                    o7 = ((api.java.util.Iterator) o3).next();
                    o7 = bridge.Runtime.cast(o7, api.A8.KotlinType$w0.class);
                    if (i5 != 0) { block = 8; continue; }
                case 5:
                    i5 = api.A8.KotlinType$I.a(o7);
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i5 = i4;
                    block = 9; continue;
                case 8:
                    i5 = i1;
                case 9:
                    i8 = (o7 instanceof api.A8.KotlinType$O ? 1 : 0);
                    if (i8 == 0) { block = 11; continue; }
                case 10:
                    o7 = bridge.Runtime.cast(o7, api.A8.KotlinType$O.class);
                    block = 15; continue;
                case 11:
                    i6 = (o7 instanceof api.A8.KotlinType$A ? 1 : 0);
                    if (i6 == 0) { block = 16; continue; }
                case 12:
                    i6 = api.A8.w.a(o7);
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    return o7;
                case 14:
                    o7 = bridge.Runtime.cast(o7, api.A8.KotlinType$A.class);
                    o7 = ((api.A8.KotlinType$A) o7).R0();
                    i6 = i1;
                case 15:
                    ((api.java.util.Collection) o0).add(o7);
                    block = 3; continue;
                case 16:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 17:
                    if (i5 == 0) { block = 19; continue; }
                case 18:
                    o0 = api.C8.ErrorTypeKind.INTERSECTION_OF_ERROR_TYPES;
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    arg1 = new api.java.lang.String[] {(api.java.lang.String) arg1};
                    arg1 = api.C8.ErrorUtils.d(o0, arg1);
                    return arg1;
                case 19:
                    if (i6 != 0) { block = 21; continue; }
                case 20:
                    arg1 = api.B8.IntersectionType$w.a;
                    arg1 = ((api.B8.IntersectionType$w) arg1).c(o0);
                    return arg1;
                case 21:
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = api.f7.q.x(arg1, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 22:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 24; continue; }
                case 23:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.A8.KotlinType$w0.class);
                    o2 = api.A8.D.d(o2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 22; continue;
                case 24:
                    arg1 = api.B8.IntersectionType$w.a;
                    o0 = ((api.B8.IntersectionType$w) arg1).c(o0);
                    arg1 = ((api.B8.IntersectionType$w) arg1).c(o1);
                    arg1 = api.A8.KotlinTypeFactory$H.d(o0, arg1);
                    return arg1;
                case 25:
                    arg1 = api.f7.q.M0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.A8.KotlinType$w0.class);
                    return arg1;
                case 26:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Expected some types";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}

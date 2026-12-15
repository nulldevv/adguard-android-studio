package lowered.e7;

/** LazyJavaClassMemberScope.kt (e7.g$f) */
public final class LazyJavaClassMemberScope$f {
    /** Le7/g; */
    public Object e;
    /** Ld7/g; */
    public Object i;

    /** <init>(Le7/g;Ld7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.e7.LazyJavaClassMemberScope$f) self).e = arg1;
        ((api.e7.LazyJavaClassMemberScope$f) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaClassMemberScope$f) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/List; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.LazyJavaClassMemberScope$f) self).e;
                    o0 = api.e7.LazyJavaClassMemberScope.Q(o0);
                    o0 = ((api.h7.g) o0).g();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.Collection) o0).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.h7.k.class);
                    o3 = ((api.e7.LazyJavaClassMemberScope$f) self).e;
                    o2 = api.e7.LazyJavaClassMemberScope.S(o3, o2);
                    ((api.java.util.ArrayList) o1).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = ((api.e7.LazyJavaClassMemberScope$f) self).e;
                    o0 = api.e7.LazyJavaClassMemberScope.Q(o0);
                    i0 = ((api.h7.g) o0).v();
                    if (i0 == 0) { block = 11; continue; }
                case 4:
                    o0 = ((api.e7.LazyJavaClassMemberScope$f) self).e;
                    o0 = api.e7.LazyJavaClassMemberScope.N(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    o5 = api.j7.y.c(o0, i2, i2, i3, o4);
                    i6 = ((api.java.util.Collection) o1).isEmpty();
                    if (i6 == 0) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    o6 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 10; continue; }
                case 8:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.R6.ClassConstructorDescriptor.class);
                    o7 = api.j7.y.c(o7, i2, i2, i3, o4);
                    i7 = api.kotlin.jvm.internal.Intrinsics.a(o7, o5);
                    if (i7 == 0) { block = 7; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    ((api.java.util.ArrayList) o1).add(o0);
                    o2 = ((api.e7.LazyJavaClassMemberScope$f) self).i;
                    o2 = ((api.d7.g) o2).a();
                    o2 = ((api.d7.b) o2).h();
                    o3 = ((api.e7.LazyJavaClassMemberScope$f) self).e;
                    o3 = api.e7.LazyJavaClassMemberScope.Q(o3);
                    ((api.b7.JavaResolverCache) o2).a(o3, o0);
                case 11:
                    o0 = ((api.e7.LazyJavaClassMemberScope$f) self).i;
                    o2 = ((api.e7.LazyJavaClassMemberScope$f) self).e;
                    o3 = ((api.d7.g) o0).a();
                    o3 = ((api.d7.b) o3).w();
                    o2 = ((api.e7.LazyJavaClassMemberScope) o2).z0();
                    ((api.z7.SyntheticJavaPartsProvider$f) o3).f(o0, o2, o1);
                    o0 = ((api.e7.LazyJavaClassMemberScope$f) self).i;
                    o0 = ((api.d7.g) o0).a();
                    o0 = ((api.d7.b) o0).r();
                    o2 = ((api.e7.LazyJavaClassMemberScope$f) self).i;
                    o3 = ((api.e7.LazyJavaClassMemberScope$f) self).e;
                    i4 = ((api.java.util.Collection) o1).isEmpty();
                    if (i4 == 0) { block = 13; continue; }
                case 12:
                    o1 = api.e7.LazyJavaClassMemberScope.M(o3);
                    o1 = api.n6.q.q(o1);
                case 13:
                    o0 = ((api.i7.l) o0).g(o2, o1);
                    o0 = api.n6.q.Z0(o0);
                    return o0;
            }
        }
    }
}

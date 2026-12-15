package lowered.O6;

/** CompanionObjectMapping.kt (O6.c) */
public final class CompanionObjectMapping {
    /** LO6/c; */
    public static Object a;
    /** Ljava/util/Set; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.O6.CompanionObjectMapping.$allocate();
                    ((api.O6.CompanionObjectMapping) o0).$init();
                    api.O6.CompanionObjectMapping.a = o0;
                    o0 = api.O6.PrimitiveType.NUMBER_TYPES;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.O6.PrimitiveType.class);
                    o2 = api.O6.StandardNames.c(o2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = api.O6.StandardNames$a.h;
                    o0 = ((api.q7.FqNameUnsafe) o0).l();
                    o2 = "toSafe(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                    o0 = api.n6.q.I0(o1, o0);
                    o1 = api.O6.StandardNames$a.j;
                    o1 = ((api.q7.FqNameUnsafe) o1).l();
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o0 = api.n6.q.I0(o0, o1);
                    o1 = api.O6.StandardNames$a.s;
                    o1 = ((api.q7.FqNameUnsafe) o1).l();
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o0 = api.n6.q.I0(o0, o1);
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.q7.FqName.class);
                    o2 = api.q7.ClassId.m(o2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 4; continue;
                case 6:
                    api.O6.CompanionObjectMapping.b = o1;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/util/Set; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.O6.CompanionObjectMapping.b;
        return o0;
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.O6.CompanionObjectMapping.b;
        return o0;
    }
}

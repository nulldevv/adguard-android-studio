package lowered.f8;

/** TypeTable.kt (f8.g) */
public final class TypeTable {
    /** Ljava/util/List; */
    public Object a;

    /** <init>(Ld8/t;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    ((api.java.lang.Object) self).$init();
                    o0 = ((api.d8.ProtoBuf$t) arg1).A();
                    i1 = ((api.d8.ProtoBuf$t) arg1).B();
                    if (i1 == 0) { block = 9; continue; }
                case 1:
                    i0 = ((api.d8.ProtoBuf$t) arg1).x();
                    arg1 = ((api.d8.ProtoBuf$t) arg1).A();
                    o1 = "getTypeList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(arg1, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i2 = 0;
                    o2 = null;
                case 2:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    i4 = i2 + 1;
                    if (i2 >= 0) { block = 5; continue; }
                case 4:
                    api.f7.q.w();
                case 5:
                    o3 = bridge.Runtime.cast(o3, api.d8.ProtoBuf$q.class);
                    if (i2 < i0) { block = 7; continue; }
                case 6:
                    o2 = ((api.d8.ProtoBuf$q) o3).B0();
                    i3 = 1;
                    o2 = ((api.d8.ProtoBuf$c$q$c) o2).J(i3);
                    o3 = ((api.d8.ProtoBuf$c$q$c) o2).t();
                case 7:
                    ((api.java.util.Collection) o1).add(o3);
                    i2 = i4;
                    block = 2; continue;
                case 8:
                    o0 = o1;
                case 9:
                    arg1 = "run(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, arg1);
                    ((api.f8.TypeTable) self).a = o0;
                    return;
            }
        }
    }

    /** a(I)Ld8/q; */
    public static Object a(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.f8.TypeTable) self).a;
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.d8.ProtoBuf$q.class);
        return oA1;
    }
}

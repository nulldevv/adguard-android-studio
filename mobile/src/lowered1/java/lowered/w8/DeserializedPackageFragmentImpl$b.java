package lowered.w8;

/** DeserializedPackageFragmentImpl.kt (w8.p$b) */
public final class DeserializedPackageFragmentImpl$b {
    /** Lw8/p; */
    public Object e;

    /** <init>(Lw8/p;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.w8.DeserializedPackageFragmentImpl$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Ljava/util/Collection; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w8.DeserializedPackageFragmentImpl$b) self).e;
                    o0 = ((api.w8.DeserializedPackageFragmentImpl) o0).K0();
                    o0 = ((api.w8.ProtoBasedClassDataFinder) o0).b();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.i8.ClassId.class);
                    i4 = ((api.i8.ClassId) o3).l();
                    if (i4 != 0) { block = 1; continue; }
                case 3:
                    o4 = api.w8.ClassDeserializer.c;
                    o4 = ((api.w8.ClassDeserializer$b) o4).a();
                    i3 = ((api.java.util.Set) o4).contains(o3);
                    if (i3 != 0) { block = 1; continue; }
                case 4:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 5:
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.i8.ClassId.class);
                    o2 = ((api.i8.ClassId) o2).j();
                    ((api.java.util.Collection) o0).add(o2);
                    block = 6; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w8.DeserializedPackageFragmentImpl$b) self).a();
        return o0;
    }
}

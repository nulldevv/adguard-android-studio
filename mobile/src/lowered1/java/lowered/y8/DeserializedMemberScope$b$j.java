package lowered.y8;

/** DeserializedMemberScope.kt (y8.h$b$j) */
public final class DeserializedMemberScope$b$j {
    /** Ly8/h$b; */
    public Object e;
    /** Ly8/h; */
    public Object i;

    /** <init>(Ly8/h$b;Ly8/h;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.y8.DeserializedMemberScope$b$j) self).e = arg1;
        ((api.y8.DeserializedMemberScope$b$j) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Ljava/util/Set; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.DeserializedMemberScope$b$j) self).e;
                    o1 = api.y8.DeserializedMemberScope$b.s(o0);
                    o2 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o2).$init();
                    o0 = ((api.y8.DeserializedMemberScope$b) o0).n;
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.k8.MessageLite.class);
                    o4 = ((api.y8.DeserializedMemberScope) o0).p();
                    o4 = ((api.w8.m) o4).g();
                    o3 = bridge.Runtime.cast(o3, api.d8.ProtoBuf$n.class);
                    i3 = ((api.d8.ProtoBuf$n) o3).d0();
                    o3 = api.w8.NameResolverUtil.b(o4, i3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 3:
                    o0 = ((api.y8.DeserializedMemberScope$b$j) self).i;
                    o0 = ((api.y8.DeserializedMemberScope) o0).u();
                    o0 = api.f7.V.l(o2, o0);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedMemberScope$b$j) self).a();
        return o0;
    }
}

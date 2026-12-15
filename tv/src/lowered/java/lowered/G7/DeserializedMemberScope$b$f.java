package lowered.G7;

/** DeserializedMemberScope.kt (G7.h$b$f) */
public final class DeserializedMemberScope$b$f {
    /** LG7/h$b; */
    public Object e;
    /** LG7/h; */
    public Object i;

    /** <init>(LG7/h$b;LG7/h;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.G7.DeserializedMemberScope$b$f) self).e = arg1;
        ((api.G7.DeserializedMemberScope$b$f) self).i = arg2;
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
                    o0 = ((api.G7.DeserializedMemberScope$b$f) self).e;
                    o1 = api.G7.DeserializedMemberScope$b.r(o0);
                    o2 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o2).$init();
                    o0 = ((api.G7.DeserializedMemberScope$b) o0).n;
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.s7.MessageLite.class);
                    o4 = ((api.G7.DeserializedMemberScope) o0).p();
                    o4 = ((api.E7.m) o4).g();
                    o3 = bridge.Runtime.cast(o3, api.l7.ProtoBuf$i.class);
                    i3 = ((api.l7.ProtoBuf$i) o3).e0();
                    o3 = api.E7.NameResolverUtil.b(o4, i3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 3:
                    o0 = ((api.G7.DeserializedMemberScope$b$f) self).i;
                    o0 = ((api.G7.DeserializedMemberScope) o0).t();
                    o0 = api.n6.V.l(o2, o0);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G7.DeserializedMemberScope$b$f) self).a();
        return o0;
    }
}

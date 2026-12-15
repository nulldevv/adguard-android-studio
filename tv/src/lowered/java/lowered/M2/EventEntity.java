package lowered.M2;

/** EventEntity.kt (M2.b) */
public final class EventEntity {
    public String name;
    public String refererPageName;

    /** <init>(Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object name, Object refererPageName) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        ((api.java.lang.Object) self).$init();
        ((api.M2.EventEntity) self).name = name;
        ((api.M2.EventEntity) self).refererPageName = refererPageName;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M2.EventEntity) self).name;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object getRefererPageName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M2.EventEntity) self).refererPageName;
        return o0;
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    o0 = "name";
                    o1 = ((api.M2.EventEntity) self).name;
                    ((api.f3.SerializedJsonView) view).b(o0, o1);
                    o0 = ((api.M2.EventEntity) self).refererPageName;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "ref_name";
                    ((api.f3.SerializedJsonView) view).b(o1, o0);
                case 2:
                    return;
            }
        }
    }
}

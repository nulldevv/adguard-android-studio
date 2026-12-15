package lowered.A;

/** SessionStartResponseDto.kt (A.i$a$a) */
public final class SessionStartResponseDto$a$a {
    /** Ljava/util/Map; */
    public Object e;

    /** <init>(Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.A.SessionStartResponseDto$a$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lc4/a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "versionsView";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "experiment_2";
                    o1 = "experiment_3";
                    o2 = "experiment_1";
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o0, (api.java.lang.String) o1};
                    o0 = api.f7.q.p(o0);
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = api.A.SessionStartResponseDto$a$a$a.$allocate();
                    o3 = ((api.A.SessionStartResponseDto$a$a) self).e;
                    ((api.A.SessionStartResponseDto$a$a$a) o2).$init(o3, o1);
                    ((api.c4.DeserializedJsonView) arg1).k(o1, o2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.c4.DeserializedJsonView.class);
        ((api.A.SessionStartResponseDto$a$a) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}

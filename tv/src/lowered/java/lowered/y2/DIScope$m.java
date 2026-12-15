package lowered.y2;

/** DIScope.kt (y2.m) */
public final class DIScope$m {

    /** a(Ljava/util/Map;Ljava/util/Map;LB6/o;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.y2.DIScope$m.b(arg1, arg2, arg3);
        return;
    }

    /** b(Ljava/util/Map;Ljava/util/Map;LB6/o;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.util.Map) arg2).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    i2 = ((api.java.util.Map) arg1).containsKey(o1);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.Map) arg1).put(o1, o0);
                    block = 1; continue;
                case 4:
                    o2 = ((api.java.util.Map) arg1).get(o1);
                    o0 = ((api.B6.Functions$o) arg3).invoke(o1, o2, o0);
                    if (o0 == null) { block = 1; continue; }
                case 5:
                    ((api.java.util.Map) arg1).put(o1, o0);
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** c(Ljava/util/Map;Ljava/util/Map;LB6/o;ILjava/lang/Object;)V */
    public static void c(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.y2.DIScope$a$m$a.e;
                case 2:
                    api.y2.DIScope$m.b(arg1, arg2, arg3);
                    return;
            }
        }
    }
}

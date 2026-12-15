package lowered.m6;

/** MonitoringKeysetInfo.java (m6.c) */
public final class MonitoringKeysetInfo {
    /** Lm6/a; */
    public Object a;
    /** Ljava/util/List; */
    public Object b;
    /** Ljava/lang/Integer; */
    public Object c;

    /** <init>(Lm6/a;Ljava/util/List;Ljava/lang/Integer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.m6.MonitoringKeysetInfo) self).a = arg1;
        ((api.m6.MonitoringKeysetInfo) self).b = arg2;
        ((api.m6.MonitoringKeysetInfo) self).c = arg3;
        return;
    }

    /** <init>(Lm6/a;Ljava/util/List;Ljava/lang/Integer;Lm6/c$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.m6.MonitoringKeysetInfo) self).$init(arg1, arg2, arg3);
        return;
    }

    /** a()Lm6/c$b; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.m6.MonitoringKeysetInfo$b.$allocate();
        ((api.m6.MonitoringKeysetInfo$b) o0).$init();
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.m6.MonitoringKeysetInfo ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.m6.MonitoringKeysetInfo.class);
                    o0 = ((api.m6.MonitoringKeysetInfo) self).a;
                    o2 = ((api.m6.MonitoringKeysetInfo) arg1).a;
                    i0 = ((api.m6.MonitoringAnnotations) o0).$equals(o2);
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.m6.MonitoringKeysetInfo) self).b;
                    o2 = ((api.m6.MonitoringKeysetInfo) arg1).b;
                    i0 = ((api.java.util.List) o0).$equals(o2);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.m6.MonitoringKeysetInfo) self).c;
                    arg1 = ((api.m6.MonitoringKeysetInfo) arg1).c;
                    iA1 = api.java.util.Objects.$equals(o0, arg1);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    i1 = 1;
                case 6:
                    return i1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.m6.MonitoringKeysetInfo) self).a;
        o1 = ((api.m6.MonitoringKeysetInfo) self).b;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
        i0 = api.java.util.Objects.hash(o0);
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.m6.MonitoringKeysetInfo) self).a;
        o1 = ((api.m6.MonitoringKeysetInfo) self).b;
        o2 = ((api.m6.MonitoringKeysetInfo) self).c;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2};
        o1 = "(annotations=%s, entries=%s, primaryKeyId=%s)";
        o0 = api.java.lang.String.format(o1, o0);
        return o0;
    }
}

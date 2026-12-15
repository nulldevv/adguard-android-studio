package lowered.i5;

/** MonitoringKeysetInfo.java (i5.c$b) */
public final class MonitoringKeysetInfo$b {
    /** Ljava/util/ArrayList; */
    public Object a;
    /** Li5/a; */
    public Object b;
    /** Ljava/lang/Integer; */
    public Object c;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.i5.MonitoringKeysetInfo$b) self).a = o0;
        o0 = api.i5.MonitoringAnnotations.b;
        ((api.i5.MonitoringKeysetInfo$b) self).b = o0;
        i0 = 0;
        o0 = null;
        ((api.i5.MonitoringKeysetInfo$b) self).c = o0;
        return;
    }

    /** a(LX4/k;ILjava/lang/String;Ljava/lang/String;)Li5/c$b; */
    public static Object a(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA2 = null;
        int i3 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i5.MonitoringKeysetInfo$b) self).a;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o7 = api.i5.MonitoringKeysetInfo$c.$allocate();
                    i6 = 0;
                    o6 = null;
                    o1 = o7;
                    o2 = arg1;
                    i3 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    ((api.i5.MonitoringKeysetInfo$c) o1).$init(o2, i3, o4, o5, o6);
                    ((api.java.util.ArrayList) o0).add(o7);
                    return self;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "addEntry cannot be called after build()";
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b()Li5/c; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i5.MonitoringKeysetInfo$b) self).a;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.i5.MonitoringKeysetInfo$b) self).c;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    i0 = ((api.i5.MonitoringKeysetInfo$b) self).c(i0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "primary key ID is not present in entries";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
                case 5:
                    o0 = api.i5.MonitoringKeysetInfo.$allocate();
                    o1 = ((api.i5.MonitoringKeysetInfo$b) self).b;
                    o2 = ((api.i5.MonitoringKeysetInfo$b) self).a;
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    o3 = ((api.i5.MonitoringKeysetInfo$b) self).c;
                    i4 = 0;
                    o4 = null;
                    ((api.i5.MonitoringKeysetInfo) o0).$init(o1, o2, o3, o4);
                    ((api.i5.MonitoringKeysetInfo$b) self).a = o4;
                    return o0;
                case 6:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "cannot call build() twice";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** c(I)Z */
    public static int c(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i5.MonitoringKeysetInfo$b) self).a;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.i5.MonitoringKeysetInfo$c.class);
                    i1 = ((api.i5.MonitoringKeysetInfo$c) o1).a();
                    if (i1 != arg1) { block = 1; continue; }
                case 3:
                    arg1 = 1;
                    return arg1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** d(Li5/a;)Li5/c$b; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i5.MonitoringKeysetInfo$b) self).a;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.i5.MonitoringKeysetInfo$b) self).b = arg1;
                    return self;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "setAnnotations cannot be called after build()";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** e(I)Li5/c$b; */
    public static Object e(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i5.MonitoringKeysetInfo$b) self).a;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    ((api.i5.MonitoringKeysetInfo$b) self).c = oA1;
                    return self;
                case 2:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "setPrimaryKeyId cannot be called after build()";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }
}

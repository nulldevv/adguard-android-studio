package lowered.x8;

/** x8.U0 */
public final class U0 {
    /** Ljava/util/List; */
    public Object m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.x8.v0) self).$init();
        return;
    }

    /** A(Lx8/u;Lx8/n;Z)V */
    public static void A(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.x8.U0) self).m;
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 1:
                    arg3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    oA3 = ((api.java.util.Iterator) arg2).next();
                    oA3 = bridge.Runtime.cast(oA3, byte[].class);
                    ((api.x8.u) arg1).h(oA3);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** y(Lx8/s;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 2;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    ((api.x8.U0) self).m = o0;
                case 1:
                    i0 = ((api.x8.s) arg1).k();
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.x8.s) arg1).g();
                    o1 = ((api.x8.U0) self).m;
                    ((api.java.util.List) o1).add(o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** z()Ljava/lang/String; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    o1 = ((api.x8.U0) self).m;
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, byte[].class);
                    i3 = 1;
                    o2 = api.x8.v0.d(o2, i3);
                    ((api.java.lang.StringBuffer) o0).append(o2);
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o2 = " ";
                    ((api.java.lang.StringBuffer) o0).append(o2);
                    block = 1; continue;
                case 4:
                    o0 = ((api.java.lang.StringBuffer) o0).$toString();
                    return o0;
            }
        }
    }
}

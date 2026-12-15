package lowered.t4;

/** IdGenerator.kt (t4.l) */
public final class IdGenerator {
    /** Lt4/l; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.t4.IdGenerator.$allocate();
        ((api.t4.IdGenerator) o0).$init();
        api.t4.IdGenerator.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/util/List;I)I */
    public static int a(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 20; continue; }
                case 1:
                    arg1 = api.n6.q.Q0(arg1);
                    if (arg1 == null) { block = 20; continue; }
                case 2:
                    o0 = api.n6.q.o0(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    if (i0 != arg2) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = o1;
                case 7:
                    if (arg1 == null) { block = 20; continue; }
                case 8:
                    o0 = ((api.java.util.Collection) arg1).iterator();
                    i2 = 0;
                    o2 = null;
                case 9:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    i4 = 1;
                    if (i3 == 0) { block = 18; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) o0).next();
                    i5 = ((api.java.util.Collection) arg1).size();
                    i5 = i5 - i4;
                    if (i2 != i5) { block = 12; continue; }
                case 11:
                    o5 = o1;
                    block = 13; continue;
                case 12:
                    i5 = i2 + 1;
                    o5 = api.n6.q.f0(arg1, i5);
                case 13:
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Integer.class);
                    o6 = o3;
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Number.class);
                    i6 = ((api.java.lang.Number) o6).intValue();
                    if (o5 == null) { block = 17; continue; }
                case 14:
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    i5 = i5 - i6;
                    if (i5 <= i4) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i2 = i2 + 1;
                    block = 9; continue;
                case 17:
                    o1 = o3;
                case 18:
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    if (o1 == null) { block = 20; continue; }
                case 19:
                    iA1 = ((api.java.lang.Integer) o1).intValue();
                    arg2 = iA1 + 1;
                case 20:
                    return arg2;
            }
        }
    }
}

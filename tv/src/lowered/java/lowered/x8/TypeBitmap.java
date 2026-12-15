package lowered.x8;

/** TypeBitmap.java (x8.Y0) */
public final class TypeBitmap {
    /** Ljava/util/TreeSet; */
    public Object e;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.TreeSet.$allocate();
        ((api.java.util.TreeSet) o0).$init();
        ((api.x8.TypeBitmap) self).e = o0;
        return;
    }

    /** <init>(Lx8/s;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.x8.TypeBitmap) self).$init();
                case 1:
                    i0 = ((api.x8.DNSInput) arg1).k();
                    if (i0 <= 0) { block = 19; continue; }
                case 2:
                    i0 = ((api.x8.DNSInput) arg1).k();
                    i1 = 2;
                    if (i0 < i1) { block = 18; continue; }
                case 3:
                    i0 = ((api.x8.DNSInput) arg1).j();
                    i1 = -1;
                    if (i0 < i1) { block = 17; continue; }
                case 4:
                    i1 = ((api.x8.DNSInput) arg1).j();
                    i2 = ((api.x8.DNSInput) arg1).k();
                    if (i1 > i2) { block = 16; continue; }
                case 5:
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 6:
                    if (i3 >= i1) { block = 1; continue; }
                case 7:
                    i4 = ((api.x8.DNSInput) arg1).j();
                    if (i4 != 0) { block = 9; continue; }
                case 8:
                    block = 15; continue;
                case 9:
                    i5 = i2;
                case 10:
                    i6 = 8;
                    if (i5 >= i6) { block = 15; continue; }
                case 11:
                    i6 = 7 - i5;
                    i7 = 1;
                    i6 = i7 << i6;
                    i6 = i6 & i4;
                    if (i6 != 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i6 = i0 * 256;
                    i7 = i3 * 8;
                    i6 = i6 + i7;
                    i6 = i6 + i5;
                    o7 = ((api.x8.TypeBitmap) self).e;
                    o6 = api.x8.Mnemonic.j(i6);
                    ((api.java.util.TreeSet) o7).add(o6);
                case 14:
                    i5 = i5 + 1;
                    block = 10; continue;
                case 15:
                    i3 = i3 + 1;
                    block = 6; continue;
                case 16:
                    arg1 = api.x8.WireParseException.$allocate();
                    o0 = "invalid bitmap";
                    ((api.x8.WireParseException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 17:
                    arg1 = api.x8.WireParseException.$allocate();
                    o0 = "invalid ordering";
                    ((api.x8.WireParseException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 18:
                    arg1 = api.x8.WireParseException.$allocate();
                    o0 = "invalid bitmap descriptor";
                    ((api.x8.WireParseException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 19:
                    return;
            }
        }
    }

    /** b(Lx8/u;Ljava/util/TreeSet;I)V */
    public static void b(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.TreeSet) arg2).last();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    i0 = i0 & 255;
                    i0 = i0 / 8;
                    i1 = 1;
                    i0 = i0 + i1;
                    o2 = new int[i0];
                    ((api.x8.DNSOutput) arg1).l(arg3);
                    ((api.x8.DNSOutput) arg1).l(i0);
                    arg2 = ((api.java.util.TreeSet) arg2).iterator();
                case 1:
                    arg3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    oA2 = ((api.java.util.Iterator) arg2).next();
                    oA2 = bridge.Runtime.cast(oA2, api.java.lang.Integer.class);
                    arg3 = ((api.java.lang.Integer) oA2).intValue();
                    i3 = arg3 & 255;
                    i3 = i3 / 8;
                    i4 = ((int[]) o2)[i3];
                    arg3 = arg3 % 8;
                    arg3 = 7 - arg3;
                    arg3 = i1 << arg3;
                    arg3 = arg3 | i4;
                    ((int[]) o2)[i3] = arg3;
                    block = 1; continue;
                case 3:
                    iA1 = 0;
                    arg2 = null;
                case 4:
                    if (iA1 >= i0) { block = 6; continue; }
                case 5:
                    arg3 = ((int[]) o2)[iA1];
                    ((api.x8.DNSOutput) arg1).l(arg3);
                    iA1 = iA1 + 1;
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.x8.TypeBitmap) self).e;
        i0 = ((api.java.util.TreeSet) o0).isEmpty();
        return i0;
    }

    /** c(Lx8/u;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.TypeBitmap) self).e;
                    i0 = ((api.java.util.TreeSet) o0).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.util.TreeSet.$allocate();
                    ((api.java.util.TreeSet) o0).$init();
                    o1 = ((api.x8.TypeBitmap) self).e;
                    o1 = ((api.java.util.TreeSet) o1).iterator();
                    i2 = -1;
                case 3:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    i4 = i3 >> 8;
                    if (i4 == i2) { block = 8; continue; }
                case 5:
                    i5 = ((api.java.util.TreeSet) o0).size();
                    if (i5 <= 0) { block = 7; continue; }
                case 6:
                    api.x8.TypeBitmap.b(arg1, o0, i2);
                    ((api.java.util.TreeSet) o0).clear();
                case 7:
                    i2 = i4;
                case 8:
                    o4 = api.java.lang.Integer.$allocate();
                    ((api.java.lang.Integer) o4).$init(i3);
                    ((api.java.util.TreeSet) o0).add(o4);
                    block = 3; continue;
                case 9:
                    api.x8.TypeBitmap.b(arg1, o0, i2);
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    o1 = ((api.x8.TypeBitmap) self).e;
                    o1 = ((api.java.util.TreeSet) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    o2 = api.x8.Type.d(i2);
                    ((api.java.lang.StringBuffer) o0).append(o2);
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    i2 = 32;
                    ((api.java.lang.StringBuffer) o0).append(i2);
                    block = 1; continue;
                case 4:
                    o0 = ((api.java.lang.StringBuffer) o0).$toString();
                    return o0;
            }
        }
    }
}

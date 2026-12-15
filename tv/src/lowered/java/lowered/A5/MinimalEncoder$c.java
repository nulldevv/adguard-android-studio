package lowered.A5;

/** MinimalEncoder.java (A5.f$c) */
public final class MinimalEncoder$c {
    /** Ljava/util/List; */
    public Object a;
    /** Lz5/c; */
    public Object b;
    /** LA5/f; */
    public Object c;

    /** <init>(LA5/f;Lz5/c;LA5/f$b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.A5.MinimalEncoder$c) self).c = arg1;
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.A5.MinimalEncoder$c) self).a = o0;
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                    i2 = i1;
                case 1:
                    i3 = 1;
                    if (arg3 == null) { block = 18; continue; }
                case 2:
                    i4 = api.A5.MinimalEncoder$b.a(arg3);
                    i10 = i1 + i4;
                    o1 = api.A5.MinimalEncoder$b.e(arg3);
                    o4 = api.A5.MinimalEncoder$b.c(arg3);
                    o5 = api.z5.Mode.BYTE;
                    if (o4 != o5) { block = 5; continue; }
                case 3:
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i4 = api.A5.MinimalEncoder$b.b(arg3);
                    if (i4 != 0) { block = 7; continue; }
                case 5:
                    if (o1 == null) { block = 8; continue; }
                case 6:
                    i4 = api.A5.MinimalEncoder$b.b(arg3);
                    i5 = api.A5.MinimalEncoder$b.b(o1);
                    if (i4 == i5) { block = 8; continue; }
                case 7:
                    i4 = i3;
                    block = 9; continue;
                case 8:
                    i4 = i0;
                case 9:
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    i2 = i3;
                case 11:
                    if (o1 == null) { block = 14; continue; }
                case 12:
                    o3 = api.A5.MinimalEncoder$b.c(o1);
                    o5 = api.A5.MinimalEncoder$b.c(arg3);
                    if (o3 != o5) { block = 14; continue; }
                case 13:
                    if (i4 == 0) { block = 15; continue; }
                case 14:
                    o3 = ((api.A5.MinimalEncoder$c) self).a;
                    o11 = api.A5.MinimalEncoder$c$a.$allocate();
                    o7 = api.A5.MinimalEncoder$b.c(arg3);
                    i8 = api.A5.MinimalEncoder$b.f(arg3);
                    i9 = api.A5.MinimalEncoder$b.b(arg3);
                    o5 = o11;
                    o6 = self;
                    ((api.A5.MinimalEncoder$c$a) o5).$init(o6, o7, i8, i9, i10);
                    ((api.java.util.List) o3).add(i0, o11);
                    i10 = i0;
                case 15:
                    if (i4 == 0) { block = 17; continue; }
                case 16:
                    o3 = ((api.A5.MinimalEncoder$c) self).a;
                    o11 = api.A5.MinimalEncoder$c$a.$allocate();
                    o6 = api.z5.Mode.ECI;
                    i7 = api.A5.MinimalEncoder$b.f(arg3);
                    i8 = api.A5.MinimalEncoder$b.b(arg3);
                    i9 = 0;
                    o9 = null;
                    o4 = o11;
                    o5 = self;
                    ((api.A5.MinimalEncoder$c$a) o4).$init(o5, o6, i7, i8, i9);
                    ((api.java.util.List) o3).add(i0, o11);
                case 17:
                    arg3 = o1;
                    i1 = i10;
                    block = 1; continue;
                case 18:
                    iA3 = api.A5.MinimalEncoder.d(arg1);
                    if (iA3 == 0) { block = 27; continue; }
                case 19:
                    arg3 = ((api.A5.MinimalEncoder$c) self).a;
                    arg3 = ((api.java.util.List) arg3).get(i0);
                    arg3 = bridge.Runtime.cast(arg3, api.A5.MinimalEncoder$c$a.class);
                    if (arg3 == null) { block = 23; continue; }
                case 20:
                    arg3 = api.A5.MinimalEncoder$c$a.a(arg3);
                    o6 = api.z5.Mode.ECI;
                    if (arg3 == o6) { block = 23; continue; }
                case 21:
                    if (i2 == 0) { block = 23; continue; }
                case 22:
                    arg3 = ((api.A5.MinimalEncoder$c) self).a;
                    o1 = api.A5.MinimalEncoder$c$a.$allocate();
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o4 = o1;
                    o5 = self;
                    ((api.A5.MinimalEncoder$c$a) o4).$init(o5, o6, i7, i8, i9);
                    ((api.java.util.List) arg3).add(i0, o1);
                case 23:
                    arg3 = ((api.A5.MinimalEncoder$c) self).a;
                    arg3 = ((api.java.util.List) arg3).get(i0);
                    arg3 = bridge.Runtime.cast(arg3, api.A5.MinimalEncoder$c$a.class);
                    o1 = ((api.A5.MinimalEncoder$c) self).a;
                    arg3 = api.A5.MinimalEncoder$c$a.a(arg3);
                    o2 = api.z5.Mode.ECI;
                    if (arg3 == o2) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    i0 = i3;
                case 26:
                    arg3 = api.A5.MinimalEncoder$c$a.$allocate();
                    o6 = api.z5.Mode.FNC1_FIRST_POSITION;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o4 = arg3;
                    o5 = self;
                    ((api.A5.MinimalEncoder$c$a) o4).$init(o5, o6, i7, i8, i9);
                    ((api.java.util.List) o1).add(i0, arg3);
                case 27:
                    iA3 = ((api.z5.Version) arg2).f();
                    o0 = api.A5.MinimalEncoder$a.a;
                    o1 = api.A5.MinimalEncoder.m(arg2);
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    if (i0 == i3) { block = 31; continue; }
                case 28:
                    i1 = 2;
                    if (i0 == i1) { block = 30; continue; }
                case 29:
                    i3 = 27;
                    i0 = 40;
                    block = 32; continue;
                case 30:
                    i3 = 10;
                    i0 = 26;
                    block = 32; continue;
                case 31:
                    i0 = 9;
                case 32:
                    iA2 = ((api.A5.MinimalEncoder$c) self).d(arg2);
                case 33:
                    if (iA3 >= i0) { block = 36; continue; }
                case 34:
                    o1 = api.z5.Version.e(iA3);
                    o2 = api.A5.MinimalEncoder.a(arg1);
                    i1 = api.A5.Encoder.v(iA2, o1, o2);
                    if (i1 != 0) { block = 36; continue; }
                case 35:
                    iA3 = iA3 + 1;
                    block = 33; continue;
                case 36:
                    if (iA3 <= i3) { block = 39; continue; }
                case 37:
                    i0 = iA3 + -1;
                    o0 = api.z5.Version.e(i0);
                    o1 = api.A5.MinimalEncoder.a(arg1);
                    i0 = api.A5.Encoder.v(iA2, o0, o1);
                    if (i0 == 0) { block = 39; continue; }
                case 38:
                    iA3 = iA3 + -1;
                    block = 36; continue;
                case 39:
                    arg1 = api.z5.Version.e(iA3);
                    ((api.A5.MinimalEncoder$c) self).b = arg1;
                    return;
            }
        }
    }

    /** a(LA5/f$c;)Lz5/c; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.A5.MinimalEncoder$c) arg1).b;
        return arg1;
    }

    /** b(Lr5/a;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A5.MinimalEncoder$c) self).a;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.A5.MinimalEncoder$c$a.class);
                    api.A5.MinimalEncoder$c$a.c(o1, arg1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.A5.MinimalEncoder$c) self).b;
        i0 = ((api.A5.MinimalEncoder$c) self).d(o0);
        return i0;
    }

    /** d(Lz5/c;)I */
    public static int d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A5.MinimalEncoder$c) self).a;
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.A5.MinimalEncoder$c$a.class);
                    i2 = api.A5.MinimalEncoder$c$a.b(o2, arg1);
                    i1 = i1 + i2;
                    block = 1; continue;
                case 3:
                    return i1;
            }
        }
    }

    /** e()Lz5/c; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A5.MinimalEncoder$c) self).b;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.A5.MinimalEncoder$c) self).a;
                    o1 = ((api.java.util.List) o1).iterator();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.A5.MinimalEncoder$c$a.class);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o2 = ",";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 4:
                    o2 = ((api.A5.MinimalEncoder$c$a) o3).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = o3;
                    block = 1; continue;
                case 5:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}

package lowered.W7;

/** W7.i$c */
public final class i$c {
    /** LW7/i; */
    public Object e;
    /** LV7/g; */
    public Object i;

    /** <init>(LW7/i;LV7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.W7.i$c) self).e = arg1;
        ((api.W7.i$c) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(LW7/i$a;)LJ7/e; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = "request";
                    o2 = arg1;
                    api.kotlin.jvm.internal.p.g(o2, o1);
                    o1 = api.i8.b.$allocate();
                    o3 = ((api.W7.i$c) o0).e;
                    o3 = ((api.W7.i) o3).S();
                    o3 = ((api.M7.z) o3).d();
                    o4 = ((api.W7.i$a) arg1).b();
                    ((api.i8.b) o1).$init(o3, o4);
                    o3 = ((api.W7.i$a) arg1).a();
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    o3 = ((api.W7.i$c) o0).i;
                    o3 = ((api.V7.g) o3).a();
                    o3 = ((api.V7.b) o3).j();
                    o4 = ((api.W7.i$a) arg1).a();
                    o5 = ((api.W7.i$c) o0).e;
                    o5 = api.W7.i.M(o5);
                    o3 = ((api.b8.r) o3).a(o4, o5);
                    block = 3; continue;
                case 2:
                    o3 = ((api.W7.i$c) o0).i;
                    o3 = ((api.V7.g) o3).a();
                    o3 = ((api.V7.b) o3).j();
                    o4 = ((api.W7.i$c) o0).e;
                    o4 = api.W7.i.M(o4);
                    o3 = ((api.b8.r) o3).b(o1, o4);
                case 3:
                    i8 = 0;
                    o8 = null;
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    o4 = ((api.b8.r$a) o3).a();
                    block = 6; continue;
                case 5:
                    o4 = o8;
                case 6:
                    if (o4 == null) { block = 8; continue; }
                case 7:
                    o5 = ((api.b8.t) o4).j();
                    block = 9; continue;
                case 8:
                    o5 = o8;
                case 9:
                    if (o5 == null) { block = 13; continue; }
                case 10:
                    i6 = ((api.i8.b) o5).l();
                    if (i6 != 0) { block = 12; continue; }
                case 11:
                    i5 = ((api.i8.b) o5).k();
                    if (i5 == 0) { block = 13; continue; }
                case 12:
                    return o8;
                case 13:
                    o5 = ((api.W7.i$c) o0).e;
                    o4 = api.W7.i.N(o5, o4);
                    i5 = (o4 instanceof api.W7.i$b$a ? 1 : 0);
                    if (i5 == 0) { block = 15; continue; }
                case 14:
                    o4 = bridge.Runtime.cast(o4, api.W7.i$b$a.class);
                    o8 = ((api.W7.i$b$a) o4).a();
                    block = 38; continue;
                case 15:
                    i5 = (o4 instanceof api.W7.i$b$c ? 1 : 0);
                    if (i5 == 0) { block = 17; continue; }
                case 16:
                    block = 38; continue;
                case 17:
                    i4 = (o4 instanceof api.W7.i$b$b ? 1 : 0);
                    if (i4 == 0) { block = 40; continue; }
                case 18:
                    o2 = ((api.W7.i$a) arg1).a();
                    if (o2 != null) { block = 26; continue; }
                case 19:
                    o2 = ((api.W7.i$c) o0).i;
                    o2 = ((api.V7.g) o2).a();
                    o9 = ((api.V7.b) o2).d();
                    o10 = api.S7.p$a.$allocate();
                    i2 = (o3 instanceof api.b8.r$a$a ? 1 : 0);
                    if (i2 == 0) { block = 21; continue; }
                case 20:
                    o3 = bridge.Runtime.cast(o3, api.b8.r$a$a.class);
                    block = 22; continue;
                case 21:
                    o3 = o8;
                case 22:
                    if (o3 == null) { block = 24; continue; }
                case 23:
                    o2 = ((api.b8.r$a$a) o3).b();
                    o4 = o2;
                    block = 25; continue;
                case 24:
                    o4 = o8;
                case 25:
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = o10;
                    o3 = o1;
                    ((api.S7.p$a) o2).$init(o3, o4, o5, i6, o7);
                    o2 = ((api.S7.p) o9).a(o10);
                case 26:
                    o12 = o2;
                    if (o12 == null) { block = 28; continue; }
                case 27:
                    o2 = ((api.Z7.g) o12).I();
                    block = 29; continue;
                case 28:
                    o2 = o8;
                case 29:
                    o3 = api.Z7.D.BINARY;
                    if (o2 == o3) { block = 39; continue; }
                case 30:
                    if (o12 == null) { block = 32; continue; }
                case 31:
                    o1 = ((api.Z7.g) o12).d();
                    block = 33; continue;
                case 32:
                    o1 = o8;
                case 33:
                    if (o1 == null) { block = 38; continue; }
                case 34:
                    i2 = ((api.i8.c) o1).d();
                    if (i2 != 0) { block = 38; continue; }
                case 35:
                    o1 = ((api.i8.c) o1).e();
                    o2 = ((api.W7.i$c) o0).e;
                    o2 = ((api.W7.i) o2).S();
                    o2 = ((api.M7.z) o2).d();
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i1 != 0) { block = 37; continue; }
                case 36:
                    block = 38; continue;
                case 37:
                    o8 = api.W7.f.$allocate();
                    o10 = ((api.W7.i$c) o0).i;
                    o1 = ((api.W7.i$c) o0).e;
                    o11 = ((api.W7.i) o1).S();
                    i14 = 8;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o9 = o8;
                    ((api.W7.f) o9).$init(o10, o11, o12, o13, i14, o15);
                    o1 = ((api.W7.i$c) o0).i;
                    o1 = ((api.V7.g) o1).a();
                    o1 = ((api.V7.b) o1).e();
                    ((api.S7.q) o1).a(o8);
                case 38:
                    return o8;
                case 39:
                    o2 = api.java.lang.IllegalStateException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Couldn\'t find kotlin binary class for light class created by kotlin binary file\nJavaClass: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o12);
                    o4 = "\nClassId: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o4 = "\nfindKotlinClass(JavaClass) = ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.W7.i$c) o0).i;
                    o4 = ((api.V7.g) o4).a();
                    o4 = ((api.V7.b) o4).j();
                    o5 = ((api.W7.i$c) o0).e;
                    o5 = api.W7.i.M(o5);
                    o4 = api.b8.s.a(o4, o12, o5);
                    ((api.java.lang.StringBuilder) o3).append$2(o4);
                    o4 = "\nfindKotlinClass(ClassId) = ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.W7.i$c) o0).i;
                    o4 = ((api.V7.g) o4).a();
                    o4 = ((api.V7.b) o4).j();
                    o5 = ((api.W7.i$c) o0).e;
                    o5 = api.W7.i.M(o5);
                    o1 = api.b8.s.b(o4, o1, o5);
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    i1 = 10;
                    ((api.java.lang.StringBuilder) o3).append$3(i1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.lang.IllegalStateException) o2).$init(o1);
                    throw (Throwable) o2;
                case 40:
                    o1 = api.e7.l.$allocate();
                    ((api.e7.l) o1).$init();
                    throw (Throwable) o1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.W7.i$a.class);
        arg1 = ((api.W7.i$c) self).a(arg1);
        return arg1;
    }
}

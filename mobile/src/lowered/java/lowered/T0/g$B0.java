package lowered.T0;

/** T0.g$B0 */
public final class g$B0 {
    /** LT0/g; */
    public Object e;
    /** LT0/a; */
    public Object i;
    /** LW0/c; */
    public Object j;
    /** Ll1/a$a; */
    public Object k;

    /** <init>(LT0/g;LT0/a;LW0/c;Ll1/a$a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.T0.g$B0) self).e = arg1;
        ((api.T0.g$B0) self).i = arg2;
        ((api.T0.g$B0) self).j = arg3;
        ((api.T0.g$B0) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.T0.g$B0) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null, o18 = null, o19 = null, o21 = null, o22 = null, o24 = null, o25 = null;
        int i2 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i23 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.T0.g$B0) o0).e;
                    o1 = api.T0.g.n(o1);
                    o15 = api.y1.g.$allocate();
                    o2 = ((api.T0.g$B0) o0).i;
                    i3 = ((api.T0.a) o2).a();
                    o2 = ((api.T0.g$B0) o0).i;
                    o4 = ((api.T0.a) o2).j();
                    o2 = ((api.T0.g$B0) o0).i;
                    o5 = ((api.T0.a) o2).d();
                    o2 = ((api.T0.g$B0) o0).i;
                    o6 = ((api.T0.a) o2).b();
                    o2 = ((api.T0.g$B0) o0).i;
                    o2 = ((api.T0.a) o2).l();
                    i7 = 0;
                    o7 = null;
                    i8 = 1;
                    if (o2 != null) { block = 7; continue; }
                case 1:
                    o2 = ((api.T0.g$B0) o0).i;
                    o2 = ((api.T0.a) o2).p();
                    o2 = ((api.I0.d$b) o2).a();
                    if (o2 == null) { block = 6; continue; }
                case 2:
                    o2 = ((api.I0.d$b$a) o2).a();
                    if (o2 == null) { block = 6; continue; }
                case 3:
                    o2 = ((api.I0.c) o2).h();
                    if (o2 == null) { block = 6; continue; }
                case 4:
                    i2 = ((api.I0.c$a) o2).e();
                    if (i2 != i8) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i9 = i7;
                    block = 8; continue;
                case 7:
                    i9 = i8;
                case 8:
                    o2 = ((api.T0.g$B0) o0).i;
                    o10 = ((api.T0.a) o2).t();
                    o2 = ((api.T0.g$B0) o0).i;
                    o2 = ((api.T0.a) o2).n();
                    o2 = ((api.com.adguard.android.management.filtering.a$c) o2).e();
                    if (o2 == null) { block = 11; continue; }
                case 9:
                    i2 = ((api.com.adguard.android.management.filtering.a$c$f) o2).c();
                    if (i2 != i8) { block = 11; continue; }
                case 10:
                    i11 = i8;
                    block = 12; continue;
                case 11:
                    i11 = i7;
                case 12:
                    o2 = ((api.T0.g$B0) o0).i;
                    o12 = ((api.T0.a) o2).c();
                    o13 = api.T0.g$B0$a.$allocate();
                    o2 = api.y1.b$a.$allocate();
                    o7 = api.T0.g$B0$b.$allocate();
                    o8 = ((api.T0.g$B0) o0).j;
                    ((api.T0.g$B0$b) o7).$init(o8);
                    ((api.y1.b$a) o2).$init(o7);
                    ((api.T0.g$B0$a) o13).$init(o2);
                    o2 = ((api.T0.g$B0) o0).k;
                    i14 = ((api.l1.a$a) o2).f();
                    o2 = ((api.T0.g$B0) o0).k;
                    i16 = ((api.l1.a$a) o2).g();
                    o2 = ((api.T0.g$B0) o0).k;
                    o17 = ((api.l1.a$a) o2).d();
                    o2 = ((api.T0.g$B0) o0).k;
                    i18 = ((api.l1.a$a) o2).c();
                    o2 = ((api.T0.g$B0) o0).k;
                    i19 = ((api.l1.a$a) o2).b();
                    o2 = ((api.T0.g$B0) o0).k;
                    i20 = ((api.l1.a$a) o2).a();
                    o2 = ((api.T0.g$B0) o0).i;
                    o2 = ((api.T0.a) o2).q();
                    o21 = ((api.Y0.c$b) o2).a();
                    o2 = ((api.T0.g$B0) o0).k;
                    o22 = ((api.l1.a$a) o2).e();
                    o2 = ((api.T0.g$B0) o0).i;
                    o2 = ((api.T0.a) o2).q();
                    i23 = ((api.Y0.c$b) o2).c();
                    o2 = ((api.T0.g$B0) o0).i;
                    o2 = ((api.T0.a) o2).q();
                    o24 = ((api.Y0.c$b) o2).b();
                    o2 = ((api.T0.g$B0) o0).i;
                    o2 = ((api.T0.a) o2).k();
                    if (o2 == null) { block = 15; continue; }
                case 13:
                    o2 = api.I0.a.a(o2);
                case 14:
                    o25 = o2;
                    block = 16; continue;
                case 15:
                    i2 = 0;
                    o2 = null;
                    block = 14; continue;
                case 16:
                    o2 = o15;
                    i7 = i9;
                    o8 = o10;
                    i9 = i11;
                    o10 = o12;
                    o11 = o13;
                    i12 = i14;
                    i13 = i16;
                    o14 = o17;
                    o0 = o15;
                    i15 = i18;
                    i16 = i19;
                    i17 = i20;
                    o18 = o21;
                    o19 = o22;
                    i20 = i23;
                    o21 = o24;
                    o22 = o25;
                    ((api.y1.g) o2).$init(i3, o4, o5, o6, i7, o8, i9, o10, o11, i12, i13, o14, i15, i16, i17, o18, o19, i20, o21, o22);
                    o2 = api.y1.g.class;
                    o2 = api.kotlin.jvm.internal.H.b(o2);
                    ((api.m3.e) o1).a(o2, o0);
                    return;
            }
        }
    }
}

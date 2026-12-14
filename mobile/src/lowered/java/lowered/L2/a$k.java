package lowered.L2;

/** L2.a$k */
public final class a$k {
    /** LL2/a; */
    public Object e;

    /** <init>(LL2/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.L2.a$k) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.L2.a$k) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L2.a$k) self).e;
                    o0 = api.L2.a.d(o0);
                    o11 = ((api.I0.d) o0).h5();
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (o11 == null) { block = 5; continue; }
                case 1:
                    o2 = ((api.I0.c) o11).h();
                    if (o2 == null) { block = 5; continue; }
                case 2:
                    i2 = ((api.I0.c$a) o2).e();
                    if (i2 != i1) { block = 5; continue; }
                case 3:
                    o2 = ((api.L2.a$k) self).e;
                    o2 = api.L2.a.d(o2);
                    i2 = ((api.I0.d) o2).f0();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    i10 = i1;
                    block = 6; continue;
                case 5:
                    i10 = i0;
                case 6:
                    o2 = ((api.L2.a$k) self).e;
                    o2 = api.L2.a.f(o2);
                    o2 = ((api.Y0.c) o2).w3();
                    o3 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (o2 != o3) { block = 8; continue; }
                case 7:
                    i9 = i1;
                    block = 9; continue;
                case 8:
                    i9 = i0;
                case 9:
                    o2 = ((api.L2.a$k) self).e;
                    o2 = api.L2.a.e(o2);
                    i3 = 0;
                    o3 = null;
                    o2 = api.w3.f$a.a(o2, i0, i1, o3);
                    i2 = (o2 instanceof api.w3.c$c ? 1 : 0);
                    i8 = i2 ^ 1;
                    o2 = ((api.L2.a$k) self).e;
                    o2 = api.L2.a.b(o2);
                    i7 = ((api.y.c) o2).d2();
                    o2 = ((api.L2.a$k) self).e;
                    o13 = api.L2.a.a(o2);
                    o2 = ((api.L2.a$k) self).e;
                    o2 = api.L2.a.b(o2);
                    i2 = ((api.y.c) o2).C5();
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o2 = api.L2.a$e$b.a;
                    block = 12; continue;
                case 11:
                    o2 = api.L2.a$e$a.$allocate();
                    o4 = ((api.L2.a$k) self).e;
                    o4 = api.L2.a.b(o4);
                    i5 = 2;
                    o4 = api.y.c$a.a(o4, i1, i0, i5, o3);
                    ((api.L2.a$e$a) o2).$init(o4);
                case 12:
                    o4 = ((api.L2.a$k) self).e;
                    o4 = api.L2.a.b(o4);
                    o4 = ((api.y.c) o4).i2();
                    o5 = ((api.L2.a$k) self).e;
                    o5 = api.L2.a.b(o5);
                    o5 = ((api.y.c) o5).l4();
                    o6 = ((api.L2.a$k) self).e;
                    o6 = api.L2.a.d(o6);
                    o6 = ((api.I0.d) o6).h5();
                    if (o6 == null) { block = 24; continue; }
                case 13:
                    o6 = ((api.I0.c) o6).h();
                    if (o6 == null) { block = 24; continue; }
                case 14:
                    o12 = ((api.L2.a$k) self).e;
                    o12 = api.L2.a.d(o12);
                    i12 = ((api.I0.d) o12).f0();
                    if (i12 == 0) { block = 17; continue; }
                case 15:
                    o12 = ((api.I0.c$a) o6).i();
                    o14 = api.com.adguard.corelibs.network.OutboundProxyMode.SOCKS5;
                    if (o12 != o14) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o6 = o3;
                case 18:
                    if (o6 == null) { block = 24; continue; }
                case 19:
                    i3 = ((api.I0.c$a) o6).f();
                    if (i3 == 0) { block = 22; continue; }
                case 20:
                    i3 = ((api.I0.c$a) o6).l();
                    if (i3 == 0) { block = 22; continue; }
                case 21:
                    i3 = i1;
                    block = 23; continue;
                case 22:
                    i3 = i0;
                case 23:
                    i6 = i3;
                    block = 31; continue;
                case 24:
                    o6 = ((api.L2.a$k) self).e;
                    o6 = api.L2.a.c(o6);
                    o6 = ((api.n0.b) o6).u8();
                    if (o6 == null) { block = 26; continue; }
                case 25:
                    o3 = ((api.n0.d) o6).e();
                case 26:
                    if (o3 != null) { block = 28; continue; }
                case 27:
                    block = 30; continue;
                case 28:
                    o6 = api.L2.a$k$a.a;
                    i3 = ((api.java.lang.Enum) o3).ordinal();
                    i3 = ((int[]) o6)[i3];
                    if (i3 != i1) { block = 30; continue; }
                case 29:
                    i6 = i1;
                    block = 31; continue;
                case 30:
                    i6 = i0;
                case 31:
                    o3 = ((api.L2.a$k) self).e;
                    o3 = api.L2.a.b(o3);
                    o3 = ((api.y.c) o3).D7();
                    if (o3 != null) { block = 33; continue; }
                case 32:
                    i12 = i1;
                    block = 34; continue;
                case 33:
                    i12 = i0;
                case 34:
                    if (i10 != 0) { block = 39; continue; }
                case 35:
                    if (i9 != 0) { block = 39; continue; }
                case 36:
                    if (i8 != 0) { block = 39; continue; }
                case 37:
                    if (i7 == 0) { block = 39; continue; }
                case 38:
                    i0 = i1;
                case 39:
                    o0 = api.X4.b.j(i0);
                    o14 = api.L2.a$d.$allocate();
                    o1 = o14;
                    o3 = o4;
                    o4 = o5;
                    i5 = i6;
                    i6 = i12;
                    o12 = o0;
                    ((api.L2.a$d) o1).$init(o2, o3, o4, i5, i6, i7, i8, i9, i10, o11, o12);
                    ((api.C5.b) o13).e(o14);
                    o0 = ((api.L2.a$k) self).e;
                    o0 = ((api.L2.a) o0).l();
                    o1 = ((api.L2.a$k) self).e;
                    o1 = api.L2.a.a(o1);
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }
}

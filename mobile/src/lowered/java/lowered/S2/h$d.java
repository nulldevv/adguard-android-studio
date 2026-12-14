package lowered.S2;

/** S2.h$d */
public final class h$d {
    /** LS2/h; */
    public Object e;

    /** <init>(LS2/h;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.S2.h$d) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.S2.h$d) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.a.a;
                    i5 = ((api.k3.a) o0).d();
                    o0 = api.I5.c.a;
                    o0 = ((api.I5.c) o0).f();
                    o1 = api.I5.b$a.a;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    i1 = 1;
                    i6 = i0 ^ 1;
                    o0 = ((api.S2.h$d) self).e;
                    o0 = api.S2.h.b(o0);
                    o0 = ((api.Y0.c) o0).w3();
                    o2 = api.S2.h$c.$allocate();
                    o3 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
                    i4 = 0;
                    o4 = null;
                    if (o3 != o0) { block = 2; continue; }
                case 1:
                    i7 = i1;
                    block = 3; continue;
                case 2:
                    i7 = i4;
                case 3:
                    ((api.S2.h$c) o2).$init(o3, i7, i1);
                    o3 = api.S2.h$c.$allocate();
                    o7 = api.com.adguard.android.storage.RoutingMode.AutoProxy;
                    if (o7 != o0) { block = 5; continue; }
                case 4:
                    i8 = i1;
                    block = 6; continue;
                case 5:
                    i8 = i4;
                case 6:
                    ((api.S2.h$c) o3).$init(o7, i8, i6);
                    o7 = api.S2.h$c.$allocate();
                    o8 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (o8 != o0) { block = 8; continue; }
                case 7:
                    i0 = i1;
                    block = 9; continue;
                case 8:
                    i0 = i4;
                case 9:
                    if (i5 != 0) { block = 13; continue; }
                case 10:
                    if (i6 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i1 = i4;
                case 13:
                    ((api.S2.h$c) o7).$init(o8, i0, i1);
                    o0 = new api.S2.h$c[] {(api.S2.h$c) o2, (api.S2.h$c) o3, (api.S2.h$c) o7};
                    o2 = api.f7.q.p(o0);
                    o0 = ((api.java.lang.Iterable) o2).iterator();
                case 14:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 17; continue; }
                case 15:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.S2.h$c.class);
                    o3 = ((api.S2.h$c) o3).b();
                    o7 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (o3 != o7) { block = 14; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i1 = 0;
                    o1 = null;
                case 18:
                    o1 = bridge.Runtime.cast(o1, api.S2.h$c.class);
                    if (o1 == null) { block = 20; continue; }
                case 19:
                    i0 = ((api.S2.h$c) o1).a();
                    i3 = i0;
                    block = 21; continue;
                case 20:
                    i3 = i4;
                case 21:
                    o0 = ((api.S2.h$d) self).e;
                    o0 = api.S2.h.a(o0);
                    o7 = api.S2.h$b.$allocate();
                    o1 = ((api.S2.h$d) self).e;
                    o1 = api.S2.h.b(o1);
                    i4 = ((api.Y0.c) o1).y0();
                    o1 = o7;
                    ((api.S2.h$b) o1).$init(o2, i3, i4, i5, i6);
                    ((api.C5.b) o0).e(o7);
                    o0 = ((api.S2.h$d) self).e;
                    o0 = ((api.S2.h) o0).d();
                    o1 = ((api.S2.h$d) self).e;
                    o1 = api.S2.h.a(o1);
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }
}

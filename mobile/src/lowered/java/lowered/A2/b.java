package lowered.A2;

/** A2.b */
public final class b {
    /** Landroid/view/View; */
    public Object a;
    /** Ljava/util/List; */
    public Object b;
    /** Lb5/a; */
    public Object c;
    /** LA2/a; */
    public Object d;
    /** Ljava/util/ArrayList; */
    public Object e;

    /** <init>(Landroid/view/View;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "rootView";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "warnings";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.A2.b) self).a = arg1;
        ((api.A2.b) self).b = arg2;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.A2.b) self).e = arg1;
        return;
    }

    /** a(LA2/b;LA2/a;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.A2.b) arg1).d = arg2;
        return;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A2.b) self).d;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.A2.b) self).d = o0;
                    o0 = ((api.A2.b) self).c;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    ((api.b5.c) o0).c(i1);
                case 4:
                    return;
            }
        }
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A2.b) self).b;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.A2.a.class);
                    o4 = ((api.A2.a) o3).j();
                    o4 = ((api.t7.a) o4).invoke();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Boolean.class);
                    i4 = ((api.java.lang.Boolean) o4).booleanValue();
                    if (i4 == 0) { block = 1; continue; }
                case 3:
                    o3 = ((api.A2.a) o3).h();
                    if (o3 == null) { block = 1; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = o2;
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.A2.a.class);
                    i0 = 0;
                    o0 = null;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    ((api.A2.b) self).b();
                    return i0;
                case 8:
                    i3 = ((api.A2.a) o1).d();
                    i4 = 1;
                    if (i3 == 0) { block = 11; continue; }
                case 9:
                    o3 = ((api.A2.b) self).e;
                    i5 = ((api.A2.a) o1).$hashCode();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    i3 = ((api.java.util.ArrayList) o3).contains(o5);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    return i4;
                case 11:
                    o3 = ((api.A2.b) self).d;
                    i3 = api.kotlin.jvm.internal.p.b(o3, o1);
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    return i4;
                case 13:
                    o3 = api.a5.h.$allocate();
                    o5 = ((api.A2.b) self).a;
                    ((api.a5.h) o3).$init(o5);
                    o5 = ((api.A2.a) o1).h();
                    o6 = api.A2.b$a.$allocate();
                    ((api.A2.b$a) o6).$init(self, o1);
                    o3 = ((api.a5.b) o3).u(o5, o6);
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.a5.h.class);
                    o6 = ((api.A2.a) o1).e();
                    if (o6 == null) { block = 16; continue; }
                case 14:
                    o6 = ((api.A2.a) o1).g();
                    if (o6 == null) { block = 16; continue; }
                case 15:
                    o6 = ((api.A2.a) o1).e();
                    o7 = api.A2.b$b.$allocate();
                    ((api.A2.b$b) o7).$init(self, o1);
                    ((api.a5.e) o5).E(o6, o7);
                case 16:
                    o3 = bridge.Runtime.cast(o3, api.a5.j.class);
                    i5 = ((api.A2.a) o1).i();
                    i6 = 2;
                    o0 = api.a5.j$a.b(o3, i5, i0, i6, o2);
                    o0 = bridge.Runtime.cast(o0, api.a5.h.class);
                    o2 = ((api.A2.a) o1).b();
                    o0 = ((api.a5.e) o0).F(i4, o2);
                    o0 = bridge.Runtime.cast(o0, api.a5.h.class);
                    i2 = ((api.A2.a) o1).a();
                    o0 = ((api.a5.b) o0).k(i2);
                    o0 = bridge.Runtime.cast(o0, api.a5.h.class);
                    o0 = ((api.a5.b) o0).j();
                    o0 = bridge.Runtime.cast(o0, api.b5.a.class);
                    ((api.A2.b) self).c = o0;
                    ((api.A2.b) self).d = o1;
                    o0 = ((api.A2.b) self).e;
                    i2 = ((api.A2.a) o1).$hashCode();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.ArrayList) o0).add(o2);
                    o0 = ((api.A2.a) o1).c();
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    ((api.t7.a) o0).invoke();
                case 18:
                    o0 = ((api.A2.b) self).c;
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.b5.c) o0).c(i4);
                case 20:
                    return i4;
            }
        }
    }
}

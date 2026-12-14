package lowered.I7;

/** I7.d */
public final class d {
    /** LI7/d; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.I7.d.$allocate();
        ((api.I7.d) o0).$init();
        api.I7.d.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LM7/o;LM7/j;LM7/j;)Z */
    public static int a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.M7.o) arg1).W(arg2);
                    i1 = ((api.M7.o) arg1).W(arg3);
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 24; continue; }
                case 1:
                    i0 = ((api.M7.o) arg1).k0(arg2);
                    i1 = ((api.M7.o) arg1).k0(arg3);
                    if (i0 != i1) { block = 24; continue; }
                case 2:
                    o0 = ((api.M7.o) arg1).R(arg2);
                    i1 = 1;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    i0 = i1;
                    block = 5; continue;
                case 4:
                    i0 = i2;
                case 5:
                    o3 = ((api.M7.o) arg1).R(arg3);
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    i3 = i1;
                    block = 8; continue;
                case 7:
                    i3 = i2;
                case 8:
                    if (i0 != i3) { block = 24; continue; }
                case 9:
                    o0 = ((api.M7.o) arg1).f(arg2);
                    o3 = ((api.M7.o) arg1).f(arg3);
                    i0 = ((api.M7.o) arg1).z0(o0, o3);
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    block = 24; continue;
                case 11:
                    i0 = ((api.M7.r) arg1).X(arg2, arg3);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    return i1;
                case 13:
                    i0 = ((api.M7.o) arg1).W(arg2);
                    i3 = i2;
                case 14:
                    if (i3 >= i0) { block = 23; continue; }
                case 15:
                    o4 = ((api.M7.o) arg1).q(arg2, i3);
                    o5 = ((api.M7.o) arg1).q(arg3, i3);
                    i6 = ((api.M7.o) arg1).F(o4);
                    i7 = ((api.M7.o) arg1).F(o5);
                    if (i6 == i7) { block = 17; continue; }
                case 16:
                    return i2;
                case 17:
                    i6 = ((api.M7.o) arg1).F(o4);
                    if (i6 != 0) { block = 22; continue; }
                case 18:
                    o6 = ((api.M7.o) arg1).p(o4);
                    o7 = ((api.M7.o) arg1).p(o5);
                    if (o6 == o7) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o4 = ((api.M7.o) arg1).H(o4);
                    o5 = ((api.M7.o) arg1).H(o5);
                    i4 = ((api.I7.d) self).c(arg1, o4, o5);
                    if (i4 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    i3 = i3 + 1;
                    block = 14; continue;
                case 23:
                    return i1;
                case 24:
                    return i2;
            }
        }
    }

    /** b(LM7/o;LM7/i;LM7/i;)Z */
    public static int b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "a";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "b";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        iA1 = ((api.I7.d) self).c(arg1, arg2, arg3);
        return iA1;
    }

    /** c(LM7/o;LM7/i;LM7/i;)Z */
    public static int c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg2 != arg3) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.M7.o) arg1).c(arg2);
                    o2 = ((api.M7.o) arg1).c(arg3);
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    iA1 = ((api.I7.d) self).a(arg1, o1, o2);
                    return iA1;
                case 5:
                    arg2 = ((api.M7.o) arg1).h0(arg2);
                    arg3 = ((api.M7.o) arg1).h0(arg3);
                    i1 = 0;
                    o1 = null;
                    if (arg2 == null) { block = 12; continue; }
                case 6:
                    if (arg3 == null) { block = 12; continue; }
                case 7:
                    o2 = ((api.M7.o) arg1).b(arg2);
                    o3 = ((api.M7.o) arg1).b(arg3);
                    i2 = ((api.I7.d) self).a(arg1, o2, o3);
                    if (i2 == 0) { block = 10; continue; }
                case 8:
                    arg2 = ((api.M7.o) arg1).a(arg2);
                    arg3 = ((api.M7.o) arg1).a(arg3);
                    iA1 = ((api.I7.d) self).a(arg1, arg2, arg3);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i0 = i1;
                case 11:
                    return i0;
                case 12:
                    return i1;
            }
        }
    }
}

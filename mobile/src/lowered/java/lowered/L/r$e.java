package lowered.L;

/** L.r$e */
public final class r$e {
    /** Landroid/net/Uri; */
    public Object e;
    /** LL/r; */
    public Object i;

    /** <init>(Landroid/net/Uri;LL/r;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.L.r$e) self).e = arg1;
        ((api.L.r$e) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a()Lj0/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i4 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j0.b$c.$allocate();
                    o1 = "Exception is caught";
                    ((api.j0.b$c) o0).$init(o1);
                    o1 = api.L.r.x();
                    o2 = ((api.L.r$e) self).e;
                    o3 = ((api.L.r$e) self).i;
                case 1:
                    try {
                        o4 = api.L.r.x();
                        o5 = "Request \'collect the data to import\' received";
                        ((api.C3.n) o4).info(o5);
                        if (o2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = api.j0.b$f.b;
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o2 = caughtError;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o4 = api.L.r.o(o3);
                        o4 = ((api.L.f) o4).a(o2);
                        o5 = ((api.L.f$a) o4).b();
                        if (o5 != null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o2 = api.j0.b$d.$allocate();
                        o3 = ((api.L.f$a) o4).a();
                        ((api.j0.b$d) o2).$init(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o0 = o2;
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o4 = api.L.r.H(o3);
                        o6 = api.L.r.I(o3);
                        o7 = api.L.r.v(o3);
                        o7 = ((api.L.o) o7).b();
                        o4 = ((api.M.g) o4).a(o6, o2, o5, o7);
                        if (o4 == null) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        i4 = ((api.java.lang.Integer) o4).intValue();
                        o5 = api.L.r.v(o3);
                        o5 = ((api.L.o) o5).a(i4);
                        if (o5 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        o2 = api.j0.b$e.$allocate();
                        ((api.j0.b$e) o2).$init(i4);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        o2 = ((api.k0.b) o5).a(o2);
                        if (o2 != null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        o2 = api.j0.b$c.$allocate();
                        o3 = "The Cross-Dimensional ImpEx space is not loaded";
                        ((api.j0.b$c) o2).$init(o3);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        o5 = api.L.r.z(o3);
                        o5 = ((api.L.h) o5).a(o2);
                        o5 = ((api.n4.h) o5).a();
                        i6 = (o5 instanceof api.n4.k$a$e ? 1 : 0);
                        if (i6 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        o2 = api.j0.b$e.$allocate();
                        ((api.j0.b$e) o2).$init(i4);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    try {
                        i4 = (o5 instanceof api.n4.k$a$b ? 1 : 0);
                        if (i4 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 15:
                    try {
                        o2 = api.j0.b$c.$allocate();
                        o3 = "There is no Timeline in the Migration manager";
                        ((api.j0.b$c) o2).$init(o3);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 16:
                    try {
                        i4 = (o5 instanceof api.n4.k$a$d ? 1 : 0);
                        if (i4 != 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 17:
                    try {
                        i4 = (o5 instanceof api.n4.k$a$a ? 1 : 0);
                        if (i4 == 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 18:
                    try {
                        o2 = api.j0.b$c.$allocate();
                        o3 = "The migration is failed";
                        ((api.j0.b$c) o2).$init(o3);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 19:
                    try {
                        i4 = (o5 instanceof api.n4.k$a$c ? 1 : 0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 20:
                    try {
                        o4 = api.L.r.u(o3);
                        o4 = ((api.M.e) o4).a(o2);
                        o3 = api.L.r.i(o3);
                        o3 = ((api.M.a) o3).b(o4);
                        o5 = api.L.r$e$a.$allocate();
                        ((api.L.r$e$a) o5).$init();
                        o3 = api.f7.q.S0(o3, o5);
                        o5 = api.j0.b$b.$allocate();
                        o6 = api.j0.e.$allocate();
                        o3 = api.f7.q.b1(o3);
                        ((api.j0.e) o6).$init(o2, o4, o3);
                        ((api.j0.b$b) o5).$init(o6);
                        o0 = o5;
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 21:
                    try {
                        o0 = api.j0.b$a.b;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 22:
                    block = 24; continue;
                case 23:
                    o3 = "Unknown error occurred while collecting the data to import";
                    ((api.C3.n) o1).error(o3, o2);
                case 24:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L.r$e) self).a();
        return o0;
    }
}

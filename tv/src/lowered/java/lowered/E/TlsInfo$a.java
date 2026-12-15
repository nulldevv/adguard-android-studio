package lowered.E;

/** TlsInfo.kt (E.p$a) */
public final class TlsInfo$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.E.TlsInfo$a) self).$init();
        return;
    }

    /** a(Lf3/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.E.TlsInfo$a) self).b(arg1);
        return arg1;
    }

    /** b(Lf3/a;)LE/p; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i6 = 0, i7 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    o0 = "cert";
                    o0 = ((api.f3.DeserializedJsonView) view).o(o0);
                    o1 = "";
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = o1;
                case 2:
                    i2 = ((api.java.lang.CharSequence) o0).length();
                    if (i2 != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.E.TlsInfo$a) self).getCert_empty();
                case 4:
                    o3 = o0;
                    block = 9; continue;
                case 5:
                    i2 = 2;
                case 6:
                    try {
                        o0 = api.android.util.Base64.decode(o0, i2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 4; continue;
                case 8:
                    o0 = ((api.E.TlsInfo$a) self).getCert_empty();
                    block = 4; continue;
                case 9:
                    o0 = api.E.TlsInfo$p.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    o2 = "tlsVersion";
                    o2 = ((api.f3.DeserializedJsonView) view).b(o2);
                    if (o2 == null) { block = 12; continue; }
                case 10:
                    i2 = ((api.java.lang.Integer) o2).intValue();
                case 11:
                    i4 = i2;
                    block = 13; continue;
                case 12:
                    i2 = -1;
                    block = 11; continue;
                case 13:
                    o2 = "cipher";
                    o2 = ((api.f3.DeserializedJsonView) view).o(o2);
                    if (o2 != null) { block = 15; continue; }
                case 14:
                    o5 = o1;
                    block = 16; continue;
                case 15:
                    o5 = o2;
                case 16:
                    o1 = "ech";
                    o1 = ((api.f3.DeserializedJsonView) view).g(o1);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 18; continue; }
                case 17:
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    i6 = i1;
                    block = 19; continue;
                case 18:
                    i6 = i2;
                case 19:
                    o1 = "quic";
                    view = ((api.f3.DeserializedJsonView) view).g(o1);
                    if (view == null) { block = 21; continue; }
                case 20:
                    iA1 = ((api.java.lang.Boolean) view).booleanValue();
                    i7 = iA1;
                    block = 22; continue;
                case 21:
                    i7 = i2;
                case 22:
                    o2 = o0;
                    ((api.E.TlsInfo$p) o2).$init(o3, i4, o5, i6, i7);
                    return o0;
            }
        }
    }

    /** c()[B */
    public static Object getCert_empty(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.E.TlsInfo$p.a();
        return o0;
    }
}

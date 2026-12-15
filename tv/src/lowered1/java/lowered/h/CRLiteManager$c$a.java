package lowered.h;

/** CRLiteManager.kt (h.e$c$a) */
public final class CRLiteManager$c$a {
    /** Lh/e$b; */
    public Object crLiteDBUpdate;

    /** <init>(Lh/e$b;)V */
    public static void initialize(Object self, Object crLiteDBUpdate) throws Throwable {
        Object o0 = null;
        o0 = "crLiteDBUpdate";
        api.kotlin.jvm.internal.Intrinsics.f(crLiteDBUpdate, o0);
        ((api.java.lang.Object) self).$init();
        ((api.h.CRLiteManager$c$a) self).crLiteDBUpdate = crLiteDBUpdate;
        return;
    }

    /** a()Lh/e$b; */
    public static Object getCrLiteDBUpdate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h.CRLiteManager$c$a) self).crLiteDBUpdate;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.h.CRLiteManager$c$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.h.CRLiteManager$c$a.class);
                    o1 = ((api.h.CRLiteManager$c$a) self).crLiteDBUpdate;
                    other = ((api.h.CRLiteManager$c$a) other).crLiteDBUpdate;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.h.CRLiteManager$c$a) self).crLiteDBUpdate;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.h.CRLiteManager$c$a) self).crLiteDBUpdate;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Finished(crLiteDBUpdate=";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(o0);
        o0 = ")";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        return o0;
    }
}

package lowered.k7;

/** KotlinClassHeader.kt (k7.a$a$a) */
public final class KotlinClassHeader$a$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.k7.KotlinClassHeader$a$a) self).$init();
        return;
    }

    /** a(I)Lk7/a$a; */
    public static Object a(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k7.KotlinClassHeader$a.access$getEntryById$cp();
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.k7.KotlinClassHeader$a.class);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    oA1 = api.k7.KotlinClassHeader$a.UNKNOWN;
                case 2:
                    return oA1;
            }
        }
    }
}

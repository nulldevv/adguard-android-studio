package lowered.I2;

/** I2.G$g */
public final class G$g {
    public boolean a;
    /** Lcom/adguard/android/model/Card; */
    public Object b;

    /** <init>(Z)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.I2.G$g) self).a = arg1;
        return;
    }

    /** <init>(ZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = 1;
                    arg2 = arg2 & iA3;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = iA3;
                case 2:
                    arg2 = 0;
                    oA2 = null;
                    ((api.I2.G$g) self).$init(arg1, oA2);
                    return;
            }
        }
    }

    /** <init>(ZLkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, int arg1, Object arg2) throws Throwable {
        ((api.I2.G$g) self).$init(arg1);
        return;
    }

    /** a()Lcom/adguard/android/model/Card; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.G$g) self).b;
        return o0;
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.G$g) self).a;
        return i0;
    }
}

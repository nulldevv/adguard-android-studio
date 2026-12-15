package lowered.I2;

/** HomeViewModel.kt (I2.G$g) */
public final class HomeViewModel$g {
    public boolean shouldBeShown;
    /** Lcom/adguard/android/model/Card; */
    public Object card;

    /** <init>(Z)V */
    public static void initialize(Object self, int shouldBeShown) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.I2.HomeViewModel$g) self).shouldBeShown = shouldBeShown;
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
                    ((api.I2.HomeViewModel$g) self).$init(arg1, oA2);
                    return;
            }
        }
    }

    /** <init>(ZLkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, int arg1, Object arg2) throws Throwable {
        ((api.I2.HomeViewModel$g) self).$init(arg1);
        return;
    }

    /** a()Lcom/adguard/android/model/Card; */
    public static Object getCard(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.HomeViewModel$g) self).card;
        return o0;
    }

    /** b()Z */
    public static int getShouldBeShown(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.HomeViewModel$g) self).shouldBeShown;
        return i0;
    }
}

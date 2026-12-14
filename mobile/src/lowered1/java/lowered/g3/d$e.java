package lowered.g3;

/** g3.d$e */
public final class d$e {
    /** Lg3/d; */
    public Object a;

    /** <init>(Lg3/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.g3.d$e) self).a = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.activity.OnBackPressedCallback) self).$init(iA1);
        return;
    }

    /** handleOnBackPressed()V */
    public static void handleOnBackPressed(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g3.d$e) self).a;
                    o0 = api.g3.d.D(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.u6.e) o0).d();
                case 2:
                    return;
            }
        }
    }
}

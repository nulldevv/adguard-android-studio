package lowered.b2;

/** TvDialogAboutViewModel.kt (b2.f$b) */
public final class TvDialogAboutViewModel$b {
    /** Lb2/f; */
    public Object e;
    public int i;

    /** <init>(Lb2/f;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.b2.TvDialogAboutViewModel$b) self).e = arg1;
        ((api.b2.TvDialogAboutViewModel$b) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.TvDialogAboutViewModel$b) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.b2.TvDialogAboutViewModel$b) self).e;
                        o0 = api.b2.TvDialogAboutViewModel.a(o0);
                        i1 = ((api.b2.TvDialogAboutViewModel$b) self).i;
                        o0 = api.B2.StringExtensions.c(o0, i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.b2.TvDialogAboutViewModel.b();
                    o2 = "Error reading raw resource:";
                    ((api.F2.Logger) o1).error(o2, o0);
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.b2.TvDialogAboutViewModel$b) self).e;
                    o1 = ((api.b2.TvDialogAboutViewModel) o1).c();
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o0);
                    return;
            }
        }
    }
}

package lowered.f2;

/** f2.L$e */
public final class L$e {
    public String e;
    /** Lf2/L; */
    public Object i;

    /** <init>(Lf2/L;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.f2.L$e) self).i = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        ((api.f2.L$e) self).e = arg1;
        return;
    }

    /** afterTextChanged(Landroid/text/Editable;)V */
    public static void afterTextChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    block = 3; continue;
                case 2:
                    arg1 = o0;
                case 3:
                    o1 = ((api.f2.L$e) self).i;
                    o1 = api.f2.L.o0(o1);
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.f2.L$e) self).i;
                    api.f2.L.F0(o2, o1, arg1);
                case 5:
                    o1 = ((api.f2.L$e) self).i;
                    o2 = ((api.f2.l) o1).F();
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.com.adguard.android.ui.view.ConstructIEII) o2).getEditTextView();
                    block = 8; continue;
                case 7:
                    o2 = o0;
                case 8:
                    api.com.adguard.mobile.multikit.common.ui.extension.i.i(o1, o2);
                    o1 = ((api.f2.L$e) self).i;
                    o1 = api.f2.L.u0(o1);
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    o1 = ((api.J5.a) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.f2.L$g.class);
                    block = 11; continue;
                case 10:
                    o1 = o0;
                case 11:
                    if (o1 != null) { block = 13; continue; }
                case 12:
                    i1 = -1;
                    block = 14; continue;
                case 13:
                    o2 = api.f2.L$e$a.a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                case 14:
                    i2 = 1;
                    if (i1 == i2) { block = 17; continue; }
                case 15:
                    i2 = 2;
                    if (i1 == i2) { block = 17; continue; }
                case 16:
                    block = 19; continue;
                case 17:
                    o1 = ((api.f2.L$e) self).i;
                    o1 = ((api.f2.l) o1).F();
                    if (o1 == null) { block = 19; continue; }
                case 18:
                    o2 = ((api.f2.L$e) self).i;
                    ((api.f2.l) o2).L(o1);
                case 19:
                    o1 = ((api.f2.L$e) self).e;
                    if (o1 == null) { block = 21; continue; }
                case 20:
                    i1 = ((api.java.lang.CharSequence) o1).length();
                    if (i1 != 0) { block = 24; continue; }
                case 21:
                    if (arg1 == null) { block = 25; continue; }
                case 22:
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    ((api.f2.L$e) self).e = arg1;
                    o0 = ((api.f2.L$e) self).i;
                    ((api.f2.L) o0).x1(arg1);
                    block = 26; continue;
                case 25:
                    ((api.f2.L$e) self).e = o0;
                    arg1 = ((api.f2.L$e) self).i;
                    arg1 = ((api.f2.l) arg1).I();
                    o0 = ((api.f2.L$e) self).i;
                    o0 = ((api.f2.L) o0).b1();
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).S(o0);
                case 26:
                    return;
            }
        }
    }

    /** beforeTextChanged(Ljava/lang/CharSequence;III)V */
    public static void beforeTextChanged(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        return;
    }

    /** onTextChanged(Ljava/lang/CharSequence;III)V */
    public static void onTextChanged(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        return;
    }
}

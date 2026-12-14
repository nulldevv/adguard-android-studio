package lowered.com.adguard.android.ui.fragment.preferences;

/** com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c */
public final class AboutLicenseFragment$c {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public String e;

    /** <init>(ZZZZLjava/lang/String;)V */
    public static void initialize(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c) self).a = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c) self).b = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c) self).c = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c) self).d = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c) self).e = arg5;
        return;
    }

    /** <init>(ZZZZLjava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, iA5 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg6 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    i2 = i0;
                    block = 3; continue;
                case 2:
                    i2 = arg1;
                case 3:
                    arg1 = arg6 & 2;
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    i3 = i0;
                    block = 6; continue;
                case 5:
                    i3 = arg2;
                case 6:
                    arg1 = arg6 & 4;
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    i4 = i0;
                    block = 9; continue;
                case 8:
                    i4 = arg3;
                case 9:
                    arg1 = arg6 & 8;
                    if (arg1 == 0) { block = 11; continue; }
                case 10:
                    i5 = i0;
                    block = 12; continue;
                case 11:
                    i5 = arg4;
                case 12:
                    arg1 = arg6 & 16;
                    if (arg1 == 0) { block = 14; continue; }
                case 13:
                    iA5 = 0;
                    arg5 = null;
                case 14:
                    o6 = arg5;
                    i7 = 0;
                    o7 = null;
                    o1 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c) o1).$init(i2, i3, i4, i5, o6, o7);
                    return;
            }
        }
    }

    /** <init>(ZZZZLjava/lang/String;Lkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c) self).$init(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c) self).e;
        return o0;
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c) self).b;
        return i0;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c) self).c;
        return i0;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c) self).a;
        return i0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c) self).d;
        return i0;
    }
}

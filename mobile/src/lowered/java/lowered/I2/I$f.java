package lowered.I2;

/** I2.I$f */
public final class I$f {
    /** LI2/I; */
    public Object e;

    /** <init>(LI2/I;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.I$f) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.I$f) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.I$f) self).e;
                    o0 = api.I2.I.e(o0);
                    o0 = ((api.J.i) o0).B4();
                    i2 = ((api.J.l) o0).d();
                    i3 = ((api.J.l) o0).a();
                    o0 = ((api.I2.I$f) self).e;
                    o0 = ((api.I2.I) o0).l();
                    o9 = api.I2.I$c.$allocate();
                    o1 = ((api.I2.I$f) self).e;
                    o1 = api.I2.I.d(o1);
                    o1 = ((api.w.a) o1).b();
                    o4 = api.I2.I$f$a.a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o4)[i1];
                    switch (i1) {
                        case 1: block = 7; continue;
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 5; continue;
                        case 6: block = 5; continue;
                        case 7: block = 4; continue;
                        case 8: block = 2; continue;
                        case 9: block = 2; continue;
                        case 10: block = 2; continue;
                        case 11: block = 2; continue;
                        case 12: block = 2; continue;
                    }
                case 1:
                    o0 = api.e7.l.$allocate();
                    ((api.e7.l) o0).$init();
                    throw (Throwable) o0;
                case 2:
                    o1 = ((api.I2.I$f) self).e;
                    o1 = api.I2.I.g(o1);
                case 3:
                    o5 = o1;
                    block = 8; continue;
                case 4:
                    o1 = ((api.I2.I$f) self).e;
                    o1 = api.I2.I.i(o1);
                    block = 3; continue;
                case 5:
                    o1 = ((api.I2.I$f) self).e;
                    o1 = api.I2.I.f(o1);
                    block = 3; continue;
                case 6:
                    o1 = ((api.I2.I$f) self).e;
                    o1 = api.I2.I.h(o1);
                    block = 3; continue;
                case 7:
                    o1 = ((api.I2.I$f) self).e;
                    o1 = api.I2.I.j(o1);
                    block = 3; continue;
                case 8:
                    o1 = ((api.I2.I$f) self).e;
                    o6 = api.I2.I.d(o1);
                    o6 = ((api.w.a) o6).b();
                    o7 = ((api.I2.I$f) self).e;
                    o7 = api.I2.I.d(o7);
                    o7 = ((api.w.a) o7).a();
                    o6 = api.e7.t.a(o6, o7);
                    o6 = api.I2.I.k(o1, o6);
                    o1 = ((api.I2.I$f) self).e;
                    o1 = api.I2.I.d(o1);
                    o1 = ((api.w.a) o1).b();
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o4)[i1];
                    switch (i1) {
                        case 1: block = 12; continue;
                        case 2: block = 12; continue;
                        case 3: block = 10; continue;
                        case 4: block = 10; continue;
                        case 5: block = 10; continue;
                        case 6: block = 10; continue;
                        case 7: block = 10; continue;
                        case 8: block = 10; continue;
                        case 9: block = 10; continue;
                        case 10: block = 10; continue;
                        case 11: block = 10; continue;
                        case 12: block = 10; continue;
                    }
                case 9:
                    o0 = api.e7.l.$allocate();
                    ((api.e7.l) o0).$init();
                    throw (Throwable) o0;
                case 10:
                    o1 = api.I2.I$e.Settings;
                case 11:
                    o7 = o1;
                    block = 13; continue;
                case 12:
                    o1 = api.I2.I$e.SecuritySettings;
                    block = 11; continue;
                case 13:
                    o1 = ((api.I2.I$f) self).e;
                    i8 = api.I2.I.c(o1);
                    o10 = "ca_certificate";
                    o1 = o9;
                    o4 = o5;
                    o5 = o6;
                    o6 = o7;
                    i7 = i8;
                    o8 = o10;
                    ((api.I2.I$c) o1).$init(i2, i3, o4, o5, o6, i7, o8);
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o9);
                    return;
            }
        }
    }
}

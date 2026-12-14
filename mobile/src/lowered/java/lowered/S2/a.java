package lowered.S2;

/** S2.a */
public final class a {
    /** LJ/i; */
    public Object a;
    /** Lg5/l; */
    public Object b;
    /** LC5/b; */
    public Object c;
    /** Lm3/L; */
    public Object d;

    /** <init>(LJ/i;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.S2.a) self).a = arg1;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.S2.a) self).b = arg1;
        arg1 = api.C5.b.$allocate();
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.C5.b) arg1).$init(o0, i1, o0);
        ((api.S2.a) self).c = arg1;
        arg1 = "https-exclusions";
        arg1 = ((api.m3.N) arg2).b(arg1);
        ((api.S2.a) self).d = arg1;
        return;
    }

    /** a(LS2/a;Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.S2.a) arg1).m(arg2);
        return;
    }

    /** b(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "mode";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.S2.a) self).d;
        o1 = api.S2.a$d.$allocate();
        ((api.S2.a$d) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** c(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;I)V */
    public static void c(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "mode";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.S2.a) self).d;
        o1 = api.S2.a$e.$allocate();
        ((api.S2.a$e) o1).$init(self, arg1, arg2, arg3);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** d(Ljava/lang/String;)Z */
    public static int d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "domain";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                    i2 = i1;
                case 1:
                    i3 = ((api.java.lang.CharSequence) arg1).length();
                    i4 = 36;
                    if (i1 >= i3) { block = 5; continue; }
                case 2:
                    i3 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    if (i3 != i4) { block = 4; continue; }
                case 3:
                    i2 = i2 + 1;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    i1 = 1;
                    if (i2 <= i1) { block = 7; continue; }
                case 6:
                    block = 16; continue;
                case 7:
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    o0 = api.android.util.Patterns.DOMAIN_NAME;
                    arg1 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
                    i0 = ((api.java.util.regex.Matcher) arg1).matches();
                    block = 16; continue;
                case 9:
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    o5 = api.N8.o.X0(arg1, i4, o2, i3, o2);
                    arg1 = api.N8.o.P0(arg1, i4, o2, i3, o2);
                    o4 = api.android.util.Patterns.DOMAIN_NAME;
                    o4 = ((api.java.util.regex.Pattern) o4).matcher(o5);
                    i4 = ((api.java.util.regex.Matcher) o4).matches();
                    o5 = "app=";
                    i5 = api.N8.o.K(arg1, o5, i0, i3, o2);
                    if (i5 == 0) { block = 12; continue; }
                case 10:
                    i5 = 44;
                    iA1 = api.N8.o.O(arg1, i5, i0, i3, o2);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    iA1 = i1;
                    block = 13; continue;
                case 12:
                    iA1 = i0;
                case 13:
                    if (i4 == 0) { block = 16; continue; }
                case 14:
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    i0 = i1;
                case 16:
                    return i0;
            }
        }
    }

    /** e(Lcom/adguard/android/management/https/HttpsFilteringMode;)LS2/a$a; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.a) self).a;
                    o0 = ((api.J.i) o0).B4();
                    i5 = ((api.J.l) o0).f();
                    i6 = ((api.J.l) o0).d();
                    o0 = api.S2.a$c.a;
                    i1 = ((api.java.lang.Enum) arg1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == i2) { block = 7; continue; }
                case 1:
                    i3 = 2;
                    if (i0 != i3) { block = 6; continue; }
                case 2:
                    o0 = api.com.adguard.android.management.https.HttpsFilteringMode.OnlyDomainsFromList;
                    o3 = ((api.S2.a) self).a;
                    o3 = ((api.J.i) o3).a8();
                    o3 = ((api.S2.a) self).i(o3, arg1);
                    if (i5 == 0) { block = 5; continue; }
                case 3:
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    i1 = i2;
                case 5:
                    o7 = api.X4.b.j(i1);
                    arg1 = api.S2.a$a.$allocate();
                    i8 = 4;
                    i9 = 0;
                    o9 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    o2 = o0;
                    ((api.S2.a$a) o1).$init(o2, o3, o4, i5, i6, o7, i8, o9);
                    block = 11; continue;
                case 6:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 7:
                    o0 = api.com.adguard.android.management.https.HttpsFilteringMode.AllExceptDomainsFromList;
                    o3 = ((api.S2.a) self).a;
                    o3 = ((api.J.i) o3).eb();
                    o4 = ((api.S2.a) self).a;
                    o4 = ((api.J.i) o4).w2();
                    o4 = api.f7.q.d1(o4);
                    o3 = api.f7.q.D0(o3, o4);
                    o3 = ((api.S2.a) self).i(o3, arg1);
                    o4 = ((api.S2.a) self).a;
                    o4 = ((api.J.i) o4).E();
                    o4 = ((api.S2.a) self).i(o4, arg1);
                    if (i5 == 0) { block = 10; continue; }
                case 8:
                    if (i6 == 0) { block = 10; continue; }
                case 9:
                    i1 = i2;
                case 10:
                    o7 = api.X4.b.j(i1);
                    arg1 = api.S2.a$a.$allocate();
                    o1 = arg1;
                    o2 = o0;
                    ((api.S2.a$a) o1).$init(o2, o3, o4, i5, i6, o7);
                case 11:
                    return arg1;
            }
        }
    }

    /** f(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Ljava/lang/String;Z)V */
    public static void f(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i6 = 0;
        o0 = "mode";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "oldRule";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "newRule";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = ((api.S2.a) self).d;
        o7 = api.S2.a$f.$allocate();
        o1 = o7;
        o2 = self;
        o3 = arg1;
        o4 = arg2;
        o5 = arg3;
        i6 = arg4;
        ((api.S2.a$f) o1).$init(o2, o3, o4, o5, i6);
        ((api.m3.P) o0).d(o7);
        return;
    }

    /** g()Lg5/l; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.a) self).b;
        return o0;
    }

    /** h()LJ/i; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.a) self).a;
        return o0;
    }

    /** i(Ljava/util/List;Lcom/adguard/android/management/https/HttpsFilteringMode;)Ljava/util/List; */
    public static Object i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = api.S2.a$b.$allocate();
                    o3 = ((api.S2.a) self).a;
                    i3 = ((api.J.i) o3).H4(arg2, o1);
                    o4 = ((api.S2.a) self).a;
                    i4 = ((api.J.i) o4).Ua(arg2, o1);
                    i4 = i4 ^ 1;
                    ((api.S2.a$b) o2).$init(o1, i3, i4);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** j(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z */
    public static int j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "mode";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.S2.a) self).d;
        o1 = api.S2.a$g.$allocate();
        ((api.S2.a$g) o1).$init(self, arg1, arg2);
        arg1 = api.m3.Q.a(o0, o1);
        arg1 = ((api.m3.s) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** k(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z */
    public static int k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "mode";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.S2.a) self).d;
        o1 = api.S2.a$h.$allocate();
        ((api.S2.a$h) o1).$init(self, arg1, arg2);
        arg1 = api.m3.Q.a(o0, o1);
        arg1 = ((api.m3.s) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** l(Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "mode";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.S2.a) self).d;
        o1 = api.S2.a$i.$allocate();
        ((api.S2.a$i) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** m(Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.a) self).c;
        arg1 = ((api.S2.a) self).e(arg1);
        ((api.C5.b) o0).e(arg1);
        arg1 = ((api.S2.a) self).b;
        o0 = ((api.S2.a) self).c;
        ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
        return;
    }

    /** n(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)I */
    public static int n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "mode";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.S2.a) self).d;
        o1 = api.S2.a$j.$allocate();
        ((api.S2.a$j) o1).$init(self, arg1, arg2);
        arg1 = api.m3.Q.a(o0, o1);
        arg1 = ((api.m3.s) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) arg1).intValue();
        return iA1;
    }

    /** o(Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "mode";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.S2.a) self).d;
        o1 = api.S2.a$k.$allocate();
        ((api.S2.a$k) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** p(ZLcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void p(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "mode";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.S2.a) self).d;
        o1 = api.S2.a$l.$allocate();
        ((api.S2.a$l) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** q(Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "httpsFilteringMode";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.S2.a) self).d;
        o1 = api.S2.a$m.$allocate();
        ((api.S2.a$m) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** r(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V */
    public static void r(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "mode";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.S2.a) self).d;
        o1 = api.S2.a$n.$allocate();
        ((api.S2.a$n) o1).$init(self, arg1, arg2, arg3);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** s(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V */
    public static void s(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "mode";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.S2.a) self).d;
        o1 = api.S2.a$o.$allocate();
        ((api.S2.a$o) o1).$init(self, arg1, arg2, arg3);
        ((api.m3.P) o0).d(o1);
        return;
    }
}

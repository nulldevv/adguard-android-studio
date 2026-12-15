package lowered.S2;

/** HttpsExclusionsViewModel.kt (S2.a$a) */
public final class HttpsExclusionsViewModel$a {
    /** Lcom/adguard/android/management/https/HttpsFilteringMode; */
    public Object exclusionsMode;
    /** Ljava/util/List; */
    public Object rulesList;
    /** Ljava/util/List; */
    public Object customRulesList;
    public boolean httpsFilteringEnabled;
    public boolean httpsCertificateInstalled;
    /** LX4/a; */
    public Object colorStrategy;

    /** <init>(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/util/List;Ljava/util/List;ZZLX4/a;)V */
    public static void initialize(Object self, Object exclusionsMode, Object rulesList, Object customRulesList, int httpsFilteringEnabled, int httpsCertificateInstalled, Object colorStrategy) throws Throwable {
        Object o0 = null;
        o0 = "exclusionsMode";
        api.kotlin.jvm.internal.Intrinsics.g(exclusionsMode, o0);
        o0 = "rulesList";
        api.kotlin.jvm.internal.Intrinsics.g(rulesList, o0);
        o0 = "customRulesList";
        api.kotlin.jvm.internal.Intrinsics.g(customRulesList, o0);
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(colorStrategy, o0);
        ((api.java.lang.Object) self).$init();
        ((api.S2.HttpsExclusionsViewModel$a) self).exclusionsMode = exclusionsMode;
        ((api.S2.HttpsExclusionsViewModel$a) self).rulesList = rulesList;
        ((api.S2.HttpsExclusionsViewModel$a) self).customRulesList = customRulesList;
        ((api.S2.HttpsExclusionsViewModel$a) self).httpsFilteringEnabled = httpsFilteringEnabled;
        ((api.S2.HttpsExclusionsViewModel$a) self).httpsCertificateInstalled = httpsCertificateInstalled;
        ((api.S2.HttpsExclusionsViewModel$a) self).colorStrategy = colorStrategy;
        return;
    }

    /** <init>(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/util/List;Ljava/util/List;ZZLX4/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg7 = arg7 & 4;
                    if (arg7 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.f7.q.m();
                case 2:
                    o3 = arg3;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    i4 = arg4;
                    i5 = arg5;
                    o6 = arg6;
                    ((api.S2.HttpsExclusionsViewModel$a) o0).$init(o1, o2, o3, i4, i5, o6);
                    return;
            }
        }
    }

    /** a()LX4/a; */
    public static Object getColorStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.HttpsExclusionsViewModel$a) self).colorStrategy;
        return o0;
    }

    /** b()Ljava/util/List; */
    public static Object getCustomRulesList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.HttpsExclusionsViewModel$a) self).customRulesList;
        return o0;
    }

    /** c()Lcom/adguard/android/management/https/HttpsFilteringMode; */
    public static Object getExclusionsMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.HttpsExclusionsViewModel$a) self).exclusionsMode;
        return o0;
    }

    /** d()Z */
    public static int getHttpsCertificateInstalled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S2.HttpsExclusionsViewModel$a) self).httpsCertificateInstalled;
        return i0;
    }

    /** e()Z */
    public static int getHttpsFilteringEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S2.HttpsExclusionsViewModel$a) self).httpsFilteringEnabled;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.S2.HttpsExclusionsViewModel$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.S2.HttpsExclusionsViewModel$a.class);
                    o1 = ((api.S2.HttpsExclusionsViewModel$a) self).exclusionsMode;
                    o3 = ((api.S2.HttpsExclusionsViewModel$a) other).exclusionsMode;
                    if (o1 == o3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.S2.HttpsExclusionsViewModel$a) self).rulesList;
                    o3 = ((api.S2.HttpsExclusionsViewModel$a) other).rulesList;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.S2.HttpsExclusionsViewModel$a) self).customRulesList;
                    o3 = ((api.S2.HttpsExclusionsViewModel$a) other).customRulesList;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.S2.HttpsExclusionsViewModel$a) self).httpsFilteringEnabled;
                    i3 = ((api.S2.HttpsExclusionsViewModel$a) other).httpsFilteringEnabled;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i1 = ((api.S2.HttpsExclusionsViewModel$a) self).httpsCertificateInstalled;
                    i3 = ((api.S2.HttpsExclusionsViewModel$a) other).httpsCertificateInstalled;
                    if (i1 == i3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.S2.HttpsExclusionsViewModel$a) self).colorStrategy;
                    other = ((api.S2.HttpsExclusionsViewModel$a) other).colorStrategy;
                    if (o1 == other) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    return i0;
            }
        }
    }

    /** f()Ljava/util/List; */
    public static Object getRulesList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.HttpsExclusionsViewModel$a) self).rulesList;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.S2.HttpsExclusionsViewModel$a) self).exclusionsMode;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.S2.HttpsExclusionsViewModel$a) self).rulesList;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.S2.HttpsExclusionsViewModel$a) self).customRulesList;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.S2.HttpsExclusionsViewModel$a) self).httpsFilteringEnabled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.S2.HttpsExclusionsViewModel$a) self).httpsCertificateInstalled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.S2.HttpsExclusionsViewModel$a) self).colorStrategy;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0;
        o0 = ((api.S2.HttpsExclusionsViewModel$a) self).exclusionsMode;
        o1 = ((api.S2.HttpsExclusionsViewModel$a) self).rulesList;
        o2 = ((api.S2.HttpsExclusionsViewModel$a) self).customRulesList;
        i3 = ((api.S2.HttpsExclusionsViewModel$a) self).httpsFilteringEnabled;
        i4 = ((api.S2.HttpsExclusionsViewModel$a) self).httpsCertificateInstalled;
        o5 = ((api.S2.HttpsExclusionsViewModel$a) self).colorStrategy;
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        o7 = "Configuration(exclusionsMode=";
        ((api.java.lang.StringBuilder) o6).append(o7);
        ((api.java.lang.StringBuilder) o6).append$2(o0);
        o0 = ", rulesList=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o1);
        o0 = ", customRulesList=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o2);
        o0 = ", httpsFilteringEnabled=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(i3);
        o0 = ", httpsCertificateInstalled=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(i4);
        o0 = ", colorStrategy=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o5);
        o0 = ")";
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ((api.java.lang.StringBuilder) o6).$toString();
        return o0;
    }
}

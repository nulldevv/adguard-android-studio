package lowered.com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.StatisticsFragment$t) */
public final class StatisticsFragment$t {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t; */
    public static Object[] $VALUES;
    /** Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t; */
    public static Object DataUsage;
    /** Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t; */
    public static Object Dns;
    /** Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t; */
    public static Object Requests;
    public int textId;

    /** $values()[Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t.Requests;
        o1 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t.DataUsage;
        o2 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t.Dns;
        o0 = new api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t[] {(api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t) o0, (api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t) o1, (api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t) o2};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t.$allocate();
        i1 = 0;
        o1 = null;
        i2 = api.e.l.dB;
        o3 = "Requests";
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t) o0).$init(o3, i1, i2);
        api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t.Requests = o0;
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t.$allocate();
        i1 = 1;
        i2 = api.e.l.bB;
        o3 = "DataUsage";
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t) o0).$init(o3, i1, i2);
        api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t.DataUsage = o0;
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t.$allocate();
        i1 = 2;
        i2 = api.e.l.cB;
        o3 = "Dns";
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t) o0).$init(o3, i1, i2);
        api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t.Dns = o0;
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t.$values();
        api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t) self).textId = arg3;
        return;
    }

    /** getEntries()Lm7/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t.class);
        return arg1;
    }

    /** values()[Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t[].class);
        return o0;
    }

    /** getTextId()I */
    public static int getTextId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$t) self).textId;
        return i0;
    }
}

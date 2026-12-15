package lowered.com.adguard.android.storage;

/** FilteringQuality.kt (com.adguard.android.storage.FilteringQuality) */
public final class FilteringQuality {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [Lcom/adguard/android/storage/FilteringQuality; */
    public static Object[] $VALUES;
    /** Lcom/adguard/android/storage/FilteringQuality$Companion; */
    public static Object Companion;
    /** Lcom/adguard/android/storage/FilteringQuality; */
    public static Object Full;
    /** Lcom/adguard/android/storage/FilteringQuality; */
    public static Object Simple;
    public int code;

    /** $values()[Lcom/adguard/android/storage/FilteringQuality; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.storage.FilteringQuality.Simple;
        o1 = api.com.adguard.android.storage.FilteringQuality.Full;
        o0 = new api.com.adguard.android.storage.FilteringQuality[] {(api.com.adguard.android.storage.FilteringQuality) o0, (api.com.adguard.android.storage.FilteringQuality) o1};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.com.adguard.android.storage.FilteringQuality.$allocate();
        o1 = "Simple";
        i2 = 0;
        o2 = null;
        ((api.com.adguard.android.storage.FilteringQuality) o0).$init(o1, i2, i2);
        api.com.adguard.android.storage.FilteringQuality.Simple = o0;
        o0 = api.com.adguard.android.storage.FilteringQuality.$allocate();
        i1 = 1;
        i2 = 2;
        o3 = "Full";
        ((api.com.adguard.android.storage.FilteringQuality) o0).$init(o3, i1, i2);
        api.com.adguard.android.storage.FilteringQuality.Full = o0;
        o0 = api.com.adguard.android.storage.FilteringQuality.$values();
        api.com.adguard.android.storage.FilteringQuality.$VALUES = o0;
        o0 = api.u6.EnumEntries$b.a(o0);
        api.com.adguard.android.storage.FilteringQuality.$ENTRIES = o0;
        o0 = api.com.adguard.android.storage.FilteringQuality$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.storage.FilteringQuality$Companion) o0).$init(o1);
        api.com.adguard.android.storage.FilteringQuality.Companion = o0;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.adguard.android.storage.FilteringQuality) self).code = arg3;
        return;
    }

    /** getEntries()Lu6/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.storage.FilteringQuality.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lcom/adguard/android/storage/FilteringQuality; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.storage.FilteringQuality.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.storage.FilteringQuality.class);
        return arg1;
    }

    /** values()[Lcom/adguard/android/storage/FilteringQuality; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.storage.FilteringQuality.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.FilteringQuality[].class);
        return o0;
    }

    /** getCode()I */
    public static int getCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.storage.FilteringQuality) self).code;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.storage.FilteringQuality$a.a;
                    i1 = ((api.java.lang.Enum) self).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    o0 = "High-quality";
                    block = 5; continue;
                case 3:
                    o0 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 4:
                    o0 = "Simplified";
                case 5:
                    return o0;
            }
        }
    }
}

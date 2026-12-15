package lowered.V0;

/** WebmasterIdSupporter.kt (V0.a$b) */
public final class WebmasterIdSupporter$b {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [LV0/a$b; */
    public static Object[] $VALUES;
    /** LV0/a$b$a; */
    public static Object Companion;
    /** LV0/a$b; */
    public static Object HuaweiAppGallery;
    public boolean adGuardVpnPromotionAllowed;
    public boolean cryptoPaymentAllowed;
    /** Ljava/util/Set; */
    public Object webmasterIds;

    /** $values()[LV0/a$b; */
    public static Object $values() throws Throwable {
        Object o0 = null;
        o0 = api.V0.WebmasterIdSupporter$b.HuaweiAppGallery;
        o0 = new api.V0.WebmasterIdSupporter$b[] {(api.V0.WebmasterIdSupporter$b) o0};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        o6 = api.V0.WebmasterIdSupporter$b.$allocate();
        o0 = "29687";
        o3 = api.n6.V.c(o0);
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o1 = "HuaweiAppGallery";
        i2 = 0;
        o2 = null;
        o0 = o6;
        ((api.V0.WebmasterIdSupporter$b) o0).$init(o1, i2, o3, i4, i5);
        api.V0.WebmasterIdSupporter$b.HuaweiAppGallery = o6;
        o0 = api.V0.WebmasterIdSupporter$b.$values();
        api.V0.WebmasterIdSupporter$b.$VALUES = o0;
        o0 = api.u6.EnumEntries$b.a(o0);
        api.V0.WebmasterIdSupporter$b.$ENTRIES = o0;
        o0 = api.V0.WebmasterIdSupporter$b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.V0.WebmasterIdSupporter$b$a) o0).$init(o1);
        api.V0.WebmasterIdSupporter$b.Companion = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/util/Set;ZZ)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.V0.WebmasterIdSupporter$b) self).webmasterIds = arg3;
        ((api.V0.WebmasterIdSupporter$b) self).adGuardVpnPromotionAllowed = arg4;
        ((api.V0.WebmasterIdSupporter$b) self).cryptoPaymentAllowed = arg5;
        return;
    }

    /** getEntries()Lu6/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.V0.WebmasterIdSupporter$b.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)LV0/a$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.V0.WebmasterIdSupporter$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.V0.WebmasterIdSupporter$b.class);
        return arg1;
    }

    /** values()[LV0/a$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.V0.WebmasterIdSupporter$b.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.V0.WebmasterIdSupporter$b[].class);
        return o0;
    }

    /** getAdGuardVpnPromotionAllowed()Z */
    public static int getAdGuardVpnPromotionAllowed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.V0.WebmasterIdSupporter$b) self).adGuardVpnPromotionAllowed;
        return i0;
    }

    /** getCryptoPaymentAllowed()Z */
    public static int getCryptoPaymentAllowed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.V0.WebmasterIdSupporter$b) self).cryptoPaymentAllowed;
        return i0;
    }

    /** getWebmasterIds()Ljava/util/Set; */
    public static Object getWebmasterIds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V0.WebmasterIdSupporter$b) self).webmasterIds;
        return o0;
    }
}

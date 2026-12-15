package lowered.o2;

/** SettingsScreen.kt (o2.J0) */
public final class SettingsScreen {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [Lo2/J0; */
    public static Object[] $VALUES;
    /** Lo2/J0; */
    public static Object AboutApp;
    /** Lo2/J0; */
    public static Object Advanced;
    /** Lo2/J0; */
    public static Object Automation;
    /** Lo2/J0; */
    public static Object Extensions;
    /** Lo2/J0; */
    public static Object Filtering;
    /** Lo2/J0; */
    public static Object Filters;
    /** Lo2/J0; */
    public static Object General;
    /** Lo2/J0; */
    public static Object HttpsFilteredWebsites;
    /** Lo2/J0; */
    public static Object HttpsFiltering;
    /** Lo2/J0; */
    public static Object LowLevel;
    /** Lo2/J0; */
    public static Object Network;
    /** Lo2/J0; */
    public static Object Proxy;
    /** Lo2/J0; */
    public static Object Root;
    /** Lo2/J0; */
    public static Object Support;
    /** Lo2/J0; */
    public static Object Updates;
    /** Lkotlin/reflect/KClass; */
    public Object catalogClass;

    /** $values()[Lo2/J0; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        o0 = api.o2.SettingsScreen.Root;
        o1 = api.o2.SettingsScreen.General;
        o2 = api.o2.SettingsScreen.Updates;
        o3 = api.o2.SettingsScreen.Advanced;
        o4 = api.o2.SettingsScreen.Automation;
        o5 = api.o2.SettingsScreen.LowLevel;
        o6 = api.o2.SettingsScreen.Filtering;
        o7 = api.o2.SettingsScreen.Filters;
        o8 = api.o2.SettingsScreen.Extensions;
        o9 = api.o2.SettingsScreen.Network;
        o10 = api.o2.SettingsScreen.HttpsFiltering;
        o11 = api.o2.SettingsScreen.HttpsFilteredWebsites;
        o12 = api.o2.SettingsScreen.Proxy;
        o13 = api.o2.SettingsScreen.Support;
        o14 = api.o2.SettingsScreen.AboutApp;
        o0 = new api.o2.SettingsScreen[] {(api.o2.SettingsScreen) o0, (api.o2.SettingsScreen) o1, (api.o2.SettingsScreen) o2, (api.o2.SettingsScreen) o3, (api.o2.SettingsScreen) o4, (api.o2.SettingsScreen) o5, (api.o2.SettingsScreen) o6, (api.o2.SettingsScreen) o7, (api.o2.SettingsScreen) o8, (api.o2.SettingsScreen) o9, (api.o2.SettingsScreen) o10, (api.o2.SettingsScreen) o11, (api.o2.SettingsScreen) o12, (api.o2.SettingsScreen) o13, (api.o2.SettingsScreen) o14};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        o0 = api.o2.SettingsScreen.$allocate();
        o1 = api.o2.PreferencesCatalog.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "Root";
        i3 = 0;
        o3 = null;
        ((api.o2.SettingsScreen) o0).$init(o2, i3, o1);
        api.o2.SettingsScreen.Root = o0;
        o0 = api.o2.SettingsScreen.$allocate();
        o1 = api.o2.GeneralSettingsCatalog.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "General";
        i3 = 1;
        ((api.o2.SettingsScreen) o0).$init(o2, i3, o1);
        api.o2.SettingsScreen.General = o0;
        o0 = api.o2.SettingsScreen.$allocate();
        o1 = api.o2.UpdatesSettingsCatalog$O0.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "Updates";
        i3 = 2;
        ((api.o2.SettingsScreen) o0).$init(o2, i3, o1);
        api.o2.SettingsScreen.Updates = o0;
        o0 = api.o2.SettingsScreen.$allocate();
        o1 = api.o2.AdvancedSettingsCatalog.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "Advanced";
        i3 = 3;
        ((api.o2.SettingsScreen) o0).$init(o2, i3, o1);
        api.o2.SettingsScreen.Advanced = o0;
        o0 = api.o2.SettingsScreen.$allocate();
        o1 = api.o2.AutomationSettingsCatalog.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "Automation";
        i3 = 4;
        ((api.o2.SettingsScreen) o0).$init(o2, i3, o1);
        api.o2.SettingsScreen.Automation = o0;
        o0 = api.o2.SettingsScreen.$allocate();
        o1 = api.o2.a0.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "LowLevel";
        i3 = 5;
        ((api.o2.SettingsScreen) o0).$init(o2, i3, o1);
        api.o2.SettingsScreen.LowLevel = o0;
        o0 = api.o2.SettingsScreen.$allocate();
        o1 = api.o2.FilteringSettingsCatalog.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "Filtering";
        i3 = 6;
        ((api.o2.SettingsScreen) o0).$init(o2, i3, o1);
        api.o2.SettingsScreen.Filtering = o0;
        o0 = api.o2.SettingsScreen.$allocate();
        o1 = api.o2.FiltersCatalog.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "Filters";
        i3 = 7;
        ((api.o2.SettingsScreen) o0).$init(o2, i3, o1);
        api.o2.SettingsScreen.Filters = o0;
        o0 = api.o2.SettingsScreen.$allocate();
        o1 = api.o2.ExtensionsCatalog.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "Extensions";
        i3 = 8;
        ((api.o2.SettingsScreen) o0).$init(o2, i3, o1);
        api.o2.SettingsScreen.Extensions = o0;
        o0 = api.o2.SettingsScreen.$allocate();
        o1 = api.o2.NetworkSettingsCatalog.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "Network";
        i3 = 9;
        ((api.o2.SettingsScreen) o0).$init(o2, i3, o1);
        api.o2.SettingsScreen.Network = o0;
        o0 = api.o2.SettingsScreen.$allocate();
        o1 = api.o2.HttpsFilteringSettingsCatalog$L.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "HttpsFiltering";
        i3 = 10;
        ((api.o2.SettingsScreen) o0).$init(o2, i3, o1);
        api.o2.SettingsScreen.HttpsFiltering = o0;
        o0 = api.o2.SettingsScreen.$allocate();
        o1 = api.o2.HttpsFilteredWebsitesCatalog.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "HttpsFilteredWebsites";
        i3 = 11;
        ((api.o2.SettingsScreen) o0).$init(o2, i3, o1);
        api.o2.SettingsScreen.HttpsFilteredWebsites = o0;
        o0 = api.o2.SettingsScreen.$allocate();
        o1 = api.o2.ProxySettingsCatalog.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "Proxy";
        i3 = 12;
        ((api.o2.SettingsScreen) o0).$init(o2, i3, o1);
        api.o2.SettingsScreen.Proxy = o0;
        o0 = api.o2.SettingsScreen.$allocate();
        o1 = api.o2.SupportSettingsCatalog.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "Support";
        i3 = 13;
        ((api.o2.SettingsScreen) o0).$init(o2, i3, o1);
        api.o2.SettingsScreen.Support = o0;
        o0 = api.o2.SettingsScreen.$allocate();
        o1 = api.o2.AboutAppSettingsCatalog.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "AboutApp";
        i3 = 14;
        ((api.o2.SettingsScreen) o0).$init(o2, i3, o1);
        api.o2.SettingsScreen.AboutApp = o0;
        o0 = api.o2.SettingsScreen.$values();
        api.o2.SettingsScreen.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.o2.SettingsScreen.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILkotlin/reflect/KClass;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.o2.SettingsScreen) self).catalogClass = arg3;
        return;
    }

    /** getEntries()Lm7/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingsScreen.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lo2/J0; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingsScreen.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.o2.SettingsScreen.class);
        return arg1;
    }

    /** values()[Lo2/J0; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.o2.SettingsScreen.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.o2.SettingsScreen[].class);
        return o0;
    }

    /** getCatalogClass()Lkotlin/reflect/KClass; */
    public static Object getCatalogClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.SettingsScreen) self).catalogClass;
        return o0;
    }
}

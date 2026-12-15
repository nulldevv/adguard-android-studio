package lowered.com.adguard.android.ui.fragment.assistant;

/** AssistantTabsFragment.kt (com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode) */
public final class AssistantTabsFragment$Mode {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode; */
    public static Object[] $VALUES;
    /** Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode; */
    public static Object App;
    /** Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode$Companion; */
    public static Object Companion;
    /** Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode; */
    public static Object Website;
    public int code;
    public int position;

    /** $values()[Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode.App;
        o1 = api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode.Website;
        o0 = new api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode[] {(api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode) o0, (api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode) o1};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode.$allocate();
        o1 = "App";
        i2 = 0;
        o2 = null;
        ((api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode) o0).$init(o1, i2, i2);
        api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode.App = o0;
        o0 = api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode.$allocate();
        o1 = "Website";
        i2 = 1;
        ((api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode) o0).$init(o1, i2, i2);
        api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode.Website = o0;
        o0 = api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode.$values();
        api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode.$ENTRIES = o0;
        o0 = api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode$Companion) o0).$init(o1);
        api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode.Companion = o0;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode) self).position = arg3;
        ((api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode) self).code = arg3;
        return;
    }

    /** getEntries()Lm7/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode.class);
        return arg1;
    }

    /** values()[Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode[].class);
        return o0;
    }

    /** getCode()I */
    public static int getCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode) self).code;
        return i0;
    }

    /** getPosition()I */
    public static int getPosition(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode) self).position;
        return i0;
    }
}

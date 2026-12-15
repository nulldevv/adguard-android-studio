package lowered.com.adguard.android.ui.viewmodel.onboarding;

/** OnboardingDisplayStrategy.kt (com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy) */
public abstract class OnboardingDisplayStrategy {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy; */
    public static Object[] $VALUES;
    /** Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy; */
    public static Object Additional;
    /** Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy; */
    public static Object Base;
    /** Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Companion; */
    public static Object Companion;
    /** Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy; */
    public static Object Full;

    /** getCode()I */
    public abstract int getCode();

    /** $values()[Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Base;
        o1 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Additional;
        o2 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Full;
        o0 = new api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy[] {(api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy) o0, (api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy) o1, (api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy) o2};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy$Base.$allocate();
        o1 = "Base";
        i2 = 0;
        o2 = null;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy$Base) o0).$init(o1, i2);
        api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Base = o0;
        o0 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy$Additional.$allocate();
        o1 = "Additional";
        i2 = 1;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy$Additional) o0).$init(o1, i2);
        api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Additional = o0;
        o0 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy$Full.$allocate();
        o1 = "Full";
        i2 = 2;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy$Full) o0).$init(o1, i2);
        api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Full = o0;
        o0 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.$values();
        api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.$ENTRIES = o0;
        o0 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy$Companion) o0).$init(o1);
        api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Companion = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ljava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy) self).$init(arg1, arg2);
        return;
    }

    /** getEntries()Lm7/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.class);
        return arg1;
    }

    /** values()[Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy[].class);
        return o0;
    }
}

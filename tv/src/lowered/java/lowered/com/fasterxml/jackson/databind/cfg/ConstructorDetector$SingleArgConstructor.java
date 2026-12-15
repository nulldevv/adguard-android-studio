package lowered.com.fasterxml.jackson.databind.cfg;

/** ConstructorDetector.java (com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor) */
public final class ConstructorDetector$SingleArgConstructor {
    /** [Lcom/fasterxml/jackson/databind/cfg/ConstructorDetector$SingleArgConstructor; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/databind/cfg/ConstructorDetector$SingleArgConstructor; */
    public static Object DELEGATING;
    /** Lcom/fasterxml/jackson/databind/cfg/ConstructorDetector$SingleArgConstructor; */
    public static Object HEURISTIC;
    /** Lcom/fasterxml/jackson/databind/cfg/ConstructorDetector$SingleArgConstructor; */
    public static Object PROPERTIES;
    /** Lcom/fasterxml/jackson/databind/cfg/ConstructorDetector$SingleArgConstructor; */
    public static Object REQUIRE_MODE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.$allocate();
        o1 = "DELEGATING";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor) o0).$init(o1, i2);
        api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.DELEGATING = o0;
        o1 = api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.$allocate();
        o2 = "PROPERTIES";
        i3 = 1;
        ((api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor) o1).$init(o2, i3);
        api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.PROPERTIES = o1;
        o2 = api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.$allocate();
        o3 = "HEURISTIC";
        i4 = 2;
        ((api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor) o2).$init(o3, i4);
        api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.HEURISTIC = o2;
        o3 = api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.$allocate();
        o4 = "REQUIRE_MODE";
        i5 = 3;
        ((api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor) o3).$init(o4, i5);
        api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.REQUIRE_MODE = o3;
        o0 = new api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor[] {(api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor) o0, (api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor) o1, (api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor) o2, (api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor) o3};
        api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/cfg/ConstructorDetector$SingleArgConstructor; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/databind/cfg/ConstructorDetector$SingleArgConstructor; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_databind_cfg_ConstructorDetector$SingleArgConstructor$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor[].class);
        return o0;
    }
}

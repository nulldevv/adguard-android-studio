package lowered.com.fasterxml.jackson.databind.json;

/** com.fasterxml.jackson.databind.json.JsonMapper */
public final class JsonMapper {
    public static final long serialVersionUID = 1L;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonFactory.$allocate();
        ((api.com.fasterxml.jackson.core.JsonFactory) o0).$init();
        ((api.com.fasterxml.jackson.databind.json.JsonMapper) self).$init(o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/JsonFactory;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self).$init$2(arg1);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/json/JsonMapper;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self).$init(arg1);
        return;
    }

    /** builder()Lcom/fasterxml/jackson/databind/json/JsonMapper$Builder; */
    public static Object builder() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.json.JsonMapper$Builder.$allocate();
        o1 = api.com.fasterxml.jackson.databind.json.JsonMapper.$allocate();
        ((api.com.fasterxml.jackson.databind.json.JsonMapper) o1).$init();
        ((api.com.fasterxml.jackson.databind.json.JsonMapper$Builder) o0).$init(o1);
        return o0;
    }

    /** builder(Lcom/fasterxml/jackson/core/JsonFactory;)Lcom/fasterxml/jackson/databind/json/JsonMapper$Builder; */
    public static Object builder$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.json.JsonMapper$Builder.$allocate();
        o1 = api.com.fasterxml.jackson.databind.json.JsonMapper.$allocate();
        ((api.com.fasterxml.jackson.databind.json.JsonMapper) o1).$init(arg1);
        ((api.com.fasterxml.jackson.databind.json.JsonMapper$Builder) o0).$init(o1);
        return o0;
    }

    /** copy()Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object copy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.json.JsonMapper) self).copy();
        return o0;
    }

    /** copy()Lcom/fasterxml/jackson/databind/json/JsonMapper; */
    public static Object copy$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.json.JsonMapper.class;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._checkInvalidCopy(o0);
        o0 = api.com.fasterxml.jackson.databind.json.JsonMapper.$allocate();
        ((api.com.fasterxml.jackson.databind.json.JsonMapper) o0).$init$2(self);
        return o0;
    }

    /** getFactory()Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object getFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        return o0;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/json/JsonReadFeature;)Z */
    public static int isEnabled(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) arg1).mappedFeature();
        iA1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).isEnabled$2(arg1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/json/JsonWriteFeature;)Z */
    public static int isEnabled$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) arg1).mappedFeature();
        iA1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).isEnabled$3(arg1);
        return iA1;
    }

    /** rebuild()Lcom/fasterxml/jackson/databind/json/JsonMapper$Builder; */
    public static Object rebuild(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.json.JsonMapper$Builder.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.json.JsonMapper) self).copy();
        ((api.com.fasterxml.jackson.databind.json.JsonMapper$Builder) o0).$init(o1);
        return o0;
    }

    /** version()Lcom/fasterxml/jackson/core/Version; */
    public static Object version(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.cfg.PackageVersion.VERSION;
        return o0;
    }
}

package lowered.com.fasterxml.jackson.$module.paramnames;

/** com.fasterxml.jackson.module.paramnames.ParameterNamesModule */
public final class ParameterNamesModule {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/annotation/JsonCreator$Mode; */
    public Object creatorBinding;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.fasterxml.jackson.$module.paramnames.PackageVersion.VERSION;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).$init(o0);
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.$module.paramnames.ParameterNamesModule) self).creatorBinding = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/annotation/JsonCreator$Mode;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.$module.paramnames.PackageVersion.VERSION;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).$init(o0);
        ((api.com.fasterxml.jackson.$module.paramnames.ParameterNamesModule) self).creatorBinding = arg1;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.java.lang.Object) self).$getClass();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** setupModule(Lcom/fasterxml/jackson/databind/Module$SetupContext;)V */
    public static void setupModule(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).$parent$setupModule(arg1);
        o0 = api.com.fasterxml.jackson.$module.paramnames.ParameterNamesAnnotationIntrospector.$allocate();
        o1 = ((api.com.fasterxml.jackson.$module.paramnames.ParameterNamesModule) self).creatorBinding;
        o2 = api.com.fasterxml.jackson.$module.paramnames.ParameterExtractor.$allocate();
        ((api.com.fasterxml.jackson.$module.paramnames.ParameterExtractor) o2).$init();
        ((api.com.fasterxml.jackson.$module.paramnames.ParameterNamesAnnotationIntrospector) o0).$init(o1, o2);
        ((api.com.fasterxml.jackson.databind.Module$SetupContext) arg1).insertAnnotationIntrospector(o0);
        return;
    }
}

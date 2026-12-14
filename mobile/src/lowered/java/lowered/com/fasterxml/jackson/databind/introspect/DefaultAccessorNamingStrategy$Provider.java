package lowered.com.fasterxml.jackson.databind.introspect;

/** com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider */
public final class DefaultAccessorNamingStrategy$Provider {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/introspect/DefaultAccessorNamingStrategy$BaseNameValidator; */
    public Object _baseNameValidator;
    public String _getterPrefix;
    public String _isGetterPrefix;
    public String _setterPrefix;
    public String _withPrefix;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i5 = 0;
        o4 = "is";
        i5 = 0;
        o5 = null;
        o1 = "set";
        o2 = "with";
        o3 = "get";
        o0 = self;
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/DefaultAccessorNamingStrategy$Provider;Lcom/fasterxml/jackson/databind/introspect/DefaultAccessorNamingStrategy$BaseNameValidator;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) arg1)._setterPrefix;
        o2 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) arg1)._withPrefix;
        o3 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) arg1)._getterPrefix;
        o4 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) arg1)._isGetterPrefix;
        o0 = self;
        o5 = arg2;
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/DefaultAccessorNamingStrategy$Provider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o5 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) arg1)._baseNameValidator;
        o0 = self;
        o1 = arg2;
        o2 = arg3;
        o3 = arg4;
        o4 = arg5;
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/fasterxml/jackson/databind/introspect/DefaultAccessorNamingStrategy$BaseNameValidator;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider) self).$init();
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._setterPrefix = arg1;
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._withPrefix = arg2;
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._getterPrefix = arg3;
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._isGetterPrefix = arg4;
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._baseNameValidator = arg5;
        return;
    }

    /** forBuilder(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/introspect/AccessorNamingStrategy; */
    public static Object forBuilder(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isAnnotationProcessingEnabled();
                    i0 = 0;
                    o0 = null;
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    block = 3; continue;
                case 2:
                    arg3 = o0;
                case 3:
                    if (arg3 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg3).findPOJOBuilderConfig(arg2);
                case 6:
                    if (o0 != null) { block = 9; continue; }
                case 7:
                    arg3 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._withPrefix;
                case 8:
                    o3 = arg3;
                    block = 10; continue;
                case 9:
                    arg3 = ((api.com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder$Value) o0).withPrefix;
                    block = 8; continue;
                case 10:
                    arg3 = api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy.$allocate();
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._getterPrefix;
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._isGetterPrefix;
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._baseNameValidator;
                    o0 = arg3;
                    o1 = arg1;
                    o2 = arg2;
                    ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) o0).$init(o1, o2, o3, o4, o5, o6);
                    return arg3;
            }
        }
    }

    /** forPOJO(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Lcom/fasterxml/jackson/databind/introspect/AccessorNamingStrategy; */
    public static Object forPOJO(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o7 = api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy.$allocate();
        o3 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._setterPrefix;
        o4 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._getterPrefix;
        o5 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._isGetterPrefix;
        o6 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._baseNameValidator;
        o0 = o7;
        o1 = arg1;
        o2 = arg2;
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) o0).$init(o1, o2, o3, o4, o5, o6);
        return o7;
    }

    /** forRecord(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Lcom/fasterxml/jackson/databind/introspect/AccessorNamingStrategy; */
    public static Object forRecord(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$RecordNaming.$allocate();
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$RecordNaming) o0).$init(arg1, arg2);
        return o0;
    }

    /** withBaseNameValidator(Lcom/fasterxml/jackson/databind/introspect/DefaultAccessorNamingStrategy$BaseNameValidator;)Lcom/fasterxml/jackson/databind/introspect/DefaultAccessorNamingStrategy$Provider; */
    public static Object withBaseNameValidator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider.$allocate();
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) o0).$init(self, arg1);
        return o0;
    }

    /** withBuilderPrefix(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/introspect/DefaultAccessorNamingStrategy$Provider; */
    public static Object withBuilderPrefix(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._setterPrefix;
        o4 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._getterPrefix;
        o5 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._isGetterPrefix;
        o0 = o6;
        o1 = self;
        o3 = arg1;
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) o0).$init$2(o1, o2, o3, o4, o5);
        return o6;
    }

    /** withFirstCharAcceptance(ZZ)Lcom/fasterxml/jackson/databind/introspect/DefaultAccessorNamingStrategy$Provider; */
    public static Object withFirstCharAcceptance(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        oA1 = api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$FirstCharBasedValidator.forFirstNameRule(arg1, arg2);
        oA1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self).withBaseNameValidator(oA1);
        return oA1;
    }

    /** withGetterPrefix(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/introspect/DefaultAccessorNamingStrategy$Provider; */
    public static Object withGetterPrefix(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._setterPrefix;
        o3 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._withPrefix;
        o5 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._isGetterPrefix;
        o0 = o6;
        o1 = self;
        o4 = arg1;
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) o0).$init$2(o1, o2, o3, o4, o5);
        return o6;
    }

    /** withIsGetterPrefix(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/introspect/DefaultAccessorNamingStrategy$Provider; */
    public static Object withIsGetterPrefix(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._setterPrefix;
        o3 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._withPrefix;
        o4 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._getterPrefix;
        o0 = o6;
        o1 = self;
        o5 = arg1;
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) o0).$init$2(o1, o2, o3, o4, o5);
        return o6;
    }

    /** withSetterPrefix(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/introspect/DefaultAccessorNamingStrategy$Provider; */
    public static Object withSetterPrefix(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider.$allocate();
        o3 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._withPrefix;
        o4 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._getterPrefix;
        o5 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) self)._isGetterPrefix;
        o0 = o6;
        o1 = self;
        o2 = arg1;
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) o0).$init$2(o1, o2, o3, o4, o5);
        return o6;
    }
}

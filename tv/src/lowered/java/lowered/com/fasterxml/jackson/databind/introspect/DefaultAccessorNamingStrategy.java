package lowered.com.fasterxml.jackson.databind.introspect;

/** com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy */
public final class DefaultAccessorNamingStrategy {
    /** Lcom/fasterxml/jackson/databind/introspect/DefaultAccessorNamingStrategy$BaseNameValidator; */
    public Object _baseNameValidator;
    /** Lcom/fasterxml/jackson/databind/cfg/MapperConfig; */
    public Object _config;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass; */
    public Object _forClass;
    public String _getterPrefix;
    public String _isGetterPrefix;
    public String _mutatorPrefix;
    public boolean _stdBeanNaming;

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/fasterxml/jackson/databind/introspect/DefaultAccessorNamingStrategy$BaseNameValidator;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy) self).$init();
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._config = arg1;
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._forClass = arg2;
        arg2 = api.com.fasterxml.jackson.databind.MapperFeature.USE_STD_BEAN_NAMING;
        iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isEnabled(arg2);
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._stdBeanNaming = iA1;
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._mutatorPrefix = arg3;
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._getterPrefix = arg4;
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._isGetterPrefix = arg5;
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._baseNameValidator = arg6;
        return;
    }

    /** _isCglibGetCallbacks(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)Z */
    public static int _isCglibGetCallbacks(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getRawType();
                    i0 = ((api.java.lang.Class) arg1).isArray();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    arg1 = ((api.java.lang.Class) arg1).getComponentType();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    o0 = ".cglib";
                    i0 = ((api.java.lang.String) arg1).contains(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    o0 = "net.sf.cglib";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = "org.hibernate.repackage.cglib";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = "org.springframework.cglib";
                    iA1 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    i1 = 1;
                case 6:
                    return i1;
            }
        }
    }

    /** _isGroovyMetaClassGetter(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)Z */
    public static int _isGroovyMetaClassGetter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getRawType();
        arg1 = ((api.java.lang.Class) arg1).getName();
        o0 = "groovy.lang";
        iA1 = ((api.java.lang.String) arg1).startsWith(o0);
        return iA1;
    }

    /** findNameForIsGetter(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;Ljava/lang/String;)Ljava/lang/String; */
    public static Object findNameForIsGetter(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._isGetterPrefix;
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getRawType();
                    o0 = api.java.lang.Boolean.class;
                    if (arg1 == o0) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.Boolean.TYPE;
                    if (arg1 != o0) { block = 8; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._isGetterPrefix;
                    iA1 = ((api.java.lang.String) arg2).startsWith(arg1);
                    if (iA1 == 0) { block = 8; continue; }
                case 4:
                    iA1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._stdBeanNaming;
                    i0 = 2;
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self).stdManglePropertyName(arg2, i0);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self).legacyManglePropertyName(arg2, i0);
                case 7:
                    return arg1;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findNameForMutator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;Ljava/lang/String;)Ljava/lang/String; */
    public static Object findNameForMutator(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._mutatorPrefix;
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    iA1 = ((api.java.lang.String) arg2).startsWith(arg1);
                    if (iA1 == 0) { block = 6; continue; }
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._stdBeanNaming;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._mutatorPrefix;
                    iA1 = ((api.java.lang.String) arg1).length();
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self).stdManglePropertyName(arg2, iA1);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._mutatorPrefix;
                    iA1 = ((api.java.lang.String) arg1).length();
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self).legacyManglePropertyName(arg2, iA1);
                case 5:
                    return arg1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findNameForRegularGetter(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;Ljava/lang/String;)Ljava/lang/String; */
    public static Object findNameForRegularGetter(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._getterPrefix;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 12; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg2).startsWith(o0);
                    if (i0 == 0) { block = 12; continue; }
                case 2:
                    o0 = "getCallbacks";
                    i0 = ((api.java.lang.String) o0).$equals(arg2);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._isCglibGetCallbacks(arg1);
                    if (iA1 == 0) { block = 8; continue; }
                case 4:
                    return o1;
                case 5:
                    o0 = "getMetaClass";
                    i0 = ((api.java.lang.String) o0).$equals(arg2);
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    iA1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._isGroovyMetaClassGetter(arg1);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    return o1;
                case 8:
                    iA1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._stdBeanNaming;
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._getterPrefix;
                    iA1 = ((api.java.lang.String) arg1).length();
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self).stdManglePropertyName(arg2, iA1);
                    block = 11; continue;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._getterPrefix;
                    iA1 = ((api.java.lang.String) arg1).length();
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self).legacyManglePropertyName(arg2, iA1);
                case 11:
                    return arg1;
                case 12:
                    return o1;
            }
        }
    }

    /** legacyManglePropertyName(Ljava/lang/String;I)Ljava/lang/String; */
    public static Object legacyManglePropertyName(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 0;
                    o1 = null;
                    if (i0 != arg2) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = ((api.java.lang.String) arg1).charAt(arg2);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._baseNameValidator;
                    if (o3 == null) { block = 5; continue; }
                case 3:
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$BaseNameValidator) o3).accept(i2, arg1, arg2);
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    i1 = api.java.lang.Character.toLowerCase(i2);
                    if (i2 != i1) { block = 7; continue; }
                case 6:
                    arg1 = ((api.java.lang.String) arg1).substring(arg2);
                    return arg1;
                case 7:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    i3 = i0 - arg2;
                    ((api.java.lang.StringBuilder) o2).$init(i3);
                    ((api.java.lang.StringBuilder) o2).append$2(i1);
                case 8:
                    arg2 = arg2 + 1;
                    if (arg2 >= i0) { block = 12; continue; }
                case 9:
                    i1 = ((api.java.lang.String) arg1).charAt(arg2);
                    i3 = api.java.lang.Character.toLowerCase(i1);
                    if (i1 != i3) { block = 11; continue; }
                case 10:
                    ((api.java.lang.StringBuilder) o2).append$2(arg1, arg2, i0);
                    block = 12; continue;
                case 11:
                    ((api.java.lang.StringBuilder) o2).append$2(i3);
                    block = 8; continue;
                case 12:
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    return arg1;
            }
        }
    }

    /** modifyFieldName(Lcom/fasterxml/jackson/databind/introspect/AnnotatedField;Ljava/lang/String;)Ljava/lang/String; */
    public static Object modifyFieldName(Object self, Object arg1, Object arg2) throws Throwable {
        return arg2;
    }

    /** stdManglePropertyName(Ljava/lang/String;I)Ljava/lang/String; */
    public static Object stdManglePropertyName(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 0;
                    o1 = null;
                    if (i0 != arg2) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = ((api.java.lang.String) arg1).charAt(arg2);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self)._baseNameValidator;
                    if (o3 == null) { block = 5; continue; }
                case 3:
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$BaseNameValidator) o3).accept(i2, arg1, arg2);
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    i1 = api.java.lang.Character.toLowerCase(i2);
                    if (i2 != i1) { block = 7; continue; }
                case 6:
                    arg1 = ((api.java.lang.String) arg1).substring(arg2);
                    return arg1;
                case 7:
                    i2 = arg2 + 1;
                    if (i2 >= i0) { block = 10; continue; }
                case 8:
                    i3 = ((api.java.lang.String) arg1).charAt(i2);
                    i3 = api.java.lang.Character.isUpperCase(i3);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.java.lang.String) arg1).substring(arg2);
                    return arg1;
                case 10:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    arg2 = i0 - arg2;
                    ((api.java.lang.StringBuilder) o3).$init(arg2);
                    ((api.java.lang.StringBuilder) o3).append$2(i1);
                    ((api.java.lang.StringBuilder) o3).append$2(arg1, i2, i0);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    return arg1;
            }
        }
    }
}

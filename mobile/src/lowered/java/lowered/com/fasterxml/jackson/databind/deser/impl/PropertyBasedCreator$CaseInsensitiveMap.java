package lowered.com.fasterxml.jackson.databind.deser.impl;

/** PropertyBasedCreator.java (com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator$CaseInsensitiveMap) */
public final class PropertyBasedCreator$CaseInsensitiveMap {
    public static final long serialVersionUID = 1L;
    /** Ljava/util/Locale; */
    public Object _locale;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Locale.getDefault();
        ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator$CaseInsensitiveMap) self).$init(o0);
        return;
    }

    /** <init>(Ljava/util/Locale;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.util.HashMap) self).$init();
        ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator$CaseInsensitiveMap) self)._locale = arg1;
        return;
    }

    /** construct(Ljava/util/Locale;)Lcom/fasterxml/jackson/databind/deser/impl/PropertyBasedCreator$CaseInsensitiveMap; */
    public static Object construct(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator$CaseInsensitiveMap.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator$CaseInsensitiveMap) o0).$init(arg1);
        return o0;
    }

    /** get(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator$CaseInsensitiveMap) self)._locale;
        arg1 = ((api.java.lang.String) arg1).toLowerCase(o0);
        arg1 = ((api.java.util.HashMap) self).$parent$get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
        return arg1;
    }

    /** get(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object get$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator$CaseInsensitiveMap) self).get(arg1);
        return arg1;
    }

    /** put(Ljava/lang/String;Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object put(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator$CaseInsensitiveMap) self)._locale;
        arg1 = ((api.java.lang.String) arg1).toLowerCase(o0);
        arg1 = ((api.java.util.HashMap) self).$parent$put(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
        return arg1;
    }

    /** put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object put$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator$CaseInsensitiveMap) self).put(arg1, arg2);
        return arg1;
    }
}

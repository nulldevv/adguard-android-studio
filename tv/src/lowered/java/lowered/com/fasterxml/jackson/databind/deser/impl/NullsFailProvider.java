package lowered.com.fasterxml.jackson.databind.deser.impl;

/** NullsFailProvider.java (com.fasterxml.jackson.databind.deser.impl.NullsFailProvider) */
public final class NullsFailProvider {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/PropertyName; */
    public Object _name;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _type;

    /** <init>(Lcom/fasterxml/jackson/databind/PropertyName;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.deser.impl.NullsFailProvider) self)._name = arg1;
        ((api.com.fasterxml.jackson.databind.deser.impl.NullsFailProvider) self)._type = arg2;
        return;
    }

    /** constructForProperty(Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/deser/impl/NullsFailProvider; */
    public static Object constructForProperty(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg1).getType();
        arg1 = api.com.fasterxml.jackson.databind.deser.impl.NullsFailProvider.constructForProperty(arg1, o0);
        return arg1;
    }

    /** constructForProperty(Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/deser/impl/NullsFailProvider; */
    public static Object constructForProperty$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.NullsFailProvider.$allocate();
        arg1 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg1).getFullName();
        ((api.com.fasterxml.jackson.databind.deser.impl.NullsFailProvider) o0).$init(arg1, arg2);
        return o0;
    }

    /** constructForRootValue(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/deser/impl/NullsFailProvider; */
    public static Object constructForRootValue(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.NullsFailProvider.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.databind.deser.impl.NullsFailProvider) o0).$init(o1, arg1);
        return o0;
    }

    /** getNullAccessPattern()Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object getNullAccessPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.AccessPattern.DYNAMIC;
        return o0;
    }

    /** getNullValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getNullValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.NullsFailProvider) self)._name;
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.NullsFailProvider) self)._type;
        arg1 = api.com.fasterxml.jackson.databind.exc.InvalidNullException.from(arg1, o0, o1);
        throw (Throwable) arg1;
    }
}

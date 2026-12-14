package lowered.com.fasterxml.jackson.databind.deser.impl;

/** com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$ConstantValueInstantiator */
public final class JDKValueInstantiators$ConstantValueInstantiator {
    public static final long serialVersionUID = 2L;
    /** Ljava/lang/Object; */
    public Object _value;

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.java.lang.Object) arg1).$getClass();
        ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator$Base) self).$init$2(o0);
        ((api.com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$ConstantValueInstantiator) self)._value = arg1;
        return;
    }

    /** canCreateUsingDefault()Z */
    public static int canCreateUsingDefault(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** canInstantiate()Z */
    public static int canInstantiate(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** createUsingDefault(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object createUsingDefault(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$ConstantValueInstantiator) self)._value;
        return arg1;
    }
}

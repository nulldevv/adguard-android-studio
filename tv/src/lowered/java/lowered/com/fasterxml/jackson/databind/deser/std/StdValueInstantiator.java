package lowered.com.fasterxml.jackson.databind.deser.std;

/** StdValueInstantiator.java (com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) */
public final class StdValueInstantiator {
    public static final long serialVersionUID = 1L;
    /** [Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public Object[] _arrayDelegateArguments;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams; */
    public Object _arrayDelegateCreator;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _arrayDelegateType;
    /** [Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public Object[] _constructorArguments;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams; */
    public Object _defaultCreator;
    /** [Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public Object[] _delegateArguments;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams; */
    public Object _delegateCreator;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _delegateType;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams; */
    public Object _fromBigDecimalCreator;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams; */
    public Object _fromBigIntegerCreator;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams; */
    public Object _fromBooleanCreator;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams; */
    public Object _fromDoubleCreator;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams; */
    public Object _fromIntCreator;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams; */
    public Object _fromLongCreator;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams; */
    public Object _fromStringCreator;
    /** Ljava/lang/Class; */
    public Object _valueClass;
    public String _valueTypeDesc;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams; */
    public Object _withArgsCreator;

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) self).$init();
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg1 = "UNKNOWN TYPE";
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).$toString();
                case 3:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._valueTypeDesc = arg1;
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.java.lang.Object.class;
                    block = 6; continue;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                case 6:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._valueClass = arg1;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationConfig;Ljava/lang/Class;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) self).$init();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg2);
                    ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._valueTypeDesc = arg1;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.java.lang.Object.class;
                case 2:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._valueClass = arg2;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/StdValueInstantiator;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) self).$init();
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) arg1)._valueTypeDesc;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._valueTypeDesc = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) arg1)._valueClass;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._valueClass = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) arg1)._defaultCreator;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._defaultCreator = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) arg1)._constructorArguments;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._constructorArguments = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) arg1)._withArgsCreator;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._withArgsCreator = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) arg1)._delegateType;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._delegateType = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) arg1)._delegateCreator;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._delegateCreator = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) arg1)._delegateArguments;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._delegateArguments = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) arg1)._arrayDelegateType;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._arrayDelegateType = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) arg1)._arrayDelegateCreator;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._arrayDelegateCreator = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) arg1)._arrayDelegateArguments;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._arrayDelegateArguments = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) arg1)._fromStringCreator;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromStringCreator = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) arg1)._fromIntCreator;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromIntCreator = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) arg1)._fromLongCreator;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromLongCreator = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) arg1)._fromBigIntegerCreator;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigIntegerCreator = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) arg1)._fromDoubleCreator;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromDoubleCreator = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) arg1)._fromBigDecimalCreator;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigDecimalCreator = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) arg1)._fromBooleanCreator;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBooleanCreator = arg1;
        return;
    }

    /** _createUsingDelegate(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object _createUsingDelegate(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 13; continue; }
                case 1:
                    if (arg2 != null) { block = 4; continue; }
                case 2:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) arg1).call1(arg4);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i0 = java.lang.reflect.Array.getLength(arg2);
                        o1 = new api.java.lang.Object[i0];
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        if (i2 >= i0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o3 = ((Object[]) arg2)[i2];
                        if (o3 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        ((Object[]) o1)[i2] = arg4;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o3).getInjectableValueId();
                        i5 = 0;
                        o5 = null;
                        o3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg3).findInjectableValue(o4, o3, o5);
                        ((Object[]) o1)[i2] = o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        i2 = i2 + 1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) arg1).call(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    return arg1;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).rewrapCtorProblem(arg3, arg1);
                    throw (Throwable) arg1;
                case 13:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "No delegate constructor for ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).getValueTypeDesc();
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** canCreateFromBigDecimal()Z */
    public static int canCreateFromBigDecimal(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigDecimalCreator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** canCreateFromBigInteger()Z */
    public static int canCreateFromBigInteger(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigIntegerCreator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** canCreateFromBoolean()Z */
    public static int canCreateFromBoolean(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBooleanCreator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** canCreateFromDouble()Z */
    public static int canCreateFromDouble(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromDoubleCreator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** canCreateFromInt()Z */
    public static int canCreateFromInt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromIntCreator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** canCreateFromLong()Z */
    public static int canCreateFromLong(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromLongCreator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** canCreateFromObjectWith()Z */
    public static int canCreateFromObjectWith(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._withArgsCreator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** canCreateFromString()Z */
    public static int canCreateFromString(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromStringCreator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** canCreateUsingArrayDelegate()Z */
    public static int canCreateUsingArrayDelegate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._arrayDelegateType;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** canCreateUsingDefault()Z */
    public static int canCreateUsingDefault(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._defaultCreator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** canCreateUsingDelegate()Z */
    public static int canCreateUsingDelegate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._delegateType;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** canInstantiate()Z */
    public static int canInstantiate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).canCreateUsingDefault();
                    if (i0 != 0) { block = 11; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).canCreateUsingDelegate();
                    if (i0 != 0) { block = 11; continue; }
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).canCreateUsingArrayDelegate();
                    if (i0 != 0) { block = 11; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).canCreateFromObjectWith();
                    if (i0 != 0) { block = 11; continue; }
                case 4:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).canCreateFromString();
                    if (i0 != 0) { block = 11; continue; }
                case 5:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).canCreateFromInt();
                    if (i0 != 0) { block = 11; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).canCreateFromLong();
                    if (i0 != 0) { block = 11; continue; }
                case 7:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).canCreateFromDouble();
                    if (i0 != 0) { block = 11; continue; }
                case 8:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).canCreateFromBoolean();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i0 = 0;
                    o0 = null;
                    block = 12; continue;
                case 11:
                    i0 = 1;
                case 12:
                    return i0;
            }
        }
    }

    /** configureFromArraySettings(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)V */
    public static void configureFromArraySettings(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._arrayDelegateCreator = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._arrayDelegateType = arg2;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._arrayDelegateArguments = arg3;
        return;
    }

    /** configureFromBigDecimalCreator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;)V */
    public static void configureFromBigDecimalCreator(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigDecimalCreator = arg1;
        return;
    }

    /** configureFromBigIntegerCreator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;)V */
    public static void configureFromBigIntegerCreator(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigIntegerCreator = arg1;
        return;
    }

    /** configureFromBooleanCreator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;)V */
    public static void configureFromBooleanCreator(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBooleanCreator = arg1;
        return;
    }

    /** configureFromDoubleCreator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;)V */
    public static void configureFromDoubleCreator(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromDoubleCreator = arg1;
        return;
    }

    /** configureFromIntCreator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;)V */
    public static void configureFromIntCreator(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromIntCreator = arg1;
        return;
    }

    /** configureFromLongCreator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;)V */
    public static void configureFromLongCreator(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromLongCreator = arg1;
        return;
    }

    /** configureFromObjectSettings(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)V */
    public static void configureFromObjectSettings(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._defaultCreator = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._delegateCreator = arg2;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._delegateType = arg3;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._delegateArguments = arg4;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._withArgsCreator = arg5;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._constructorArguments = arg6;
        return;
    }

    /** configureFromStringCreator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;)V */
    public static void configureFromStringCreator(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromStringCreator = arg1;
        return;
    }

    /** createFromBigDecimal(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/math/BigDecimal;)Ljava/lang/Object; */
    public static Object createFromBigDecimal(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigDecimalCreator;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) o0).call1(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigDecimalCreator;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o1).getDeclaringClass();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).rewrapCtorProblem(arg1, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleInstantiationProblem(o1, arg2, o0);
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) self).$parent$createFromBigDecimal(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** createFromBigInteger(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/math/BigInteger;)Ljava/lang/Object; */
    public static Object createFromBigInteger(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigDecimalCreator;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigIntegerCreator;
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) o0).call1(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigIntegerCreator;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o1).getDeclaringClass();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).rewrapCtorProblem(arg1, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleInstantiationProblem(o1, arg2, o0);
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) self).$parent$createFromBigInteger(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** createFromBoolean(Lcom/fasterxml/jackson/databind/DeserializationContext;Z)Ljava/lang/Object; */
    public static Object createFromBoolean(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBooleanCreator;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) self).$parent$createFromBoolean(arg1, arg2);
                    return arg1;
                case 2:
                    oA2 = api.java.lang.Boolean.valueOf(arg2);
                case 3:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBooleanCreator;
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) o0).call1(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    o0 = caughtError;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBooleanCreator;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o1).getDeclaringClass();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).rewrapCtorProblem(arg1, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleInstantiationProblem(o1, oA2, o0);
                    return arg1;
            }
        }
    }

    /** createFromDouble(Lcom/fasterxml/jackson/databind/DeserializationContext;D)Ljava/lang/Object; */
    public static Object createFromDouble(Object self, Object arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        Object o0 = null, oA2 = null, oA3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromDoubleCreator;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    oA2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(bits2));
                case 2:
                    try {
                        oA3 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromDoubleCreator;
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) oA3).call1(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    oA3 = caughtError;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromDoubleCreator;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getDeclaringClass();
                    oA3 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).rewrapCtorProblem(arg1, oA3);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleInstantiationProblem(o0, oA2, oA3);
                    return arg1;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigDecimalCreator;
                    if (o0 == null) { block = 10; continue; }
                case 6:
                    oA2 = api.java.math.BigDecimal.valueOf(Double.longBitsToDouble(bits2));
                case 7:
                    try {
                        oA3 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigDecimalCreator;
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) oA3).call1(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    return arg1;
                case 9:
                    oA3 = caughtError;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigDecimalCreator;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getDeclaringClass();
                    oA3 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).rewrapCtorProblem(arg1, oA3);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleInstantiationProblem(o0, oA2, oA3);
                    return arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) self).$parent$createFromDouble(arg1, Double.longBitsToDouble(bits2));
                    return arg1;
            }
        }
    }

    /** createFromInt(Lcom/fasterxml/jackson/databind/DeserializationContext;I)Ljava/lang/Object; */
    public static Object createFromInt(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromIntCreator;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    oA2 = api.java.lang.Integer.valueOf(arg2);
                case 2:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromIntCreator;
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) o0).call1(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    o0 = caughtError;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromIntCreator;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o1).getDeclaringClass();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).rewrapCtorProblem(arg1, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleInstantiationProblem(o1, oA2, o0);
                    return arg1;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromLongCreator;
                    if (o0 == null) { block = 10; continue; }
                case 6:
                    l0 = (long) arg2;
                    oA2 = api.java.lang.Long.valueOf(l0);
                case 7:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromLongCreator;
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) o0).call1(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    return arg1;
                case 9:
                    o0 = caughtError;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromLongCreator;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o1).getDeclaringClass();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).rewrapCtorProblem(arg1, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleInstantiationProblem(o1, oA2, o0);
                    return arg1;
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigIntegerCreator;
                    if (o0 == null) { block = 15; continue; }
                case 11:
                    l0 = (long) arg2;
                    oA2 = api.java.math.BigInteger.valueOf(l0);
                case 12:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigIntegerCreator;
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) o0).call1(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    return arg1;
                case 14:
                    o0 = caughtError;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigIntegerCreator;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o1).getDeclaringClass();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).rewrapCtorProblem(arg1, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleInstantiationProblem(o1, oA2, o0);
                    return arg1;
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) self).$parent$createFromInt(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** createFromLong(Lcom/fasterxml/jackson/databind/DeserializationContext;J)Ljava/lang/Object; */
    public static Object createFromLong(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromLongCreator;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    oA2 = api.java.lang.Long.valueOf(arg2);
                case 2:
                    try {
                        oA3 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromLongCreator;
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) oA3).call1(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    oA3 = caughtError;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromLongCreator;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getDeclaringClass();
                    oA3 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).rewrapCtorProblem(arg1, oA3);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleInstantiationProblem(o0, oA2, oA3);
                    return arg1;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigIntegerCreator;
                    if (o0 == null) { block = 10; continue; }
                case 6:
                    oA2 = api.java.math.BigInteger.valueOf(arg2);
                case 7:
                    try {
                        oA3 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigIntegerCreator;
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) oA3).call1(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    return arg1;
                case 9:
                    oA3 = caughtError;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromBigIntegerCreator;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getDeclaringClass();
                    oA3 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).rewrapCtorProblem(arg1, oA3);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleInstantiationProblem(o0, oA2, oA3);
                    return arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) self).$parent$createFromLong(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** createFromObjectWith(Lcom/fasterxml/jackson/databind/DeserializationContext;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object createFromObjectWith(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._withArgsCreator;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) self).$parent$createFromObjectWith(arg1, arg2);
                    return arg1;
                case 2:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) o0).call(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    o0 = caughtError;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._valueClass;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).rewrapCtorProblem(arg1, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleInstantiationProblem(o1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** createFromString(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object createFromString(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromStringCreator;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) o0).call1(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._fromStringCreator;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o1).getDeclaringClass();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).rewrapCtorProblem(arg1, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleInstantiationProblem(o1, arg2, o0);
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) self).$parent$createFromString(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** createUsingArrayDelegate(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object createUsingArrayDelegate(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._arrayDelegateCreator;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._delegateCreator;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).createUsingDelegate(arg1, arg2);
                    return arg1;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._arrayDelegateArguments;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._createUsingDelegate(o0, o1, arg1, arg2);
                    return arg1;
            }
        }
    }

    /** createUsingDefault(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object createUsingDefault(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._defaultCreator;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) self).$parent$createUsingDefault(arg1);
                    return arg1;
                case 2:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) o0).call();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    o0 = caughtError;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._valueClass;
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).rewrapCtorProblem(arg1, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleInstantiationProblem(o1, o2, o0);
                    return arg1;
            }
        }
    }

    /** createUsingDelegate(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object createUsingDelegate(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._delegateCreator;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._arrayDelegateCreator;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._arrayDelegateArguments;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._createUsingDelegate(o1, o0, arg1, arg2);
                    return arg1;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._delegateArguments;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._createUsingDelegate(o0, o1, arg1, arg2);
                    return arg1;
            }
        }
    }

    /** getArrayDelegateCreator()Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams; */
    public static Object getArrayDelegateCreator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._arrayDelegateCreator;
        return o0;
    }

    /** getArrayDelegateType(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getArrayDelegateType(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._arrayDelegateType;
        return arg1;
    }

    /** getDefaultCreator()Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams; */
    public static Object getDefaultCreator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._defaultCreator;
        return o0;
    }

    /** getDelegateCreator()Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams; */
    public static Object getDelegateCreator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._delegateCreator;
        return o0;
    }

    /** getDelegateType(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getDelegateType(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._delegateType;
        return arg1;
    }

    /** getFromObjectArguments(Lcom/fasterxml/jackson/databind/DeserializationConfig;)[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object getFromObjectArguments(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._constructorArguments;
        return arg1;
    }

    /** getValueClass()Ljava/lang/Class; */
    public static Object getValueClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._valueClass;
        return o0;
    }

    /** getValueTypeDesc()Ljava/lang/String; */
    public static Object getValueTypeDesc(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._valueTypeDesc;
        return o0;
    }

    /** getWithArgsCreator()Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams; */
    public static Object getWithArgsCreator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self)._withArgsCreator;
        return o0;
    }

    /** rewrapCtorProblem(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Throwable;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object rewrapCtorProblem(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.java.lang.ExceptionInInitializerError ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = (arg2 instanceof api.java.lang.reflect.InvocationTargetException ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.lang.Throwable) arg2).getCause();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    arg2 = o0;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).wrapAsJsonMappingException(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** unwrapAndWrapException(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Throwable;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object unwrapAndWrapException(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                case 1:
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.JsonMappingException ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonMappingException.class);
                    return o0;
                case 4:
                    o0 = ((api.java.lang.Throwable) o0).getCause();
                    block = 1; continue;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).getValueClass();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).instantiationException(o0, arg2);
                    return arg1;
            }
        }
    }

    /** wrapAsJsonMappingException(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Throwable;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object wrapAsJsonMappingException(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.com.fasterxml.jackson.databind.JsonMappingException ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JsonMappingException.class);
                    return arg2;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).getValueClass();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).instantiationException(o0, arg2);
                    return arg1;
            }
        }
    }

    /** wrapException(Ljava/lang/Throwable;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object wrapException(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                case 1:
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.JsonMappingException ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonMappingException.class);
                    return o0;
                case 4:
                    o0 = ((api.java.lang.Throwable) o0).getCause();
                    block = 1; continue;
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Instantiation of ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) self).getValueTypeDesc();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = " value failed: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(arg1);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    i2 = 0;
                    o2 = null;
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) o0).$init(o2, o1, arg1);
                    return o0;
            }
        }
    }
}

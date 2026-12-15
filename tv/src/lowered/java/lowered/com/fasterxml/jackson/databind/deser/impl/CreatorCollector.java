package lowered.com.fasterxml.jackson.databind.deser.impl;

/** CreatorCollector.java (com.fasterxml.jackson.databind.deser.impl.CreatorCollector) */
public final class CreatorCollector {
    public static final int C_ARRAY_DELEGATE = 10;
    public static final int C_BIG_DECIMAL = 6;
    public static final int C_BIG_INTEGER = 4;
    public static final int C_BOOLEAN = 7;
    public static final int C_DEFAULT = 0;
    public static final int C_DELEGATE = 8;
    public static final int C_DOUBLE = 5;
    public static final int C_INT = 2;
    public static final int C_LONG = 3;
    public static final int C_PROPS = 9;
    public static final int C_STRING = 1;
    /** [Ljava/lang/String; */
    public static String[] TYPE_DESCS;
    /** [Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public Object[] _arrayDelegateArgs;
    /** Lcom/fasterxml/jackson/databind/BeanDescription; */
    public Object _beanDesc;
    public boolean _canFixAccess;
    /** [Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams; */
    public Object[] _creators;
    /** [Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public Object[] _delegateArgs;
    public int _explicitCreators;
    public boolean _forceAccess;
    public boolean _hasNonDefaultCreator;
    /** [Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public Object[] _propertyBasedArgs;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        o9 = "property-based";
        o10 = "array-delegate";
        o0 = "default";
        o1 = "from-String";
        o2 = "from-int";
        o3 = "from-long";
        o4 = "from-big-integer";
        o5 = "from-double";
        o6 = "from-big-decimal";
        o7 = "from-boolean";
        o8 = "delegate";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10};
        api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector.TYPE_DESCS = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/cfg/MapperConfig;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 11;
        o0 = new api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams[i0];
        ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._creators = o0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._explicitCreators = i0;
        ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._hasNonDefaultCreator = i0;
        ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._beanDesc = arg1;
        iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg2).canOverrideAccessModifiers();
        ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._canFixAccess = iA1;
        arg1 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
        iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg2).isEnabled(arg1);
        ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._forceAccess = iA1;
        return;
    }

    /** _computeDelegateType(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _computeDelegateType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._hasNonDefaultCreator;
                    if (i0 == 0) { block = 14; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == null) { block = 9; continue; }
                case 4:
                    i1 = java.lang.reflect.Array.getLength(arg3);
                    i2 = i0;
                case 5:
                    if (i2 >= i1) { block = 9; continue; }
                case 6:
                    o3 = ((Object[]) arg3)[i2];
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    i0 = i2;
                    block = 9; continue;
                case 8:
                    i2 = i2 + 1;
                    block = 5; continue;
                case 9:
                    arg3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) arg2).getParameterType(i0);
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg3).getAnnotationIntrospector();
                    if (o2 == null) { block = 13; continue; }
                case 10:
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) arg2).getParameter(i0);
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o2).findDeserializer(arg2);
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).deserializerInstance(arg2, o0);
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o1).withValueHandler(arg1);
                    block = 13; continue;
                case 12:
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o2).refineDeserializationType(arg3, arg2, o1);
                case 13:
                    return o1;
                case 14:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _fixAccess(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object _fixAccess(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._canFixAccess;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg1).getAnnotated();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Member.class);
                    i1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._forceAccess;
                    api.com.fasterxml.jackson.databind.util.ClassUtil.checkAndFixAccess(o0, i1);
                case 3:
                    return arg1;
            }
        }
    }

    /** _isEnumValueOf(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;)Z */
    public static int _isEnumValueOf(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) arg1).getDeclaringClass();
                    i0 = api.com.fasterxml.jackson.databind.util.ClassUtil.isEnumType(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = "valueOf";
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg1).getName();
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** _reportDuplicateCreator(IZLcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;)V */
    public static void _reportDuplicateCreator(Object self, int arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector.TYPE_DESCS;
                    oA1 = ((Object[]) o1)[arg1];
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = "explicitly marked";
                    block = 3; continue;
                case 2:
                    oA2 = "implicitly discovered";
                case 3:
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1, (api.java.lang.Object) oA2, (api.java.lang.Object) arg3, (api.java.lang.Object) arg4};
                    oA2 = "Conflicting %s creators: already had %s creator %s, encountered another: %s";
                    oA1 = api.java.lang.String.format(oA2, oA1);
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** addBigDecimalCreator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;Z)V */
    public static void addBigDecimalCreator(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = 6;
        ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self).verifyNonDup(arg1, i0, arg2);
        return;
    }

    /** addBigIntegerCreator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;Z)V */
    public static void addBigIntegerCreator(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = 4;
        ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self).verifyNonDup(arg1, i0, arg2);
        return;
    }

    /** addBooleanCreator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;Z)V */
    public static void addBooleanCreator(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = 7;
        ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self).verifyNonDup(arg1, i0, arg2);
        return;
    }

    /** addDelegatingCreator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;Z[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;I)V */
    public static void addDelegatingCreator(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object oA4 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) arg1).getParameterType(arg4);
                    arg4 = ((api.com.fasterxml.jackson.databind.JavaType) oA4).isCollectionLikeType();
                    if (arg4 == 0) { block = 3; continue; }
                case 1:
                    arg4 = 10;
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self).verifyNonDup(arg1, arg4, arg2);
                    if (iA1 == 0) { block = 5; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._arrayDelegateArgs = arg3;
                    block = 5; continue;
                case 3:
                    arg4 = 8;
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self).verifyNonDup(arg1, arg4, arg2);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._delegateArgs = arg3;
                case 5:
                    return;
            }
        }
    }

    /** addDoubleCreator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;Z)V */
    public static void addDoubleCreator(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = 5;
        ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self).verifyNonDup(arg1, i0, arg2);
        return;
    }

    /** addIntCreator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;Z)V */
    public static void addIntCreator(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self).verifyNonDup(arg1, i0, arg2);
        return;
    }

    /** addLongCreator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;Z)V */
    public static void addLongCreator(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = 3;
        ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self).verifyNonDup(arg1, i0, arg2);
        return;
    }

    /** addPropertyCreator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;Z[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)V */
    public static void addPropertyCreator(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 9;
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self).verifyNonDup(arg1, i0, arg2);
                    if (iA1 == 0) { block = 11; continue; }
                case 1:
                    iA1 = java.lang.reflect.Array.getLength(arg3);
                    arg2 = 1;
                    if (iA1 <= arg2) { block = 10; continue; }
                case 2:
                    arg1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) arg1).$init();
                    arg2 = java.lang.reflect.Array.getLength(arg3);
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (i0 >= arg2) { block = 10; continue; }
                case 4:
                    o1 = ((Object[]) arg3)[i0];
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o1).getName();
                    i2 = ((api.java.lang.String) o1).isEmpty();
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o2 = ((Object[]) arg3)[i0];
                    o2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).getInjectableValueId();
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o2 = api.java.lang.Integer.valueOf(i0);
                    o2 = ((api.java.util.HashMap) arg1).put(o1, o2);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.Integer.valueOf(i0);
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._beanDesc;
                    arg3 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).getBeanClass();
                    arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg3);
                    oA2 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) oA2, (api.java.lang.Object) arg3};
                    arg3 = "Duplicate creator property \"%s\" (index %s vs %d) for type %s ";
                    oA2 = api.java.lang.String.format(arg3, oA2);
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 10:
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._propertyBasedArgs = arg3;
                case 11:
                    return;
            }
        }
    }

    /** addStringCreator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;Z)V */
    public static void addStringCreator(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self).verifyNonDup(arg1, i0, arg2);
        return;
    }

    /** constructValueInstantiator(Lcom/fasterxml/jackson/databind/DeserializationContext;)Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public static Object constructValueInstantiator(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._creators;
        i2 = 8;
        o1 = ((Object[]) o1)[i2];
        o3 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._delegateArgs;
        o7 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._computeDelegateType(arg1, o1, o3);
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._creators;
        i3 = 10;
        o1 = ((Object[]) o1)[i3];
        o4 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._arrayDelegateArgs;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._computeDelegateType(arg1, o1, o4);
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._beanDesc;
        o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) o1).getType();
        o11 = api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) o11).$init(o0, o1);
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._creators;
        i1 = 0;
        o1 = null;
        o5 = ((Object[]) o0)[i1];
        o6 = ((Object[]) o0)[i2];
        o8 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._delegateArgs;
        i1 = 9;
        o9 = ((Object[]) o0)[i1];
        o10 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._propertyBasedArgs;
        o4 = o11;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) o4).configureFromObjectSettings(o5, o6, o7, o8, o9, o10);
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._creators;
        o0 = ((Object[]) o0)[i3];
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._arrayDelegateArgs;
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) o11).configureFromArraySettings(o0, arg1, o1);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._creators;
        i0 = 1;
        arg1 = ((Object[]) arg1)[i0];
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) o11).configureFromStringCreator(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._creators;
        i0 = 2;
        arg1 = ((Object[]) arg1)[i0];
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) o11).configureFromIntCreator(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._creators;
        i0 = 3;
        arg1 = ((Object[]) arg1)[i0];
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) o11).configureFromLongCreator(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._creators;
        i0 = 4;
        arg1 = ((Object[]) arg1)[i0];
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) o11).configureFromBigIntegerCreator(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._creators;
        i0 = 5;
        arg1 = ((Object[]) arg1)[i0];
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) o11).configureFromDoubleCreator(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._creators;
        i0 = 6;
        arg1 = ((Object[]) arg1)[i0];
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) o11).configureFromBigDecimalCreator(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._creators;
        i0 = 7;
        arg1 = ((Object[]) arg1)[i0];
        ((api.com.fasterxml.jackson.databind.deser.std.StdValueInstantiator) o11).configureFromBooleanCreator(arg1);
        return o11;
    }

    /** hasDefaultCreator()Z */
    public static int hasDefaultCreator(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._creators;
                    i1 = 0;
                    o1 = null;
                    o0 = ((Object[]) o0)[i1];
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 1;
                case 2:
                    return i1;
            }
        }
    }

    /** hasDelegatingCreator()Z */
    public static int hasDelegatingCreator(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._creators;
                    i1 = 8;
                    o0 = ((Object[]) o0)[i1];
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

    /** hasPropertyBasedCreator()Z */
    public static int hasPropertyBasedCreator(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._creators;
                    i1 = 9;
                    o0 = ((Object[]) o0)[i1];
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

    /** setDefaultCreator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;)V */
    public static void setDefaultCreator(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._creators;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._fixAccess(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams.class);
        i1 = 0;
        o1 = null;
        ((Object[]) o0)[i1] = arg1;
        return;
    }

    /** verifyNonDup(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;IZ)Z */
    public static int verifyNonDup(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = i0 << arg2;
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._hasNonDefaultCreator = i0;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._creators;
                    o2 = ((Object[]) o2)[arg2];
                    if (o2 == null) { block = 17; continue; }
                case 1:
                    i3 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._explicitCreators;
                    i3 = i3 & i1;
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    if (arg3 != 0) { block = 5; continue; }
                case 3:
                    return i4;
                case 4:
                    i3 = arg3 ^ 1;
                    if (i3 == 0) { block = 17; continue; }
                case 5:
                    o3 = ((api.java.lang.Object) o2).$getClass();
                    o5 = ((api.java.lang.Object) arg1).$getClass();
                    if (o3 != o5) { block = 17; continue; }
                case 6:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) o2).getRawParameterType(i4);
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) arg1).getRawParameterType(i4);
                    if (o3 != o5) { block = 12; continue; }
                case 7:
                    i3 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._isEnumValueOf(arg1);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    return i4;
                case 9:
                    i3 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._isEnumValueOf(o2);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    block = 17; continue;
                case 11:
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._reportDuplicateCreator(arg2, arg3, o2, arg1);
                    block = 17; continue;
                case 12:
                    i6 = ((api.java.lang.Class) o5).isAssignableFrom(o3);
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    return i4;
                case 14:
                    i3 = ((api.java.lang.Class) o3).isAssignableFrom(o5);
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._reportDuplicateCreator(arg2, arg3, o2, arg1);
                case 17:
                    if (arg3 == 0) { block = 19; continue; }
                case 18:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._explicitCreators;
                    arg3 = arg3 | i1;
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._explicitCreators = arg3;
                case 19:
                    oA3 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._creators;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) self)._fixAccess(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams.class);
                    ((Object[]) oA3)[arg2] = arg1;
                    return i0;
            }
        }
    }
}

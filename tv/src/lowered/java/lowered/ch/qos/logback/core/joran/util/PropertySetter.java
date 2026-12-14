package lowered.ch.qos.logback.core.joran.util;

/** ch.qos.logback.core.joran.util.PropertySetter */
public final class PropertySetter {
    /** [Lch/qos/logback/core/joran/util/MethodDescriptor; */
    public Object[] methodDescriptors;
    /** Ljava/lang/Object; */
    public Object obj;
    /** Ljava/lang/Class; */
    public Object objClass;
    /** [Lch/qos/logback/core/joran/util/PropertyDescriptor; */
    public Object[] propertyDescriptors;

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        ((api.ch.qos.logback.core.joran.util.PropertySetter) self).obj = arg1;
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        ((api.ch.qos.logback.core.joran.util.PropertySetter) self).objClass = arg1;
        return;
    }

    /** capitalizeFirstLetter(Ljava/lang/String;)Ljava/lang/String; */
    public static Object capitalizeFirstLetter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i1 = 0;
        o1 = null;
        i2 = 1;
        o1 = ((api.java.lang.String) arg1).substring(i1, i2);
        o3 = api.java.util.Locale.US;
        o1 = ((api.java.lang.String) o1).toUpperCase(o3);
        ((api.java.lang.StringBuilder) o0).append(o1);
        arg1 = ((api.java.lang.String) arg1).substring(i2);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** computeRawAggregationType(Ljava/lang/reflect/Method;)Lch/qos/logback/core/util/AggregationType; */
    public static Object computeRawAggregationType(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).getParameterClassForMethod(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.ch.qos.logback.core.util.AggregationType.NOT_FOUND;
                    return arg1;
                case 2:
                    iA1 = api.ch.qos.logback.core.joran.util.StringToObjectConverter.canBeBuiltFromSimpleString(arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.ch.qos.logback.core.util.AggregationType.AS_BASIC_PROPERTY;
                    return arg1;
                case 4:
                    arg1 = api.ch.qos.logback.core.util.AggregationType.AS_COMPLEX_PROPERTY;
                    return arg1;
            }
        }
    }

    /** findAdderMethod(Ljava/lang/String;)Ljava/lang/reflect/Method; */
    public static Object findAdderMethod(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).capitalizeFirstLetter(arg1);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "add";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).getMethod(arg1);
        return arg1;
    }

    /** findSetterMethod(Ljava/lang/String;)Ljava/lang/reflect/Method; */
    public static Object findSetterMethod(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.ch.qos.logback.core.joran.util.Introspector.decapitalize(arg1);
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).getPropertyDescriptor(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertyDescriptor) arg1).getWriteMethod();
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getParameterClassForMethod(Ljava/lang/reflect/Method;)Ljava/lang/Class; */
    public static Object getParameterClassForMethod(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    arg1 = ((api.java.lang.reflect.Method) arg1).getParameterTypes();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 1;
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((Object[]) arg1)[i0];
                    return arg1;
            }
        }
    }

    /** isSanityCheckSuccessful(Ljava/lang/String;Ljava/lang/reflect/Method;[Ljava/lang/Class;Ljava/lang/Object;)Z */
    public static int isSanityCheckSuccessful(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.lang.Object) arg4).$getClass();
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == i2) { block = 3; continue; }
                case 1:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "Wrong number of parameters in setter method for property [";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = "] in ";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).obj;
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                case 2:
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    return i1;
                case 3:
                    arg1 = ((Object[]) arg3)[i1];
                    arg4 = ((api.java.lang.Object) arg4).$getClass();
                    iA1 = ((api.java.lang.Class) arg1).isAssignableFrom(arg4);
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg4 = "A \"";
                    ((api.java.lang.StringBuilder) arg1).append(arg4);
                    arg4 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) arg1).append(arg4);
                    arg4 = "\" object is not assignable to a \"";
                    ((api.java.lang.StringBuilder) arg1).append(arg4);
                    arg4 = ((Object[]) arg3)[i1];
                    arg4 = ((api.java.lang.Class) arg4).getName();
                    ((api.java.lang.StringBuilder) arg1).append(arg4);
                    arg4 = "\" variable.";
                    ((api.java.lang.StringBuilder) arg1).append(arg4);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg4 = "The class \"";
                    ((api.java.lang.StringBuilder) arg1).append(arg4);
                    arg4 = ((Object[]) arg3)[i1];
                    arg4 = ((api.java.lang.Class) arg4).getName();
                    ((api.java.lang.StringBuilder) arg1).append(arg4);
                    arg4 = "\" was loaded by ";
                    ((api.java.lang.StringBuilder) arg1).append(arg4);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg4 = "[";
                    ((api.java.lang.StringBuilder) arg1).append(arg4);
                    arg3 = ((Object[]) arg3)[i1];
                    arg3 = ((api.java.lang.Class) arg3).getClassLoader();
                    ((api.java.lang.StringBuilder) arg1).append$2(arg3);
                    arg3 = "] whereas object of type ";
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg3 = "\"";
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    arg3 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    arg3 = "\" was loaded by [";
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    arg2 = ((api.java.lang.Class) arg2).getClassLoader();
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg2 = "].";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    block = 2; continue;
                case 5:
                    return i2;
            }
        }
    }

    /** isUnequivocallyInstantiable(Ljava/lang/Class;)Z */
    public static int isUnequivocallyInstantiable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.Class) arg1).isInterface();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    try {
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredConstructor(o0);
                        arg1 = ((api.java.lang.reflect.Constructor) arg1).newInstance(o0);
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    return iA1;
                case 6:
                    return i1;
            }
        }
    }

    /** addBasicProperty(Ljava/lang/String;Ljava/lang/String;)V */
    public static void addBasicProperty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).capitalizeFirstLetter(arg1);
                    o0 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).findAdderMethod(arg1);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "No adder for property [";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = "].";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                    return;
                case 4:
                    o1 = ((api.java.lang.reflect.Method) o0).getParameterTypes();
                    ((api.ch.qos.logback.core.joran.util.PropertySetter) self).isSanityCheckSuccessful(arg1, o0, o1, arg2);
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    try {
                        o2 = ((Object[]) o1)[iA1];
                        arg1 = api.ch.qos.logback.core.joran.util.StringToObjectConverter.convertArg(self, arg2, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    ((api.ch.qos.logback.core.joran.util.PropertySetter) self).invokeMethodWithSingleParameterOnThisObject(o0, arg2);
                case 8:
                    return;
                case 9:
                    arg2 = caughtError;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Conversion to type [";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    arg1 = ((Object[]) o1)[iA1];
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = "] failed. ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1, arg2);
                    return;
            }
        }
    }

    /** addComplexProperty(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void addComplexProperty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).findAdderMethod(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.java.lang.reflect.Method) o0).getParameterTypes();
                    iA1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).isSanityCheckSuccessful(arg1, o0, o1, arg2);
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    ((api.ch.qos.logback.core.joran.util.PropertySetter) self).invokeMethodWithSingleParameterOnThisObject(o0, arg2);
                    block = 5; continue;
                case 4:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Could not find method [add";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = "] in class [";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).objClass;
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = "].";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                case 5:
                    return;
            }
        }
    }

    /** computeAggregationType(Ljava/lang/String;)Lch/qos/logback/core/util/AggregationType; */
    public static Object computeAggregationType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).findAdderMethod(arg1);
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).computeRawAggregationType(o0);
                    o1 = api.ch.qos.logback.core.joran.util.PropertySetter$1.$SwitchMap$ch$qos$logback$core$util$AggregationType;
                    i2 = ((api.java.lang.Enum) o0).ordinal();
                    i1 = ((int[]) o1)[i2];
                    i2 = 1;
                    if (i1 == i2) { block = 10; continue; }
                case 2:
                    i2 = 2;
                    if (i1 == i2) { block = 9; continue; }
                case 3:
                    i2 = 3;
                    if (i1 == i2) { block = 8; continue; }
                case 4:
                    i2 = 4;
                    if (i1 == i2) { block = 7; continue; }
                case 5:
                    i2 = 5;
                    if (i1 == i2) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unexpected AggregationType ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    block = 11; continue;
                case 8:
                    arg1 = api.ch.qos.logback.core.util.AggregationType.AS_COMPLEX_PROPERTY_COLLECTION;
                    return arg1;
                case 9:
                    arg1 = api.ch.qos.logback.core.util.AggregationType.AS_BASIC_PROPERTY_COLLECTION;
                    return arg1;
                case 10:
                    arg1 = api.ch.qos.logback.core.util.AggregationType.NOT_FOUND;
                    return arg1;
                case 11:
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).findSetterMethod(arg1);
                    if (arg1 == null) { block = 13; continue; }
                case 12:
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).computeRawAggregationType(arg1);
                    return arg1;
                case 13:
                    arg1 = api.ch.qos.logback.core.util.AggregationType.NOT_FOUND;
                    return arg1;
            }
        }
    }

    /** getAnnotation(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/reflect/Method;)Ljava/lang/annotation/Annotation; */
    public static Object getAnnotation(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.reflect.Method) arg3).getAnnotation(arg2);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getByConcreteType(Ljava/lang/String;Ljava/lang/reflect/Method;)Ljava/lang/Class; */
    public static Object getByConcreteType(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).getParameterClassForMethod(arg2);
                    iA2 = 0;
                    arg2 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    i0 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).isUnequivocallyInstantiable(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    return arg2;
            }
        }
    }

    /** getClassNameViaImplicitRules(Ljava/lang/String;Lch/qos/logback/core/util/AggregationType;Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry;)Ljava/lang/Class; */
    public static Object getClassNameViaImplicitRules(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).obj;
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    arg3 = ((api.ch.qos.logback.core.joran.spi.DefaultNestedComponentRegistry) arg3).findDefaultComponentType(o0, arg1);
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    return arg3;
                case 2:
                    arg2 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).getRelevantMethod(arg1, arg2);
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    arg3 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).getDefaultClassNameByAnnonation(arg1, arg2);
                    if (arg3 == null) { block = 6; continue; }
                case 5:
                    return arg3;
                case 6:
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).getByConcreteType(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** getDefaultClassNameByAnnonation(Ljava/lang/String;Ljava/lang/reflect/Method;)Ljava/lang/Class; */
    public static Object getDefaultClassNameByAnnonation(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.core.joran.spi.DefaultClass.class;
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).getAnnotation(arg1, o0, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.joran.spi.DefaultClass.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.ch.qos.logback.core.joran.spi.DefaultClass) arg1).value();
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getMethod(Ljava/lang/String;)Ljava/lang/reflect/Method; */
    public static Object getMethod(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).methodDescriptors;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.joran.util.PropertySetter) self).introspect();
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).methodDescriptors;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 7; continue; }
                case 4:
                    o1 = ((Object[]) o1)[i0];
                    o1 = ((api.ch.qos.logback.core.joran.util.MethodDescriptor) o1).getName();
                    i1 = ((api.java.lang.String) arg1).$equals(o1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).methodDescriptors;
                    arg1 = ((Object[]) arg1)[i0];
                    arg1 = ((api.ch.qos.logback.core.joran.util.MethodDescriptor) arg1).getMethod();
                    return arg1;
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getObj()Ljava/lang/Object; */
    public static Object getObj(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).obj;
        return o0;
    }

    /** getObjClass()Ljava/lang/Class; */
    public static Object getObjClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).objClass;
        return o0;
    }

    /** getPropertyDescriptor(Ljava/lang/String;)Lch/qos/logback/core/joran/util/PropertyDescriptor; */
    public static Object getPropertyDescriptor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).propertyDescriptors;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.joran.util.PropertySetter) self).introspect();
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).propertyDescriptors;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 7; continue; }
                case 4:
                    o1 = ((Object[]) o1)[i0];
                    o1 = ((api.ch.qos.logback.core.joran.util.PropertyDescriptor) o1).getName();
                    i1 = ((api.java.lang.String) arg1).$equals(o1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).propertyDescriptors;
                    arg1 = ((Object[]) arg1)[i0];
                    return arg1;
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getRelevantMethod(Ljava/lang/String;Lch/qos/logback/core/util/AggregationType;)Ljava/lang/reflect/Method; */
    public static Object getRelevantMethod(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).capitalizeFirstLetter(arg1);
                    o0 = api.ch.qos.logback.core.util.AggregationType.AS_COMPLEX_PROPERTY_COLLECTION;
                    if (arg2 != o0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).findAdderMethod(arg1);
                    block = 4; continue;
                case 2:
                    o0 = api.ch.qos.logback.core.util.AggregationType.AS_COMPLEX_PROPERTY;
                    if (arg2 != o0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).findSetterMethod(arg1);
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = " not allowed here";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** introspect()V */
    public static void introspect(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).objClass;
                        o0 = api.ch.qos.logback.core.joran.util.Introspector.getPropertyDescriptors(o0);
                        ((api.ch.qos.logback.core.joran.util.PropertySetter) self).propertyDescriptors = o0;
                        o0 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).objClass;
                        o0 = api.ch.qos.logback.core.joran.util.Introspector.getMethodDescriptors(o0);
                        ((api.ch.qos.logback.core.joran.util.PropertySetter) self).methodDescriptors = o0;
                    } catch (caught.api.ch.qos.logback.core.joran.util.IntrospectionException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to introspect ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).obj;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = ": ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = ((api.java.lang.Throwable) o0).getMessage();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    i0 = 0;
                    o0 = null;
                    o1 = new api.ch.qos.logback.core.joran.util.PropertyDescriptor[i0];
                    ((api.ch.qos.logback.core.joran.util.PropertySetter) self).propertyDescriptors = o1;
                    o0 = new api.ch.qos.logback.core.joran.util.MethodDescriptor[i0];
                    ((api.ch.qos.logback.core.joran.util.PropertySetter) self).methodDescriptors = o0;
                case 3:
                    return;
            }
        }
    }

    /** invokeMethodWithSingleParameterOnThisObject(Ljava/lang/reflect/Method;Ljava/lang/Object;)V */
    public static void invokeMethodWithSingleParameterOnThisObject(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) arg2).$getClass();
                case 1:
                    try {
                        o1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).obj;
                        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                        ((api.java.lang.reflect.Method) arg1).invoke(o1, arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not invoke method ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.reflect.Method) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " in class ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).obj;
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " with parameter of type ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.Class) o0).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1, arg2);
                case 4:
                    return;
            }
        }
    }

    /** setComplexProperty(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void setComplexProperty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.core.joran.util.Introspector.decapitalize(arg1);
                    o0 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).getPropertyDescriptor(o0);
                    o1 = "] in ";
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Could not find PropertyDescriptor for [";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).objClass;
                case 2:
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    return;
                case 3:
                    o0 = ((api.ch.qos.logback.core.joran.util.PropertyDescriptor) o0).getWriteMethod();
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Not setter method for property [";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).obj;
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    block = 2; continue;
                case 5:
                    o1 = ((api.java.lang.reflect.Method) o0).getParameterTypes();
                    iA1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).isSanityCheckSuccessful(arg1, o0, o1, arg2);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    try {
                        ((api.ch.qos.logback.core.joran.util.PropertySetter) self).invokeMethodWithSingleParameterOnThisObject(o0, arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = caughtError;
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Could not set component ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).obj;
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    o0 = " for parent component ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).obj;
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg2, arg1);
                case 10:
                    return;
            }
        }
    }

    /** setProperty(Lch/qos/logback/core/joran/util/PropertyDescriptor;Ljava/lang/String;Ljava/lang/String;)V */
    public static void setProperty(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Conversion to type [";
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertyDescriptor) arg1).getWriteMethod();
                    if (arg1 == null) { block = 11; continue; }
                case 1:
                    arg2 = ((api.java.lang.reflect.Method) arg1).getParameterTypes();
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    i2 = 1;
                    if (i1 != i2) { block = 10; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    try {
                        o2 = ((Object[]) arg2)[i1];
                        arg3 = api.ch.qos.logback.core.joran.util.StringToObjectConverter.convertArg(self, arg3, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    if (arg3 == null) { block = 8; continue; }
                case 5:
                    try {
                        arg2 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).obj;
                        arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                        ((api.java.lang.reflect.Method) arg1).invoke(arg2, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return;
                case 7:
                    arg1 = caughtError;
                    arg2 = api.ch.qos.logback.core.util.PropertySetterException.$allocate();
                    ((api.ch.qos.logback.core.util.PropertySetterException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 8:
                    arg1 = api.ch.qos.logback.core.util.PropertySetterException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    arg2 = ((Object[]) arg2)[i1];
                    ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                    arg2 = "] failed.";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.ch.qos.logback.core.util.PropertySetterException) arg1).$init$2(arg2);
                    throw (Throwable) arg1;
                case 9:
                    arg1 = caughtError;
                    arg3 = api.ch.qos.logback.core.util.PropertySetterException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    arg2 = ((Object[]) arg2)[i1];
                    ((api.java.lang.StringBuilder) o2).append$2(arg2);
                    arg2 = "] failed. ";
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.util.PropertySetterException) arg3).$init(arg2, arg1);
                    throw (Throwable) arg3;
                case 10:
                    arg1 = api.ch.qos.logback.core.util.PropertySetterException.$allocate();
                    arg2 = "#params for setter != 1";
                    ((api.ch.qos.logback.core.util.PropertySetterException) arg1).$init$2(arg2);
                    throw (Throwable) arg1;
                case 11:
                    arg1 = api.ch.qos.logback.core.util.PropertySetterException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "No setter for property [";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = "].";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.ch.qos.logback.core.util.PropertySetterException) arg1).$init$2(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setProperty(Ljava/lang/String;Ljava/lang/String;)V */
    public static void setProperty$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.ch.qos.logback.core.joran.util.Introspector.decapitalize(arg1);
                    o0 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).getPropertyDescriptor(arg1);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "No such property [";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = "] in ";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.ch.qos.logback.core.joran.util.PropertySetter) self).objClass;
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ".";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    block = 7; continue;
                case 4:
                    try {
                        ((api.ch.qos.logback.core.joran.util.PropertySetter) self).setProperty(o0, arg1, arg2);
                    } catch (caught.api.ch.qos.logback.core.util.PropertySetterException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to set property [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "] to value \"";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg1 = "\". ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1, o0);
                case 7:
                    return;
            }
        }
    }
}

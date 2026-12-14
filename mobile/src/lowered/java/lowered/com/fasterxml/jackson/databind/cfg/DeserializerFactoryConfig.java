package lowered.com.fasterxml.jackson.databind.cfg;

/** com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig */
public final class DeserializerFactoryConfig {
    /** [Lcom/fasterxml/jackson/databind/deser/KeyDeserializers; */
    public static Object[] DEFAULT_KEY_DESERIALIZERS;
    /** [Lcom/fasterxml/jackson/databind/AbstractTypeResolver; */
    public static Object[] NO_ABSTRACT_TYPE_RESOLVERS;
    /** [Lcom/fasterxml/jackson/databind/deser/Deserializers; */
    public static Object[] NO_DESERIALIZERS;
    /** [Lcom/fasterxml/jackson/databind/deser/BeanDeserializerModifier; */
    public static Object[] NO_MODIFIERS;
    /** [Lcom/fasterxml/jackson/databind/deser/ValueInstantiators; */
    public static Object[] NO_VALUE_INSTANTIATORS;
    public static final long serialVersionUID = 1L;
    /** [Lcom/fasterxml/jackson/databind/AbstractTypeResolver; */
    public Object[] _abstractTypeResolvers;
    /** [Lcom/fasterxml/jackson/databind/deser/Deserializers; */
    public Object[] _additionalDeserializers;
    /** [Lcom/fasterxml/jackson/databind/deser/KeyDeserializers; */
    public Object[] _additionalKeyDeserializers;
    /** [Lcom/fasterxml/jackson/databind/deser/BeanDeserializerModifier; */
    public Object[] _modifiers;
    /** [Lcom/fasterxml/jackson/databind/deser/ValueInstantiators; */
    public Object[] _valueInstantiators;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        i0 = 0;
        o0 = null;
        o1 = new api.com.fasterxml.jackson.databind.deser.Deserializers[i0];
        api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig.NO_DESERIALIZERS = o1;
        o1 = new api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier[i0];
        api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig.NO_MODIFIERS = o1;
        o1 = new api.com.fasterxml.jackson.databind.AbstractTypeResolver[i0];
        api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig.NO_ABSTRACT_TYPE_RESOLVERS = o1;
        o1 = new api.com.fasterxml.jackson.databind.deser.ValueInstantiators[i0];
        api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig.NO_VALUE_INSTANTIATORS = o1;
        o1 = api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializers.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializers) o1).$init();
        i2 = 1;
        o2 = new api.com.fasterxml.jackson.databind.deser.KeyDeserializers[i2];
        ((Object[]) o2)[i0] = o1;
        api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig.DEFAULT_KEY_DESERIALIZERS = o2;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** <init>([Lcom/fasterxml/jackson/databind/deser/Deserializers;[Lcom/fasterxml/jackson/databind/deser/KeyDeserializers;[Lcom/fasterxml/jackson/databind/deser/BeanDeserializerModifier;[Lcom/fasterxml/jackson/databind/AbstractTypeResolver;[Lcom/fasterxml/jackson/databind/deser/ValueInstantiators;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig.NO_DESERIALIZERS;
                case 2:
                    ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._additionalDeserializers = arg1;
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    arg2 = api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig.DEFAULT_KEY_DESERIALIZERS;
                case 4:
                    ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._additionalKeyDeserializers = arg2;
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    arg3 = api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig.NO_MODIFIERS;
                case 6:
                    ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._modifiers = arg3;
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    arg4 = api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig.NO_ABSTRACT_TYPE_RESOLVERS;
                case 8:
                    ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._abstractTypeResolvers = arg4;
                    if (arg5 != null) { block = 10; continue; }
                case 9:
                    arg5 = api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig.NO_VALUE_INSTANTIATORS;
                case 10:
                    ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._valueInstantiators = arg5;
                    return;
            }
        }
    }

    /** abstractTypeResolvers()Ljava/lang/Iterable; */
    public static Object abstractTypeResolvers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.util.ArrayIterator.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._abstractTypeResolvers;
        ((api.com.fasterxml.jackson.databind.util.ArrayIterator) o0).$init(o1);
        return o0;
    }

    /** deserializerModifiers()Ljava/lang/Iterable; */
    public static Object deserializerModifiers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.util.ArrayIterator.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._modifiers;
        ((api.com.fasterxml.jackson.databind.util.ArrayIterator) o0).$init(o1);
        return o0;
    }

    /** deserializers()Ljava/lang/Iterable; */
    public static Object deserializers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.util.ArrayIterator.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._additionalDeserializers;
        ((api.com.fasterxml.jackson.databind.util.ArrayIterator) o0).$init(o1);
        return o0;
    }

    /** hasAbstractTypeResolvers()Z */
    public static int hasAbstractTypeResolvers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._abstractTypeResolvers;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 <= 0) { block = 2; continue; }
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

    /** hasDeserializerModifiers()Z */
    public static int hasDeserializerModifiers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._modifiers;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 <= 0) { block = 2; continue; }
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

    /** hasDeserializers()Z */
    public static int hasDeserializers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._additionalDeserializers;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 <= 0) { block = 2; continue; }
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

    /** hasKeyDeserializers()Z */
    public static int hasKeyDeserializers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._additionalKeyDeserializers;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 <= 0) { block = 2; continue; }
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

    /** hasValueInstantiators()Z */
    public static int hasValueInstantiators(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._valueInstantiators;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 <= 0) { block = 2; continue; }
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

    /** keyDeserializers()Ljava/lang/Iterable; */
    public static Object keyDeserializers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.util.ArrayIterator.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._additionalKeyDeserializers;
        ((api.com.fasterxml.jackson.databind.util.ArrayIterator) o0).$init(o1);
        return o0;
    }

    /** valueInstantiators()Ljava/lang/Iterable; */
    public static Object valueInstantiators(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.util.ArrayIterator.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._valueInstantiators;
        ((api.com.fasterxml.jackson.databind.util.ArrayIterator) o0).$init(o1);
        return o0;
    }

    /** withAbstractTypeResolver(Lcom/fasterxml/jackson/databind/AbstractTypeResolver;)Lcom/fasterxml/jackson/databind/cfg/DeserializerFactoryConfig; */
    public static Object withAbstractTypeResolver(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._abstractTypeResolvers;
                    arg1 = api.com.fasterxml.jackson.databind.util.ArrayBuilders.insertInListNoDup(o0, arg1);
                    o4 = arg1;
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.AbstractTypeResolver[].class);
                    arg1 = api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._additionalDeserializers;
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._additionalKeyDeserializers;
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._modifiers;
                    o5 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._valueInstantiators;
                    o0 = arg1;
                    ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).$init(o1, o2, o3, o4, o5);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Cannot pass null resolver";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** withAdditionalDeserializers(Lcom/fasterxml/jackson/databind/deser/Deserializers;)Lcom/fasterxml/jackson/databind/cfg/DeserializerFactoryConfig; */
    public static Object withAdditionalDeserializers(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._additionalDeserializers;
                    arg1 = api.com.fasterxml.jackson.databind.util.ArrayBuilders.insertInListNoDup(o0, arg1);
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.deser.Deserializers[].class);
                    arg1 = api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._additionalKeyDeserializers;
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._modifiers;
                    o4 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._abstractTypeResolvers;
                    o5 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._valueInstantiators;
                    o0 = arg1;
                    ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).$init(o1, o2, o3, o4, o5);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Cannot pass null Deserializers";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** withAdditionalKeyDeserializers(Lcom/fasterxml/jackson/databind/deser/KeyDeserializers;)Lcom/fasterxml/jackson/databind/cfg/DeserializerFactoryConfig; */
    public static Object withAdditionalKeyDeserializers(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._additionalKeyDeserializers;
                    arg1 = api.com.fasterxml.jackson.databind.util.ArrayBuilders.insertInListNoDup(o0, arg1);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.KeyDeserializers[].class);
                    arg1 = api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._additionalDeserializers;
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._modifiers;
                    o4 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._abstractTypeResolvers;
                    o5 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._valueInstantiators;
                    o0 = arg1;
                    ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).$init(o1, o2, o3, o4, o5);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Cannot pass null KeyDeserializers";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** withDeserializerModifier(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerModifier;)Lcom/fasterxml/jackson/databind/cfg/DeserializerFactoryConfig; */
    public static Object withDeserializerModifier(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._modifiers;
                    arg1 = api.com.fasterxml.jackson.databind.util.ArrayBuilders.insertInListNoDup(o0, arg1);
                    o3 = arg1;
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier[].class);
                    arg1 = api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._additionalDeserializers;
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._additionalKeyDeserializers;
                    o4 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._abstractTypeResolvers;
                    o5 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._valueInstantiators;
                    o0 = arg1;
                    ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).$init(o1, o2, o3, o4, o5);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Cannot pass null modifier";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** withValueInstantiators(Lcom/fasterxml/jackson/databind/deser/ValueInstantiators;)Lcom/fasterxml/jackson/databind/cfg/DeserializerFactoryConfig; */
    public static Object withValueInstantiators(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._valueInstantiators;
                    arg1 = api.com.fasterxml.jackson.databind.util.ArrayBuilders.insertInListNoDup(o0, arg1);
                    o5 = arg1;
                    o5 = bridge.Runtime.cast(o5, api.com.fasterxml.jackson.databind.deser.ValueInstantiators[].class);
                    arg1 = api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._additionalDeserializers;
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._additionalKeyDeserializers;
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._modifiers;
                    o4 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) self)._abstractTypeResolvers;
                    o0 = arg1;
                    ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).$init(o1, o2, o3, o4, o5);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Cannot pass null resolver";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}

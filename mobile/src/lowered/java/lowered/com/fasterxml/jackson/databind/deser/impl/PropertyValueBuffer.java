package lowered.com.fasterxml.jackson.databind.deser.impl;

/** PropertyValueBuffer.java (com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) */
public final class PropertyValueBuffer {
    /** Lcom/fasterxml/jackson/databind/deser/impl/PropertyValue; */
    public Object _buffered;
    /** Lcom/fasterxml/jackson/databind/DeserializationContext; */
    public Object _context;
    /** [Ljava/lang/Object; */
    public Object[] _creatorParameters;
    /** Ljava/lang/Object; */
    public Object _idValue;
    /** Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader; */
    public Object _objectIdReader;
    public int _paramsNeeded;
    public int _paramsSeen;
    /** Ljava/util/BitSet; */
    public Object _paramsSeenBig;
    /** Lcom/fasterxml/jackson/core/JsonParser; */
    public Object _parser;

    /** <init>(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;ILcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._parser = arg1;
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._context = arg2;
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._paramsNeeded = arg3;
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._objectIdReader = arg4;
                    arg1 = new api.java.lang.Object[arg3];
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._creatorParameters = arg1;
                    iA1 = 32;
                    if (arg3 >= iA1) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._paramsSeenBig = arg1;
                    block = 3; continue;
                case 2:
                    arg1 = api.java.util.BitSet.$allocate();
                    ((api.java.util.BitSet) arg1).$init();
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._paramsSeenBig = arg1;
                case 3:
                    return;
            }
        }
    }

    /** _findMissing(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Ljava/lang/Object; */
    public static Object _findMissing(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getInjectableValueId();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._context;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getInjectableValueId();
                    i2 = 0;
                    o2 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).findInjectableValue(o1, arg1, o2);
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) arg1).isRequired();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._context;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getName();
                    i2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getCreatorIndex();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o2 = "Missing required creator property \'%s\' (index %d)";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).reportInputMismatch$3(arg1, o2, o1);
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._context;
                    o1 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_MISSING_CREATOR_PROPERTIES;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).isEnabled$2(o1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._context;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getName();
                    i2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getCreatorIndex();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o2 = "Missing creator property \'%s\' (index %d); `DeserializationFeature.FAIL_ON_MISSING_CREATOR_PROPERTIES` enabled";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).reportInputMismatch$3(arg1, o2, o1);
                case 6:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getNullValueProvider();
                        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._context;
                        o0 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) o0).getNullValue(o1);
                        if (o0 == null) { block = 8; continue; }
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        return o0;
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getValueDeserializer();
                        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._context;
                        arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).getNullValue(o1);
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    return arg1;
                case 10:
                    o0 = caughtError;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getMember();
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o1).getDeclaringClass();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getName();
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) o0).prependPath(o1, arg1);
                case 12:
                    throw (Throwable) o0;
            }
        }
    }

    /** assignParameter(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Ljava/lang/Object;)Z */
    public static int assignParameter(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getCreatorIndex();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._creatorParameters;
                    ((Object[]) o0)[iA1] = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._paramsSeenBig;
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg2 != null) { block = 7; continue; }
                case 1:
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._paramsSeen;
                    iA1 = i1 << iA1;
                    iA1 = iA1 | iA2;
                    if (iA2 == iA1) { block = 9; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._paramsSeen = iA1;
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._paramsNeeded;
                    iA1 = iA1 - i1;
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._paramsNeeded = iA1;
                    if (iA1 > 0) { block = 9; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._objectIdReader;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._idValue;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    i0 = i1;
                case 6:
                    return i0;
                case 7:
                    iA2 = ((api.java.util.BitSet) arg2).get(iA1);
                    if (iA2 != 0) { block = 9; continue; }
                case 8:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._paramsSeenBig;
                    ((api.java.util.BitSet) arg2).set(iA1);
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._paramsNeeded;
                    iA1 = iA1 - i1;
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._paramsNeeded = iA1;
                case 9:
                    return i0;
            }
        }
    }

    /** bufferAnyProperty(Lcom/fasterxml/jackson/databind/deser/SettableAnyProperty;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void bufferAnyProperty(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.PropertyValue$Any.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._buffered;
        ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValue$Any) o0).$init(o1, arg3, arg1, arg2);
        ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._buffered = o0;
        return;
    }

    /** bufferMapProperty(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void bufferMapProperty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.PropertyValue$Map.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._buffered;
        ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValue$Map) o0).$init(o1, arg2, arg1);
        ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._buffered = o0;
        return;
    }

    /** bufferProperty(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Ljava/lang/Object;)V */
    public static void bufferProperty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.PropertyValue$Regular.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._buffered;
        ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValue$Regular) o0).$init(o1, arg2, arg1);
        ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._buffered = o0;
        return;
    }

    /** buffered()Lcom/fasterxml/jackson/databind/deser/impl/PropertyValue; */
    public static Object buffered(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._buffered;
        return o0;
    }

    /** getParameter(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Ljava/lang/Object; */
    public static Object getParameter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self).hasParameter(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._creatorParameters;
                    i1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getCreatorIndex();
                    o0 = ((Object[]) o0)[i1];
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._creatorParameters;
                    i1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getCreatorIndex();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._findMissing(arg1);
                    ((Object[]) o0)[i1] = o2;
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 6; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._context;
                    o2 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_NULL_CREATOR_PROPERTIES;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o1).isEnabled$2(o2);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._context;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getName();
                    i2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getCreatorIndex();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o2 = "Null value for creator property \'%s\' (index %d); `DeserializationFeature.FAIL_ON_NULL_FOR_CREATOR_PARAMETERS` enabled";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).reportInputMismatch$3(arg1, o2, o1);
                    return arg1;
                case 6:
                    return o0;
            }
        }
    }

    /** getParameters([Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)[Ljava/lang/Object; */
    public static Object getParameters(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._paramsNeeded;
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 10; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._paramsSeenBig;
                    if (o0 != null) { block = 7; continue; }
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._paramsSeen;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._creatorParameters;
                    i2 = java.lang.reflect.Array.getLength(o2);
                    i3 = i1;
                case 3:
                    if (i3 >= i2) { block = 10; continue; }
                case 4:
                    i4 = i0 & 1;
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._creatorParameters;
                    o5 = ((Object[]) arg1)[i3];
                    o5 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._findMissing(o5);
                    ((Object[]) o4)[i3] = o5;
                case 6:
                    i3 = i3 + 1;
                    i0 = i0 >> 1;
                    block = 3; continue;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._creatorParameters;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i2 = i1;
                case 8:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._paramsSeenBig;
                    i2 = ((api.java.util.BitSet) o3).nextClearBit(i2);
                    if (i2 >= i0) { block = 10; continue; }
                case 9:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._creatorParameters;
                    o4 = ((Object[]) arg1)[i2];
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._findMissing(o4);
                    ((Object[]) o3)[i2] = o4;
                    i2 = i2 + 1;
                    block = 8; continue;
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._context;
                    o2 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_NULL_CREATOR_PROPERTIES;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).isEnabled$2(o2);
                    if (i0 == 0) { block = 15; continue; }
                case 11:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i0) { block = 15; continue; }
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._creatorParameters;
                    o0 = ((Object[]) o0)[i1];
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    o0 = ((Object[]) arg1)[i1];
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._context;
                    o3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).getName();
                    o4 = ((Object[]) arg1)[i1];
                    i4 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o4).getCreatorIndex();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3, (api.java.lang.Object) o4};
                    o4 = "Null value for creator property \'%s\' (index %d); `DeserializationFeature.FAIL_ON_NULL_FOR_CREATOR_PARAMETERS` enabled";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) o2).reportInputMismatch$3(o0, o4, o3);
                case 14:
                    i1 = i1 + 1;
                    block = 11; continue;
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._creatorParameters;
                    return arg1;
            }
        }
    }

    /** handleIdValue(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object handleIdValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._objectIdReader;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._idValue;
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) o0).generator;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) o0).resolver;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findObjectId(o1, o2, o0);
                    ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) arg1).bindItem(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._objectIdReader;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) arg1).idProperty;
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._idValue;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).setAndReturn(arg2, o0);
                    return arg1;
                case 4:
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportUnresolvedObjectId(o0, arg2);
                case 5:
                    return arg2;
            }
        }
    }

    /** hasParameter(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Z */
    public static int hasParameter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._paramsSeenBig;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._paramsSeen;
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getCreatorIndex();
                    iA1 = i0 >> iA1;
                    i0 = 1;
                    iA1 = iA1 & i0;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
                case 5:
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getCreatorIndex();
                    iA1 = ((api.java.util.BitSet) o0).get(iA1);
                    return iA1;
            }
        }
    }

    /** isComplete()Z */
    public static int isComplete(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._paramsNeeded;
                    if (i0 > 0) { block = 2; continue; }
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

    /** readIdProperty(Ljava/lang/String;)Z */
    public static int readIdProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._objectIdReader;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) o0).propertyName;
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).getSimpleName();
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._objectIdReader;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._parser;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._context;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) arg1).readObjectReference(o0, o1);
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer) self)._idValue = arg1;
                    iA1 = 1;
                    return iA1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }
}

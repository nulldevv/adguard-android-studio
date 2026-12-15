package lowered.com.fasterxml.jackson.databind;

/** MappingIterator.java (com.fasterxml.jackson.databind.MappingIterator) */
public final class MappingIterator {
    /** Lcom/fasterxml/jackson/databind/MappingIterator; */
    public static Object EMPTY_ITERATOR;
    public static final int STATE_CLOSED = 0;
    public static final int STATE_HAS_VALUE = 3;
    public static final int STATE_MAY_HAVE_VALUE = 2;
    public static final int STATE_NEED_RESYNC = 1;
    public boolean _closeParser;
    /** Lcom/fasterxml/jackson/databind/DeserializationContext; */
    public Object _context;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _deserializer;
    /** Lcom/fasterxml/jackson/core/JsonParser; */
    public Object _parser;
    /** Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public Object _seqContext;
    public int _state;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _type;
    /** Ljava/lang/Object; */
    public Object _updatedValue;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o7 = api.com.fasterxml.jackson.databind.MappingIterator.$allocate();
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = o7;
        ((api.com.fasterxml.jackson.databind.MappingIterator) o0).$init(o1, o2, o3, o4, i5, o6);
        api.com.fasterxml.jackson.databind.MappingIterator.EMPTY_ITERATOR = o7;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JsonDeserializer;ZLjava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.com.fasterxml.jackson.databind.MappingIterator) self)._type = arg1;
                    ((api.com.fasterxml.jackson.databind.MappingIterator) self)._parser = arg2;
                    ((api.com.fasterxml.jackson.databind.MappingIterator) self)._context = arg3;
                    ((api.com.fasterxml.jackson.databind.MappingIterator) self)._deserializer = arg4;
                    ((api.com.fasterxml.jackson.databind.MappingIterator) self)._closeParser = arg5;
                    iA1 = 0;
                    arg1 = null;
                    if (arg6 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.MappingIterator) self)._updatedValue = arg1;
                    block = 3; continue;
                case 2:
                    ((api.com.fasterxml.jackson.databind.MappingIterator) self)._updatedValue = arg6;
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.databind.MappingIterator) self)._seqContext = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.databind.MappingIterator) self)._state = iA1;
                    block = 12; continue;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg2).getParsingContext();
                    if (arg5 == 0) { block = 8; continue; }
                case 6:
                    iA3 = ((api.com.fasterxml.jackson.core.JsonParser) arg2).isExpectedStartArrayToken();
                    if (iA3 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg2).clearCurrentToken();
                    block = 11; continue;
                case 8:
                    arg2 = ((api.com.fasterxml.jackson.core.JsonParser) arg2).currentToken();
                    arg3 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (arg2 == arg3) { block = 10; continue; }
                case 9:
                    arg3 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (arg2 != arg3) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) arg1).getParent();
                case 11:
                    ((api.com.fasterxml.jackson.databind.MappingIterator) self)._seqContext = arg1;
                    iA1 = 2;
                    ((api.com.fasterxml.jackson.databind.MappingIterator) self)._state = iA1;
                case 12:
                    return;
            }
        }
    }

    /** emptyIterator()Lcom/fasterxml/jackson/databind/MappingIterator; */
    public static Object emptyIterator() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.MappingIterator.EMPTY_ITERATOR;
        return o0;
    }

    /** _handleIOException(Ljava/io/IOException;)Ljava/lang/Object; */
    public static Object _handleIOException(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.RuntimeException.$allocate();
        o1 = ((api.java.lang.Throwable) arg1).getMessage();
        ((api.java.lang.RuntimeException) o0).$init(o1, arg1);
        throw (Throwable) o0;
    }

    /** _handleMappingException(Lcom/fasterxml/jackson/databind/JsonMappingException;)Ljava/lang/Object; */
    public static Object _handleMappingException(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.RuntimeJsonMappingException.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.JsonMappingException) arg1).getMessage();
        ((api.com.fasterxml.jackson.databind.RuntimeJsonMappingException) o0).$init(o1, arg1);
        throw (Throwable) o0;
    }

    /** _resync()V */
    public static void _resync(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._parser;
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getParsingContext();
                    o2 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._seqContext;
                    if (o1 != o2) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) o0).nextToken();
                    o2 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o1 == o2) { block = 11; continue; }
                case 3:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o1 != o2) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o1 == o2) { block = 10; continue; }
                case 6:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o1 != o2) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    if (o1 != null) { block = 2; continue; }
                case 9:
                    return;
                case 10:
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).skipChildren();
                    block = 2; continue;
                case 11:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getParsingContext();
                    o2 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._seqContext;
                    if (o1 != o2) { block = 2; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).clearCurrentToken();
                    return;
            }
        }
    }

    /** _throwNoSuchElement()Ljava/lang/Object; */
    public static Object _throwNoSuchElement(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.NoSuchElementException.$allocate();
        ((api.java.util.NoSuchElementException) o0).$init();
        throw (Throwable) o0;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._state;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.MappingIterator) self)._state = i0;
                    o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._parser;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).close();
                case 3:
                    return;
            }
        }
    }

    /** getCurrentLocation()Lcom/fasterxml/jackson/core/JsonLocation; */
    public static Object getCurrentLocation(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._parser;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getCurrentLocation();
        return o0;
    }

    /** getParser()Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object getParser(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._parser;
        return o0;
    }

    /** getParserSchema()Lcom/fasterxml/jackson/core/FormatSchema; */
    public static Object getParserSchema(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._parser;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getSchema();
        return o0;
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self).hasNextValue();
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return i0;
                case 2:
                    o0 = caughtError;
                    o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._handleIOException(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    return i0;
                case 3:
                    o0 = caughtError;
                    o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._handleMappingException(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    return i0;
            }
        }
    }

    /** hasNextValue()Z */
    public static int hasNextValue(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._state;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 13; continue; }
                case 1:
                    i2 = 1;
                    if (i0 == i2) { block = 4; continue; }
                case 2:
                    i3 = 2;
                    if (i0 == i3) { block = 5; continue; }
                case 3:
                    return i2;
                case 4:
                    ((api.com.fasterxml.jackson.databind.MappingIterator) self)._resync();
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._parser;
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).currentToken();
                    if (o0 != null) { block = 12; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._parser;
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).nextToken();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o3 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o0 != o3) { block = 12; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.databind.MappingIterator) self)._state = i1;
                    i0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._closeParser;
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._parser;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).close();
                case 11:
                    return i1;
                case 12:
                    i0 = 3;
                    ((api.com.fasterxml.jackson.databind.MappingIterator) self)._state = i0;
                    return i2;
                case 13:
                    return i1;
            }
        }
    }

    /** next()Ljava/lang/Object; */
    public static Object next(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self).nextValue();
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = caughtError;
                    o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._handleIOException(o0);
                    return o0;
                case 3:
                    o0 = caughtError;
                    o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._handleMappingException(o0);
                    return o0;
            }
        }
    }

    /** nextValue()Ljava/lang/Object; */
    public static Object nextValue(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._state;
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    i1 = 2;
                    i2 = 1;
                    if (i0 == i2) { block = 4; continue; }
                case 2:
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self).hasNextValue();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._throwNoSuchElement();
                    return o0;
                case 6:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._updatedValue;
                        if (o0 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._deserializer;
                        o3 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._parser;
                        o4 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._context;
                        o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(o3, o4);
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o3 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._deserializer;
                        o4 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._parser;
                        o5 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._context;
                        ((api.com.fasterxml.jackson.databind.JsonDeserializer) o3).deserialize(o4, o5, o0);
                        o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._updatedValue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    ((api.com.fasterxml.jackson.databind.MappingIterator) self)._state = i1;
                    o1 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._parser;
                    ((api.com.fasterxml.jackson.core.JsonParser) o1).clearCurrentToken();
                    return o0;
                case 11:
                    ((api.com.fasterxml.jackson.databind.MappingIterator) self)._state = i2;
                    o1 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._parser;
                    ((api.com.fasterxml.jackson.core.JsonParser) o1).clearCurrentToken();
                    throw (Throwable) o0;
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self)._throwNoSuchElement();
                    return o0;
            }
        }
    }

    /** readAll(Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object readAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self).hasNextValue();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self).nextValue();
                    ((api.java.util.Collection) arg1).add(o0);
                    block = 0; continue;
                case 2:
                    return arg1;
            }
        }
    }

    /** readAll()Ljava/util/List; */
    public static Object readAll$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self).readAll(o0);
        return o0;
    }

    /** readAll(Ljava/util/List;)Ljava/util/List; */
    public static Object readAll$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self).hasNextValue();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.MappingIterator) self).nextValue();
                    ((api.java.util.List) arg1).add(o0);
                    block = 0; continue;
                case 2:
                    return arg1;
            }
        }
    }

    /** remove()V */
    public static void remove(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) o0).$init();
        throw (Throwable) o0;
    }
}

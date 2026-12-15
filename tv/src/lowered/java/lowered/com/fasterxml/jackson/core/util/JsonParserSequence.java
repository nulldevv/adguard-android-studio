package lowered.com.fasterxml.jackson.core.util;

/** JsonParserSequence.java (com.fasterxml.jackson.core.util.JsonParserSequence) */
public final class JsonParserSequence {
    public boolean _checkForExistingToken;
    public boolean _hasToken;
    public int _nextParserIndex;
    /** [Lcom/fasterxml/jackson/core/JsonParser; */
    public Object[] _parsers;

    /** <init>(Z[Lcom/fasterxml/jackson/core/JsonParser;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = ((Object[]) arg2)[i0];
                    ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).$init(o1);
                    ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self)._checkForExistingToken = arg1;
                    i1 = 1;
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) oA1).hasCurrentToken();
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    i0 = i1;
                case 3:
                    ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self)._hasToken = i0;
                    ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self)._parsers = arg2;
                    ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self)._nextParserIndex = i1;
                    return;
            }
        }
    }

    /** <init>([Lcom/fasterxml/jackson/core/JsonParser;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self).$init(i0, arg1);
        return;
    }

    /** createFlattened(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/core/util/JsonParserSequence; */
    public static Object createFlattened(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.fasterxml.jackson.core.util.JsonParserSequence.createFlattened(i0, arg1, arg2);
        return arg1;
    }

    /** createFlattened(ZLcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/core/util/JsonParserSequence; */
    public static Object createFlattened$2(int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.com.fasterxml.jackson.core.util.JsonParserSequence ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i1 = (arg3 instanceof api.com.fasterxml.jackson.core.util.JsonParserSequence ? 1 : 0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.core.util.JsonParserSequence.$allocate();
                    arg2 = new api.com.fasterxml.jackson.core.JsonParser[] {(api.com.fasterxml.jackson.core.JsonParser) arg2, (api.com.fasterxml.jackson.core.JsonParser) arg3};
                    ((api.com.fasterxml.jackson.core.util.JsonParserSequence) o0).$init(arg1, arg2);
                    return o0;
                case 3:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.core.util.JsonParserSequence.class);
                    ((api.com.fasterxml.jackson.core.util.JsonParserSequence) arg2).addFlattenedActiveParsers(o1);
                    block = 6; continue;
                case 5:
                    ((api.java.util.ArrayList) o1).add(arg2);
                case 6:
                    iA1 = (arg3 instanceof api.com.fasterxml.jackson.core.util.JsonParserSequence ? 1 : 0);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.core.util.JsonParserSequence.class);
                    ((api.com.fasterxml.jackson.core.util.JsonParserSequence) arg3).addFlattenedActiveParsers(o1);
                    block = 9; continue;
                case 8:
                    ((api.java.util.ArrayList) o1).add(arg3);
                case 9:
                    arg2 = api.com.fasterxml.jackson.core.util.JsonParserSequence.$allocate();
                    iA2 = ((api.java.util.ArrayList) o1).size();
                    arg3 = new api.com.fasterxml.jackson.core.JsonParser[iA2];
                    arg3 = ((api.java.util.ArrayList) o1).toArray(arg3);
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.core.JsonParser[].class);
                    ((api.com.fasterxml.jackson.core.util.JsonParserSequence) arg2).$init(arg1, arg3);
                    return arg2;
            }
        }
    }

    /** addFlattenedActiveParsers(Ljava/util/List;)V */
    public static void addFlattenedActiveParsers(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self)._nextParserIndex;
                    i0 = i0 + -1;
                    o1 = ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self)._parsers;
                    i1 = java.lang.reflect.Array.getLength(o1);
                case 1:
                    if (i0 >= i1) { block = 6; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self)._parsers;
                    o2 = ((Object[]) o2)[i0];
                    i3 = (o2 instanceof api.com.fasterxml.jackson.core.util.JsonParserSequence ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.core.util.JsonParserSequence.class);
                    ((api.com.fasterxml.jackson.core.util.JsonParserSequence) o2).addFlattenedActiveParsers(arg1);
                    block = 5; continue;
                case 4:
                    ((api.java.util.List) arg1).add(o2);
                case 5:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).close();
                    i0 = ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self).switchToNext();
                    if (i0 != 0) { block = 0; continue; }
                case 1:
                    return;
            }
        }
    }

    /** containedParsersCount()I */
    public static int containedParsersCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self)._parsers;
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }

    /** nextToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object nextToken(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self)._hasToken;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self)._hasToken = i1;
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).currentToken();
                    return o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).nextToken();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self).switchAndReturnNext();
                case 6:
                    return o0;
            }
        }
    }

    /** skipChildren()Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object skipChildren(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).currentToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 == o1) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).currentToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    return self;
                case 3:
                    i0 = 1;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self).nextToken();
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    return self;
                case 6:
                    i2 = ((api.com.fasterxml.jackson.core.JsonToken) o1).isStructStart();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    i0 = i0 + 1;
                    block = 4; continue;
                case 8:
                    i1 = ((api.com.fasterxml.jackson.core.JsonToken) o1).isStructEnd();
                    if (i1 == 0) { block = 4; continue; }
                case 9:
                    i0 = i0 + -1;
                    if (i0 != 0) { block = 4; continue; }
                case 10:
                    return self;
            }
        }
    }

    /** switchAndReturnNext()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object switchAndReturnNext(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self)._nextParserIndex;
                    o1 = ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self)._parsers;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 6; continue; }
                case 1:
                    i2 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self)._nextParserIndex = i2;
                    o0 = ((Object[]) o1)[i0];
                    ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate = o0;
                    i1 = ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self)._checkForExistingToken;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).hasCurrentToken();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getCurrentToken();
                    return o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).nextToken();
                    if (o0 == null) { block = 0; continue; }
                case 5:
                    return o0;
                case 6:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** switchToNext()Z */
    public static int switchToNext(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self)._nextParserIndex;
                    o1 = ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self)._parsers;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 2; continue; }
                case 1:
                    i2 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.util.JsonParserSequence) self)._nextParserIndex = i2;
                    o0 = ((Object[]) o1)[i0];
                    ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate = o0;
                    i0 = 1;
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }
}

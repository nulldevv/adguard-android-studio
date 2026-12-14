package lowered.com.fasterxml.jackson.core;

/** com.fasterxml.jackson.core.JsonPointer */
public final class JsonPointer {
    /** Lcom/fasterxml/jackson/core/JsonPointer; */
    public static Object EMPTY;
    public static final char SEPARATOR = 47;
    public String _asString;
    /** Lcom/fasterxml/jackson/core/JsonPointer; */
    public volatile Object _head;
    public int _matchingElementIndex;
    public String _matchingPropertyName;
    /** Lcom/fasterxml/jackson/core/JsonPointer; */
    public Object _nextSegment;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonPointer.$allocate();
        ((api.com.fasterxml.jackson.core.JsonPointer) o0).$init();
        api.com.fasterxml.jackson.core.JsonPointer.EMPTY = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.JsonPointer) self)._nextSegment = o0;
        o0 = "";
        ((api.com.fasterxml.jackson.core.JsonPointer) self)._matchingPropertyName = o0;
        i1 = -1;
        ((api.com.fasterxml.jackson.core.JsonPointer) self)._matchingElementIndex = i1;
        ((api.com.fasterxml.jackson.core.JsonPointer) self)._asString = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;ILcom/fasterxml/jackson/core/JsonPointer;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.core.JsonPointer) self)._asString = arg1;
        ((api.com.fasterxml.jackson.core.JsonPointer) self)._nextSegment = arg4;
        ((api.com.fasterxml.jackson.core.JsonPointer) self)._matchingPropertyName = arg2;
        ((api.com.fasterxml.jackson.core.JsonPointer) self)._matchingElementIndex = arg3;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonPointer;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.core.JsonPointer) self)._asString = arg1;
        ((api.com.fasterxml.jackson.core.JsonPointer) self)._nextSegment = arg3;
        ((api.com.fasterxml.jackson.core.JsonPointer) self)._matchingPropertyName = arg2;
        iA1 = api.com.fasterxml.jackson.core.JsonPointer._parseIndex(arg2);
        ((api.com.fasterxml.jackson.core.JsonPointer) self)._matchingElementIndex = iA1;
        return;
    }

    /** _appendEscape(Ljava/lang/StringBuilder;C)V */
    public static void _appendEscape(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 48;
                    i1 = 126;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    arg2 = i1;
                    block = 5; continue;
                case 2:
                    i0 = 49;
                    if (arg2 != i0) { block = 4; continue; }
                case 3:
                    arg2 = 47;
                    block = 5; continue;
                case 4:
                    ((api.java.lang.StringBuilder) arg1).append$2(i1);
                case 5:
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    return;
            }
        }
    }

    /** _appendEscaped(Ljava/lang/StringBuilder;Ljava/lang/String;)V */
    public static void _appendEscaped(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg2).length();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 8; continue; }
                case 2:
                    i2 = ((api.java.lang.String) arg2).charAt(i1);
                    i3 = 47;
                    if (i2 != i3) { block = 4; continue; }
                case 3:
                    o2 = "~1";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    block = 7; continue;
                case 4:
                    i3 = 126;
                    if (i2 != i3) { block = 6; continue; }
                case 5:
                    o2 = "~0";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    block = 7; continue;
                case 6:
                    ((api.java.lang.StringBuilder) arg1).append$2(i2);
                case 7:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    return;
            }
        }
    }

    /** _fullPath(Lcom/fasterxml/jackson/core/JsonPointer;Ljava/lang/String;)Ljava/lang/String; */
    public static Object _fullPath(Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 47;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    i1 = ((api.java.lang.String) arg2).length();
                    i1 = i1 + 1;
                    ((api.java.lang.StringBuilder) arg1).$init(i1);
                    ((api.java.lang.StringBuilder) arg1).append$2(i0);
                    api.com.fasterxml.jackson.core.JsonPointer._appendEscaped(arg1, arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonPointer) arg1)._asString;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i2 = ((api.java.lang.String) arg2).length();
                    i2 = i2 + 1;
                    i3 = ((api.java.lang.String) arg1).length();
                    i2 = i2 + i3;
                    ((api.java.lang.StringBuilder) o1).$init(i2);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    api.com.fasterxml.jackson.core.JsonPointer._appendEscaped(o1, arg2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    return arg1;
            }
        }
    }

    /** _parseIndex(Ljava/lang/String;)I */
    public static int _parseIndex(Object arg1) throws Throwable {
        Object o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = -1;
                    if (i0 == 0) { block = 20; continue; }
                case 1:
                    i2 = 10;
                    if (i0 <= i2) { block = 3; continue; }
                case 2:
                    block = 20; continue;
                case 3:
                    i3 = 0;
                    o3 = null;
                    i4 = ((api.java.lang.String) arg1).charAt(i3);
                    i5 = 1;
                    i6 = 48;
                    if (i4 > i6) { block = 8; continue; }
                case 4:
                    if (i0 != i5) { block = 7; continue; }
                case 5:
                    if (i4 != i6) { block = 7; continue; }
                case 6:
                    i1 = i3;
                case 7:
                    return i1;
                case 8:
                    i3 = 57;
                    if (i4 <= i3) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    if (i5 >= i0) { block = 16; continue; }
                case 11:
                    i4 = ((api.java.lang.String) arg1).charAt(i5);
                    if (i4 > i3) { block = 15; continue; }
                case 12:
                    if (i4 >= i6) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i5 = i5 + 1;
                    block = 10; continue;
                case 15:
                    return i1;
                case 16:
                    if (i0 != i2) { block = 19; continue; }
                case 17:
                    l2 = api.com.fasterxml.jackson.core.io.NumberInput.parseLong(arg1);
                    l4 = 2147483647L;
                    i0 = Long.compare(l2, l4);
                    if (i0 <= 0) { block = 19; continue; }
                case 18:
                    return i1;
                case 19:
                    iA0 = api.com.fasterxml.jackson.core.io.NumberInput.parseInt(arg1);
                    return iA0;
                case 20:
                    return i1;
            }
        }
    }

    /** _parseQuotedTail(Ljava/lang/String;I)Lcom/fasterxml/jackson/core/JsonPointer; */
    public static Object _parseQuotedTail(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i2 = 16;
                    i2 = api.java.lang.Math.max(i2, i0);
                    ((api.java.lang.StringBuilder) o1).$init(i2);
                    i2 = 2;
                    if (arg2 <= i2) { block = 2; continue; }
                case 1:
                    i2 = arg2 + -1;
                    i3 = 1;
                    ((api.java.lang.StringBuilder) o1).append$2(arg1, i3, i2);
                case 2:
                    i2 = arg2 + 1;
                    arg2 = ((api.java.lang.String) arg1).charAt(arg2);
                    api.com.fasterxml.jackson.core.JsonPointer._appendEscape(o1, arg2);
                case 3:
                    if (i2 >= i0) { block = 10; continue; }
                case 4:
                    arg2 = ((api.java.lang.String) arg1).charAt(i2);
                    i3 = 47;
                    if (arg2 != i3) { block = 6; continue; }
                case 5:
                    oA1 = api.com.fasterxml.jackson.core.JsonPointer.$allocate();
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = ((api.java.lang.String) arg1).substring(i2);
                    o1 = api.com.fasterxml.jackson.core.JsonPointer._parseTail(o1);
                    ((api.com.fasterxml.jackson.core.JsonPointer) oA1).$init(arg1, o0, o1);
                    return oA1;
                case 6:
                    i3 = i2 + 1;
                    i4 = 126;
                    if (arg2 != i4) { block = 9; continue; }
                case 7:
                    if (i3 >= i0) { block = 9; continue; }
                case 8:
                    i2 = i2 + 2;
                    arg2 = ((api.java.lang.String) arg1).charAt(i3);
                    api.com.fasterxml.jackson.core.JsonPointer._appendEscape(o1, arg2);
                    block = 3; continue;
                case 9:
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    i2 = i3;
                    block = 3; continue;
                case 10:
                    oA1 = api.com.fasterxml.jackson.core.JsonPointer.$allocate();
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.com.fasterxml.jackson.core.JsonPointer.EMPTY;
                    ((api.com.fasterxml.jackson.core.JsonPointer) oA1).$init(arg1, o0, o1);
                    return oA1;
            }
        }
    }

    /** _parseTail(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonPointer; */
    public static Object _parseTail(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 1;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 7; continue; }
                case 2:
                    i3 = ((api.java.lang.String) arg1).charAt(i2);
                    i4 = 47;
                    if (i3 != i4) { block = 4; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.core.JsonPointer.$allocate();
                    o1 = ((api.java.lang.String) arg1).substring(i1, i2);
                    o2 = ((api.java.lang.String) arg1).substring(i2);
                    o2 = api.com.fasterxml.jackson.core.JsonPointer._parseTail(o2);
                    ((api.com.fasterxml.jackson.core.JsonPointer) o0).$init(arg1, o1, o2);
                    return o0;
                case 4:
                    i2 = i2 + 1;
                    i4 = 126;
                    if (i3 != i4) { block = 1; continue; }
                case 5:
                    if (i2 >= i0) { block = 1; continue; }
                case 6:
                    arg1 = api.com.fasterxml.jackson.core.JsonPointer._parseQuotedTail(arg1, i2);
                    return arg1;
                case 7:
                    o0 = api.com.fasterxml.jackson.core.JsonPointer.$allocate();
                    o1 = ((api.java.lang.String) arg1).substring(i1);
                    o2 = api.com.fasterxml.jackson.core.JsonPointer.EMPTY;
                    ((api.com.fasterxml.jackson.core.JsonPointer) o0).$init(arg1, o1, o2);
                    return o0;
            }
        }
    }

    /** compile(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonPointer; */
    public static Object compile(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    i0 = ((api.java.lang.String) arg1).charAt(i0);
                    i1 = 47;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.core.JsonPointer._parseTail(arg1);
                    return arg1;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Invalid input: JSON Pointer expression must start with \'/\': \"";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "\"";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 6:
                    arg1 = api.com.fasterxml.jackson.core.JsonPointer.EMPTY;
                    return arg1;
            }
        }
    }

    /** empty()Lcom/fasterxml/jackson/core/JsonPointer; */
    public static Object empty() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonPointer.EMPTY;
        return o0;
    }

    /** forPath(Lcom/fasterxml/jackson/core/JsonStreamContext;Z)Lcom/fasterxml/jackson/core/JsonPointer; */
    public static Object forPath(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.core.JsonPointer.EMPTY;
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) arg1).hasPathSegment();
                    if (i0 != 0) { block = 7; continue; }
                case 3:
                    if (arg2 == 0) { block = 6; continue; }
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) arg1).inRoot();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) arg1).hasCurrentIndex();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) arg1).getParent();
                case 7:
                    i0 = 0;
                    o0 = null;
                case 8:
                    if (arg1 == null) { block = 17; continue; }
                case 9:
                    i1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) arg1).inObject();
                    if (i1 == 0) { block = 13; continue; }
                case 10:
                    o1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) arg1).getCurrentName();
                    if (o1 != null) { block = 12; continue; }
                case 11:
                    o1 = "";
                case 12:
                    o2 = api.com.fasterxml.jackson.core.JsonPointer.$allocate();
                    o3 = api.com.fasterxml.jackson.core.JsonPointer._fullPath(o0, o1);
                    ((api.com.fasterxml.jackson.core.JsonPointer) o2).$init(o3, o1, o0);
                    o0 = o2;
                    block = 16; continue;
                case 13:
                    i1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) arg1).inArray();
                    if (i1 != 0) { block = 15; continue; }
                case 14:
                    if (arg2 == 0) { block = 16; continue; }
                case 15:
                    i1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) arg1).getCurrentIndex();
                    o2 = api.java.lang.String.valueOf$2(i1);
                    o3 = api.com.fasterxml.jackson.core.JsonPointer.$allocate();
                    o4 = api.com.fasterxml.jackson.core.JsonPointer._fullPath(o0, o2);
                    ((api.com.fasterxml.jackson.core.JsonPointer) o3).$init(o4, o2, i1, o0);
                    o0 = o3;
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) arg1).getParent();
                    block = 8; continue;
                case 17:
                    if (o0 != null) { block = 19; continue; }
                case 18:
                    arg1 = api.com.fasterxml.jackson.core.JsonPointer.EMPTY;
                    return arg1;
                case 19:
                    return o0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonPointer; */
    public static Object valueOf(Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.core.JsonPointer.compile(arg1);
        return arg1;
    }

    /** _constructHead()Lcom/fasterxml/jackson/core/JsonPointer; */
    public static Object _constructHead(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonPointer) self).last();
                    if (o0 != self) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.JsonPointer.EMPTY;
                    return o0;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.JsonPointer) o0)._asString;
                    i1 = ((api.java.lang.String) o1).length();
                    o2 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._nextSegment;
                    o3 = api.com.fasterxml.jackson.core.JsonPointer.$allocate();
                    o4 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._asString;
                    i5 = ((api.java.lang.String) o4).length();
                    i5 = i5 - i1;
                    i6 = 0;
                    o6 = null;
                    o4 = ((api.java.lang.String) o4).substring(i6, i5);
                    o5 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._matchingPropertyName;
                    i6 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._matchingElementIndex;
                    o0 = ((api.com.fasterxml.jackson.core.JsonPointer) o2)._constructHead(i1, o0);
                    ((api.com.fasterxml.jackson.core.JsonPointer) o3).$init(o4, o5, i6, o0);
                    return o3;
            }
        }
    }

    /** _constructHead(ILcom/fasterxml/jackson/core/JsonPointer;)Lcom/fasterxml/jackson/core/JsonPointer; */
    public static Object _constructHead$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg2) { block = 2; continue; }
                case 1:
                    oA1 = api.com.fasterxml.jackson.core.JsonPointer.EMPTY;
                    return oA1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._nextSegment;
                    o1 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._asString;
                    o2 = api.com.fasterxml.jackson.core.JsonPointer.$allocate();
                    i3 = ((api.java.lang.String) o1).length();
                    i3 = i3 - arg1;
                    i4 = 0;
                    o4 = null;
                    o1 = ((api.java.lang.String) o1).substring(i4, i3);
                    o3 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._matchingPropertyName;
                    i4 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._matchingElementIndex;
                    oA1 = ((api.com.fasterxml.jackson.core.JsonPointer) o0)._constructHead(arg1, arg2);
                    ((api.com.fasterxml.jackson.core.JsonPointer) o2).$init(o1, o3, i4, oA1);
                    return o2;
            }
        }
    }

    /** append(Lcom/fasterxml/jackson/core/JsonPointer;)Lcom/fasterxml/jackson/core/JsonPointer; */
    public static Object append(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonPointer.EMPTY;
                    if (self != o0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._asString;
                    o1 = "/";
                    i1 = ((api.java.lang.String) o0).endsWith(o1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    i1 = ((api.java.lang.String) o0).length();
                    i1 = i1 + -1;
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.java.lang.String) o0).substring(i2, i1);
                case 6:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonPointer) arg1)._asString;
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg1 = api.com.fasterxml.jackson.core.JsonPointer.compile(arg1);
                    return arg1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i1 = (arg1 instanceof api.com.fasterxml.jackson.core.JsonPointer ? 1 : 0);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._asString;
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.JsonPointer.class);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonPointer) arg1)._asString;
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    return iA1;
            }
        }
    }

    /** getMatchingIndex()I */
    public static int getMatchingIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._matchingElementIndex;
        return i0;
    }

    /** getMatchingProperty()Ljava/lang/String; */
    public static Object getMatchingProperty(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._matchingPropertyName;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._asString;
        i0 = ((api.java.lang.String) o0).$hashCode();
        return i0;
    }

    /** head()Lcom/fasterxml/jackson/core/JsonPointer; */
    public static Object head(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._head;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.core.JsonPointer.EMPTY;
                    if (self == o1) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._constructHead();
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonPointer) self)._head = o0;
                case 4:
                    return o0;
            }
        }
    }

    /** last()Lcom/fasterxml/jackson/core/JsonPointer; */
    public static Object last(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonPointer.EMPTY;
                    if (self != o0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = self;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.JsonPointer) o0)._nextSegment;
                    o2 = api.com.fasterxml.jackson.core.JsonPointer.EMPTY;
                    if (o1 == o2) { block = 5; continue; }
                case 4:
                    o0 = o1;
                    block = 3; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** matchElement(I)Lcom/fasterxml/jackson/core/JsonPointer; */
    public static Object matchElement(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._matchingElementIndex;
                    if (arg1 != i0) { block = 4; continue; }
                case 1:
                    if (arg1 >= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._nextSegment;
                    return oA1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** matchProperty(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonPointer; */
    public static Object matchProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._nextSegment;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._matchingPropertyName;
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._nextSegment;
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** matches()Z */
    public static int matches(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._nextSegment;
                    if (o0 != null) { block = 2; continue; }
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

    /** matchesElement(I)Z */
    public static int matchesElement(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._matchingElementIndex;
                    if (arg1 != i0) { block = 3; continue; }
                case 1:
                    if (arg1 < 0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** matchesProperty(Ljava/lang/String;)Z */
    public static int matchesProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._nextSegment;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._matchingPropertyName;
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

    /** mayMatchElement()Z */
    public static int mayMatchElement(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._matchingElementIndex;
                    if (i0 < 0) { block = 2; continue; }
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

    /** mayMatchProperty()Z */
    public static int mayMatchProperty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._matchingPropertyName;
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

    /** tail()Lcom/fasterxml/jackson/core/JsonPointer; */
    public static Object tail(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._nextSegment;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonPointer) self)._asString;
        return o0;
    }
}

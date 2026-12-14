package lowered.com.fasterxml.jackson.core.filter;

/** com.fasterxml.jackson.core.filter.TokenFilterContext */
public final class TokenFilterContext {
    /** Lcom/fasterxml/jackson/core/filter/TokenFilterContext; */
    public Object _child;
    public String _currentName;
    /** Lcom/fasterxml/jackson/core/filter/TokenFilter; */
    public Object _filter;
    public boolean _needToHandleName;
    /** Lcom/fasterxml/jackson/core/filter/TokenFilterContext; */
    public Object _parent;
    public boolean _startHandled;

    /** <init>(ILcom/fasterxml/jackson/core/filter/TokenFilterContext;Lcom/fasterxml/jackson/core/filter/TokenFilter;Z)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object oA1 = null;
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self).$init();
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type = arg1;
        ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._parent = arg2;
        ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._filter = arg3;
        arg1 = -1;
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index = arg1;
        ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._startHandled = arg4;
        arg1 = 0;
        oA1 = null;
        ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._needToHandleName = arg1;
        return;
    }

    /** _writePath(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void _writePath(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._filter;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 13; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._parent;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0)._writePath(arg1);
                case 5:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._startHandled;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._needToHandleName;
                    if (i0 == 0) { block = 13; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._needToHandleName = i1;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._currentName;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeFieldName(o0);
                    block = 13; continue;
                case 8:
                    i0 = 1;
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._startHandled = i0;
                    i2 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type;
                    i3 = 2;
                    if (i2 != i3) { block = 11; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeStartObject();
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._needToHandleName;
                    if (i0 == 0) { block = 13; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._needToHandleName = i1;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._currentName;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeFieldName(o0);
                    block = 13; continue;
                case 11:
                    if (i2 != i0) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeStartArray();
                case 13:
                    return;
            }
        }
    }

    /** createRootContext(Lcom/fasterxml/jackson/core/filter/TokenFilter;)Lcom/fasterxml/jackson/core/filter/TokenFilterContext; */
    public static Object createRootContext(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.com.fasterxml.jackson.core.filter.TokenFilterContext.$allocate();
        i1 = 0;
        o1 = null;
        i2 = 1;
        i3 = 0;
        o3 = null;
        ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).$init(i3, o1, arg1, i2);
        return o0;
    }

    /** appendDesc(Ljava/lang/StringBuilder;)V */
    public static void appendDesc(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._parent;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).appendDesc(arg1);
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type;
                    i1 = 2;
                    if (i0 != i1) { block = 7; continue; }
                case 3:
                    i0 = 123;
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._currentName;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = 34;
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._currentName;
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                    block = 6; continue;
                case 5:
                    i0 = 63;
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                case 6:
                    i0 = 125;
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                    block = 10; continue;
                case 7:
                    i1 = 1;
                    if (i0 != i1) { block = 9; continue; }
                case 8:
                    i0 = 91;
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self).getCurrentIndex();
                    ((api.java.lang.StringBuilder) arg1).append(i0);
                    i0 = 93;
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                    block = 10; continue;
                case 9:
                    o0 = "/";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 10:
                    return;
            }
        }
    }

    /** checkValue(Lcom/fasterxml/jackson/core/filter/TokenFilter;)Lcom/fasterxml/jackson/core/filter/TokenFilter; */
    public static Object checkValue(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type;
                    i1 = 2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index;
                    i2 = 1;
                    i1 = i1 + i2;
                    ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index = i1;
                    if (i0 != i2) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) arg1).includeElement(i1);
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) arg1).includeRootValue(i1);
                    return arg1;
            }
        }
    }

    /** closeArray(Lcom/fasterxml/jackson/core/JsonGenerator;)Lcom/fasterxml/jackson/core/filter/TokenFilterContext; */
    public static Object closeArray(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._startHandled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeEndArray();
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._filter;
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (arg1 == o0) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.filter.TokenFilter) arg1).filterFinishArray();
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._parent;
                    return arg1;
            }
        }
    }

    /** closeObject(Lcom/fasterxml/jackson/core/JsonGenerator;)Lcom/fasterxml/jackson/core/filter/TokenFilterContext; */
    public static Object closeObject(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._startHandled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeEndObject();
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._filter;
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (arg1 == o0) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.filter.TokenFilter) arg1).filterFinishObject();
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._parent;
                    return arg1;
            }
        }
    }

    /** createChildArrayContext(Lcom/fasterxml/jackson/core/filter/TokenFilter;Z)Lcom/fasterxml/jackson/core/filter/TokenFilterContext; */
    public static Object createChildArrayContext(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._child;
                    i1 = 1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.filter.TokenFilterContext.$allocate();
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).$init(i1, self, arg1, arg2);
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._child = o0;
                    return o0;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).reset(i1, arg1, arg2);
                    return arg1;
            }
        }
    }

    /** createChildObjectContext(Lcom/fasterxml/jackson/core/filter/TokenFilter;Z)Lcom/fasterxml/jackson/core/filter/TokenFilterContext; */
    public static Object createChildObjectContext(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._child;
                    i1 = 2;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.filter.TokenFilterContext.$allocate();
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).$init(i1, self, arg1, arg2);
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._child = o0;
                    return o0;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).reset(i1, arg1, arg2);
                    return arg1;
            }
        }
    }

    /** ensureFieldNameWritten(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void ensureFieldNameWritten(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._needToHandleName;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._needToHandleName = i0;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._currentName;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeFieldName(o0);
                case 2:
                    return;
            }
        }
    }

    /** findChildOf(Lcom/fasterxml/jackson/core/filter/TokenFilterContext;)Lcom/fasterxml/jackson/core/filter/TokenFilterContext; */
    public static Object findChildOf(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._parent;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0)._parent;
                    if (o1 != arg1) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    o0 = o1;
                    block = 2; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getCurrentName()Ljava/lang/String; */
    public static Object getCurrentName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._currentName;
        return o0;
    }

    /** getCurrentValue()Ljava/lang/Object; */
    public static Object getCurrentValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getFilter()Lcom/fasterxml/jackson/core/filter/TokenFilter; */
    public static Object getFilter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._filter;
        return o0;
    }

    /** getParent()Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public static Object getParent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self).getParent();
        return o0;
    }

    /** getParent()Lcom/fasterxml/jackson/core/filter/TokenFilterContext; */
    public static Object getParent$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._parent;
        return o0;
    }

    /** hasCurrentName()Z */
    public static int hasCurrentName(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._currentName;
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

    /** isStartHandled()Z */
    public static int isStartHandled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._startHandled;
        return i0;
    }

    /** nextTokenToRead()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object nextTokenToRead(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._startHandled;
                    i1 = 2;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._startHandled = i0;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    return o0;
                case 3:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    return o0;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._needToHandleName;
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type;
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._needToHandleName = i0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    return o0;
                case 7:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** reset(ILcom/fasterxml/jackson/core/filter/TokenFilter;Z)Lcom/fasterxml/jackson/core/filter/TokenFilterContext; */
    public static Object reset(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object oA1 = null;
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type = arg1;
        ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._filter = arg2;
        arg1 = -1;
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index = arg1;
        arg1 = 0;
        oA1 = null;
        ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._currentName = oA1;
        ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._startHandled = arg3;
        arg1 = 0;
        oA1 = null;
        ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._needToHandleName = arg1;
        return self;
    }

    /** setCurrentValue(Ljava/lang/Object;)V */
    public static void setCurrentValue(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setFieldName(Ljava/lang/String;)Lcom/fasterxml/jackson/core/filter/TokenFilter; */
    public static Object setFieldName(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._currentName = arg1;
        iA1 = 1;
        ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._needToHandleName = iA1;
        arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._filter;
        return arg1;
    }

    /** skipParentChecks()V */
    public static void skipParentChecks(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._filter = o0;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._parent;
                case 1:
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._parent;
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2)._filter = o0;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1)._parent;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        i1 = 64;
        ((api.java.lang.StringBuilder) o0).$init(i1);
        ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self).appendDesc(o0);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** writePath(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void writePath(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._filter;
                    if (o0 == null) { block = 12; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._parent;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0)._writePath(arg1);
                case 5:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._startHandled;
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._needToHandleName;
                    if (i0 == 0) { block = 12; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._currentName;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeFieldName(o0);
                    block = 12; continue;
                case 8:
                    i0 = 1;
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._startHandled = i0;
                    i1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type;
                    i2 = 2;
                    if (i1 != i2) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeStartObject();
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) self)._currentName;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeFieldName(o0);
                    block = 12; continue;
                case 10:
                    if (i1 != i0) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeStartArray();
                case 12:
                    return;
            }
        }
    }
}

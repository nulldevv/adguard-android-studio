package lowered.com.fasterxml.jackson.core.json;

/** JsonWriteContext.java (com.fasterxml.jackson.core.json.JsonWriteContext) */
public final class JsonWriteContext {
    public static final int STATUS_EXPECT_NAME = 5;
    public static final int STATUS_EXPECT_VALUE = 4;
    public static final int STATUS_OK_AFTER_COLON = 2;
    public static final int STATUS_OK_AFTER_COMMA = 1;
    public static final int STATUS_OK_AFTER_SPACE = 3;
    public static int STATUS_OK_AS_IS;
    /** Lcom/fasterxml/jackson/core/json/JsonWriteContext; */
    public Object _child;
    public String _currentName;
    /** Ljava/lang/Object; */
    public Object _currentValue;
    /** Lcom/fasterxml/jackson/core/json/DupDetector; */
    public Object _dups;
    public boolean _gotName;
    /** Lcom/fasterxml/jackson/core/json/JsonWriteContext; */
    public Object _parent;

    /** <init>(ILcom/fasterxml/jackson/core/json/JsonWriteContext;Lcom/fasterxml/jackson/core/json/DupDetector;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self).$init();
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type = arg1;
        ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._parent = arg2;
        ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._dups = arg3;
        arg1 = -1;
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index = arg1;
        return;
    }

    /** <init>(ILcom/fasterxml/jackson/core/json/JsonWriteContext;Lcom/fasterxml/jackson/core/json/DupDetector;Ljava/lang/Object;)V */
    public static void initialize$2(Object self, int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self).$init();
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type = arg1;
        ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._parent = arg2;
        ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._dups = arg3;
        arg1 = -1;
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index = arg1;
        ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._currentValue = arg4;
        return;
    }

    /** _checkDup(Lcom/fasterxml/jackson/core/json/DupDetector;Ljava/lang/String;)V */
    public static void _checkDup(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.DupDetector) arg1).isDup(arg2);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.json.DupDetector) arg1).getSource();
                    o0 = api.com.fasterxml.jackson.core.JsonGenerationException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Duplicate field \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = "\'";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    i1 = (arg1 instanceof api.com.fasterxml.jackson.core.JsonGenerator ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.JsonGenerator.class);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    ((api.com.fasterxml.jackson.core.JsonGenerationException) o0).$init(arg2, arg1);
                    throw (Throwable) o0;
                case 5:
                    return;
            }
        }
    }

    /** createRootContext()Lcom/fasterxml/jackson/core/json/JsonWriteContext; */
    public static Object createRootContext() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = api.com.fasterxml.jackson.core.json.JsonWriteContext.createRootContext(o0);
        return o0;
    }

    /** createRootContext(Lcom/fasterxml/jackson/core/json/DupDetector;)Lcom/fasterxml/jackson/core/json/JsonWriteContext; */
    public static Object createRootContext$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.com.fasterxml.jackson.core.json.JsonWriteContext.$allocate();
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).$init(i1, o2, arg1);
        return o0;
    }

    /** clearAndGetParent()Lcom/fasterxml/jackson/core/json/JsonWriteContext; */
    public static Object clearAndGetParent(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._currentValue = o0;
        o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._parent;
        return o0;
    }

    /** createChildArrayContext()Lcom/fasterxml/jackson/core/json/JsonWriteContext; */
    public static Object createChildArrayContext(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._child;
                    i1 = 1;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.json.JsonWriteContext.$allocate();
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._dups;
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    i2 = 0;
                    o2 = null;
                    block = 4; continue;
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.json.DupDetector) o2).child();
                case 4:
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).$init(i1, self, o2);
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._child = o0;
                    return o0;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).reset(i1);
                    return o0;
            }
        }
    }

    /** createChildArrayContext(Ljava/lang/Object;)Lcom/fasterxml/jackson/core/json/JsonWriteContext; */
    public static Object createChildArrayContext$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._child;
                    i1 = 1;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.json.JsonWriteContext.$allocate();
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._dups;
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    i2 = 0;
                    o2 = null;
                    block = 4; continue;
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.json.DupDetector) o2).child();
                case 4:
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).$init(i1, self, o2, arg1);
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._child = o0;
                    return o0;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).reset(i1, arg1);
                    return arg1;
            }
        }
    }

    /** createChildObjectContext()Lcom/fasterxml/jackson/core/json/JsonWriteContext; */
    public static Object createChildObjectContext(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._child;
                    i1 = 2;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.json.JsonWriteContext.$allocate();
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._dups;
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    i2 = 0;
                    o2 = null;
                    block = 4; continue;
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.json.DupDetector) o2).child();
                case 4:
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).$init(i1, self, o2);
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._child = o0;
                    return o0;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).reset(i1);
                    return o0;
            }
        }
    }

    /** createChildObjectContext(Ljava/lang/Object;)Lcom/fasterxml/jackson/core/json/JsonWriteContext; */
    public static Object createChildObjectContext$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._child;
                    i1 = 2;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.json.JsonWriteContext.$allocate();
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._dups;
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    i2 = 0;
                    o2 = null;
                    block = 4; continue;
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.json.DupDetector) o2).child();
                case 4:
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).$init(i1, self, o2, arg1);
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._child = o0;
                    return o0;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) o0).reset(i1, arg1);
                    return arg1;
            }
        }
    }

    /** getCurrentName()Ljava/lang/String; */
    public static Object getCurrentName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._currentName;
        return o0;
    }

    /** getCurrentValue()Ljava/lang/Object; */
    public static Object getCurrentValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._currentValue;
        return o0;
    }

    /** getDupDetector()Lcom/fasterxml/jackson/core/json/DupDetector; */
    public static Object getDupDetector(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._dups;
        return o0;
    }

    /** getParent()Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public static Object getParent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self).getParent();
        return o0;
    }

    /** getParent()Lcom/fasterxml/jackson/core/json/JsonWriteContext; */
    public static Object getParent$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._parent;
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
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._currentName;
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

    /** reset(I)Lcom/fasterxml/jackson/core/json/JsonWriteContext; */
    public static Object reset(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type = arg1;
                    arg1 = -1;
                    ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index = arg1;
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._currentName = oA1;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._gotName = i0;
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._currentValue = oA1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._dups;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.DupDetector) oA1).reset();
                case 2:
                    return self;
            }
        }
    }

    /** reset(ILjava/lang/Object;)Lcom/fasterxml/jackson/core/json/JsonWriteContext; */
    public static Object reset$2(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type = arg1;
                    arg1 = -1;
                    ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index = arg1;
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._currentName = oA1;
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._gotName = arg1;
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._currentValue = arg2;
                    oA1 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._dups;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.DupDetector) oA1).reset();
                case 2:
                    return self;
            }
        }
    }

    /** setCurrentValue(Ljava/lang/Object;)V */
    public static void setCurrentValue(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._currentValue = arg1;
        return;
    }

    /** withDupDetector(Lcom/fasterxml/jackson/core/json/DupDetector;)Lcom/fasterxml/jackson/core/json/JsonWriteContext; */
    public static Object withDupDetector(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._dups = arg1;
        return self;
    }

    /** writeFieldName(Ljava/lang/String;)I */
    public static int writeFieldName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type;
                    i1 = 2;
                    if (i0 != i1) { block = 8; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._gotName;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    i0 = 1;
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._gotName = i0;
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._currentName = arg1;
                    o1 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._dups;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._checkDup(o1, arg1);
                case 5:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index;
                    if (iA1 >= 0) { block = 7; continue; }
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    return i0;
                case 8:
                    iA1 = 4;
                    return iA1;
            }
        }
    }

    /** writeValue()I */
    public static int writeValue(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i3 = 2;
                    if (i0 != i3) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._gotName;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 5;
                    return i0;
                case 3:
                    ((api.com.fasterxml.jackson.core.json.JsonWriteContext) self)._gotName = i1;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index;
                    i0 = i0 + i2;
                    ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index = i0;
                    return i3;
                case 4:
                    if (i0 != i2) { block = 9; continue; }
                case 5:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index;
                    i3 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index = i3;
                    if (i0 >= 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i1 = i2;
                case 8:
                    return i1;
                case 9:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index;
                    i0 = i0 + i2;
                    ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index = i0;
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = 3;
                case 12:
                    return i1;
            }
        }
    }
}

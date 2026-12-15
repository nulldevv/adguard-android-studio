package lowered.com.fasterxml.jackson.core.json;

/** JsonReadContext.java (com.fasterxml.jackson.core.json.JsonReadContext) */
public final class JsonReadContext {
    /** Lcom/fasterxml/jackson/core/json/JsonReadContext; */
    public Object _child;
    public int _columnNr;
    public String _currentName;
    /** Ljava/lang/Object; */
    public Object _currentValue;
    /** Lcom/fasterxml/jackson/core/json/DupDetector; */
    public Object _dups;
    public int _lineNr;
    /** Lcom/fasterxml/jackson/core/json/JsonReadContext; */
    public Object _parent;

    /** <init>(Lcom/fasterxml/jackson/core/json/JsonReadContext;Lcom/fasterxml/jackson/core/json/DupDetector;III)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self).$init();
        ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._parent = arg1;
        ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._dups = arg2;
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type = arg3;
        ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._lineNr = arg4;
        ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._columnNr = arg5;
        iA1 = -1;
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index = iA1;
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
                    o0 = api.com.fasterxml.jackson.core.JsonParseException.$allocate();
                    i1 = (arg1 instanceof api.com.fasterxml.jackson.core.JsonParser ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.JsonParser.class);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Duplicate field \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = "\'";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.com.fasterxml.jackson.core.JsonParseException) o0).$init(arg1, arg2);
                    throw (Throwable) o0;
                case 5:
                    return;
            }
        }
    }

    /** createRootContext(IILcom/fasterxml/jackson/core/json/DupDetector;)Lcom/fasterxml/jackson/core/json/JsonReadContext; */
    public static Object createRootContext(int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        o6 = api.com.fasterxml.jackson.core.json.JsonReadContext.$allocate();
        i1 = 0;
        o1 = null;
        i3 = 0;
        o3 = null;
        o0 = o6;
        o2 = arg3;
        i4 = arg1;
        i5 = arg2;
        ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).$init(o1, o2, i3, i4, i5);
        return o6;
    }

    /** createRootContext(Lcom/fasterxml/jackson/core/json/DupDetector;)Lcom/fasterxml/jackson/core/json/JsonReadContext; */
    public static Object createRootContext$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        o6 = api.com.fasterxml.jackson.core.json.JsonReadContext.$allocate();
        i4 = 1;
        i5 = 0;
        o5 = null;
        i1 = 0;
        o1 = null;
        i3 = 0;
        o3 = null;
        o0 = o6;
        o2 = arg1;
        ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).$init(o1, o2, i3, i4, i5);
        return o6;
    }

    /** clearAndGetParent()Lcom/fasterxml/jackson/core/json/JsonReadContext; */
    public static Object clearAndGetParent(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._currentValue = o0;
        o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._parent;
        return o0;
    }

    /** createChildArrayContext(II)Lcom/fasterxml/jackson/core/json/JsonReadContext; */
    public static Object createChildArrayContext(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._child;
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.json.JsonReadContext.$allocate();
                    o1 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._dups;
                    if (o1 != null) { block = 4; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    o3 = o1;
                    block = 5; continue;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.core.json.DupDetector) o1).child();
                    block = 3; continue;
                case 5:
                    i4 = 1;
                    o1 = o0;
                    o2 = self;
                    i5 = arg1;
                    i6 = arg2;
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) o1).$init(o2, o3, i4, i5, i6);
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._child = o0;
                    block = 7; continue;
                case 6:
                    i1 = 1;
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).reset(i1, arg1, arg2);
                case 7:
                    return o0;
            }
        }
    }

    /** createChildObjectContext(II)Lcom/fasterxml/jackson/core/json/JsonReadContext; */
    public static Object createChildObjectContext(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._child;
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.json.JsonReadContext.$allocate();
                    o1 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._dups;
                    if (o1 != null) { block = 4; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    o3 = o1;
                    block = 5; continue;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.core.json.DupDetector) o1).child();
                    block = 3; continue;
                case 5:
                    i4 = 2;
                    o1 = o0;
                    o2 = self;
                    i5 = arg1;
                    i6 = arg2;
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) o1).$init(o2, o3, i4, i5, i6);
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._child = o0;
                    return o0;
                case 6:
                    i1 = 2;
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).reset(i1, arg1, arg2);
                    return o0;
            }
        }
    }

    /** expectComma()Z */
    public static int expectComma(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index;
                    i1 = 1;
                    i0 = i0 + i1;
                    ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index = i0;
                    i2 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type;
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    return i1;
            }
        }
    }

    /** getCurrentName()Ljava/lang/String; */
    public static Object getCurrentName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._currentName;
        return o0;
    }

    /** getCurrentValue()Ljava/lang/Object; */
    public static Object getCurrentValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._currentValue;
        return o0;
    }

    /** getDupDetector()Lcom/fasterxml/jackson/core/json/DupDetector; */
    public static Object getDupDetector(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._dups;
        return o0;
    }

    /** getParent()Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public static Object getParent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) self).getParent();
        return o0;
    }

    /** getParent()Lcom/fasterxml/jackson/core/json/JsonReadContext; */
    public static Object getParent$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._parent;
        return o0;
    }

    /** getStartLocation(Ljava/lang/Object;)Lcom/fasterxml/jackson/core/JsonLocation; */
    public static Object getStartLocation(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o6 = null;
        int i4 = 0, i5 = 0;
        long l2 = 0L;
        o6 = api.com.fasterxml.jackson.core.JsonLocation.$allocate();
        i4 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._lineNr;
        i5 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._columnNr;
        l2 = -1L;
        o0 = o6;
        o1 = arg1;
        ((api.com.fasterxml.jackson.core.JsonLocation) o0).$init(o1, l2, i4, i5);
        return o6;
    }

    /** hasCurrentName()Z */
    public static int hasCurrentName(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._currentName;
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

    /** reset(III)V */
    public static void reset(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type = arg1;
                    arg1 = -1;
                    ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index = arg1;
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._lineNr = arg2;
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._columnNr = arg3;
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._currentName = oA1;
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._currentValue = oA1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._dups;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.DupDetector) oA1).reset();
                case 2:
                    return;
            }
        }
    }

    /** setCurrentName(Ljava/lang/String;)V */
    public static void setCurrentName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._currentName = arg1;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._dups;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._checkDup(o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** setCurrentValue(Ljava/lang/Object;)V */
    public static void setCurrentValue(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._currentValue = arg1;
        return;
    }

    /** withDupDetector(Lcom/fasterxml/jackson/core/json/DupDetector;)Lcom/fasterxml/jackson/core/json/JsonReadContext; */
    public static Object withDupDetector(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.json.JsonReadContext) self)._dups = arg1;
        return self;
    }
}

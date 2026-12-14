package lowered.com.fasterxml.jackson.core;

/** com.fasterxml.jackson.core.JsonStreamContext */
public abstract class JsonStreamContext {
    public static final int TYPE_ARRAY = 1;
    public static final int TYPE_OBJECT = 2;
    public static int TYPE_ROOT;
    public int _index;
    public int _type;

    /** getCurrentName()Ljava/lang/String; */
    public abstract String getCurrentName();

    /** getParent()Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public abstract Object getParent();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(II)V */
    public static void initialize$2(Object self, int arg1, int arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type = arg1;
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index = arg2;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/JsonStreamContext;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) arg1)._type;
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type = i0;
        iA1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) arg1)._index;
        ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index = iA1;
        return;
    }

    /** getCurrentIndex()I */
    public static int getCurrentIndex(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index;
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    return i0;
            }
        }
    }

    /** getCurrentValue()Ljava/lang/Object; */
    public static Object getCurrentValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getEntryCount()I */
    public static int getEntryCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index;
        i0 = i0 + 1;
        return i0;
    }

    /** getStartLocation(Ljava/lang/Object;)Lcom/fasterxml/jackson/core/JsonLocation; */
    public static Object getStartLocation(Object self, Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.core.JsonLocation.NA;
        return arg1;
    }

    /** getTypeDesc()Ljava/lang/String; */
    public static Object getTypeDesc(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 2;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    o0 = "?";
                    return o0;
                case 4:
                    o0 = "OBJECT";
                    return o0;
                case 5:
                    o0 = "ARRAY";
                    return o0;
                case 6:
                    o0 = "ROOT";
                    return o0;
            }
        }
    }

    /** hasCurrentIndex()Z */
    public static int hasCurrentIndex(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._index;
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

    /** hasCurrentName()Z */
    public static int hasCurrentName(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self).getCurrentName();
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

    /** hasPathSegment()Z */
    public static int hasPathSegment(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type;
                    i1 = 2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self).hasCurrentName();
                    return i0;
                case 2:
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self).hasCurrentIndex();
                    return i0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** inArray()Z */
    public static int inArray(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** inObject()Z */
    public static int inObject(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type;
                    i1 = 2;
                    if (i0 != i1) { block = 2; continue; }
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

    /** inRoot()Z */
    public static int inRoot(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type;
                    if (i0 != 0) { block = 2; continue; }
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

    /** pathAsPointer()Lcom/fasterxml/jackson/core/JsonPointer; */
    public static Object pathAsPointer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonPointer.forPath(self, i0);
        return o0;
    }

    /** pathAsPointer(Z)Lcom/fasterxml/jackson/core/JsonPointer; */
    public static Object pathAsPointer$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.com.fasterxml.jackson.core.JsonPointer.forPath(self, arg1);
        return oA1;
    }

    /** setCurrentValue(Ljava/lang/Object;)V */
    public static void setCurrentValue(Object self, Object arg1) throws Throwable {
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = 64;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type;
                    if (i1 == 0) { block = 7; continue; }
                case 1:
                    i2 = 1;
                    if (i1 == i2) { block = 6; continue; }
                case 2:
                    i1 = 123;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self).getCurrentName();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    i2 = 34;
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                    api.com.fasterxml.jackson.core.io.CharTypes.appendQuoted(o0, o1);
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                    block = 5; continue;
                case 4:
                    i1 = 63;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                case 5:
                    i1 = 125;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    block = 8; continue;
                case 6:
                    i1 = 91;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    i1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self).getCurrentIndex();
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    i1 = 93;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    block = 8; continue;
                case 7:
                    o1 = "/";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 8:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** typeDesc()Ljava/lang/String; */
    public static Object typeDesc(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) self)._type;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 2;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    o0 = "?";
                    return o0;
                case 4:
                    o0 = "Object";
                    return o0;
                case 5:
                    o0 = "Array";
                    return o0;
                case 6:
                    o0 = "root";
                    return o0;
            }
        }
    }
}

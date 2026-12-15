package lowered.com.fasterxml.jackson.core.io;

/** SerializedString.java (com.fasterxml.jackson.core.io.SerializedString) */
public final class SerializedString {
    /** Lcom/fasterxml/jackson/core/io/JsonStringEncoder; */
    public static Object JSON_ENCODER;
    public static final long serialVersionUID = 1L;
    public transient String _jdkSerializeValue;
    /** [C */
    public char[] _quotedChars;
    /** [B */
    public byte[] _quotedUTF8Ref;
    /** [B */
    public byte[] _unquotedUTF8Ref;
    public String _value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.io.JsonStringEncoder.getInstance();
        api.com.fasterxml.jackson.core.io.SerializedString.JSON_ENCODER = o0;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.io.SerializedString) self)._value = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Null String illegal for SerializedString";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** readObject(Ljava/io/ObjectInputStream;)V */
    public static void readObject(Object self, Object arg1) throws Throwable {
        arg1 = ((api.java.io.ObjectInputStream) arg1).readUTF();
        ((api.com.fasterxml.jackson.core.io.SerializedString) self)._jdkSerializeValue = arg1;
        return;
    }

    /** writeObject(Ljava/io/ObjectOutputStream;)V */
    public static void writeObject(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._value;
        ((api.java.io.ObjectOutputStream) arg1).writeUTF(o0);
        return;
    }

    /** appendQuoted([CI)I */
    public static int appendQuoted(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._quotedChars;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.io.SerializedString.JSON_ENCODER;
                    o1 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._value;
                    o0 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) o0).quoteAsString(o1);
                    ((api.com.fasterxml.jackson.core.io.SerializedString) self)._quotedChars = o0;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = arg2 + i1;
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i2 <= i3) { block = 4; continue; }
                case 3:
                    iA1 = -1;
                    return iA1;
                case 4:
                    i2 = 0;
                    o2 = null;
                    api.java.lang.System.arraycopy(o0, i2, arg1, arg2, i1);
                    return i1;
            }
        }
    }

    /** appendQuotedUTF8([BI)I */
    public static int appendQuotedUTF8(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._quotedUTF8Ref;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.io.SerializedString.JSON_ENCODER;
                    o1 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._value;
                    o0 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) o0).quoteAsUTF8(o1);
                    ((api.com.fasterxml.jackson.core.io.SerializedString) self)._quotedUTF8Ref = o0;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = arg2 + i1;
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i2 <= i3) { block = 4; continue; }
                case 3:
                    iA1 = -1;
                    return iA1;
                case 4:
                    i2 = 0;
                    o2 = null;
                    api.java.lang.System.arraycopy(o0, i2, arg1, arg2, i1);
                    return i1;
            }
        }
    }

    /** appendUnquoted([CI)I */
    public static int appendUnquoted(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._value;
                    i1 = ((api.java.lang.String) o0).length();
                    i2 = arg2 + i1;
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i2 <= i3) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    i2 = 0;
                    o2 = null;
                    ((api.java.lang.String) o0).getChars(i2, i1, arg1, arg2);
                    return i1;
            }
        }
    }

    /** appendUnquotedUTF8([BI)I */
    public static int appendUnquotedUTF8(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._unquotedUTF8Ref;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.io.SerializedString.JSON_ENCODER;
                    o1 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._value;
                    o0 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) o0).encodeAsUTF8(o1);
                    ((api.com.fasterxml.jackson.core.io.SerializedString) self)._unquotedUTF8Ref = o0;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = arg2 + i1;
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i2 <= i3) { block = 4; continue; }
                case 3:
                    iA1 = -1;
                    return iA1;
                case 4:
                    i2 = 0;
                    o2 = null;
                    api.java.lang.System.arraycopy(o0, i2, arg1, arg2, i1);
                    return i1;
            }
        }
    }

    /** asQuotedChars()[C */
    public static Object asQuotedChars(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._quotedChars;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.io.SerializedString.JSON_ENCODER;
                    o1 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._value;
                    o0 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) o0).quoteAsString(o1);
                    ((api.com.fasterxml.jackson.core.io.SerializedString) self)._quotedChars = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** asQuotedUTF8()[B */
    public static Object asQuotedUTF8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._quotedUTF8Ref;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.io.SerializedString.JSON_ENCODER;
                    o1 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._value;
                    o0 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) o0).quoteAsUTF8(o1);
                    ((api.com.fasterxml.jackson.core.io.SerializedString) self)._quotedUTF8Ref = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** asUnquotedUTF8()[B */
    public static Object asUnquotedUTF8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._unquotedUTF8Ref;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.io.SerializedString.JSON_ENCODER;
                    o1 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._value;
                    o0 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) o0).encodeAsUTF8(o1);
                    ((api.com.fasterxml.jackson.core.io.SerializedString) self)._unquotedUTF8Ref = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** charLength()I */
    public static int charLength(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._value;
        i0 = ((api.java.lang.String) o0).length();
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = ((api.java.lang.Object) self).$getClass();
                    if (o0 == o1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.io.SerializedString.class);
                    o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._value;
                    arg1 = ((api.com.fasterxml.jackson.core.io.SerializedString) arg1)._value;
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    return iA1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** getValue()Ljava/lang/String; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._value;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._value;
        i0 = ((api.java.lang.String) o0).$hashCode();
        return i0;
    }

    /** putQuotedUTF8(Ljava/nio/ByteBuffer;)I */
    public static int putQuotedUTF8(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._quotedUTF8Ref;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.io.SerializedString.JSON_ENCODER;
                    o1 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._value;
                    o0 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) o0).quoteAsUTF8(o1);
                    ((api.com.fasterxml.jackson.core.io.SerializedString) self)._quotedUTF8Ref = o0;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = ((api.java.nio.Buffer) arg1).remaining();
                    if (i1 <= i2) { block = 4; continue; }
                case 3:
                    iA1 = -1;
                    return iA1;
                case 4:
                    i2 = 0;
                    o2 = null;
                    ((api.java.nio.ByteBuffer) arg1).put(o0, i2, i1);
                    return i1;
            }
        }
    }

    /** putUnquotedUTF8(Ljava/nio/ByteBuffer;)I */
    public static int putUnquotedUTF8(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._unquotedUTF8Ref;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.io.SerializedString.JSON_ENCODER;
                    o1 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._value;
                    o0 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) o0).encodeAsUTF8(o1);
                    ((api.com.fasterxml.jackson.core.io.SerializedString) self)._unquotedUTF8Ref = o0;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = ((api.java.nio.Buffer) arg1).remaining();
                    if (i1 <= i2) { block = 4; continue; }
                case 3:
                    iA1 = -1;
                    return iA1;
                case 4:
                    i2 = 0;
                    o2 = null;
                    ((api.java.nio.ByteBuffer) arg1).put(o0, i2, i1);
                    return i1;
            }
        }
    }

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.core.io.SerializedString.$allocate();
        o1 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._jdkSerializeValue;
        ((api.com.fasterxml.jackson.core.io.SerializedString) o0).$init(o1);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._value;
        return o0;
    }

    /** writeQuotedUTF8(Ljava/io/OutputStream;)I */
    public static int writeQuotedUTF8(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._quotedUTF8Ref;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.io.SerializedString.JSON_ENCODER;
                    o1 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._value;
                    o0 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) o0).quoteAsUTF8(o1);
                    ((api.com.fasterxml.jackson.core.io.SerializedString) self)._quotedUTF8Ref = o0;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    ((api.java.io.OutputStream) arg1).write(o0, i2, i1);
                    return i1;
            }
        }
    }

    /** writeUnquotedUTF8(Ljava/io/OutputStream;)I */
    public static int writeUnquotedUTF8(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._unquotedUTF8Ref;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.io.SerializedString.JSON_ENCODER;
                    o1 = ((api.com.fasterxml.jackson.core.io.SerializedString) self)._value;
                    o0 = ((api.com.fasterxml.jackson.core.io.JsonStringEncoder) o0).encodeAsUTF8(o1);
                    ((api.com.fasterxml.jackson.core.io.SerializedString) self)._unquotedUTF8Ref = o0;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    ((api.java.io.OutputStream) arg1).write(o0, i2, i1);
                    return i1;
            }
        }
    }
}

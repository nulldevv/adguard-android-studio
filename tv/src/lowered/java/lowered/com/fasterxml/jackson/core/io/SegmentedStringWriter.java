package lowered.com.fasterxml.jackson.core.io;

/** com.fasterxml.jackson.core.io.SegmentedStringWriter */
public final class SegmentedStringWriter {
    /** Lcom/fasterxml/jackson/core/util/TextBuffer; */
    public Object _buffer;

    /** <init>(Lcom/fasterxml/jackson/core/util/BufferRecycler;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.io.Writer) self).$init();
        o0 = api.com.fasterxml.jackson.core.util.TextBuffer.$allocate();
        ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).$init(arg1);
        ((api.com.fasterxml.jackson.core.io.SegmentedStringWriter) self)._buffer = o0;
        return;
    }

    /** append(C)Ljava/io/Writer; */
    public static Object append(Object self, int arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.io.SegmentedStringWriter) self).write(arg1);
        return self;
    }

    /** append(Ljava/lang/CharSequence;)Ljava/io/Writer; */
    public static Object append$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        arg1 = ((api.java.lang.CharSequence) arg1).$toString();
        o0 = ((api.com.fasterxml.jackson.core.io.SegmentedStringWriter) self)._buffer;
        i1 = ((api.java.lang.String) arg1).length();
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).append(arg1, i2, i1);
        return self;
    }

    /** append(Ljava/lang/CharSequence;II)Ljava/io/Writer; */
    public static Object append$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        arg1 = ((api.java.lang.CharSequence) arg1).subSequence(arg2, arg3);
        arg1 = ((api.java.lang.CharSequence) arg1).$toString();
        oA2 = ((api.com.fasterxml.jackson.core.io.SegmentedStringWriter) self)._buffer;
        arg3 = ((api.java.lang.String) arg1).length();
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.util.TextBuffer) oA2).append(arg1, i0, arg3);
        return self;
    }

    /** append(C)Ljava/lang/Appendable; */
    public static Object append$4(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.core.io.SegmentedStringWriter) self).append(arg1);
        return oA1;
    }

    /** append(Ljava/lang/CharSequence;)Ljava/lang/Appendable; */
    public static Object append$5(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.io.SegmentedStringWriter) self).append(arg1);
        return arg1;
    }

    /** append(Ljava/lang/CharSequence;II)Ljava/lang/Appendable; */
    public static Object append$6(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.io.SegmentedStringWriter) self).append(arg1, arg2, arg3);
        return arg1;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        return;
    }

    /** flush()V */
    public static void flush(Object self) throws Throwable {
        return;
    }

    /** getAndClear()Ljava/lang/String; */
    public static Object getAndClear(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.core.io.SegmentedStringWriter) self)._buffer;
        o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).contentsAsString();
        o1 = ((api.com.fasterxml.jackson.core.io.SegmentedStringWriter) self)._buffer;
        ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).releaseBuffers();
        return o0;
    }

    /** write(I)V */
    public static void write(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.io.SegmentedStringWriter) self)._buffer;
        arg1 = (char) arg1;
        ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).append(arg1);
        return;
    }

    /** write(Ljava/lang/String;)V */
    public static void write$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.com.fasterxml.jackson.core.io.SegmentedStringWriter) self)._buffer;
        i1 = ((api.java.lang.String) arg1).length();
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).append(arg1, i2, i1);
        return;
    }

    /** write(Ljava/lang/String;II)V */
    public static void write$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.io.SegmentedStringWriter) self)._buffer;
        ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).append(arg1, arg2, arg3);
        return;
    }

    /** write([C)V */
    public static void write$4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.com.fasterxml.jackson.core.io.SegmentedStringWriter) self)._buffer;
        i1 = java.lang.reflect.Array.getLength(arg1);
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).append$2(arg1, i2, i1);
        return;
    }

    /** write([CII)V */
    public static void write$5(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.io.SegmentedStringWriter) self)._buffer;
        ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).append$2(arg1, arg2, arg3);
        return;
    }
}

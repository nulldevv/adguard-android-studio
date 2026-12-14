package lowered.com.fasterxml.jackson.core.io;

/** com.fasterxml.jackson.core.io.DataOutputAsStream */
public final class DataOutputAsStream {
    /** Ljava/io/DataOutput; */
    public Object _output;

    /** <init>(Ljava/io/DataOutput;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.io.OutputStream) self).$init();
        ((api.com.fasterxml.jackson.core.io.DataOutputAsStream) self)._output = arg1;
        return;
    }

    /** write(I)V */
    public static void write(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.io.DataOutputAsStream) self)._output;
        ((api.java.io.DataOutput) o0).write(arg1);
        return;
    }

    /** write([B)V */
    public static void write$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.com.fasterxml.jackson.core.io.DataOutputAsStream) self)._output;
        i1 = java.lang.reflect.Array.getLength(arg1);
        i2 = 0;
        o2 = null;
        ((api.java.io.DataOutput) o0).write(arg1, i2, i1);
        return;
    }

    /** write([BII)V */
    public static void write$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.io.DataOutputAsStream) self)._output;
        ((api.java.io.DataOutput) o0).write(arg1, arg2, arg3);
        return;
    }
}

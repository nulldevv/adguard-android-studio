package lowered.androidx.fragment.app;

/** androidx.fragment.app.LogWriter */
public final class LogWriter {
    /** Ljava/lang/StringBuilder; */
    public Object mBuilder;
    public String mTag;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.java.io.Writer) self).$init();
        o0 = api.java.lang.StringBuilder.$allocate();
        i1 = 128;
        ((api.java.lang.StringBuilder) o0).$init(i1);
        ((api.androidx.fragment.app.LogWriter) self).mBuilder = o0;
        ((api.androidx.fragment.app.LogWriter) self).mTag = arg1;
        return;
    }

    /** flushBuilder()V */
    public static void flushBuilder(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.LogWriter) self).mBuilder;
                    i0 = ((api.java.lang.StringBuilder) o0).length();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.LogWriter) self).mTag;
                    o1 = ((api.androidx.fragment.app.LogWriter) self).mBuilder;
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.android.util.Log.d(o0, o1);
                    o0 = ((api.androidx.fragment.app.LogWriter) self).mBuilder;
                    i1 = 0;
                    o1 = null;
                    i2 = ((api.java.lang.StringBuilder) o0).length();
                    ((api.java.lang.StringBuilder) o0).delete(i1, i2);
                case 2:
                    return;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        ((api.androidx.fragment.app.LogWriter) self).flushBuilder();
        return;
    }

    /** flush()V */
    public static void flush(Object self) throws Throwable {
        ((api.androidx.fragment.app.LogWriter) self).flushBuilder();
        return;
    }

    /** write([CII)V */
    public static void write(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= arg3) { block = 6; continue; }
                case 2:
                    i1 = arg2 + i0;
                    i1 = ((char[]) arg1)[i1];
                    i2 = 10;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    ((api.androidx.fragment.app.LogWriter) self).flushBuilder();
                    block = 5; continue;
                case 4:
                    o2 = ((api.androidx.fragment.app.LogWriter) self).mBuilder;
                    ((api.java.lang.StringBuilder) o2).append$2(i1);
                case 5:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }
}

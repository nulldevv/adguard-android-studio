package lowered.T4;

/** JsonReader.java (T4.c$a) */
public final class JsonReader$a {
    /** [Ljava/lang/String; */
    public String[] a;
    /** Lh8/j; */
    public Object b;

    /** <init>([Ljava/lang/String;Lh8/j;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.T4.JsonReader$a) self).a = arg1;
        ((api.T4.JsonReader$a) self).b = arg2;
        return;
    }

    /** a([Ljava/lang/String;)LT4/c$a; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = java.lang.reflect.Array.getLength(arg1);
                        o0 = new api.h8.ByteString[i0];
                        o1 = api.h8.Buffer.$allocate();
                        ((api.h8.Buffer) o1).$init();
                        i2 = 0;
                        o2 = null;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        i3 = java.lang.reflect.Array.getLength(arg1);
                        if (i2 >= i3) { block = 4; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o3 = ((Object[]) arg1)[i2];
                        api.T4.JsonReader.f(o1, o3);
                        ((api.h8.Buffer) o1).readByte();
                        o3 = ((api.h8.Buffer) o1).D0();
                        ((Object[]) o0)[i2] = o3;
                        i2 = i2 + 1;
                        block = 1; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = api.T4.JsonReader$a.$allocate();
                        arg1 = ((api.arrays.api_java_lang_String$1) arg1).$clone();
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
                        o0 = api.h8.Options.j(o0);
                        ((api.T4.JsonReader$a) o1).$init(arg1, o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    return o1;
                case 6:
                    o0 = api.java.lang.AssertionError.$allocate();
                    ((api.java.lang.AssertionError) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}

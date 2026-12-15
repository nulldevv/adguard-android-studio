package lowered.E4;

/** ShellResult.kt (E4.f$a) */
public final class ShellResult$a {
    public int read;

    /** <init>(Ljava/nio/CharBuffer;)V */
    public static void initialize(Object self, Object output) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "output";
        api.kotlin.jvm.internal.Intrinsics.f(output, o0);
        i0 = 0;
        o0 = null;
        ((api.E4.ShellResult) self).$init(output, o0);
        return;
    }

    /** a(Ljava/lang/String;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.E4.ShellResult) self).isCancelled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.E4.ShellResult$a) self).read;
                    i1 = ((api.java.lang.String) arg1).length();
                    i0 = i0 + i1;
                    o1 = ((api.E4.ShellResult) self).getOutput();
                    o1 = bridge.Runtime.cast(o1, api.java.nio.CharBuffer.class);
                    i1 = ((api.java.nio.CharBuffer) o1).length();
                    if (i0 > i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.E4.ShellResult) self).getOutput();
                    o0 = bridge.Runtime.cast(o0, api.java.nio.CharBuffer.class);
                    ((api.java.nio.CharBuffer) o0).put(arg1);
                    i0 = ((api.E4.ShellResult$a) self).read;
                    i1 = ((api.java.lang.String) arg1).length();
                    i0 = i0 + i1;
                    ((api.E4.ShellResult$a) self).read = i0;
                    block = 7; continue;
                case 4:
                    o0 = ((api.E4.ShellResult) self).getOutput();
                    o0 = bridge.Runtime.cast(o0, api.java.nio.CharBuffer.class);
                    i0 = ((api.java.nio.CharBuffer) o0).length();
                    i1 = ((api.E4.ShellResult$a) self).read;
                    i0 = i0 - i1;
                    if (i0 <= 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.E4.ShellResult) self).getOutput();
                    o1 = bridge.Runtime.cast(o1, api.java.nio.CharBuffer.class);
                    o2 = ((api.E4.ShellResult) self).getOutput();
                    o2 = bridge.Runtime.cast(o2, api.java.nio.CharBuffer.class);
                    i2 = ((api.java.nio.CharBuffer) o2).length();
                    i3 = ((api.E4.ShellResult$a) self).read;
                    i2 = i2 - i3;
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.java.lang.String) arg1).substring(i3, i2);
                    o3 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    ((api.java.nio.CharBuffer) o1).put(o2);
                    i1 = ((api.E4.ShellResult$a) self).read;
                    i1 = i1 + i0;
                    ((api.E4.ShellResult$a) self).read = i1;
                case 6:
                    i0 = 1;
                    ((api.E4.ShellResult) self).cancel(i0);
                case 7:
                    ((api.E4.ShellResult) self).$parent$a(arg1);
                    return;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.E4.ShellResult) self).getOutput();
        o0 = bridge.Runtime.cast(o0, api.java.nio.CharBuffer.class);
        o0 = ((api.java.nio.CharBuffer) o0).flip();
        i1 = ((api.E4.ShellResult$a) self).read;
        ((api.java.nio.Buffer) o0).limit(i1);
        ((api.E4.ShellResult) self).$parent$c();
        return;
    }
}

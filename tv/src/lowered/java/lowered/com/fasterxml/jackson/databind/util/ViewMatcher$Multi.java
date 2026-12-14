package lowered.com.fasterxml.jackson.databind.util;

/** com.fasterxml.jackson.databind.util.ViewMatcher$Multi */
public final class ViewMatcher$Multi {
    public static final long serialVersionUID = 1L;
    /** [Ljava/lang/Class; */
    public Object[] _views;

    /** <init>([Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.util.ViewMatcher) self).$init();
        ((api.com.fasterxml.jackson.databind.util.ViewMatcher$Multi) self)._views = arg1;
        return;
    }

    /** isVisibleForView(Ljava/lang/Class;)Z */
    public static int isVisibleForView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.ViewMatcher$Multi) self)._views;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 7; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.databind.util.ViewMatcher$Multi) self)._views;
                    o3 = ((Object[]) o3)[i2];
                    if (arg1 == o3) { block = 6; continue; }
                case 3:
                    i3 = ((api.java.lang.Class) o3).isAssignableFrom(arg1);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    iA1 = 1;
                    return iA1;
                case 7:
                    return i1;
            }
        }
    }
}

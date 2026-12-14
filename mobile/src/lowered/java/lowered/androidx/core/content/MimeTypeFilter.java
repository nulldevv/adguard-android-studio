package lowered.androidx.core.content;

/** androidx.core.content.MimeTypeFilter */
public final class MimeTypeFilter {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** matches(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String; */
    public static Object matches(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = "/";
                    arg1 = ((api.java.lang.String) arg1).split(o1);
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    i3 = 0;
                    o3 = null;
                case 3:
                    if (i3 >= i2) { block = 7; continue; }
                case 4:
                    o4 = ((Object[]) arg2)[i3];
                    o5 = ((api.java.lang.String) o4).split(o1);
                    i5 = api.androidx.core.content.MimeTypeFilter.mimeTypeAgainstFilter(arg1, o5);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    return o4;
                case 6:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** matches([Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object matches$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = "/";
                    arg2 = ((api.java.lang.String) arg2).split(o1);
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = 0;
                    o3 = null;
                case 3:
                    if (i3 >= i2) { block = 7; continue; }
                case 4:
                    o4 = ((Object[]) arg1)[i3];
                    o5 = ((api.java.lang.String) o4).split(o1);
                    i5 = api.androidx.core.content.MimeTypeFilter.mimeTypeAgainstFilter(o5, arg2);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    return o4;
                case 6:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** matches(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int matches$3(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    o0 = "/";
                    arg1 = ((api.java.lang.String) arg1).split(o0);
                    arg2 = ((api.java.lang.String) arg2).split(o0);
                    iA0 = api.androidx.core.content.MimeTypeFilter.mimeTypeAgainstFilter(arg1, arg2);
                    return iA0;
            }
        }
    }

    /** matchesMany([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String; */
    public static Object matchesMany(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = new api.java.lang.String[i0];
                    return arg1;
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = "/";
                    arg2 = ((api.java.lang.String) arg2).split(o2);
                    i3 = java.lang.reflect.Array.getLength(arg1);
                case 3:
                    if (i0 >= i3) { block = 7; continue; }
                case 4:
                    o4 = ((Object[]) arg1)[i0];
                    o5 = ((api.java.lang.String) o4).split(o2);
                    i5 = api.androidx.core.content.MimeTypeFilter.mimeTypeAgainstFilter(o5, arg2);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    ((api.java.util.ArrayList) o1).add(o4);
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    iA0 = ((api.java.util.ArrayList) o1).size();
                    arg1 = new api.java.lang.String[iA0];
                    arg1 = ((api.java.util.ArrayList) o1).toArray(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
                    return arg1;
            }
        }
    }

    /** mimeTypeAgainstFilter([Ljava/lang/String;[Ljava/lang/String;)Z */
    public static int mimeTypeAgainstFilter(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 2;
                    if (i0 != i1) { block = 13; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o2 = ((Object[]) arg2)[i0];
                    i2 = ((api.java.lang.String) o2).isEmpty();
                    if (i2 != 0) { block = 12; continue; }
                case 2:
                    i2 = 1;
                    o3 = ((Object[]) arg2)[i2];
                    i3 = ((api.java.lang.String) o3).isEmpty();
                    if (i3 != 0) { block = 12; continue; }
                case 3:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i3 == i1) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    o1 = ((Object[]) arg2)[i0];
                    o3 = "*";
                    i1 = ((api.java.lang.String) o3).$equals(o1);
                    if (i1 != 0) { block = 8; continue; }
                case 6:
                    o1 = ((Object[]) arg2)[i0];
                    o4 = ((Object[]) arg1)[i0];
                    i1 = ((api.java.lang.String) o1).$equals(o4);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i0;
                case 8:
                    o1 = ((Object[]) arg2)[i2];
                    i1 = ((api.java.lang.String) o3).$equals(o1);
                    if (i1 != 0) { block = 11; continue; }
                case 9:
                    arg2 = ((Object[]) arg2)[i2];
                    arg1 = ((Object[]) arg1)[i2];
                    iA0 = ((api.java.lang.String) arg2).$equals(arg1);
                    if (iA0 != 0) { block = 11; continue; }
                case 10:
                    return i0;
                case 11:
                    return i2;
                case 12:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Ill-formatted MIME type filter. Type or subtype empty.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 13:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Ill-formatted MIME type filter. Must be type/subtype.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}

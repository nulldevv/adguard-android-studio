package lowered.k9;

/** StringUtil.java (k9.c) */
public final class StringUtil {
    /** [Ljava/lang/String; */
    public static String[] a;
    /** Ljava/util/Stack; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null;
        o19 = "                   ";
        o20 = "                    ";
        o0 = "";
        o1 = " ";
        o2 = "  ";
        o3 = "   ";
        o4 = "    ";
        o5 = "     ";
        o6 = "      ";
        o7 = "       ";
        o8 = "        ";
        o9 = "         ";
        o10 = "          ";
        o11 = "           ";
        o12 = "            ";
        o13 = "             ";
        o14 = "              ";
        o15 = "               ";
        o16 = "                ";
        o17 = "                 ";
        o18 = "                  ";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16, (api.java.lang.String) o17, (api.java.lang.String) o18, (api.java.lang.String) o19, (api.java.lang.String) o20};
        api.k9.StringUtil.a = o0;
        o0 = api.java.util.Stack.$allocate();
        ((api.java.util.Stack) o0).$init();
        api.k9.StringUtil.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/StringBuilder;Ljava/lang/String;Z)V */
    public static void a(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg2).length();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                    i4 = i3;
                case 1:
                    if (i2 >= i0) { block = 11; continue; }
                case 2:
                    i5 = ((api.java.lang.String) arg2).codePointAt(i2);
                    i6 = api.k9.StringUtil.e(i5);
                    i7 = 1;
                    if (i6 == 0) { block = 8; continue; }
                case 3:
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    if (i3 == 0) { block = 10; continue; }
                case 5:
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    i4 = 32;
                    ((api.java.lang.StringBuilder) arg1).append$3(i4);
                    i4 = i7;
                    block = 10; continue;
                case 8:
                    i6 = api.k9.StringUtil.g(i5);
                    if (i6 != 0) { block = 10; continue; }
                case 9:
                    ((api.java.lang.StringBuilder) arg1).appendCodePoint(i5);
                    i4 = i1;
                    i3 = i7;
                case 10:
                    i5 = api.java.lang.Character.charCount(i5);
                    i2 = i2 + i5;
                    block = 1; continue;
                case 11:
                    return;
            }
        }
    }

    /** b()Ljava/lang/StringBuilder; */
    public static Object b() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k9.StringUtil.b;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.java.util.Stack) o0).empty();
                        if (i1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.java.lang.StringBuilder.$allocate();
                        i2 = 8192;
                        ((api.java.lang.StringBuilder) o1).$init(i2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.java.util.Stack) o0).pop();
                        o1 = bridge.Runtime.cast(o1, api.java.lang.StringBuilder.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    throw (Throwable) o1;
            }
        }
    }

    /** c(Ljava/lang/String;[Ljava/lang/String;)Z */
    public static int c(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) arg2)[i2];
                    i3 = ((api.java.lang.String) o3).$equals(arg1);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** d(Ljava/lang/String;[Ljava/lang/String;)Z */
    public static int d(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = api.java.util.Arrays.binarySearch(arg2, arg1);
                    if (iA0 < 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** e(I)Z */
    public static int e(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 32;
                    if (arg1 == i0) { block = 8; continue; }
                case 1:
                    i0 = 9;
                    if (arg1 == i0) { block = 8; continue; }
                case 2:
                    i0 = 10;
                    if (arg1 == i0) { block = 8; continue; }
                case 3:
                    i0 = 12;
                    if (arg1 == i0) { block = 8; continue; }
                case 4:
                    i0 = 13;
                    if (arg1 == i0) { block = 8; continue; }
                case 5:
                    i0 = 160;
                    if (arg1 != i0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = 0;
                    oA0 = null;
                    block = 9; continue;
                case 8:
                    arg1 = 1;
                case 9:
                    return arg1;
            }
        }
    }

    /** f(Ljava/lang/String;)Z */
    public static int f(Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    i1 = ((api.java.lang.String) arg1).length();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    i1 = ((api.java.lang.String) arg1).length();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 4:
                    if (i3 >= i1) { block = 8; continue; }
                case 5:
                    i4 = ((api.java.lang.String) arg1).codePointAt(i3);
                    i4 = api.k9.StringUtil.i(i4);
                    if (i4 != 0) { block = 7; continue; }
                case 6:
                    return i2;
                case 7:
                    i3 = i3 + 1;
                    block = 4; continue;
                case 8:
                    return i0;
            }
        }
    }

    /** g(I)Z */
    public static int g(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 8203;
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 173;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA0 = null;
                    block = 5; continue;
                case 4:
                    arg1 = 1;
                case 5:
                    return arg1;
            }
        }
    }

    /** h(Ljava/lang/String;)Z */
    public static int h(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    i1 = ((api.java.lang.String) arg1).length();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    i1 = ((api.java.lang.String) arg1).length();
                    i2 = i0;
                case 4:
                    if (i2 >= i1) { block = 8; continue; }
                case 5:
                    i3 = ((api.java.lang.String) arg1).codePointAt(i2);
                    i3 = api.java.lang.Character.isDigit$2(i3);
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    i2 = i2 + 1;
                    block = 4; continue;
                case 8:
                    iA0 = 1;
                    return iA0;
                case 9:
                    return i0;
            }
        }
    }

    /** i(I)Z */
    public static int i(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 32;
                    if (arg1 == i0) { block = 7; continue; }
                case 1:
                    i0 = 9;
                    if (arg1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 10;
                    if (arg1 == i0) { block = 7; continue; }
                case 3:
                    i0 = 12;
                    if (arg1 == i0) { block = 7; continue; }
                case 4:
                    i0 = 13;
                    if (arg1 != i0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = 0;
                    oA0 = null;
                    block = 8; continue;
                case 7:
                    arg1 = 1;
                case 8:
                    return arg1;
            }
        }
    }

    /** j(Ljava/util/Collection;Ljava/lang/String;)Ljava/lang/String; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.java.util.Collection) arg1).iterator();
        arg1 = api.k9.StringUtil.k(arg1, arg2);
        return arg1;
    }

    /** k(Ljava/util/Iterator;Ljava/lang/String;)Ljava/lang/String; */
    public static Object k(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = "";
                    return arg1;
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o1 = api.k9.StringUtil.b();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                case 5:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    o0 = ((api.java.util.Iterator) arg1).next();
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    block = 5; continue;
                case 7:
                    arg1 = api.k9.StringUtil.n(o1);
                    return arg1;
            }
        }
    }

    /** l(Ljava/lang/String;)Ljava/lang/String; */
    public static Object l(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k9.StringUtil.b();
        i1 = 0;
        o1 = null;
        api.k9.StringUtil.a(o0, arg1, i1);
        arg1 = api.k9.StringUtil.n(o0);
        return arg1;
    }

    /** m(I)Ljava/lang/String; */
    public static Object m(int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 7; continue; }
                case 1:
                    o0 = api.k9.StringUtil.a;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 >= i1) { block = 3; continue; }
                case 2:
                    oA0 = ((Object[]) o0)[arg1];
                    return oA0;
                case 3:
                    o0 = new char[arg1];
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (i1 >= arg1) { block = 6; continue; }
                case 5:
                    i2 = 32;
                    ((char[]) o0)[i1] = (char) i2;
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    oA0 = api.java.lang.String.valueOf$2(o0);
                    return oA0;
                case 7:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "width must be > 0";
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o0);
                    throw (Throwable) oA0;
            }
        }
    }

    /** n(Ljava/lang/StringBuilder;)Ljava/lang/String; */
    public static Object n(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.j9.Validate.j(arg1);
                    o0 = ((api.java.lang.StringBuilder) arg1).$toString();
                    i1 = ((api.java.lang.StringBuilder) arg1).length();
                    i2 = 8192;
                    if (i1 <= i2) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init(i2);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                    i2 = ((api.java.lang.StringBuilder) arg1).length();
                    ((api.java.lang.StringBuilder) arg1).delete(i1, i2);
                case 3:
                    o1 = api.k9.StringUtil.b;
                    bridge.Runtime.lock(o1);
                case 4:
                    try {
                        ((api.java.util.Stack) o1).push(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        arg1 = api.k9.StringUtil.b;
                        i2 = ((api.java.util.AbstractCollection) arg1).size();
                        i3 = 8;
                        if (i2 <= i3) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        ((api.java.util.Stack) arg1).pop();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o1);
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    throw (Throwable) arg1;
            }
        }
    }

    /** o(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.net.URL.$allocate();
                        ((api.java.net.URL) o0).$init(arg1);
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        arg1 = api.k9.StringUtil.p(o0, arg2);
                        arg1 = ((api.java.net.URL) arg1).toExternalForm();
                        return arg1;
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = api.java.net.URL.$allocate();
                        ((api.java.net.URL) arg1).$init(arg2);
                        arg1 = ((api.java.net.URL) arg1).toExternalForm();
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    arg1 = "";
                    return arg1;
            }
        }
    }

    /** p(Ljava/net/URL;Ljava/lang/String;)Ljava/net/URL; */
    public static Object p(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "?";
                    i0 = ((api.java.lang.String) arg2).startsWith(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.java.net.URL) arg1).getPath();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                case 2:
                    i0 = 46;
                    i0 = ((api.java.lang.String) arg2).indexOf(i0);
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.java.net.URL) arg1).getFile();
                    i1 = 47;
                    i0 = ((api.java.lang.String) o0).indexOf(i1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.java.net.URL.$allocate();
                    o1 = ((api.java.net.URL) arg1).getProtocol();
                    o2 = ((api.java.net.URL) arg1).getHost();
                    i3 = ((api.java.net.URL) arg1).getPort();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "/";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    arg1 = ((api.java.net.URL) arg1).getFile();
                    ((api.java.lang.StringBuilder) o4).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.net.URL) o0).$init(o1, o2, i3, arg1);
                    arg1 = o0;
                case 5:
                    o0 = api.java.net.URL.$allocate();
                    ((api.java.net.URL) o0).$init(arg1, arg2);
                    return o0;
            }
        }
    }
}

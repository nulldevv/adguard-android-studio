package lowered.org.jsoup.parser;

/** TokenQueue.java (org.jsoup.parser.j) */
public final class TokenQueue {
    public String a;
    public int b;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.org.jsoup.parser.TokenQueue) self).b = i0;
        api.j9.Validate.j(arg1);
        ((api.org.jsoup.parser.TokenQueue) self).a = arg1;
        return;
    }

    /** s(Ljava/lang/String;)Ljava/lang/String; */
    public static Object s(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k9.StringUtil.b();
                    arg1 = ((api.java.lang.String) arg1).toCharArray();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 >= i1) { block = 8; continue; }
                case 2:
                    i4 = ((char[]) arg1)[i2];
                    i5 = 92;
                    if (i4 != i5) { block = 6; continue; }
                case 3:
                    if (i3 == 0) { block = 7; continue; }
                case 4:
                    if (i3 != i5) { block = 7; continue; }
                case 5:
                    ((api.java.lang.StringBuilder) o0).append$3(i4);
                    block = 7; continue;
                case 6:
                    ((api.java.lang.StringBuilder) o0).append$3(i4);
                case 7:
                    i2 = i2 + 1;
                    i3 = i4;
                    block = 1; continue;
                case 8:
                    arg1 = api.k9.StringUtil.n(o0);
                    return arg1;
            }
        }
    }

    /** a(CC)Ljava/lang/String; */
    public static Object a(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i1 = 0;
                    o1 = null;
                    i5 = i0;
                    i6 = i5;
                    i2 = i1;
                    i3 = i2;
                    i4 = i3;
                case 1:
                    i7 = ((api.org.jsoup.parser.TokenQueue) self).j();
                    if (i7 == 0) { block = 3; continue; }
                case 2:
                    block = 26; continue;
                case 3:
                    i7 = ((api.org.jsoup.parser.TokenQueue) self).c();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i8 = 92;
                    if (i1 == i8) { block = 21; continue; }
                case 5:
                    i8 = 39;
                    if (i7 != i8) { block = 9; continue; }
                case 6:
                    if (i7 == arg1) { block = 9; continue; }
                case 7:
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    i3 = i3 ^ 1;
                    block = 13; continue;
                case 9:
                    i8 = 34;
                    if (i7 != i8) { block = 13; continue; }
                case 10:
                    if (i7 == arg1) { block = 13; continue; }
                case 11:
                    if (i3 != 0) { block = 13; continue; }
                case 12:
                    i2 = i2 ^ 1;
                case 13:
                    if (i3 != 0) { block = 25; continue; }
                case 14:
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    block = 25; continue;
                case 16:
                    if (i7 != arg1) { block = 19; continue; }
                case 17:
                    i4 = i4 + 1;
                    if (i5 != i0) { block = 21; continue; }
                case 18:
                    i5 = ((api.org.jsoup.parser.TokenQueue) self).b;
                    block = 21; continue;
                case 19:
                    if (i7 != arg2) { block = 21; continue; }
                case 20:
                    i4 = i4 + -1;
                case 21:
                    if (i4 <= 0) { block = 24; continue; }
                case 22:
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    i6 = ((api.org.jsoup.parser.TokenQueue) self).b;
                case 24:
                    i1 = i7;
                case 25:
                    if (i4 > 0) { block = 1; continue; }
                case 26:
                    if (i6 < 0) { block = 28; continue; }
                case 27:
                    oA1 = ((api.org.jsoup.parser.TokenQueue) self).a;
                    oA1 = ((api.java.lang.String) oA1).substring(i5, i6);
                    block = 29; continue;
                case 28:
                    oA1 = "";
                case 29:
                    if (i4 <= 0) { block = 31; continue; }
                case 30:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "Did not find balanced marker at \'";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(oA1);
                    o0 = "\'";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    api.j9.Validate.a(oA2);
                case 31:
                    return oA1;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.TokenQueue) self).g(arg1);
        ((api.org.jsoup.parser.TokenQueue) self).k(arg1);
        return o0;
    }

    /** c()C */
    public static int c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = ((api.org.jsoup.parser.TokenQueue) self).a;
        i1 = ((api.org.jsoup.parser.TokenQueue) self).b;
        i2 = i1 + 1;
        ((api.org.jsoup.parser.TokenQueue) self).b = i2;
        i0 = ((api.java.lang.String) o0).charAt(i1);
        return i0;
    }

    /** d(Ljava/lang/String;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.TokenQueue) self).l(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.java.lang.String) arg1).length();
                    i0 = ((api.org.jsoup.parser.TokenQueue) self).r();
                    if (iA1 > i0) { block = 3; continue; }
                case 2:
                    i0 = ((api.org.jsoup.parser.TokenQueue) self).b;
                    i0 = i0 + iA1;
                    ((api.org.jsoup.parser.TokenQueue) self).b = i0;
                    return;
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Queue not long enough to consume sequence";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Queue did not match expected sequence";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.TokenQueue) self).b;
                case 1:
                    i1 = ((api.org.jsoup.parser.TokenQueue) self).j();
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    i1 = ((api.org.jsoup.parser.TokenQueue) self).p();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i1 = 2;
                    o1 = new char[i1];
                    ((char[]) o1)[0] = (char) 45;
                    ((char[]) o1)[1] = (char) 95;
                    i1 = ((api.org.jsoup.parser.TokenQueue) self).m(o1);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i1 = ((api.org.jsoup.parser.TokenQueue) self).b;
                    i1 = i1 + 1;
                    ((api.org.jsoup.parser.TokenQueue) self).b = i1;
                    block = 1; continue;
                case 5:
                    o1 = ((api.org.jsoup.parser.TokenQueue) self).a;
                    i2 = ((api.org.jsoup.parser.TokenQueue) self).b;
                    o0 = ((api.java.lang.String) o1).substring(i0, i2);
                    return o0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.TokenQueue) self).b;
                case 1:
                    i1 = ((api.org.jsoup.parser.TokenQueue) self).j();
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    i1 = ((api.org.jsoup.parser.TokenQueue) self).p();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o1 = "_";
                    o2 = "-";
                    o3 = "*|";
                    o4 = "|";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o1, (api.java.lang.String) o2};
                    i1 = ((api.org.jsoup.parser.TokenQueue) self).n(o1);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i1 = ((api.org.jsoup.parser.TokenQueue) self).b;
                    i1 = i1 + 1;
                    ((api.org.jsoup.parser.TokenQueue) self).b = i1;
                    block = 1; continue;
                case 5:
                    o1 = ((api.org.jsoup.parser.TokenQueue) self).a;
                    i2 = ((api.org.jsoup.parser.TokenQueue) self).b;
                    o0 = ((api.java.lang.String) o1).substring(i0, i2);
                    return o0;
            }
        }
    }

    /** g(Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TokenQueue) self).a;
                    i1 = ((api.org.jsoup.parser.TokenQueue) self).b;
                    iA1 = ((api.java.lang.String) o0).indexOf(arg1, i1);
                    i0 = -1;
                    if (iA1 == i0) { block = 2; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.TokenQueue) self).a;
                    i1 = ((api.org.jsoup.parser.TokenQueue) self).b;
                    arg1 = ((api.java.lang.String) o0).substring(i1, iA1);
                    i0 = ((api.org.jsoup.parser.TokenQueue) self).b;
                    i1 = ((api.java.lang.String) arg1).length();
                    i0 = i0 + i1;
                    ((api.org.jsoup.parser.TokenQueue) self).b = i0;
                    return arg1;
                case 2:
                    arg1 = ((api.org.jsoup.parser.TokenQueue) self).q();
                    return arg1;
            }
        }
    }

    /** h([Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.TokenQueue) self).b;
                case 1:
                    i1 = ((api.org.jsoup.parser.TokenQueue) self).j();
                    if (i1 != 0) { block = 4; continue; }
                case 2:
                    i1 = ((api.org.jsoup.parser.TokenQueue) self).n(arg1);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.org.jsoup.parser.TokenQueue) self).b;
                    i1 = i1 + 1;
                    ((api.org.jsoup.parser.TokenQueue) self).b = i1;
                    block = 1; continue;
                case 4:
                    arg1 = ((api.org.jsoup.parser.TokenQueue) self).a;
                    i1 = ((api.org.jsoup.parser.TokenQueue) self).b;
                    arg1 = ((api.java.lang.String) arg1).substring(i0, i1);
                    return arg1;
            }
        }
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.org.jsoup.parser.TokenQueue) self).o();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.org.jsoup.parser.TokenQueue) self).b;
                    i1 = 1;
                    i0 = i0 + i1;
                    ((api.org.jsoup.parser.TokenQueue) self).b = i0;
                    i0 = i1;
                    block = 1; continue;
                case 3:
                    return i0;
            }
        }
    }

    /** j()Z */
    public static int j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.TokenQueue) self).r();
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

    /** k(Ljava/lang/String;)Z */
    public static int k(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.TokenQueue) self).l(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.org.jsoup.parser.TokenQueue) self).b;
                    iA1 = ((api.java.lang.String) arg1).length();
                    i0 = i0 + iA1;
                    ((api.org.jsoup.parser.TokenQueue) self).b = i0;
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** l(Ljava/lang/String;)Z */
    public static int l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        o0 = ((api.org.jsoup.parser.TokenQueue) self).a;
        i2 = ((api.org.jsoup.parser.TokenQueue) self).b;
        i5 = ((api.java.lang.String) arg1).length();
        i1 = 1;
        i4 = 0;
        o4 = null;
        o3 = arg1;
        iA1 = ((api.java.lang.String) o0).regionMatches(i1, i2, o3, i4, i5);
        return iA1;
    }

    /** m([C)Z */
    public static int m(Object self, Object arg1) throws Throwable {
        Object o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.TokenQueue) self).j();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i2 = i1;
                case 3:
                    if (i2 >= i0) { block = 7; continue; }
                case 4:
                    i3 = ((char[]) arg1)[i2];
                    o4 = ((api.org.jsoup.parser.TokenQueue) self).a;
                    i5 = ((api.org.jsoup.parser.TokenQueue) self).b;
                    i4 = ((api.java.lang.String) o4).charAt(i5);
                    if (i4 != i3) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    return iA1;
                case 6:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 7:
                    return i1;
            }
        }
    }

    /** n([Ljava/lang/String;)Z */
    public static int n(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    i3 = ((api.org.jsoup.parser.TokenQueue) self).l(o3);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** o()Z */
    public static int o(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.TokenQueue) self).j();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.TokenQueue) self).a;
                    i1 = ((api.org.jsoup.parser.TokenQueue) self).b;
                    i0 = ((api.java.lang.String) o0).charAt(i1);
                    i0 = api.k9.StringUtil.i(i0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** p()Z */
    public static int p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.TokenQueue) self).j();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.TokenQueue) self).a;
                    i1 = ((api.org.jsoup.parser.TokenQueue) self).b;
                    i0 = ((api.java.lang.String) o0).charAt(i1);
                    i0 = api.java.lang.Character.isLetterOrDigit(i0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** q()Ljava/lang/String; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.org.jsoup.parser.TokenQueue) self).a;
        i1 = ((api.org.jsoup.parser.TokenQueue) self).b;
        i2 = ((api.java.lang.String) o0).length();
        o0 = ((api.java.lang.String) o0).substring(i1, i2);
        o1 = ((api.org.jsoup.parser.TokenQueue) self).a;
        i1 = ((api.java.lang.String) o1).length();
        ((api.org.jsoup.parser.TokenQueue) self).b = i1;
        return o0;
    }

    /** r()I */
    public static int r(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.org.jsoup.parser.TokenQueue) self).a;
        i0 = ((api.java.lang.String) o0).length();
        i1 = ((api.org.jsoup.parser.TokenQueue) self).b;
        i0 = i0 - i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.org.jsoup.parser.TokenQueue) self).a;
        i1 = ((api.org.jsoup.parser.TokenQueue) self).b;
        o0 = ((api.java.lang.String) o0).substring(i1);
        return o0;
    }
}

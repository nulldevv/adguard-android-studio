package lowered.l9;

/** DocumentType.java (l9.g) */
public final class DocumentType {

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        ((api.l9.LeafNode) self).$init();
        api.j9.Validate.j(arg1);
        api.j9.Validate.j(arg2);
        api.j9.Validate.j(arg3);
        o0 = "name";
        ((api.l9.DocumentType) self).d(o0, arg1);
        arg1 = "publicId";
        ((api.l9.DocumentType) self).d(arg1, arg2);
        arg1 = "systemId";
        ((api.l9.DocumentType) self).d(arg1, arg3);
        ((api.l9.DocumentType) self).W();
        return;
    }

    /** U(Ljava/lang/String;)Z */
    public static int U(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.l9.DocumentType) self).c(arg1);
        iA1 = api.k9.StringUtil.f(arg1);
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** V(Ljava/lang/String;)V */
    public static void V(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = "pubSysKey";
                    ((api.l9.DocumentType) self).d(o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** W()V */
    public static void W(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "publicId";
                    i0 = ((api.l9.DocumentType) self).U(o0);
                    o1 = "pubSysKey";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "PUBLIC";
                    ((api.l9.DocumentType) self).d(o1, o0);
                    block = 4; continue;
                case 2:
                    o0 = "systemId";
                    i0 = ((api.l9.DocumentType) self).U(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = "SYSTEM";
                    ((api.l9.DocumentType) self).d(o1, o0);
                case 4:
                    return;
            }
        }
    }

    /** a(Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.l9.LeafNode) self).$parent$a(arg1);
        return arg1;
    }

    /** c(Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = ((api.l9.LeafNode) self).$parent$c(arg1);
        return arg1;
    }

    /** d(Ljava/lang/String;Ljava/lang/String;)Ll9/m; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.l9.LeafNode) self).$parent$d(arg1, arg2);
        return arg1;
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.LeafNode) self).$parent$f();
        return o0;
    }

    /** i()I */
    public static int i(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l9.LeafNode) self).$parent$i();
        return i0;
    }

    /** n()Ll9/m; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.LeafNode) self).$parent$n();
        return o0;
    }

    /** p(Ljava/lang/String;)Z */
    public static int p(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.l9.LeafNode) self).$parent$p(arg1);
        return iA1;
    }

    /** u()Ljava/lang/String; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = "#doctype";
        return o0;
    }

    /** y(Ljava/lang/Appendable;ILl9/f$a;)V */
    public static void y(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = ((api.l9.Document$a) arg3).k();
                    arg3 = api.l9.Document$a$a.html;
                    o0 = "systemId";
                    o1 = "publicId";
                    if (oA2 != arg3) { block = 4; continue; }
                case 1:
                    arg2 = ((api.l9.DocumentType) self).U(o1);
                    if (arg2 != 0) { block = 4; continue; }
                case 2:
                    arg2 = ((api.l9.DocumentType) self).U(o0);
                    if (arg2 != 0) { block = 4; continue; }
                case 3:
                    oA2 = "<!doctype";
                    ((api.java.lang.Appendable) arg1).append(oA2);
                    block = 5; continue;
                case 4:
                    oA2 = "<!DOCTYPE";
                    ((api.java.lang.Appendable) arg1).append(oA2);
                case 5:
                    oA2 = "name";
                    iA3 = ((api.l9.DocumentType) self).U(oA2);
                    o2 = " ";
                    if (iA3 == 0) { block = 7; continue; }
                case 6:
                    arg3 = ((api.java.lang.Appendable) arg1).append(o2);
                    oA2 = ((api.l9.DocumentType) self).c(oA2);
                    ((api.java.lang.Appendable) arg3).append(oA2);
                case 7:
                    oA2 = "pubSysKey";
                    iA3 = ((api.l9.DocumentType) self).U(oA2);
                    if (iA3 == 0) { block = 9; continue; }
                case 8:
                    arg3 = ((api.java.lang.Appendable) arg1).append(o2);
                    oA2 = ((api.l9.DocumentType) self).c(oA2);
                    ((api.java.lang.Appendable) arg3).append(oA2);
                case 9:
                    arg2 = ((api.l9.DocumentType) self).U(o1);
                    iA3 = 34;
                    o2 = " \"";
                    if (arg2 == 0) { block = 11; continue; }
                case 10:
                    oA2 = ((api.java.lang.Appendable) arg1).append(o2);
                    o1 = ((api.l9.DocumentType) self).c(o1);
                    oA2 = ((api.java.lang.Appendable) oA2).append(o1);
                    ((api.java.lang.Appendable) oA2).append(iA3);
                case 11:
                    arg2 = ((api.l9.DocumentType) self).U(o0);
                    if (arg2 == 0) { block = 13; continue; }
                case 12:
                    oA2 = ((api.java.lang.Appendable) arg1).append(o2);
                    o0 = ((api.l9.DocumentType) self).c(o0);
                    oA2 = ((api.java.lang.Appendable) oA2).append(o0);
                    ((api.java.lang.Appendable) oA2).append(iA3);
                case 13:
                    arg2 = 62;
                    ((api.java.lang.Appendable) arg1).append(arg2);
                    return;
            }
        }
    }

    /** z(Ljava/lang/Appendable;ILl9/f$a;)V */
    public static void z(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        return;
    }
}

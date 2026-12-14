package lowered.B0;

/** B0.a$a */
public final class a$a {
    public String e;
    public int i;
    public int j;
    public int k;

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        o7 = api.P3.d.$allocate();
        i2 = api.e.j.j1;
        i3 = api.e.j.h1;
        i5 = 8;
        i6 = 0;
        o6 = null;
        o1 = "App conflicts";
        i4 = 0;
        o4 = null;
        o0 = o7;
        ((api.P3.d) o0).$init(o1, i2, i3, o4, i5, o6);
        i0 = 0;
        o0 = null;
        ((api.B0.a) self).$init(arg1, arg2, o7, o0);
        arg1 = "App conflicts";
        ((api.B0.a$a) self).e = arg1;
        iA1 = api.e.j.b1;
        ((api.B0.a$a) self).i = iA1;
        iA1 = api.e.j.V0;
        ((api.B0.a$a) self).j = iA1;
        iA1 = 3;
        ((api.B0.a$a) self).k = iA1;
        return;
    }

    /** getDescriptionId()I */
    public static int getDescriptionId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B0.a$a) self).j;
        return i0;
    }

    /** getId()Ljava/lang/String; */
    public static Object getId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B0.a$a) self).e;
        return o0;
    }

    /** getImportance()I */
    public static int getImportance(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B0.a$a) self).k;
        return i0;
    }

    /** getNameId()I */
    public static int getNameId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B0.a$a) self).i;
        return i0;
    }
}

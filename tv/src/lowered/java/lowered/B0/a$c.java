package lowered.B0;

/** B0.a$c */
public final class a$c {
    public String e;
    public int i;
    public int j;
    public int k;

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        o0 = api.P3.d.$allocate();
        i1 = api.e.j.k1;
        i2 = api.e.j.i1;
        i3 = api.e.j.f0;
        o3 = api.java.lang.Integer.valueOf(i3);
        o4 = "Firewall";
        ((api.P3.d) o0).$init(o4, i1, i2, o3);
        i1 = 0;
        o1 = null;
        ((api.B0.a) self).$init(arg1, arg2, o0, o1);
        ((api.B0.a$c) self).e = o4;
        iA1 = api.e.j.d1;
        ((api.B0.a$c) self).i = iA1;
        iA1 = api.e.j.X0;
        ((api.B0.a$c) self).j = iA1;
        iA1 = 3;
        ((api.B0.a$c) self).k = iA1;
        return;
    }

    /** getDescriptionId()I */
    public static int getDescriptionId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B0.a$c) self).j;
        return i0;
    }

    /** getId()Ljava/lang/String; */
    public static Object getId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B0.a$c) self).e;
        return o0;
    }

    /** getImportance()I */
    public static int getImportance(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B0.a$c) self).k;
        return i0;
    }

    /** getNameId()I */
    public static int getNameId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B0.a$c) self).i;
        return i0;
    }
}

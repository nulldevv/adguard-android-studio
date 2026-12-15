package lowered.B0;

/** ChannelInfo.kt (B0.a$c) */
public final class ChannelInfo$c {
    public String e;
    public int nameId;
    public int descriptionId;
    public int importance;

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        o0 = api.P3.Group.$allocate();
        i1 = api.e.j.k1;
        i2 = api.e.j.i1;
        i3 = api.e.j.f0;
        o3 = api.java.lang.Integer.valueOf(i3);
        o4 = "Firewall";
        ((api.P3.Group) o0).$init(o4, i1, i2, o3);
        i1 = 0;
        o1 = null;
        ((api.B0.ChannelInfo) self).$init(arg1, arg2, o0, o1);
        ((api.B0.ChannelInfo$c) self).e = o4;
        iA1 = api.e.j.d1;
        ((api.B0.ChannelInfo$c) self).nameId = iA1;
        iA1 = api.e.j.X0;
        ((api.B0.ChannelInfo$c) self).descriptionId = iA1;
        iA1 = 3;
        ((api.B0.ChannelInfo$c) self).importance = iA1;
        return;
    }

    /** getDescriptionId()I */
    public static int getDescriptionId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B0.ChannelInfo$c) self).descriptionId;
        return i0;
    }

    /** getId()Ljava/lang/String; */
    public static Object getId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B0.ChannelInfo$c) self).e;
        return o0;
    }

    /** getImportance()I */
    public static int getImportance(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B0.ChannelInfo$c) self).importance;
        return i0;
    }

    /** getNameId()I */
    public static int getNameId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B0.ChannelInfo$c) self).nameId;
        return i0;
    }
}

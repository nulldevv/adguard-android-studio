package lowered.G0;

/** ChannelInfo.kt (G0.a$a) */
public final class ChannelInfo$a {
    public String e;
    public int nameId;
    public int descriptionId;
    public int importance;

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        o7 = api.S4.Group.$allocate();
        i2 = api.e.l.kg;
        i3 = api.e.l.ig;
        i5 = 8;
        i6 = 0;
        o6 = null;
        o1 = "App conflicts";
        i4 = 0;
        o4 = null;
        o0 = o7;
        ((api.S4.Group) o0).$init(o1, i2, i3, o4, i5, o6);
        i0 = 0;
        o0 = null;
        ((api.G0.ChannelInfo) self).$init(arg1, arg2, o7, o0);
        arg1 = "App conflicts";
        ((api.G0.ChannelInfo$a) self).e = arg1;
        iA1 = api.e.l.cg;
        ((api.G0.ChannelInfo$a) self).nameId = iA1;
        iA1 = api.e.l.Wf;
        ((api.G0.ChannelInfo$a) self).descriptionId = iA1;
        iA1 = 3;
        ((api.G0.ChannelInfo$a) self).importance = iA1;
        return;
    }

    /** getDescriptionId()I */
    public static int getDescriptionId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.G0.ChannelInfo$a) self).descriptionId;
        return i0;
    }

    /** getId()Ljava/lang/String; */
    public static Object getId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G0.ChannelInfo$a) self).e;
        return o0;
    }

    /** getImportance()I */
    public static int getImportance(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.G0.ChannelInfo$a) self).importance;
        return i0;
    }

    /** getNameId()I */
    public static int getNameId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.G0.ChannelInfo$a) self).nameId;
        return i0;
    }
}

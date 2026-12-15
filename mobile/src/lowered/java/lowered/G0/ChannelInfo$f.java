package lowered.G0;

/** ChannelInfo.kt (G0.a$f) */
public final class ChannelInfo$f {
    public String e;
    public int nameId;
    public int descriptionId;
    public int importance;

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        i4 = 1;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        o1 = arg1;
        i2 = arg2;
        ((api.G0.ChannelInfo) o0).$init(o1, i2, o3, i4, o5);
        arg1 = "Protection";
        ((api.G0.ChannelInfo$f) self).e = arg1;
        iA1 = api.e.l.hg;
        ((api.G0.ChannelInfo$f) self).nameId = iA1;
        iA1 = api.e.l.bg;
        ((api.G0.ChannelInfo$f) self).descriptionId = iA1;
        iA1 = 3;
        ((api.G0.ChannelInfo$f) self).importance = iA1;
        return;
    }

    /** getDescriptionId()I */
    public static int getDescriptionId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.G0.ChannelInfo$f) self).descriptionId;
        return i0;
    }

    /** getId()Ljava/lang/String; */
    public static Object getId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G0.ChannelInfo$f) self).e;
        return o0;
    }

    /** getImportance()I */
    public static int getImportance(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.G0.ChannelInfo$f) self).importance;
        return i0;
    }

    /** getNameId()I */
    public static int getNameId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.G0.ChannelInfo$f) self).nameId;
        return i0;
    }
}

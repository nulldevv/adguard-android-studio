package lowered.B0;

/** ChannelInfo.kt (B0.a$b) */
public final class ChannelInfo$b {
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
        ((api.B0.ChannelInfo) o0).$init(o1, i2, o3, i4, o5);
        arg1 = "App Updates";
        ((api.B0.ChannelInfo$b) self).e = arg1;
        iA1 = api.e.j.c1;
        ((api.B0.ChannelInfo$b) self).nameId = iA1;
        iA1 = api.e.j.W0;
        ((api.B0.ChannelInfo$b) self).descriptionId = iA1;
        iA1 = 3;
        ((api.B0.ChannelInfo$b) self).importance = iA1;
        return;
    }

    /** getDescriptionId()I */
    public static int getDescriptionId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B0.ChannelInfo$b) self).descriptionId;
        return i0;
    }

    /** getId()Ljava/lang/String; */
    public static Object getId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B0.ChannelInfo$b) self).e;
        return o0;
    }

    /** getImportance()I */
    public static int getImportance(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B0.ChannelInfo$b) self).importance;
        return i0;
    }

    /** getNameId()I */
    public static int getNameId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B0.ChannelInfo$b) self).nameId;
        return i0;
    }

    /** getShowBadge()Z */
    public static int getShowBadge(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }
}

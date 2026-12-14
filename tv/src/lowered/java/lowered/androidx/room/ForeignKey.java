package lowered.androidx.room;

/** androidx.room.ForeignKey */
public abstract class ForeignKey {
    public static final int CASCADE = 5;
    /** Landroidx/room/ForeignKey$Companion; */
    public static Object Companion;
    public static final int NO_ACTION = 1;
    public static final int RESTRICT = 2;
    public static final int SET_DEFAULT = 4;
    public static final int SET_NULL = 3;

    /** childColumns()[Ljava/lang/String; */
    public abstract String[] childColumns();

    /** deferred()Z */
    public abstract boolean deferred();

    /** entity()Ljava/lang/Class; */
    public abstract Object entity();

    /** onDelete()I */
    public abstract int onDelete();

    /** onUpdate()I */
    public abstract int onUpdate();

    /** parentColumns()[Ljava/lang/String; */
    public abstract String[] parentColumns();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.room.ForeignKey$Companion.$$INSTANCE;
        api.androidx.room.ForeignKey.Companion = o0;
        return;
    }
}

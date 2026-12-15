package lowered.androidx.room;

/** ColumnInfo.kt (androidx.room.ColumnInfo) */
public abstract class ColumnInfo {
    public static final int BINARY = 2;
    public static final int BLOB = 5;
    /** Landroidx/room/ColumnInfo$Companion; */
    public static Object Companion;
    public static final String INHERIT_FIELD_NAME = "[field-name]";
    public static final int INTEGER = 3;
    public static final int LOCALIZED = 5;
    public static final int NOCASE = 3;
    public static final int REAL = 4;
    public static final int RTRIM = 4;
    public static final int TEXT = 2;
    public static final int UNDEFINED = 1;
    public static final int UNICODE = 6;
    public static final int UNSPECIFIED = 1;
    public static final String VALUE_UNSPECIFIED = "[value-unspecified]";

    /** collate()I */
    public abstract int getCollate();

    /** defaultValue()Ljava/lang/String; */
    public abstract String getDefaultValue();

    /** index()Z */
    public abstract boolean getIndex();

    /** name()Ljava/lang/String; */
    public abstract String getName();

    /** typeAffinity()I */
    public abstract int getTypeAffinity();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.room.ColumnInfo$Companion.$$INSTANCE;
        api.androidx.room.ColumnInfo.Companion = o0;
        return;
    }
}

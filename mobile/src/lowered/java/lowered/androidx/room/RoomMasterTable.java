package lowered.androidx.room;

/** RoomMasterTable.kt (androidx.room.RoomMasterTable) */
public final class RoomMasterTable {
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_IDENTITY_HASH = "identity_hash";
    public static final String CREATE_QUERY = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)";
    public static final String DEFAULT_ID = "42";
    /** Landroidx/room/RoomMasterTable; */
    public static Object INSTANCE;
    public static final String NAME = "room_master_table";
    public static final String READ_QUERY = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1";
    public static final String TABLE_NAME = "room_master_table";

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.room.RoomMasterTable.$allocate();
        ((api.androidx.room.RoomMasterTable) o0).$init();
        api.androidx.room.RoomMasterTable.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createInsertQuery(Ljava/lang/String;)Ljava/lang/String; */
    public static Object createInsertQuery(Object hash) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "hash";
        api.kotlin.jvm.internal.Intrinsics.g(hash, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(hash);
        hash = "\')";
        ((api.java.lang.StringBuilder) o0).append(hash);
        hash = ((api.java.lang.StringBuilder) o0).$toString();
        return hash;
    }
}

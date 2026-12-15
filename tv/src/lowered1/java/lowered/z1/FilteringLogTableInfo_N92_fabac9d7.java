package lowered.z1;

/** FilteringLogTableInfo_N92_fabac9d7.kt (z1.b) */
public final class FilteringLogTableInfo_N92_fabac9d7 {
    /** Lz1/b; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.z1.FilteringLogTableInfo_N92_fabac9d7.$allocate();
        ((api.z1.FilteringLogTableInfo_N92_fabac9d7) o0).$init();
        api.z1.FilteringLogTableInfo_N92_fabac9d7.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = api.l3.ColumnInfo.$allocate();
        o1 = api.l3.ColumnType$b.a;
        o2 = api.l3.ColumnConstraint$d.a;
        o2 = api.n6.q.e(o2);
        o3 = "id";
        ((api.l3.ColumnInfo) o0).$init(o3, o1, o2);
        o1 = api.l3.ColumnInfo.$allocate();
        o2 = api.l3.ColumnType$c.a;
        o3 = api.l3.ColumnConstraint$c.a;
        o3 = api.n6.q.e(o3);
        o4 = "event";
        ((api.l3.ColumnInfo) o1).$init(o4, o2, o3);
        o0 = new api.l3.ColumnInfo[] {(api.l3.ColumnInfo) o0, (api.l3.ColumnInfo) o1};
        o0 = api.n6.q.p(o0);
        o1 = "filtering_log";
        ((api.k3.DatabaseTableInfo) self).$init(o1, o0);
        return;
    }
}

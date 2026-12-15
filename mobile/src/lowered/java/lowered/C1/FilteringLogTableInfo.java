package lowered.C1;

/** FilteringLogTableInfo.kt (C1.a) */
public final class FilteringLogTableInfo {
    /** LC1/a; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.C1.FilteringLogTableInfo.$allocate();
        ((api.C1.FilteringLogTableInfo) o0).$init();
        api.C1.FilteringLogTableInfo.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = api.i4.ColumnInfo.$allocate();
        o1 = api.i4.ColumnType$b.a;
        o2 = api.i4.ColumnConstraint$d.a;
        o2 = api.f7.q.e(o2);
        o3 = "id";
        ((api.i4.ColumnInfo) o0).$init(o3, o1, o2);
        o1 = api.i4.ColumnInfo.$allocate();
        o2 = api.i4.ColumnType$c.a;
        o3 = api.i4.ColumnConstraint$c.a;
        o3 = api.f7.q.e(o3);
        o4 = "event";
        ((api.i4.ColumnInfo) o1).$init(o4, o2, o3);
        o0 = new api.i4.ColumnInfo[] {(api.i4.ColumnInfo) o0, (api.i4.ColumnInfo) o1};
        o0 = api.f7.q.p(o0);
        o1 = "filtering_log";
        ((api.h4.DatabaseTableInfo) self).$init(o1, o0);
        return;
    }
}

package lowered.l3;

/** ColumnInfo.kt (l3.b) */
public final class ColumnInfo {
    public String name;
    /** Ll3/c; */
    public Object columnType;
    /** Ljava/util/List; */
    public Object constraints;

    /** <init>(Ljava/lang/String;Ll3/c;)V */
    public static void initialize(Object self, Object name, Object columnType) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = "columnType";
        api.kotlin.jvm.internal.Intrinsics.f(columnType, o0);
        o0 = api.n6.q.m();
        ((api.l3.ColumnInfo) self).$init(name, columnType, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Ll3/c;Ljava/util/List;)V */
    public static void initialize$2(Object self, Object name, Object columnType, Object constraints) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = "columnType";
        api.kotlin.jvm.internal.Intrinsics.f(columnType, o0);
        o0 = "constraints";
        api.kotlin.jvm.internal.Intrinsics.f(constraints, o0);
        ((api.java.lang.Object) self).$init();
        ((api.l3.ColumnInfo) self).name = name;
        ((api.l3.ColumnInfo) self).columnType = columnType;
        ((api.l3.ColumnInfo) self).constraints = constraints;
        return;
    }

    /** a()Ll3/c; */
    public static Object getColumnType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l3.ColumnInfo) self).columnType;
        return o0;
    }

    /** b()Ljava/util/List; */
    public static Object getConstraints(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l3.ColumnInfo) self).constraints;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l3.ColumnInfo) self).name;
        return o0;
    }
}

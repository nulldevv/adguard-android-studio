package lowered.i4;

/** ColumnInfo.kt (i4.b) */
public final class ColumnInfo {
    public String name;
    /** Li4/c; */
    public Object columnType;
    /** Ljava/util/List; */
    public Object constraints;

    /** <init>(Ljava/lang/String;Li4/c;)V */
    public static void initialize(Object self, Object name, Object columnType) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "columnType";
        api.kotlin.jvm.internal.Intrinsics.g(columnType, o0);
        o0 = api.f7.q.m();
        ((api.i4.ColumnInfo) self).$init(name, columnType, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Li4/c;Ljava/util/List;)V */
    public static void initialize$2(Object self, Object name, Object columnType, Object constraints) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "columnType";
        api.kotlin.jvm.internal.Intrinsics.g(columnType, o0);
        o0 = "constraints";
        api.kotlin.jvm.internal.Intrinsics.g(constraints, o0);
        ((api.java.lang.Object) self).$init();
        ((api.i4.ColumnInfo) self).name = name;
        ((api.i4.ColumnInfo) self).columnType = columnType;
        ((api.i4.ColumnInfo) self).constraints = constraints;
        return;
    }

    /** a()Li4/c; */
    public static Object getColumnType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i4.ColumnInfo) self).columnType;
        return o0;
    }

    /** b()Ljava/util/List; */
    public static Object getConstraints(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i4.ColumnInfo) self).constraints;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i4.ColumnInfo) self).name;
        return o0;
    }
}

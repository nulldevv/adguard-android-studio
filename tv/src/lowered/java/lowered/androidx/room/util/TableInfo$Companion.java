package lowered.androidx.room.util;

/** androidx.room.util.TableInfo$Companion */
public final class TableInfo$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.room.util.TableInfo$Companion) self).$init();
        return;
    }

    /** read(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/lang/String;)Landroidx/room/util/TableInfo; */
    public static Object read(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "database";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "tableName";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg1 = api.androidx.room.util.TableInfoKt.readTableInfo(arg1, arg2);
        return arg1;
    }
}

package lowered.androidx.core.database.sqlite;

/** SQLiteDatabase.kt (androidx.core.database.sqlite.SQLiteDatabaseKt) */
public final class SQLiteDatabaseKt {

    /** transaction(Landroid/database/sqlite/SQLiteDatabase;ZLkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object transaction(Object arg1, int arg2, Object arg3) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.database.sqlite.SQLiteDatabase) arg1).beginTransaction();
                    block = 3; continue;
                case 2:
                    ((api.android.database.sqlite.SQLiteDatabase) arg1).beginTransactionNonExclusive();
                case 3:
                    arg2 = 1;
                case 4:
                    try {
                        arg3 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                        ((api.android.database.sqlite.SQLiteDatabase) arg1).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    api.kotlin.jvm.internal.o.b(arg2);
                    ((api.android.database.sqlite.SQLiteDatabase) arg1).endTransaction();
                    api.kotlin.jvm.internal.o.a(arg2);
                    return arg3;
                case 6:
                    arg3 = caughtError;
                    api.kotlin.jvm.internal.o.b(arg2);
                    ((api.android.database.sqlite.SQLiteDatabase) arg1).endTransaction();
                    api.kotlin.jvm.internal.o.a(arg2);
                    throw (Throwable) arg3;
            }
        }
    }

    /** transaction$default(Landroid/database/sqlite/SQLiteDatabase;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object transaction$default(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object oA1 = null;
        int iA4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = 1;
                    arg4 = arg4 & iA4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = iA4;
                case 2:
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.database.sqlite.SQLiteDatabase) arg1).beginTransaction();
                    block = 5; continue;
                case 4:
                    ((api.android.database.sqlite.SQLiteDatabase) arg1).beginTransactionNonExclusive();
                case 5:
                    try {
                        oA1 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                        ((api.android.database.sqlite.SQLiteDatabase) arg1).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    api.kotlin.jvm.internal.o.b(iA4);
                    ((api.android.database.sqlite.SQLiteDatabase) arg1).endTransaction();
                    api.kotlin.jvm.internal.o.a(iA4);
                    return oA1;
                case 7:
                    oA1 = caughtError;
                    api.kotlin.jvm.internal.o.b(iA4);
                    ((api.android.database.sqlite.SQLiteDatabase) arg1).endTransaction();
                    api.kotlin.jvm.internal.o.a(iA4);
                    throw (Throwable) oA1;
            }
        }
    }
}

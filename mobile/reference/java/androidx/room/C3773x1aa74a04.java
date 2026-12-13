package androidx.room;

import androidx.sqlite.p274db.SupportSQLiteDatabase;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isWriteAheadLoggingEnabled$1 */
/* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "", "db", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "invoke", "(Landroidx/sqlite/db/SupportSQLiteDatabase;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 7, 1}, m34213xi = 48)
public final class C3773x1aa74a04 extends Lambda implements Function1<SupportSQLiteDatabase, Boolean> {
    public static final C3773x1aa74a04 INSTANCE = new C3773x1aa74a04();

    public C3773x1aa74a04() {
        super(1);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public final Boolean invoke(SupportSQLiteDatabase db) {
        Intrinsics3.m34267g(db, "db");
        return Boolean.valueOf(db.isWriteAheadLoggingEnabled());
    }
}

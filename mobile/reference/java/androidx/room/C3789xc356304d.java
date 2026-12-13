package androidx.room;

import androidx.sqlite.p274db.SupportSQLiteStatement;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$execute$1 */
/* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "", "statement", "Landroidx/sqlite/db/SupportSQLiteStatement;", "invoke"}, m34210k = 3, m34211mv = {1, 7, 1}, m34213xi = 48)
public final class C3789xc356304d extends Lambda implements Function1<SupportSQLiteStatement, Object> {
    public static final C3789xc356304d INSTANCE = new C3789xc356304d();

    public C3789xc356304d() {
        super(1);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public final Object invoke(SupportSQLiteStatement statement) {
        Intrinsics3.m34267g(statement, "statement");
        statement.execute();
        return null;
    }
}

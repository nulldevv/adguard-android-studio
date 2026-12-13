package androidx.room;

import androidx.sqlite.p247db.SupportSQLiteDatabase;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$2 */
/* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "", "db", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "invoke"}, m19803k = 3, m19804mv = {1, 7, 1}, m19806xi = 48)
public final class C3056x65399d07 extends Lambda implements Function1<SupportSQLiteDatabase, Object> {
    final /* synthetic */ long $numBytes;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3056x65399d07(long j9) {
        super(1);
        this.$numBytes = j9;
    }

    @Override // p522kotlin.jvm.functions.Function1
    public final Object invoke(SupportSQLiteDatabase db) {
        Intrinsics.m19859f(db, "db");
        db.setPageSize(this.$numBytes);
        return null;
    }
}

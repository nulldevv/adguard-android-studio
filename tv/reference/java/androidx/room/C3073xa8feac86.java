package androidx.room;

import androidx.sqlite.p247db.SupportSQLiteStatement;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$simpleQueryForString$1 */
/* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "", "obj", "Landroidx/sqlite/db/SupportSQLiteStatement;", "invoke"}, m19803k = 3, m19804mv = {1, 7, 1}, m19806xi = 48)
public final class C3073xa8feac86 extends Lambda implements Function1<SupportSQLiteStatement, String> {
    public static final C3073xa8feac86 INSTANCE = new C3073xa8feac86();

    public C3073xa8feac86() {
        super(1);
    }

    @Override // p522kotlin.jvm.functions.Function1
    public final String invoke(SupportSQLiteStatement obj) {
        Intrinsics.m19859f(obj, "obj");
        return obj.simpleQueryForString();
    }
}

package androidx.room;

import androidx.sqlite.p247db.SupportSQLiteStatement;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$executeUpdateDelete$1 */
/* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "", "obj", "Landroidx/sqlite/db/SupportSQLiteStatement;", "invoke", "(Landroidx/sqlite/db/SupportSQLiteStatement;)Ljava/lang/Integer;"}, m19803k = 3, m19804mv = {1, 7, 1}, m19806xi = 48)
public final class C3071x7fb2e741 extends Lambda implements Function1<SupportSQLiteStatement, Integer> {
    public static final C3071x7fb2e741 INSTANCE = new C3071x7fb2e741();

    public C3071x7fb2e741() {
        super(1);
    }

    @Override // p522kotlin.jvm.functions.Function1
    public final Integer invoke(SupportSQLiteStatement obj) {
        Intrinsics.m19859f(obj, "obj");
        return Integer.valueOf(obj.executeUpdateDelete());
    }
}

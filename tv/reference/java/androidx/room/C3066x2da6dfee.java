package androidx.room;

import androidx.sqlite.p247db.SupportSQLiteDatabase;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$yieldIfContendedSafely$1 */
/* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19803k = 3, m19804mv = {1, 7, 1}, m19806xi = 48)
public /* synthetic */ class C3066x2da6dfee extends FunctionReferenceImpl implements Function1<SupportSQLiteDatabase, Boolean> {
    public static final C3066x2da6dfee INSTANCE = new C3066x2da6dfee();

    public C3066x2da6dfee() {
        super(1, SupportSQLiteDatabase.class, "yieldIfContendedSafely", "yieldIfContendedSafely()Z", 0);
    }

    @Override // p522kotlin.jvm.functions.Function1
    public final Boolean invoke(SupportSQLiteDatabase p9) {
        Intrinsics.m19859f(p9, "p0");
        return Boolean.valueOf(p9.yieldIfContendedSafely());
    }
}

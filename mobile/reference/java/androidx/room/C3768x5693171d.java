package androidx.room;

import androidx.sqlite.p274db.SupportSQLiteDatabase;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$inTransaction$1 */
/* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34210k = 3, m34211mv = {1, 7, 1}, m34213xi = 48)
public /* synthetic */ class C3768x5693171d extends FunctionReferenceImpl implements Function1<SupportSQLiteDatabase, Boolean> {
    public static final C3768x5693171d INSTANCE = new C3768x5693171d();

    public C3768x5693171d() {
        super(1, SupportSQLiteDatabase.class, "inTransaction", "inTransaction()Z", 0);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public final Boolean invoke(SupportSQLiteDatabase p10) {
        Intrinsics3.m34267g(p10, "p0");
        return Boolean.valueOf(p10.inTransaction());
    }
}

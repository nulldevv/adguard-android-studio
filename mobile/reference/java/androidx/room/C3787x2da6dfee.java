package androidx.room;

import androidx.sqlite.p274db.SupportSQLiteDatabase;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$yieldIfContendedSafely$1 */
/* JADX INFO: compiled from: AutoClosingRoomOpenHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34210k = 3, m34211mv = {1, 7, 1}, m34213xi = 48)
public /* synthetic */ class C3787x2da6dfee extends FunctionReferenceImpl implements Function1<SupportSQLiteDatabase, Boolean> {
    public static final C3787x2da6dfee INSTANCE = new C3787x2da6dfee();

    public C3787x2da6dfee() {
        super(1, SupportSQLiteDatabase.class, "yieldIfContendedSafely", "yieldIfContendedSafely()Z", 0);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public final Boolean invoke(SupportSQLiteDatabase p10) {
        Intrinsics3.m34267g(p10, "p0");
        return Boolean.valueOf(p10.yieldIfContendedSafely());
    }
}

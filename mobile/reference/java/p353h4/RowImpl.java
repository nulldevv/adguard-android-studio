package p353h4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.storage.p299db.driver.SqliteDbStatement;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: h4.f, reason: use source file name */
/* JADX INFO: compiled from: RowImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lh4/f;", "Lh4/e;", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;", "stmt", "<init>", "(Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;)V", "", "columnName", "", "b", "(Ljava/lang/String;)Ljava/lang/Integer;", "index", "", "getLong", "(I)Ljava/lang/Long;", "a", "(Ljava/lang/String;)Ljava/lang/Long;", "c", "(I)Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RowImpl implements Row2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SqliteDbStatement stmt;

    public RowImpl(SqliteDbStatement stmt) {
        Intrinsics3.m34267g(stmt, "stmt");
        this.stmt = stmt;
    }

    @Override // p353h4.Row2
    /* JADX INFO: renamed from: a */
    public Long mo29549a(String columnName) {
        Intrinsics3.m34267g(columnName, "columnName");
        return this.stmt.m23768c(columnName);
    }

    @Override // p353h4.Row2
    /* JADX INFO: renamed from: b */
    public Integer mo29550b(String columnName) {
        Intrinsics3.m34267g(columnName, "columnName");
        return this.stmt.m23766a(columnName);
    }

    @Override // p353h4.Row2
    /* JADX INFO: renamed from: c */
    public String mo29551c(int index) {
        return this.stmt.m23769d(index);
    }

    @Override // p353h4.Row2
    /* JADX INFO: renamed from: d */
    public String mo29552d(String columnName) {
        Intrinsics3.m34267g(columnName, "columnName");
        return this.stmt.m23770e(columnName);
    }

    @Override // p353h4.Row2
    public Long getLong(int index) {
        return this.stmt.m23767b(index);
    }
}

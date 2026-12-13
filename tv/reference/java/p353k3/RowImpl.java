package p353k3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.storage.p273db.driver.SqliteDbStatement;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k3.f, reason: use source file name */
/* JADX INFO: compiled from: RowImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Lk3/f;", "Lk3/e;", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;", "stmt", "<init>", "(Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;)V", "", "columnName", "", "b", "(Ljava/lang/String;)Ljava/lang/Integer;", "index", "", "getLong", "(I)Ljava/lang/Long;", "a", "(Ljava/lang/String;)Ljava/lang/Long;", "c", "(I)Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteDbStatement;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class RowImpl implements Row2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SqliteDbStatement stmt;

    public RowImpl(SqliteDbStatement stmt) {
        Intrinsics.m19859f(stmt, "stmt");
        this.stmt = stmt;
    }

    @Override // p353k3.Row2
    /* JADX INFO: renamed from: a */
    public Long mo19269a(String columnName) {
        Intrinsics.m19859f(columnName, "columnName");
        return this.stmt.m11845c(columnName);
    }

    @Override // p353k3.Row2
    /* JADX INFO: renamed from: b */
    public Integer mo19270b(String columnName) {
        Intrinsics.m19859f(columnName, "columnName");
        return this.stmt.m11843a(columnName);
    }

    @Override // p353k3.Row2
    /* JADX INFO: renamed from: c */
    public String mo19271c(int index) {
        return this.stmt.m11846d(index);
    }

    @Override // p353k3.Row2
    /* JADX INFO: renamed from: d */
    public String mo19272d(String columnName) {
        Intrinsics.m19859f(columnName, "columnName");
        return this.stmt.m11847e(columnName);
    }

    @Override // p353k3.Row2
    public Long getLong(int index) {
        return this.stmt.m11844b(index);
    }
}

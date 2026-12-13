package p386k4;

import java.util.List;
import java.util.Map;
import p353h4.DatabaseTableInfo;
import p364i4.ColumnValue;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: k4.a, reason: use source file name */
/* JADX INFO: compiled from: UpsertQuery.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR4\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lk4/a;", "", "Lh4/d;", "tableInfo", "", "", "", "Li4/d;", "data", "<init>", "(Lh4/d;Ljava/util/List;)V", "a", "Lh4/d;", "b", "()Lh4/d;", "Ljava/util/List;", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UpsertQuery {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DatabaseTableInfo tableInfo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List<Map<String, ColumnValue>> data;

    public UpsertQuery(DatabaseTableInfo tableInfo, List<Map<String, ColumnValue>> data) {
        Intrinsics3.m34267g(tableInfo, "tableInfo");
        Intrinsics3.m34267g(data, "data");
        this.tableInfo = tableInfo;
        this.data = data;
    }

    /* JADX INFO: renamed from: a */
    public final List<Map<String, ColumnValue>> m33758a() {
        return this.data;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DatabaseTableInfo getTableInfo() {
        return this.tableInfo;
    }
}

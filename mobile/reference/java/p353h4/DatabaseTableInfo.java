package p353h4;

import ch.qos.logback.core.joran.action.Action;
import java.util.List;
import p364i4.ColumnInfo2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: h4.d, reason: use source file name */
/* JADX INFO: compiled from: DatabaseTableInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lh4/d;", "", "", Action.NAME_ATTRIBUTE, "", "Li4/b;", "columns", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Ljava/util/List;", "()Ljava/util/List;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class DatabaseTableInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<ColumnInfo2> columns;

    public DatabaseTableInfo(String name, List<ColumnInfo2> columns) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(columns, "columns");
        this.name = name;
        this.columns = columns;
    }

    /* JADX INFO: renamed from: a */
    public final List<ColumnInfo2> m29547a() {
        return this.columns;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }
}

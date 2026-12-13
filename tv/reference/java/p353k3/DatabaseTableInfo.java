package p353k3;

import ch.qos.logback.core.joran.action.Action;
import java.util.List;
import p363l3.ColumnInfo2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k3.d, reason: use source file name */
/* JADX INFO: compiled from: DatabaseTableInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lk3/d;", "", "", Action.NAME_ATTRIBUTE, "", "Ll3/b;", "columns", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Ljava/util/List;", "()Ljava/util/List;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class DatabaseTableInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<ColumnInfo2> columns;

    public DatabaseTableInfo(String name, List<ColumnInfo2> columns) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(columns, "columns");
        this.name = name;
        this.columns = columns;
    }

    /* JADX INFO: renamed from: a */
    public final List<ColumnInfo2> m19267a() {
        return this.columns;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }
}

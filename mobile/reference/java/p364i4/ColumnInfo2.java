package p364i4;

import ch.qos.logback.core.joran.action.Action;
import java.util.List;
import p334f7.Collections4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: i4.b, reason: use source file name */
/* JADX INFO: compiled from: ColumnInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0010\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Li4/b;", "", "", Action.NAME_ATTRIBUTE, "Li4/c;", "columnType", "", "Li4/a;", "constraints", "<init>", "(Ljava/lang/String;Li4/c;Ljava/util/List;)V", "(Ljava/lang/String;Li4/c;)V", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "b", "Li4/c;", "()Li4/c;", "Ljava/util/List;", "()Ljava/util/List;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ColumnInfo2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ColumnType columnType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List<ColumnConstraint> constraints;

    /* JADX WARN: Multi-variable type inference failed */
    public ColumnInfo2(String name, ColumnType columnType, List<? extends ColumnConstraint> constraints) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(columnType, "columnType");
        Intrinsics3.m34267g(constraints, "constraints");
        this.name = name;
        this.columnType = columnType;
        this.constraints = constraints;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ColumnType getColumnType() {
        return this.columnType;
    }

    /* JADX INFO: renamed from: b */
    public final List<ColumnConstraint> m29793b() {
        return this.constraints;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ColumnInfo2(String name, ColumnType columnType) {
        this(name, columnType, Collections4.m28624m());
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(columnType, "columnType");
    }
}

package p501z1;

import androidx.core.app.NotificationCompat;
import p353k3.DatabaseTableInfo;
import p363l3.ColumnConstraint;
import p363l3.ColumnInfo2;
import p363l3.ColumnType;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: z1.b, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogTableInfo_N92_fabac9d7.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lz1/b;", "Lk3/d;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FilteringLogTableInfo_N92_fabac9d7 extends DatabaseTableInfo {

    /* JADX INFO: renamed from: c */
    public static final FilteringLogTableInfo_N92_fabac9d7 f21920c = new FilteringLogTableInfo_N92_fabac9d7();

    public FilteringLogTableInfo_N92_fabac9d7() {
        super("filtering_log", Collections5.m22328p(new ColumnInfo2("id", ColumnType.b.f17531a, CollectionsJVM.m22317e(ColumnConstraint.d.f17526a)), new ColumnInfo2(NotificationCompat.CATEGORY_EVENT, ColumnType.c.f17532a, CollectionsJVM.m22317e(ColumnConstraint.c.f17525a))));
    }
}

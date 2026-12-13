package p102K1;

import androidx.core.app.NotificationCompat;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p353h4.DatabaseTableInfo;
import p364i4.ColumnConstraint;
import p364i4.ColumnInfo2;
import p364i4.ColumnType;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: K1.b, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogTableInfo_N92_fabac9d7.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LK1/b;", "Lh4/d;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilteringLogTableInfo_N92_fabac9d7 extends DatabaseTableInfo {

    /* JADX INFO: renamed from: c */
    public static final FilteringLogTableInfo_N92_fabac9d7 f5990c = new FilteringLogTableInfo_N92_fabac9d7();

    public FilteringLogTableInfo_N92_fabac9d7() {
        super("filtering_log", Collections4.m28627p(new ColumnInfo2("id", ColumnType.b.f33708a, CollectionsJVM.m28616e(ColumnConstraint.d.f33703a)), new ColumnInfo2(NotificationCompat.CATEGORY_EVENT, ColumnType.c.f33709a, CollectionsJVM.m28616e(ColumnConstraint.c.f33702a))));
    }
}

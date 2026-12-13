package p353h4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: h4.e, reason: use source file name */
/* JADX INFO: compiled from: Row.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lh4/e;", "", "", "columnName", "", "b", "(Ljava/lang/String;)Ljava/lang/Integer;", "index", "", "getLong", "(I)Ljava/lang/Long;", "a", "(Ljava/lang/String;)Ljava/lang/Long;", "c", "(I)Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/lang/String;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface Row2 {
    /* JADX INFO: renamed from: a */
    Long mo29549a(String columnName);

    /* JADX INFO: renamed from: b */
    Integer mo29550b(String columnName);

    /* JADX INFO: renamed from: c */
    String mo29551c(int index);

    /* JADX INFO: renamed from: d */
    String mo29552d(String columnName);

    Long getLong(int index);
}

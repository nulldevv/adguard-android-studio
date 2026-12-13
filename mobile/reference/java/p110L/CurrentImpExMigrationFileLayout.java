package p110L;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L.b, reason: use source file name */
/* JADX INFO: compiled from: CurrentImpExMigrationFileLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, m34209d2 = {"LL/b;", "", "<init>", "()V", "", "id", "", "b", "(I)Ljava/lang/String;", "a", "storedPath", "c", "(Ljava/lang/String;)Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CurrentImpExMigrationFileLayout {

    /* JADX INFO: renamed from: a */
    public static final CurrentImpExMigrationFileLayout f6178a = new CurrentImpExMigrationFileLayout();

    /* JADX INFO: renamed from: a */
    public final String m7276a(int id) {
        return "/files/dns_filters/filter_" + id + ".txt";
    }

    /* JADX INFO: renamed from: b */
    public final String m7277b(int id) {
        return "/files/filters/filter_" + id + ".txt";
    }

    /* JADX INFO: renamed from: c */
    public final String m7278c(String storedPath) {
        Intrinsics3.m34267g(storedPath, "storedPath");
        return "/files" + storedPath;
    }

    /* JADX INFO: renamed from: d */
    public final String m7279d(String storedPath) {
        Intrinsics3.m34267g(storedPath, "storedPath");
        return "/files" + storedPath;
    }
}

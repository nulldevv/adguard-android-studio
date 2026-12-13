package p108M;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M.a, reason: use source file name */
/* JADX INFO: compiled from: ImpExArchivePaths.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, m19802d2 = {"LM/a;", "", "<init>", "()V", "", "id", "", "b", "(I)Ljava/lang/String;", "a", Action.NAME_ATTRIBUTE, "c", "(Ljava/lang/String;)Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ImpExArchivePaths {

    /* JADX INFO: renamed from: a */
    public static final ImpExArchivePaths f3260a = new ImpExArchivePaths();

    /* JADX INFO: renamed from: a */
    public final String m3981a(int id) {
        return "dns_filters/filter_" + id + ".txt";
    }

    /* JADX INFO: renamed from: b */
    public final String m3982b(int id) {
        return "filters/filter_" + id + ".txt";
    }

    /* JADX INFO: renamed from: c */
    public final String m3983c(String name) {
        Intrinsics.m19859f(name, "name");
        return "userscripts/" + name + ".meta";
    }

    /* JADX INFO: renamed from: d */
    public final String m3984d(String name) {
        Intrinsics.m19859f(name, "name");
        return "userscripts/" + name + ".source";
    }
}

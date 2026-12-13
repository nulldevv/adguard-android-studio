package p471s1;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: s1.a, reason: use source file name */
/* JADX INFO: compiled from: BrowserSession.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Ls1/a;", "", "", "uid", "Ls1/b;", "configuration", "<init>", "(Ljava/lang/String;Ls1/b;)V", "a", "Ljava/lang/String;", "getUid", "()Ljava/lang/String;", "b", "Ls1/b;", "()Ls1/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BrowserSession {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String uid;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final BrowserSessionConfiguration configuration;

    public BrowserSession(String uid, BrowserSessionConfiguration configuration) {
        Intrinsics3.m34267g(uid, "uid");
        Intrinsics3.m34267g(configuration, "configuration");
        this.uid = uid;
        this.configuration = configuration;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final BrowserSessionConfiguration getConfiguration() {
        return this.configuration;
    }
}

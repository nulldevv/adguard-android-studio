package p402p2;

import ch.qos.logback.core.joran.action.Action;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: p2.M, reason: use source file name */
/* JADX INFO: compiled from: Threading.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m19802d2 = {"Lp2/M;", "", "", Action.NAME_ATTRIBUTE, "Lp2/K;", "b", "(Ljava/lang/String;)Lp2/K;", "", "threads", "Lp2/O;", "c", "(Ljava/lang/String;I)Lp2/O;", "getBackground", "()Lp2/O;", "background", "a", "()Lp2/K;", "main", "concurrency_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface Threading {
    /* JADX INFO: renamed from: a */
    SerialWorkExecutor mo22972a();

    /* JADX INFO: renamed from: b */
    SerialWorkExecutor mo22973b(String name);

    /* JADX INFO: renamed from: c */
    WorkExecutor mo22974c(String name, int threads);

    WorkExecutor getBackground();
}

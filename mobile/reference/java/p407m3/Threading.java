package p407m3;

import ch.qos.logback.core.joran.action.Action;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: m3.N, reason: use source file name */
/* JADX INFO: compiled from: Threading.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"Lm3/N;", "", "", Action.NAME_ATTRIBUTE, "Lm3/L;", "b", "(Ljava/lang/String;)Lm3/L;", "", "threads", "Lm3/P;", "c", "(Ljava/lang/String;I)Lm3/P;", "getBackground", "()Lm3/P;", "background", "a", "()Lm3/L;", "main", "concurrency_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface Threading {
    /* JADX INFO: renamed from: a */
    SerialWorkExecutor mo34953a();

    /* JADX INFO: renamed from: b */
    SerialWorkExecutor mo34954b(String name);

    /* JADX INFO: renamed from: c */
    WorkExecutor mo34955c(String name, int threads);

    WorkExecutor getBackground();
}

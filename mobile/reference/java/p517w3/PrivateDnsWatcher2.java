package p517w3;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: w3.l, reason: use source file name */
/* JADX INFO: compiled from: PrivateDnsWatcher.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m34209d2 = {"Lw3/l;", "", "Lw3/k;", "listener", "Le7/E;", "a", "(Lw3/k;)V", "start", "()V", "Lw3/j;", "getState", "()Lw3/j;", "state", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface PrivateDnsWatcher2 {
    /* JADX INFO: renamed from: a */
    void mo39516a(PrivateDnsWatcher listener);

    PrivateDnsState getState();

    void start();
}

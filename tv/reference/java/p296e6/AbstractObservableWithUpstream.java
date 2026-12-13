package p296e6;

import p213X5.Observable;
import p213X5.ObservableSource;

/* JADX INFO: renamed from: e6.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractObservableWithUpstream.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractObservableWithUpstream<T, U> extends Observable<U> {

    /* JADX INFO: renamed from: e */
    public final ObservableSource<T> f12914e;

    public AbstractObservableWithUpstream(ObservableSource<T> observableSource) {
        this.f12914e = observableSource;
    }
}

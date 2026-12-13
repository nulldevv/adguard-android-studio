package p227W6;

import p157P6.Observable;
import p157P6.ObservableSource;

/* JADX INFO: renamed from: W6.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractObservableWithUpstream.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractObservableWithUpstream<T, U> extends Observable<U> {

    /* JADX INFO: renamed from: e */
    public final ObservableSource<T> f11812e;

    public AbstractObservableWithUpstream(ObservableSource<T> observableSource) {
        this.f11812e = observableSource;
    }
}

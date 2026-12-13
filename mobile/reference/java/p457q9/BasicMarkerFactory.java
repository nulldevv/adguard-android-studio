package p457q9;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p435o9.IMarkerFactory;
import p435o9.Marker2;

/* JADX INFO: renamed from: q9.b, reason: use source file name */
/* JADX INFO: compiled from: BasicMarkerFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class BasicMarkerFactory implements IMarkerFactory {

    /* JADX INFO: renamed from: a */
    public final ConcurrentMap<String, Marker2> f39483a = new ConcurrentHashMap();

    @Override // p435o9.IMarkerFactory
    /* JADX INFO: renamed from: a */
    public Marker2 mo36840a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Marker name cannot be null");
        }
        Marker2 marker2 = this.f39483a.get(str);
        if (marker2 != null) {
            return marker2;
        }
        BasicMarker basicMarker = new BasicMarker(str);
        Marker2 marker2PutIfAbsent = this.f39483a.putIfAbsent(str, basicMarker);
        return marker2PutIfAbsent != null ? marker2PutIfAbsent : basicMarker;
    }
}

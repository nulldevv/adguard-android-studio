package p448t8;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p428r8.IMarkerFactory;
import p428r8.Marker2;

/* JADX INFO: renamed from: t8.b, reason: use source file name */
/* JADX INFO: compiled from: BasicMarkerFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class BasicMarkerFactory implements IMarkerFactory {

    /* JADX INFO: renamed from: a */
    public final ConcurrentMap<String, Marker2> f20911a = new ConcurrentHashMap();

    @Override // p428r8.IMarkerFactory
    /* JADX INFO: renamed from: a */
    public Marker2 mo23789a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Marker name cannot be null");
        }
        Marker2 marker2 = this.f20911a.get(str);
        if (marker2 != null) {
            return marker2;
        }
        BasicMarker basicMarker = new BasicMarker(str);
        Marker2 marker2PutIfAbsent = this.f20911a.putIfAbsent(str, basicMarker);
        return marker2PutIfAbsent != null ? marker2PutIfAbsent : basicMarker;
    }
}

package p448t8;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p428r8.Marker2;

/* JADX INFO: renamed from: t8.a, reason: use source file name */
/* JADX INFO: compiled from: BasicMarker.java */
/* JADX INFO: loaded from: classes3.dex */
public class BasicMarker implements Marker2 {

    /* JADX INFO: renamed from: j */
    public static String f20906j = "[ ";

    /* JADX INFO: renamed from: k */
    public static String f20907k = " ]";

    /* JADX INFO: renamed from: l */
    public static String f20908l = ", ";

    /* JADX INFO: renamed from: e */
    public final String f20909e;

    /* JADX INFO: renamed from: i */
    public List<Marker2> f20910i = new CopyOnWriteArrayList();

    public BasicMarker(String str) {
        if (str == null) {
            throw new IllegalArgumentException("A marker name cannot be null");
        }
        this.f20909e = str;
    }

    /* JADX INFO: renamed from: a */
    public boolean m25052a() {
        return this.f20910i.size() > 0;
    }

    /* JADX INFO: renamed from: b */
    public Iterator<Marker2> m25053b() {
        return this.f20910i.iterator();
    }

    @Override // p428r8.Marker2
    public boolean contains(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Other cannot be null");
        }
        if (this.f20909e.equals(str)) {
            return true;
        }
        if (!m25052a()) {
            return false;
        }
        Iterator<Marker2> it = this.f20910i.iterator();
        while (it.hasNext()) {
            if (it.next().contains(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // p428r8.Marker2
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof Marker2)) {
            return this.f20909e.equals(((Marker2) obj).getName());
        }
        return false;
    }

    @Override // p428r8.Marker2
    public String getName() {
        return this.f20909e;
    }

    public int hashCode() {
        return this.f20909e.hashCode();
    }

    @Override // p428r8.Marker2
    /* JADX INFO: renamed from: n */
    public boolean mo23814n(Marker2 marker2) {
        if (marker2 == null) {
            throw new IllegalArgumentException("Other cannot be null");
        }
        if (equals(marker2)) {
            return true;
        }
        if (!m25052a()) {
            return false;
        }
        Iterator<Marker2> it = this.f20910i.iterator();
        while (it.hasNext()) {
            if (it.next().mo23814n(marker2)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        if (!m25052a()) {
            return getName();
        }
        Iterator<Marker2> itM25053b = m25053b();
        StringBuilder sb = new StringBuilder(getName());
        sb.append(' ');
        sb.append(f20906j);
        while (itM25053b.hasNext()) {
            sb.append(itM25053b.next().getName());
            if (itM25053b.hasNext()) {
                sb.append(f20908l);
            }
        }
        sb.append(f20907k);
        return sb.toString();
    }
}

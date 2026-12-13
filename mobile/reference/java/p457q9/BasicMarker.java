package p457q9;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p435o9.Marker2;

/* JADX INFO: renamed from: q9.a, reason: use source file name */
/* JADX INFO: compiled from: BasicMarker.java */
/* JADX INFO: loaded from: classes3.dex */
public class BasicMarker implements Marker2 {

    /* JADX INFO: renamed from: j */
    public static String f39478j = "[ ";

    /* JADX INFO: renamed from: k */
    public static String f39479k = " ]";

    /* JADX INFO: renamed from: l */
    public static String f39480l = ", ";

    /* JADX INFO: renamed from: e */
    public final String f39481e;

    /* JADX INFO: renamed from: i */
    public List<Marker2> f39482i = new CopyOnWriteArrayList();

    public BasicMarker(String str) {
        if (str == null) {
            throw new IllegalArgumentException("A marker name cannot be null");
        }
        this.f39481e = str;
    }

    /* JADX INFO: renamed from: a */
    public boolean m37656a() {
        return this.f39482i.size() > 0;
    }

    /* JADX INFO: renamed from: b */
    public Iterator<Marker2> m37657b() {
        return this.f39482i.iterator();
    }

    @Override // p435o9.Marker2
    public boolean contains(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Other cannot be null");
        }
        if (this.f39481e.equals(str)) {
            return true;
        }
        if (!m37656a()) {
            return false;
        }
        Iterator<Marker2> it = this.f39482i.iterator();
        while (it.hasNext()) {
            if (it.next().contains(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // p435o9.Marker2
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof Marker2)) {
            return this.f39481e.equals(((Marker2) obj).getName());
        }
        return false;
    }

    @Override // p435o9.Marker2
    public String getName() {
        return this.f39481e;
    }

    public int hashCode() {
        return this.f39481e.hashCode();
    }

    @Override // p435o9.Marker2
    /* JADX INFO: renamed from: s */
    public boolean mo36865s(Marker2 marker2) {
        if (marker2 == null) {
            throw new IllegalArgumentException("Other cannot be null");
        }
        if (equals(marker2)) {
            return true;
        }
        if (!m37656a()) {
            return false;
        }
        Iterator<Marker2> it = this.f39482i.iterator();
        while (it.hasNext()) {
            if (it.next().mo36865s(marker2)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        if (!m37656a()) {
            return getName();
        }
        Iterator<Marker2> itM37657b = m37657b();
        StringBuilder sb = new StringBuilder(getName());
        sb.append(' ');
        sb.append(f39478j);
        while (itM37657b.hasNext()) {
            sb.append(itM37657b.next().getName());
            if (itM37657b.hasNext()) {
                sb.append(f39480l);
            }
        }
        sb.append(f39479k);
        return sb.toString();
    }
}

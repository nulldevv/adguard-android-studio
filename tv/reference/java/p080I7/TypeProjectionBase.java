package p080I7;

/* JADX INFO: renamed from: I7.m0, reason: use source file name */
/* JADX INFO: compiled from: TypeProjectionBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class TypeProjectionBase implements TypeProjection {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TypeProjection)) {
            return false;
        }
        TypeProjection typeProjection = (TypeProjection) obj;
        return mo2575b() == typeProjection.mo2575b() && mo2574a() == typeProjection.mo2574a() && getType().equals(typeProjection.getType());
    }

    public int hashCode() {
        int iHashCode = mo2574a().hashCode();
        if (TypeUtils.m2818w(getType())) {
            return (iHashCode * 31) + 19;
        }
        return (iHashCode * 31) + (mo2575b() ? 17 : getType().hashCode());
    }

    public String toString() {
        if (mo2575b()) {
            return "*";
        }
        if (mo2574a() == Variance.INVARIANT) {
            return getType().toString();
        }
        return mo2574a() + " " + getType();
    }
}

package p009A8;

/* JADX INFO: renamed from: A8.m0, reason: use source file name */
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
        return mo345b() == typeProjection.mo345b() && mo344a() == typeProjection.mo344a() && getType().equals(typeProjection.getType());
    }

    public int hashCode() {
        int iHashCode = mo344a().hashCode();
        if (TypeUtils.m591w(getType())) {
            return (iHashCode * 31) + 19;
        }
        return (iHashCode * 31) + (mo345b() ? 17 : getType().hashCode());
    }

    public String toString() {
        if (mo345b()) {
            return "*";
        }
        if (mo344a() == Variance.INVARIANT) {
            return getType().toString();
        }
        return mo344a() + " " + getType();
    }
}

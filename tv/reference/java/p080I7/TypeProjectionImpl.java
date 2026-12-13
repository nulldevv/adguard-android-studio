package p080I7;

import p089J7.KotlinTypeRefiner;

/* JADX INFO: renamed from: I7.n0, reason: use source file name */
/* JADX INFO: compiled from: TypeProjectionImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class TypeProjectionImpl extends TypeProjectionBase {

    /* JADX INFO: renamed from: a */
    public final Variance f2322a;

    /* JADX INFO: renamed from: b */
    public final KotlinType2 f2323b;

    public TypeProjectionImpl(Variance variance, KotlinType2 kotlinType2) {
        if (variance == null) {
            m2743c(0);
        }
        if (kotlinType2 == null) {
            m2743c(1);
        }
        this.f2322a = variance;
        this.f2323b = kotlinType2;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m2743c(int i9) {
        String str = (i9 == 4 || i9 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 4 || i9 == 5) ? 2 : 3];
        switch (i9) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "type";
                break;
            case 4:
            case 5:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case 6:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i9 == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i9 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i9 == 3) {
            objArr[2] = "replaceType";
        } else if (i9 != 4 && i9 != 5) {
            if (i9 != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String str2 = String.format(str, objArr);
        if (i9 != 4 && i9 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p080I7.TypeProjection
    /* JADX INFO: renamed from: a */
    public Variance mo2574a() {
        Variance variance = this.f2322a;
        if (variance == null) {
            m2743c(4);
        }
        return variance;
    }

    @Override // p080I7.TypeProjection
    /* JADX INFO: renamed from: b */
    public boolean mo2575b() {
        return false;
    }

    @Override // p080I7.TypeProjection
    public KotlinType2 getType() {
        KotlinType2 kotlinType2 = this.f2323b;
        if (kotlinType2 == null) {
            m2743c(5);
        }
        return kotlinType2;
    }

    @Override // p080I7.TypeProjection
    /* JADX INFO: renamed from: p */
    public TypeProjection mo2576p(KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            m2743c(6);
        }
        return new TypeProjectionImpl(this.f2322a, kotlinTypeRefiner.mo2713a(this.f2323b));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TypeProjectionImpl(KotlinType2 kotlinType2) {
        this(Variance.INVARIANT, kotlinType2);
        if (kotlinType2 == null) {
            m2743c(2);
        }
    }
}

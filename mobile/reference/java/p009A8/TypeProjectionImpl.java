package p009A8;

import p019B8.KotlinTypeRefiner;

/* JADX INFO: renamed from: A8.n0, reason: use source file name */
/* JADX INFO: compiled from: TypeProjectionImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class TypeProjectionImpl extends TypeProjectionBase {

    /* JADX INFO: renamed from: a */
    public final Variance f405a;

    /* JADX INFO: renamed from: b */
    public final KotlinType2 f406b;

    public TypeProjectionImpl(Variance variance, KotlinType2 kotlinType2) {
        if (variance == null) {
            m516c(0);
        }
        if (kotlinType2 == null) {
            m516c(1);
        }
        this.f405a = variance;
        this.f406b = kotlinType2;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m516c(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5) ? 2 : 3];
        switch (i10) {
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
        if (i10 == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i10 == 3) {
            objArr[2] = "replaceType";
        } else if (i10 != 4 && i10 != 5) {
            if (i10 != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p009A8.TypeProjection
    /* JADX INFO: renamed from: a */
    public Variance mo344a() {
        Variance variance = this.f405a;
        if (variance == null) {
            m516c(4);
        }
        return variance;
    }

    @Override // p009A8.TypeProjection
    /* JADX INFO: renamed from: b */
    public boolean mo345b() {
        return false;
    }

    @Override // p009A8.TypeProjection
    public KotlinType2 getType() {
        KotlinType2 kotlinType2 = this.f406b;
        if (kotlinType2 == null) {
            m516c(5);
        }
        return kotlinType2;
    }

    @Override // p009A8.TypeProjection
    /* JADX INFO: renamed from: q */
    public TypeProjection mo346q(KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            m516c(6);
        }
        return new TypeProjectionImpl(this.f405a, kotlinTypeRefiner.mo486a(this.f406b));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TypeProjectionImpl(KotlinType2 kotlinType2) {
        this(Variance.INVARIANT, kotlinType2);
        if (kotlinType2 == null) {
            m516c(2);
        }
    }
}

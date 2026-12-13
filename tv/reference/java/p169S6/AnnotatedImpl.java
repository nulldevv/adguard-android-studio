package p169S6;

/* JADX INFO: renamed from: S6.b, reason: use source file name */
/* JADX INFO: compiled from: AnnotatedImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class AnnotatedImpl implements Annotations2 {

    /* JADX INFO: renamed from: e */
    public final Annotations3 f5331e;

    public AnnotatedImpl(Annotations3 annotations3) {
        if (annotations3 == null) {
            m6135E(0);
        }
        this.f5331e = annotations3;
    }

    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m6135E(int i9) {
        String str = i9 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i9 != 1 ? 3 : 2];
        if (i9 != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i9 != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i9 != 1) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i9 == 1) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // p169S6.Annotations2
    public Annotations3 getAnnotations() {
        Annotations3 annotations3 = this.f5331e;
        if (annotations3 == null) {
            m6135E(1);
        }
        return annotations3;
    }
}

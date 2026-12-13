package p108K7;

/* JADX INFO: renamed from: K7.b, reason: use source file name */
/* JADX INFO: compiled from: AnnotatedImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class AnnotatedImpl implements Annotations2 {

    /* JADX INFO: renamed from: e */
    public final Annotations3 f6122e;

    public AnnotatedImpl(Annotations3 annotations3) {
        if (annotations3 == null) {
            m7207G(0);
        }
        this.f6122e = annotations3;
    }

    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m7207G(int i10) {
        String str = i10 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 1 ? 3 : 2];
        if (i10 != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i10 != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i10 != 1) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 == 1) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // p108K7.Annotations2
    public Annotations3 getAnnotations() {
        Annotations3 annotations3 = this.f6122e;
        if (annotations3 == null) {
            m7207G(1);
        }
        return annotations3;
    }
}

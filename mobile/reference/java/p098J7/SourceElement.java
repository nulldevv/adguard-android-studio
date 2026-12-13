package p098J7;

/* JADX INFO: renamed from: J7.b0, reason: use source file name */
/* JADX INFO: compiled from: SourceElement.java */
/* JADX INFO: loaded from: classes3.dex */
public interface SourceElement {

    /* JADX INFO: renamed from: a */
    public static final SourceElement f5860a = new a();

    /* JADX INFO: renamed from: J7.b0$a */
    /* JADX INFO: compiled from: SourceElement.java */
    public static class a implements SourceElement {
        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m6906d(int i10) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/descriptors/SourceElement$1", "getContainingFile"));
        }

        @Override // p098J7.SourceElement
        /* JADX INFO: renamed from: a */
        public InterfaceC1011c0 mo6905a() {
            InterfaceC1011c0 interfaceC1011c0 = InterfaceC1011c0.f5864a;
            if (interfaceC1011c0 == null) {
                m6906d(0);
            }
            return interfaceC1011c0;
        }

        public String toString() {
            return "NO_SOURCE";
        }
    }

    /* JADX INFO: renamed from: a */
    InterfaceC1011c0 mo6905a();
}

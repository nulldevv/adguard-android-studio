package p160R6;

/* JADX INFO: renamed from: R6.b0, reason: use source file name */
/* JADX INFO: compiled from: SourceElement.java */
/* JADX INFO: loaded from: classes3.dex */
public interface SourceElement {

    /* JADX INFO: renamed from: a */
    public static final SourceElement f5097a = new a();

    /* JADX INFO: renamed from: R6.b0$a */
    /* JADX INFO: compiled from: SourceElement.java */
    public static class a implements SourceElement {
        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m5790d(int i9) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/descriptors/SourceElement$1", "getContainingFile"));
        }

        @Override // p160R6.SourceElement
        /* JADX INFO: renamed from: a */
        public InterfaceC1318c0 mo5789a() {
            InterfaceC1318c0 interfaceC1318c0 = InterfaceC1318c0.f5101a;
            if (interfaceC1318c0 == null) {
                m5790d(0);
            }
            return interfaceC1318c0;
        }

        public String toString() {
            return "NO_SOURCE";
        }
    }

    /* JADX INFO: renamed from: a */
    InterfaceC1318c0 mo5789a();
}

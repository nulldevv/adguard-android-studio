package p148O7;

import p098J7.InterfaceC1011c0;
import p158P7.ReflectJavaElement;
import p248Y7.JavaSourceElementFactory;
import p248Y7.JavaSourceElementFactory2;
import p258Z7.InterfaceC2686l;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O7.l, reason: use source file name */
/* JADX INFO: compiled from: RuntimeSourceElementFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class RuntimeSourceElementFactory implements JavaSourceElementFactory2 {

    /* JADX INFO: renamed from: a */
    public static final RuntimeSourceElementFactory f7975a = new RuntimeSourceElementFactory();

    /* JADX INFO: renamed from: O7.l$a */
    /* JADX INFO: compiled from: RuntimeSourceElementFactory.kt */
    public static final class a implements JavaSourceElementFactory {

        /* JADX INFO: renamed from: b */
        public final ReflectJavaElement f7976b;

        public a(ReflectJavaElement javaElement) {
            Intrinsics3.m34267g(javaElement, "javaElement");
            this.f7976b = javaElement;
        }

        @Override // p098J7.SourceElement
        /* JADX INFO: renamed from: a */
        public InterfaceC1011c0 mo6905a() {
            InterfaceC1011c0 NO_SOURCE_FILE = InterfaceC1011c0.f5864a;
            Intrinsics3.m34266f(NO_SOURCE_FILE, "NO_SOURCE_FILE");
            return NO_SOURCE_FILE;
        }

        @Override // p248Y7.JavaSourceElementFactory
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ReflectJavaElement mo9325b() {
            return this.f7976b;
        }

        public String toString() {
            return a.class.getName() + ": " + mo9325b();
        }
    }

    @Override // p248Y7.JavaSourceElementFactory2
    /* JADX INFO: renamed from: a */
    public JavaSourceElementFactory mo9324a(InterfaceC2686l javaElement) {
        Intrinsics3.m34267g(javaElement, "javaElement");
        return new a((ReflectJavaElement) javaElement);
    }
}

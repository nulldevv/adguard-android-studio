package p205W6;

import p160R6.InterfaceC1318c0;
import p214X6.ReflectJavaElement;
import p317g7.JavaSourceElementFactory;
import p317g7.JavaSourceElementFactory2;
import p327h7.InterfaceC5535l;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W6.l, reason: use source file name */
/* JADX INFO: compiled from: RuntimeSourceElementFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class RuntimeSourceElementFactory implements JavaSourceElementFactory2 {

    /* JADX INFO: renamed from: a */
    public static final RuntimeSourceElementFactory f6145a = new RuntimeSourceElementFactory();

    /* JADX INFO: renamed from: W6.l$a */
    /* JADX INFO: compiled from: RuntimeSourceElementFactory.kt */
    public static final class a implements JavaSourceElementFactory {

        /* JADX INFO: renamed from: b */
        public final ReflectJavaElement f6146b;

        public a(ReflectJavaElement javaElement) {
            Intrinsics.m19859f(javaElement, "javaElement");
            this.f6146b = javaElement;
        }

        @Override // p160R6.SourceElement
        /* JADX INFO: renamed from: a */
        public InterfaceC1318c0 mo5789a() {
            InterfaceC1318c0 NO_SOURCE_FILE = InterfaceC1318c0.f5101a;
            Intrinsics.m19858e(NO_SOURCE_FILE, "NO_SOURCE_FILE");
            return NO_SOURCE_FILE;
        }

        @Override // p317g7.JavaSourceElementFactory
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ReflectJavaElement mo7391b() {
            return this.f6146b;
        }

        public String toString() {
            return a.class.getName() + ": " + mo7391b();
        }
    }

    @Override // p317g7.JavaSourceElementFactory2
    /* JADX INFO: renamed from: a */
    public JavaSourceElementFactory mo7390a(InterfaceC5535l javaElement) {
        Intrinsics.m19859f(javaElement, "javaElement");
        return new a((ReflectJavaElement) javaElement);
    }
}

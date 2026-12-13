package p447t7;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.PackageFragmentDescriptor;
import p160R6.TypeParameterDescriptor;
import p386n6.ReversedViews3;
import p417q7.FqNameUnsafe;
import p417q7.Name2;
import p457u7.DescriptorUtils;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t7.b, reason: use source file name */
/* JADX INFO: compiled from: ClassifierNamePolicy.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface ClassifierNamePolicy {

    /* JADX INFO: renamed from: t7.b$a */
    /* JADX INFO: compiled from: ClassifierNamePolicy.kt */
    public static final class a implements ClassifierNamePolicy {

        /* JADX INFO: renamed from: a */
        public static final a f20811a = new a();

        @Override // p447t7.ClassifierNamePolicy
        /* JADX INFO: renamed from: a */
        public String mo24798a(ClassifierDescriptor classifier, DescriptorRenderer2 renderer) {
            Intrinsics.m19859f(classifier, "classifier");
            Intrinsics.m19859f(renderer, "renderer");
            if (classifier instanceof TypeParameterDescriptor) {
                Name2 name = ((TypeParameterDescriptor) classifier).getName();
                Intrinsics.m19858e(name, "getName(...)");
                return renderer.mo24806v(name, false);
            }
            FqNameUnsafe fqNameUnsafeM25318m = DescriptorUtils.m25318m(classifier);
            Intrinsics.m19858e(fqNameUnsafeM25318m, "getFqName(...)");
            return renderer.mo24805u(fqNameUnsafeM25318m);
        }
    }

    /* JADX INFO: renamed from: t7.b$b */
    /* JADX INFO: compiled from: ClassifierNamePolicy.kt */
    public static final class b implements ClassifierNamePolicy {

        /* JADX INFO: renamed from: a */
        public static final b f20812a = new b();

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [R6.h, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v1, types: [R6.J, R6.m] */
        /* JADX WARN: Type inference failed for: r2v2, types: [R6.m] */
        @Override // p447t7.ClassifierNamePolicy
        /* JADX INFO: renamed from: a */
        public String mo24798a(ClassifierDescriptor classifier, DescriptorRenderer2 renderer) {
            Intrinsics.m19859f(classifier, "classifier");
            Intrinsics.m19859f(renderer, "renderer");
            if (classifier instanceof TypeParameterDescriptor) {
                Name2 name = ((TypeParameterDescriptor) classifier).getName();
                Intrinsics.m19858e(name, "getName(...)");
                return renderer.mo24806v(name, false);
            }
            ArrayList arrayList = new ArrayList();
            do {
                arrayList.add(classifier.getName());
                classifier = classifier.mo1806b();
            } while (classifier instanceof ClassDescriptor);
            return RenderingUtils.m25048c(ReversedViews3.m22358T(arrayList));
        }
    }

    /* JADX INFO: renamed from: t7.b$c */
    /* JADX INFO: compiled from: ClassifierNamePolicy.kt */
    public static final class c implements ClassifierNamePolicy {

        /* JADX INFO: renamed from: a */
        public static final c f20813a = new c();

        @Override // p447t7.ClassifierNamePolicy
        /* JADX INFO: renamed from: a */
        public String mo24798a(ClassifierDescriptor classifier, DescriptorRenderer2 renderer) {
            Intrinsics.m19859f(classifier, "classifier");
            Intrinsics.m19859f(renderer, "renderer");
            return m24799b(classifier);
        }

        /* JADX INFO: renamed from: b */
        public final String m24799b(ClassifierDescriptor classifierDescriptor) {
            Name2 name = classifierDescriptor.getName();
            Intrinsics.m19858e(name, "getName(...)");
            String strM25047b = RenderingUtils.m25047b(name);
            if (classifierDescriptor instanceof TypeParameterDescriptor) {
                return strM25047b;
            }
            DeclarationDescriptor declarationDescriptorMo1806b = classifierDescriptor.mo1806b();
            Intrinsics.m19858e(declarationDescriptorMo1806b, "getContainingDeclaration(...)");
            String strM24800c = m24800c(declarationDescriptorMo1806b);
            if (strM24800c == null || Intrinsics.m19854a(strM24800c, "")) {
                return strM25047b;
            }
            return strM24800c + CoreConstants.DOT + strM25047b;
        }

        /* JADX INFO: renamed from: c */
        public final String m24800c(DeclarationDescriptor declarationDescriptor) {
            if (declarationDescriptor instanceof ClassDescriptor) {
                return m24799b((ClassifierDescriptor) declarationDescriptor);
            }
            if (!(declarationDescriptor instanceof PackageFragmentDescriptor)) {
                return null;
            }
            FqNameUnsafe fqNameUnsafeM23570j = ((PackageFragmentDescriptor) declarationDescriptor).mo5767d().m23570j();
            Intrinsics.m19858e(fqNameUnsafeM23570j, "toUnsafe(...)");
            return RenderingUtils.m25046a(fqNameUnsafeM23570j);
        }
    }

    /* JADX INFO: renamed from: a */
    String mo24798a(ClassifierDescriptor classifierDescriptor, DescriptorRenderer2 descriptorRenderer2);
}

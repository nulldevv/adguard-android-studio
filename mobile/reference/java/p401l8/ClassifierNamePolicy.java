package p401l8;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.PackageFragmentDescriptor;
import p098J7.TypeParameterDescriptor;
import p334f7.ReversedViews3;
import p368i8.FqNameUnsafe;
import p368i8.Name2;
import p412m8.DescriptorUtils;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: l8.b, reason: use source file name */
/* JADX INFO: compiled from: ClassifierNamePolicy.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface ClassifierNamePolicy {

    /* JADX INFO: renamed from: l8.b$a */
    /* JADX INFO: compiled from: ClassifierNamePolicy.kt */
    public static final class a implements ClassifierNamePolicy {

        /* JADX INFO: renamed from: a */
        public static final a f37017a = new a();

        @Override // p401l8.ClassifierNamePolicy
        /* JADX INFO: renamed from: a */
        public String mo34399a(ClassifierDescriptor classifier, DescriptorRenderer2 renderer) {
            Intrinsics3.m34267g(classifier, "classifier");
            Intrinsics3.m34267g(renderer, "renderer");
            if (classifier instanceof TypeParameterDescriptor) {
                Name2 name = ((TypeParameterDescriptor) classifier).getName();
                Intrinsics3.m34266f(name, "getName(...)");
                return renderer.mo34407v(name, false);
            }
            FqNameUnsafe fqNameUnsafeM35191m = DescriptorUtils.m35191m(classifier);
            Intrinsics3.m34266f(fqNameUnsafeM35191m, "getFqName(...)");
            return renderer.mo34406u(fqNameUnsafeM35191m);
        }
    }

    /* JADX INFO: renamed from: l8.b$b */
    /* JADX INFO: compiled from: ClassifierNamePolicy.kt */
    public static final class b implements ClassifierNamePolicy {

        /* JADX INFO: renamed from: a */
        public static final b f37018a = new b();

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [J7.h, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v1, types: [J7.J, J7.m] */
        /* JADX WARN: Type inference failed for: r2v2, types: [J7.m] */
        @Override // p401l8.ClassifierNamePolicy
        /* JADX INFO: renamed from: a */
        public String mo34399a(ClassifierDescriptor classifier, DescriptorRenderer2 renderer) {
            Intrinsics3.m34267g(classifier, "classifier");
            Intrinsics3.m34267g(renderer, "renderer");
            if (classifier instanceof TypeParameterDescriptor) {
                Name2 name = ((TypeParameterDescriptor) classifier).getName();
                Intrinsics3.m34266f(name, "getName(...)");
                return renderer.mo34407v(name, false);
            }
            ArrayList arrayList = new ArrayList();
            do {
                arrayList.add(classifier.getName());
                classifier = classifier.mo1427b();
            } while (classifier instanceof ClassDescriptor);
            return RenderingUtils.m34650c(ReversedViews3.m28657T(arrayList));
        }
    }

    /* JADX INFO: renamed from: l8.b$c */
    /* JADX INFO: compiled from: ClassifierNamePolicy.kt */
    public static final class c implements ClassifierNamePolicy {

        /* JADX INFO: renamed from: a */
        public static final c f37019a = new c();

        @Override // p401l8.ClassifierNamePolicy
        /* JADX INFO: renamed from: a */
        public String mo34399a(ClassifierDescriptor classifier, DescriptorRenderer2 renderer) {
            Intrinsics3.m34267g(classifier, "classifier");
            Intrinsics3.m34267g(renderer, "renderer");
            return m34400b(classifier);
        }

        /* JADX INFO: renamed from: b */
        public final String m34400b(ClassifierDescriptor classifierDescriptor) {
            Name2 name = classifierDescriptor.getName();
            Intrinsics3.m34266f(name, "getName(...)");
            String strM34649b = RenderingUtils.m34649b(name);
            if (classifierDescriptor instanceof TypeParameterDescriptor) {
                return strM34649b;
            }
            DeclarationDescriptor declarationDescriptorMo1427b = classifierDescriptor.mo1427b();
            Intrinsics3.m34266f(declarationDescriptorMo1427b, "getContainingDeclaration(...)");
            String strM34401c = m34401c(declarationDescriptorMo1427b);
            if (strM34401c == null || Intrinsics3.m34262b(strM34401c, "")) {
                return strM34649b;
            }
            return strM34401c + CoreConstants.DOT + strM34649b;
        }

        /* JADX INFO: renamed from: c */
        public final String m34401c(DeclarationDescriptor declarationDescriptor) {
            if (declarationDescriptor instanceof ClassDescriptor) {
                return m34400b((ClassifierDescriptor) declarationDescriptor);
            }
            if (!(declarationDescriptor instanceof PackageFragmentDescriptor)) {
                return null;
            }
            FqNameUnsafe fqNameUnsafeM29873j = ((PackageFragmentDescriptor) declarationDescriptor).mo6879d().m29873j();
            Intrinsics3.m34266f(fqNameUnsafeM29873j, "toUnsafe(...)");
            return RenderingUtils.m34648a(fqNameUnsafeM29873j);
        }
    }

    /* JADX INFO: renamed from: a */
    String mo34399a(ClassifierDescriptor classifierDescriptor, DescriptorRenderer2 descriptorRenderer2);
}

package p401l8;

import java.util.Set;
import p368i8.FqName;

/* JADX INFO: renamed from: l8.f, reason: use source file name */
/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface DescriptorRenderer4 {

    /* JADX INFO: renamed from: l8.f$a */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m34592a(DescriptorRenderer4 descriptorRenderer4) {
            return descriptorRenderer4.mo34546o().getIncludeAnnotationArguments();
        }

        /* JADX INFO: renamed from: b */
        public static boolean m34593b(DescriptorRenderer4 descriptorRenderer4) {
            return descriptorRenderer4.mo34546o().getIncludeEmptyAnnotationArguments();
        }
    }

    /* JADX INFO: renamed from: a */
    void mo34504a(DescriptorRenderer7 descriptorRenderer7);

    /* JADX INFO: renamed from: b */
    void mo34507b(Set<FqName> set);

    /* JADX INFO: renamed from: c */
    void mo34510c(boolean z9);

    /* JADX INFO: renamed from: d */
    void mo34513d(Set<? extends DescriptorRenderer3> set);

    /* JADX INFO: renamed from: e */
    void mo34516e(boolean z9);

    /* JADX INFO: renamed from: f */
    boolean mo34519f();

    /* JADX INFO: renamed from: g */
    void mo34522g(boolean z9);

    /* JADX INFO: renamed from: h */
    void mo34525h(boolean z9);

    /* JADX INFO: renamed from: i */
    void mo34528i(boolean z9);

    /* JADX INFO: renamed from: j */
    void mo34531j(boolean z9);

    /* JADX INFO: renamed from: k */
    void mo34534k(DescriptorRenderer9 descriptorRenderer9);

    /* JADX INFO: renamed from: l */
    void mo34537l(ClassifierNamePolicy classifierNamePolicy);

    /* JADX INFO: renamed from: m */
    Set<FqName> mo34540m();

    /* JADX INFO: renamed from: n */
    boolean mo34543n();

    /* JADX INFO: renamed from: o */
    DescriptorRenderer mo34546o();

    /* JADX INFO: renamed from: p */
    void mo34549p(boolean z9);
}

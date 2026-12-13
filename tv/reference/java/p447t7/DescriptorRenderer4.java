package p447t7;

import java.util.Set;
import p417q7.FqName;

/* JADX INFO: renamed from: t7.f, reason: use source file name */
/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface DescriptorRenderer4 {

    /* JADX INFO: renamed from: t7.f$a */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m24991a(DescriptorRenderer4 descriptorRenderer4) {
            return descriptorRenderer4.mo24945o().getIncludeAnnotationArguments();
        }

        /* JADX INFO: renamed from: b */
        public static boolean m24992b(DescriptorRenderer4 descriptorRenderer4) {
            return descriptorRenderer4.mo24945o().getIncludeEmptyAnnotationArguments();
        }
    }

    /* JADX INFO: renamed from: a */
    void mo24903a(Set<FqName> set);

    /* JADX INFO: renamed from: b */
    void mo24906b(boolean z9);

    /* JADX INFO: renamed from: c */
    void mo24909c(Set<? extends DescriptorRenderer3> set);

    /* JADX INFO: renamed from: d */
    void mo24912d(DescriptorRenderer7 descriptorRenderer7);

    /* JADX INFO: renamed from: e */
    void mo24915e(boolean z9);

    /* JADX INFO: renamed from: f */
    boolean mo24918f();

    /* JADX INFO: renamed from: g */
    void mo24921g(boolean z9);

    /* JADX INFO: renamed from: h */
    void mo24924h(boolean z9);

    /* JADX INFO: renamed from: i */
    void mo24927i(boolean z9);

    /* JADX INFO: renamed from: j */
    void mo24930j(boolean z9);

    /* JADX INFO: renamed from: k */
    void mo24933k(DescriptorRenderer9 descriptorRenderer9);

    /* JADX INFO: renamed from: l */
    void mo24936l(ClassifierNamePolicy classifierNamePolicy);

    /* JADX INFO: renamed from: m */
    Set<FqName> mo24939m();

    /* JADX INFO: renamed from: n */
    boolean mo24942n();

    /* JADX INFO: renamed from: o */
    DescriptorRenderer mo24945o();

    /* JADX INFO: renamed from: p */
    void mo24948p(boolean z9);
}

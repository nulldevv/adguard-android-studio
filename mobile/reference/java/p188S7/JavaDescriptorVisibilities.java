package p188S7;

import java.util.HashMap;
import java.util.Map;
import p098J7.DeclarationDescriptor;
import p098J7.DeclarationDescriptorWithVisibility;
import p098J7.DescriptorVisibilities;
import p098J7.DescriptorVisibility;
import p098J7.DescriptorVisibility2;
import p098J7.PackageFragmentDescriptor;
import p098J7.Visibility2;
import p138N7.JavaVisibilities;
import p138N7.JavaVisibilities2;
import p138N7.JavaVisibilities3;
import p412m8.DescriptorUtils;
import p500u8.ReceiverValue;

/* JADX INFO: renamed from: S7.s, reason: use source file name */
/* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
/* JADX INFO: loaded from: classes3.dex */
public class JavaDescriptorVisibilities {

    /* JADX INFO: renamed from: a */
    public static final DescriptorVisibility2 f9515a;

    /* JADX INFO: renamed from: b */
    public static final DescriptorVisibility2 f9516b;

    /* JADX INFO: renamed from: c */
    public static final DescriptorVisibility2 f9517c;

    /* JADX INFO: renamed from: d */
    public static final Map<Visibility2, DescriptorVisibility2> f9518d;

    /* JADX INFO: renamed from: S7.s$a */
    /* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
    public static class a extends DescriptorVisibility {
        public a(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m10997g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p098J7.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo6974e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == null) {
                m10997g(0);
            }
            if (declarationDescriptor == null) {
                m10997g(1);
            }
            return JavaDescriptorVisibilities.m10993d(declarationDescriptorWithVisibility, declarationDescriptor);
        }
    }

    /* JADX INFO: renamed from: S7.s$b */
    /* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
    public static class b extends DescriptorVisibility {
        public b(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m10998g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p098J7.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo6974e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == null) {
                m10998g(0);
            }
            if (declarationDescriptor == null) {
                m10998g(1);
            }
            return JavaDescriptorVisibilities.m10994e(receiverValue, declarationDescriptorWithVisibility, declarationDescriptor);
        }
    }

    /* JADX INFO: renamed from: S7.s$c */
    /* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
    public static class c extends DescriptorVisibility {
        public c(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m10999g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p098J7.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo6974e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == null) {
                m10999g(0);
            }
            if (declarationDescriptor == null) {
                m10999g(1);
            }
            return JavaDescriptorVisibilities.m10994e(receiverValue, declarationDescriptorWithVisibility, declarationDescriptor);
        }
    }

    static {
        a aVar = new a(JavaVisibilities.f7593c);
        f9515a = aVar;
        b bVar = new b(JavaVisibilities3.f7595c);
        f9516b = bVar;
        c cVar = new c(JavaVisibilities2.f7594c);
        f9517c = cVar;
        f9518d = new HashMap();
        m10995f(aVar);
        m10995f(bVar);
        m10995f(cVar);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m10990a(int i10) {
        String str = (i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "from";
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i10 == 5 || i10 == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i10 == 2 || i10 == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i10 == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i10 != 5 && i10 != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m10993d(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        if (declarationDescriptor == null) {
            m10990a(2);
        }
        if (declarationDescriptor2 == null) {
            m10990a(3);
        }
        PackageFragmentDescriptor packageFragmentDescriptor = (PackageFragmentDescriptor) DescriptorUtils.m35196r(declarationDescriptor, PackageFragmentDescriptor.class, false);
        PackageFragmentDescriptor packageFragmentDescriptor2 = (PackageFragmentDescriptor) DescriptorUtils.m35196r(declarationDescriptor2, PackageFragmentDescriptor.class, false);
        return (packageFragmentDescriptor2 == null || packageFragmentDescriptor == null || !packageFragmentDescriptor.mo6879d().equals(packageFragmentDescriptor2.mo6879d())) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m10994e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptorWithVisibility == null) {
            m10990a(0);
        }
        if (declarationDescriptor == null) {
            m10990a(1);
        }
        if (m10993d(DescriptorUtils.m35178M(declarationDescriptorWithVisibility), declarationDescriptor)) {
            return true;
        }
        return DescriptorVisibilities.f5887c.mo6974e(receiverValue, declarationDescriptorWithVisibility, declarationDescriptor, false);
    }

    /* JADX INFO: renamed from: f */
    public static void m10995f(DescriptorVisibility2 descriptorVisibility2) {
        f9518d.put(descriptorVisibility2.mo6956b(), descriptorVisibility2);
    }

    /* JADX INFO: renamed from: g */
    public static DescriptorVisibility2 m10996g(Visibility2 visibility2) {
        if (visibility2 == null) {
            m10990a(4);
        }
        DescriptorVisibility2 descriptorVisibility2 = f9518d.get(visibility2);
        if (descriptorVisibility2 != null) {
            return descriptorVisibility2;
        }
        DescriptorVisibility2 descriptorVisibility2M6972j = DescriptorVisibilities.m6972j(visibility2);
        if (descriptorVisibility2M6972j == null) {
            m10990a(5);
        }
        return descriptorVisibility2M6972j;
    }
}

package p242a7;

import java.util.HashMap;
import java.util.Map;
import p026C7.ReceiverValue;
import p160R6.DeclarationDescriptor;
import p160R6.DeclarationDescriptorWithVisibility;
import p160R6.DescriptorVisibilities;
import p160R6.DescriptorVisibility;
import p160R6.DescriptorVisibility2;
import p160R6.PackageFragmentDescriptor;
import p160R6.Visibility2;
import p196V6.JavaVisibilities;
import p196V6.JavaVisibilities2;
import p196V6.JavaVisibilities3;
import p457u7.DescriptorUtils;

/* JADX INFO: renamed from: a7.s, reason: use source file name */
/* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
/* JADX INFO: loaded from: classes3.dex */
public class JavaDescriptorVisibilities {

    /* JADX INFO: renamed from: a */
    public static final DescriptorVisibility2 f7079a;

    /* JADX INFO: renamed from: b */
    public static final DescriptorVisibility2 f7080b;

    /* JADX INFO: renamed from: c */
    public static final DescriptorVisibility2 f7081c;

    /* JADX INFO: renamed from: d */
    public static final Map<Visibility2, DescriptorVisibility2> f7082d;

    /* JADX INFO: renamed from: a7.s$a */
    /* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
    public static class a extends DescriptorVisibility {
        public a(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m8868g(int i9) {
            Object[] objArr = new Object[3];
            if (i9 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p160R6.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo5853e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == null) {
                m8868g(0);
            }
            if (declarationDescriptor == null) {
                m8868g(1);
            }
            return JavaDescriptorVisibilities.m8864d(declarationDescriptorWithVisibility, declarationDescriptor);
        }
    }

    /* JADX INFO: renamed from: a7.s$b */
    /* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
    public static class b extends DescriptorVisibility {
        public b(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m8869g(int i9) {
            Object[] objArr = new Object[3];
            if (i9 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p160R6.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo5853e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == null) {
                m8869g(0);
            }
            if (declarationDescriptor == null) {
                m8869g(1);
            }
            return JavaDescriptorVisibilities.m8865e(receiverValue, declarationDescriptorWithVisibility, declarationDescriptor);
        }
    }

    /* JADX INFO: renamed from: a7.s$c */
    /* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
    public static class c extends DescriptorVisibility {
        public c(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m8870g(int i9) {
            Object[] objArr = new Object[3];
            if (i9 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p160R6.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo5853e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == null) {
                m8870g(0);
            }
            if (declarationDescriptor == null) {
                m8870g(1);
            }
            return JavaDescriptorVisibilities.m8865e(receiverValue, declarationDescriptorWithVisibility, declarationDescriptor);
        }
    }

    static {
        a aVar = new a(JavaVisibilities.f5950c);
        f7079a = aVar;
        b bVar = new b(JavaVisibilities3.f5952c);
        f7080b = bVar;
        c cVar = new c(JavaVisibilities2.f5951c);
        f7081c = cVar;
        f7082d = new HashMap();
        m8866f(aVar);
        m8866f(bVar);
        m8866f(cVar);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8861a(int i9) {
        String str = (i9 == 5 || i9 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 5 || i9 == 6) ? 2 : 3];
        switch (i9) {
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
        if (i9 == 5 || i9 == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i9 == 2 || i9 == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i9 == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i9 != 5 && i9 != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String str2 = String.format(str, objArr);
        if (i9 != 5 && i9 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m8864d(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        if (declarationDescriptor == null) {
            m8861a(2);
        }
        if (declarationDescriptor2 == null) {
            m8861a(3);
        }
        PackageFragmentDescriptor packageFragmentDescriptor = (PackageFragmentDescriptor) DescriptorUtils.m25323r(declarationDescriptor, PackageFragmentDescriptor.class, false);
        PackageFragmentDescriptor packageFragmentDescriptor2 = (PackageFragmentDescriptor) DescriptorUtils.m25323r(declarationDescriptor2, PackageFragmentDescriptor.class, false);
        return (packageFragmentDescriptor2 == null || packageFragmentDescriptor == null || !packageFragmentDescriptor.mo5767d().equals(packageFragmentDescriptor2.mo5767d())) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m8865e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptorWithVisibility == null) {
            m8861a(0);
        }
        if (declarationDescriptor == null) {
            m8861a(1);
        }
        if (m8864d(DescriptorUtils.m25305M(declarationDescriptorWithVisibility), declarationDescriptor)) {
            return true;
        }
        return DescriptorVisibilities.f5124c.mo5853e(receiverValue, declarationDescriptorWithVisibility, declarationDescriptor, false);
    }

    /* JADX INFO: renamed from: f */
    public static void m8866f(DescriptorVisibility2 descriptorVisibility2) {
        f7082d.put(descriptorVisibility2.mo5835b(), descriptorVisibility2);
    }

    /* JADX INFO: renamed from: g */
    public static DescriptorVisibility2 m8867g(Visibility2 visibility2) {
        if (visibility2 == null) {
            m8861a(4);
        }
        DescriptorVisibility2 descriptorVisibility2 = f7082d.get(visibility2);
        if (descriptorVisibility2 != null) {
            return descriptorVisibility2;
        }
        DescriptorVisibility2 descriptorVisibility2M5851j = DescriptorVisibilities.m5851j(visibility2);
        if (descriptorVisibility2M5851j == null) {
            m8861a(5);
        }
        return descriptorVisibility2M5851j;
    }
}

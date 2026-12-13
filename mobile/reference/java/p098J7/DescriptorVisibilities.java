package p098J7;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import p009A8.KotlinType2;
import p009A8.dynamicTypes2;
import p079H8.ModuleVisibilityHelper;
import p109K8.collections;
import p128M7.TypeAliasConstructorDescriptor;
import p334f7.Sets2;
import p412m8.DescriptorUtils;
import p500u8.ImplicitClassReceiver2;
import p500u8.ReceiverValue;
import p500u8.SuperCallReceiverValue;

/* JADX INFO: renamed from: J7.t, reason: use source file name */
/* JADX INFO: compiled from: DescriptorVisibilities.java */
/* JADX INFO: loaded from: classes3.dex */
public class DescriptorVisibilities {

    /* JADX INFO: renamed from: a */
    public static final DescriptorVisibility2 f5885a;

    /* JADX INFO: renamed from: b */
    public static final DescriptorVisibility2 f5886b;

    /* JADX INFO: renamed from: c */
    public static final DescriptorVisibility2 f5887c;

    /* JADX INFO: renamed from: d */
    public static final DescriptorVisibility2 f5888d;

    /* JADX INFO: renamed from: e */
    public static final DescriptorVisibility2 f5889e;

    /* JADX INFO: renamed from: f */
    public static final DescriptorVisibility2 f5890f;

    /* JADX INFO: renamed from: g */
    public static final DescriptorVisibility2 f5891g;

    /* JADX INFO: renamed from: h */
    public static final DescriptorVisibility2 f5892h;

    /* JADX INFO: renamed from: i */
    public static final DescriptorVisibility2 f5893i;

    /* JADX INFO: renamed from: j */
    public static final Set<DescriptorVisibility2> f5894j;

    /* JADX INFO: renamed from: k */
    public static final Map<DescriptorVisibility2, Integer> f5895k;

    /* JADX INFO: renamed from: l */
    public static final DescriptorVisibility2 f5896l;

    /* JADX INFO: renamed from: m */
    public static final ReceiverValue f5897m;

    /* JADX INFO: renamed from: n */
    public static final ReceiverValue f5898n;

    /* JADX INFO: renamed from: o */
    @Deprecated
    public static final ReceiverValue f5899o;

    /* JADX INFO: renamed from: p */
    public static final ModuleVisibilityHelper f5900p;

    /* JADX INFO: renamed from: q */
    public static final Map<Visibility2, DescriptorVisibility2> f5901q;

    /* JADX INFO: renamed from: J7.t$a */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class a implements ReceiverValue {
        @Override // p500u8.ReceiverValue
        public KotlinType2 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: J7.t$b */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class b implements ReceiverValue {
        @Override // p500u8.ReceiverValue
        public KotlinType2 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: J7.t$c */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class c implements ReceiverValue {
        @Override // p500u8.ReceiverValue
        public KotlinType2 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: J7.t$d */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class d extends DescriptorVisibility {
        public d(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        public static /* synthetic */ void m6973g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "what";
            } else if (i10 != 2) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "isVisible";
            } else {
                objArr[2] = "hasContainingSourceFile";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p098J7.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo6974e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == 0) {
                m6973g(1);
            }
            if (declarationDescriptor == null) {
                m6973g(2);
            }
            if (DescriptorUtils.m35175J(declarationDescriptorWithVisibility) && m6975h(declarationDescriptor)) {
                return DescriptorVisibilities.m6968f(declarationDescriptorWithVisibility, declarationDescriptor);
            }
            if (declarationDescriptorWithVisibility instanceof ConstructorDescriptor) {
                ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParametersMo1427b = ((ConstructorDescriptor) declarationDescriptorWithVisibility).mo1427b();
                if (z9 && DescriptorUtils.m35172G(classifierDescriptorWithTypeParametersMo1427b) && DescriptorUtils.m35175J(classifierDescriptorWithTypeParametersMo1427b) && (declarationDescriptor instanceof ConstructorDescriptor) && DescriptorUtils.m35175J(declarationDescriptor.mo1427b()) && DescriptorVisibilities.m6968f(declarationDescriptorWithVisibility, declarationDescriptor)) {
                    return true;
                }
            }
            while (declarationDescriptorWithVisibility != 0) {
                declarationDescriptorWithVisibility = declarationDescriptorWithVisibility.mo1427b();
                if (((declarationDescriptorWithVisibility instanceof ClassDescriptor) && !DescriptorUtils.m35202x(declarationDescriptorWithVisibility)) || (declarationDescriptorWithVisibility instanceof PackageFragmentDescriptor)) {
                    break;
                }
            }
            if (declarationDescriptorWithVisibility == 0) {
                return false;
            }
            while (declarationDescriptor != null) {
                if (declarationDescriptorWithVisibility == declarationDescriptor) {
                    return true;
                }
                if (declarationDescriptor instanceof PackageFragmentDescriptor) {
                    return (declarationDescriptorWithVisibility instanceof PackageFragmentDescriptor) && ((PackageFragmentDescriptor) declarationDescriptorWithVisibility).mo6879d().equals(((PackageFragmentDescriptor) declarationDescriptor).mo6879d()) && DescriptorUtils.m35180b(declarationDescriptor, declarationDescriptorWithVisibility);
                }
                declarationDescriptor = declarationDescriptor.mo1427b();
            }
            return false;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m6975h(DeclarationDescriptor declarationDescriptor) {
            if (declarationDescriptor == null) {
                m6973g(0);
            }
            return DescriptorUtils.m35188j(declarationDescriptor) != InterfaceC1011c0.f5864a;
        }
    }

    /* JADX INFO: renamed from: J7.t$e */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class e extends DescriptorVisibility {
        public e(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m6976g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p098J7.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo6974e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            DeclarationDescriptor declarationDescriptorM35195q;
            if (declarationDescriptorWithVisibility == null) {
                m6976g(0);
            }
            if (declarationDescriptor == null) {
                m6976g(1);
            }
            if (DescriptorVisibilities.f5885a.mo6974e(receiverValue, declarationDescriptorWithVisibility, declarationDescriptor, z9)) {
                if (receiverValue == DescriptorVisibilities.f5898n) {
                    return true;
                }
                if (receiverValue != DescriptorVisibilities.f5897m && (declarationDescriptorM35195q = DescriptorUtils.m35195q(declarationDescriptorWithVisibility, ClassDescriptor.class)) != null && (receiverValue instanceof ImplicitClassReceiver2)) {
                    return ((ImplicitClassReceiver2) receiverValue).mo38474q().mo1426a().equals(declarationDescriptorM35195q.mo1426a());
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: J7.t$f */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class f extends DescriptorVisibility {
        public f(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m6977g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "from";
            } else if (i10 == 2) {
                objArr[0] = "whatDeclaration";
            } else if (i10 != 3) {
                objArr[0] = "what";
            } else {
                objArr[0] = "fromClass";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3";
            if (i10 == 2 || i10 == 3) {
                objArr[2] = "doesReceiverFitForProtectedVisibility";
            } else {
                objArr[2] = "isVisible";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p098J7.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo6974e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            ClassDescriptor classDescriptor;
            if (declarationDescriptorWithVisibility == null) {
                m6977g(0);
            }
            if (declarationDescriptor == null) {
                m6977g(1);
            }
            ClassDescriptor classDescriptor2 = (ClassDescriptor) DescriptorUtils.m35195q(declarationDescriptorWithVisibility, ClassDescriptor.class);
            ClassDescriptor classDescriptor3 = (ClassDescriptor) DescriptorUtils.m35196r(declarationDescriptor, ClassDescriptor.class, false);
            if (classDescriptor3 == null) {
                return false;
            }
            if (classDescriptor2 != null && DescriptorUtils.m35202x(classDescriptor2) && (classDescriptor = (ClassDescriptor) DescriptorUtils.m35195q(classDescriptor2, ClassDescriptor.class)) != null && DescriptorUtils.m35173H(classDescriptor3, classDescriptor)) {
                return true;
            }
            DeclarationDescriptorWithVisibility declarationDescriptorWithVisibilityM35178M = DescriptorUtils.m35178M(declarationDescriptorWithVisibility);
            ClassDescriptor classDescriptor4 = (ClassDescriptor) DescriptorUtils.m35195q(declarationDescriptorWithVisibilityM35178M, ClassDescriptor.class);
            if (classDescriptor4 == null) {
                return false;
            }
            if (DescriptorUtils.m35173H(classDescriptor3, classDescriptor4) && m6978h(receiverValue, declarationDescriptorWithVisibilityM35178M, classDescriptor3)) {
                return true;
            }
            return mo6974e(receiverValue, declarationDescriptorWithVisibility, classDescriptor3.mo1427b(), z9);
        }

        /* JADX INFO: renamed from: h */
        public final boolean m6978h(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, ClassDescriptor classDescriptor) {
            if (declarationDescriptorWithVisibility == null) {
                m6977g(2);
            }
            if (classDescriptor == null) {
                m6977g(3);
            }
            if (receiverValue == DescriptorVisibilities.f5899o) {
                return false;
            }
            if (!(declarationDescriptorWithVisibility instanceof CallableMemberDescriptor) || (declarationDescriptorWithVisibility instanceof ConstructorDescriptor) || receiverValue == DescriptorVisibilities.f5898n) {
                return true;
            }
            if (receiverValue == DescriptorVisibilities.f5897m || receiverValue == null) {
                return false;
            }
            KotlinType2 kotlinType2M38475b = receiverValue instanceof SuperCallReceiverValue ? ((SuperCallReceiverValue) receiverValue).m38475b() : receiverValue.getType();
            return DescriptorUtils.m35174I(kotlinType2M38475b, classDescriptor) || dynamicTypes2.m603a(kotlinType2M38475b);
        }
    }

    /* JADX INFO: renamed from: J7.t$g */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class g extends DescriptorVisibility {
        public g(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m6979g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p098J7.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo6974e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == null) {
                m6979g(0);
            }
            if (declarationDescriptor == null) {
                m6979g(1);
            }
            if (DescriptorUtils.m35185g(declarationDescriptor).mo1433z0(DescriptorUtils.m35185g(declarationDescriptorWithVisibility))) {
                return DescriptorVisibilities.f5900p.mo4485a(declarationDescriptorWithVisibility, declarationDescriptor);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: J7.t$h */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class h extends DescriptorVisibility {
        public h(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m6980g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p098J7.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo6974e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == null) {
                m6980g(0);
            }
            if (declarationDescriptor == null) {
                m6980g(1);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: J7.t$i */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class i extends DescriptorVisibility {
        public i(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m6981g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p098J7.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo6974e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == null) {
                m6981g(0);
            }
            if (declarationDescriptor == null) {
                m6981g(1);
            }
            throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
        }
    }

    /* JADX INFO: renamed from: J7.t$j */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class j extends DescriptorVisibility {
        public j(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m6982g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p098J7.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo6974e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == null) {
                m6982g(0);
            }
            if (declarationDescriptor == null) {
                m6982g(1);
            }
            throw new IllegalStateException("Visibility is unknown yet");
        }
    }

    /* JADX INFO: renamed from: J7.t$k */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class k extends DescriptorVisibility {
        public k(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m6983g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p098J7.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo6974e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == null) {
                m6983g(0);
            }
            if (declarationDescriptor == null) {
                m6983g(1);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: J7.t$l */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class l extends DescriptorVisibility {
        public l(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m6984g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p098J7.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo6974e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == null) {
                m6984g(0);
            }
            if (declarationDescriptor == null) {
                m6984g(1);
            }
            return false;
        }
    }

    static {
        d dVar = new d(Visibilities.e.f5877c);
        f5885a = dVar;
        e eVar = new e(Visibilities.f.f5878c);
        f5886b = eVar;
        f fVar = new f(Visibilities.g.f5879c);
        f5887c = fVar;
        g gVar = new g(Visibilities.b.f5874c);
        f5888d = gVar;
        h hVar = new h(Visibilities.h.f5880c);
        f5889e = hVar;
        i iVar = new i(Visibilities.d.f5876c);
        f5890f = iVar;
        j jVar = new j(Visibilities.a.f5873c);
        f5891g = jVar;
        k kVar = new k(Visibilities.c.f5875c);
        f5892h = kVar;
        l lVar = new l(Visibilities.i.f5881c);
        f5893i = lVar;
        f5894j = Collections.unmodifiableSet(Sets2.m28326i(dVar, eVar, gVar, iVar));
        HashMap mapM7232e = collections.m7232e(4);
        mapM7232e.put(eVar, 0);
        mapM7232e.put(dVar, 0);
        mapM7232e.put(gVar, 1);
        mapM7232e.put(fVar, 1);
        mapM7232e.put(hVar, 2);
        f5895k = Collections.unmodifiableMap(mapM7232e);
        f5896l = hVar;
        f5897m = new a();
        f5898n = new b();
        f5899o = new c();
        Iterator it = ServiceLoader.load(ModuleVisibilityHelper.class, ModuleVisibilityHelper.class.getClassLoader()).iterator();
        f5900p = it.hasNext() ? (ModuleVisibilityHelper) it.next() : ModuleVisibilityHelper.a.f3304a;
        f5901q = new HashMap();
        m6971i(dVar);
        m6971i(eVar);
        m6971i(fVar);
        m6971i(gVar);
        m6971i(hVar);
        m6971i(iVar);
        m6971i(jVar);
        m6971i(kVar);
        m6971i(lVar);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m6963a(int i10) {
        String str = i10 != 16 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 16 ? 3 : 2];
        if (i10 != 1 && i10 != 3 && i10 != 5 && i10 != 7) {
            switch (i10) {
                case 9:
                    objArr[0] = "from";
                    break;
                case 10:
                case 12:
                    objArr[0] = "first";
                    break;
                case 11:
                case 13:
                    objArr[0] = "second";
                    break;
                case 14:
                case 15:
                    objArr[0] = "visibility";
                    break;
                case 16:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    break;
                default:
                    objArr[0] = "what";
                    break;
            }
        } else {
            objArr[0] = "from";
        }
        if (i10 != 16) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        } else {
            objArr[1] = "toDescriptorVisibility";
        }
        switch (i10) {
            case 2:
            case 3:
                objArr[2] = "isVisibleIgnoringReceiver";
                break;
            case 4:
            case 5:
                objArr[2] = "isVisibleWithAnyReceiver";
                break;
            case 6:
            case 7:
                objArr[2] = "inSameFile";
                break;
            case 8:
            case 9:
                objArr[2] = "findInvisibleMember";
                break;
            case 10:
            case 11:
                objArr[2] = "compareLocal";
                break;
            case 12:
            case 13:
                objArr[2] = "compare";
                break;
            case 14:
                objArr[2] = "isPrivate";
                break;
            case 15:
                objArr[2] = "toDescriptorVisibility";
                break;
            case 16:
                break;
            default:
                objArr[2] = "isVisible";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 16) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Integer m6966d(DescriptorVisibility2 descriptorVisibility2, DescriptorVisibility2 descriptorVisibility3) {
        if (descriptorVisibility2 == null) {
            m6963a(12);
        }
        if (descriptorVisibility3 == null) {
            m6963a(13);
        }
        Integer numM6985a = descriptorVisibility2.m6985a(descriptorVisibility3);
        if (numM6985a != null) {
            return numM6985a;
        }
        Integer numM6985a2 = descriptorVisibility3.m6985a(descriptorVisibility2);
        if (numM6985a2 != null) {
            return Integer.valueOf(-numM6985a2.intValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static DeclarationDescriptorWithVisibility m6967e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
        DeclarationDescriptorWithVisibility declarationDescriptorWithVisibilityM6967e;
        if (declarationDescriptorWithVisibility == null) {
            m6963a(8);
        }
        if (declarationDescriptor == null) {
            m6963a(9);
        }
        for (DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility2 = (DeclarationDescriptorWithVisibility) declarationDescriptorWithVisibility.mo1426a(); declarationDescriptorWithVisibility2 != null && declarationDescriptorWithVisibility2.getVisibility() != f5890f; declarationDescriptorWithVisibility2 = (DeclarationDescriptorWithVisibility) DescriptorUtils.m35195q(declarationDescriptorWithVisibility2, DeclarationDescriptorWithVisibility.class)) {
            if (!declarationDescriptorWithVisibility2.getVisibility().mo6974e(receiverValue, declarationDescriptorWithVisibility2, declarationDescriptor, z9)) {
                return declarationDescriptorWithVisibility2;
            }
        }
        if (!(declarationDescriptorWithVisibility instanceof TypeAliasConstructorDescriptor) || (declarationDescriptorWithVisibilityM6967e = m6967e(receiverValue, ((TypeAliasConstructorDescriptor) declarationDescriptorWithVisibility).mo7962h0(), declarationDescriptor, z9)) == null) {
            return null;
        }
        return declarationDescriptorWithVisibilityM6967e;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m6968f(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        if (declarationDescriptor == null) {
            m6963a(6);
        }
        if (declarationDescriptor2 == null) {
            m6963a(7);
        }
        InterfaceC1011c0 interfaceC1011c0M35188j = DescriptorUtils.m35188j(declarationDescriptor2);
        if (interfaceC1011c0M35188j != InterfaceC1011c0.f5864a) {
            return interfaceC1011c0M35188j.equals(DescriptorUtils.m35188j(declarationDescriptor));
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m6969g(DescriptorVisibility2 descriptorVisibility2) {
        if (descriptorVisibility2 == null) {
            m6963a(14);
        }
        return descriptorVisibility2 == f5885a || descriptorVisibility2 == f5886b;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m6970h(DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
        if (declarationDescriptorWithVisibility == null) {
            m6963a(2);
        }
        if (declarationDescriptor == null) {
            m6963a(3);
        }
        return m6967e(f5898n, declarationDescriptorWithVisibility, declarationDescriptor, z9) == null;
    }

    /* JADX INFO: renamed from: i */
    public static void m6971i(DescriptorVisibility2 descriptorVisibility2) {
        f5901q.put(descriptorVisibility2.mo6956b(), descriptorVisibility2);
    }

    /* JADX INFO: renamed from: j */
    public static DescriptorVisibility2 m6972j(Visibility2 visibility2) {
        if (visibility2 == null) {
            m6963a(15);
        }
        DescriptorVisibility2 descriptorVisibility2 = f5901q.get(visibility2);
        if (descriptorVisibility2 != null) {
            return descriptorVisibility2;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + visibility2);
    }
}

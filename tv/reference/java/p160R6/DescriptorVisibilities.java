package p160R6;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import p026C7.ImplicitClassReceiver2;
import p026C7.ReceiverValue;
import p026C7.SuperCallReceiverValue;
import p080I7.KotlinType2;
import p080I7.dynamicTypes2;
import p143P7.ModuleVisibilityHelper;
import p170S7.collections;
import p187U6.TypeAliasConstructorDescriptor;
import p386n6.Sets2;
import p457u7.DescriptorUtils;

/* JADX INFO: renamed from: R6.t, reason: use source file name */
/* JADX INFO: compiled from: DescriptorVisibilities.java */
/* JADX INFO: loaded from: classes3.dex */
public class DescriptorVisibilities {

    /* JADX INFO: renamed from: a */
    public static final DescriptorVisibility2 f5122a;

    /* JADX INFO: renamed from: b */
    public static final DescriptorVisibility2 f5123b;

    /* JADX INFO: renamed from: c */
    public static final DescriptorVisibility2 f5124c;

    /* JADX INFO: renamed from: d */
    public static final DescriptorVisibility2 f5125d;

    /* JADX INFO: renamed from: e */
    public static final DescriptorVisibility2 f5126e;

    /* JADX INFO: renamed from: f */
    public static final DescriptorVisibility2 f5127f;

    /* JADX INFO: renamed from: g */
    public static final DescriptorVisibility2 f5128g;

    /* JADX INFO: renamed from: h */
    public static final DescriptorVisibility2 f5129h;

    /* JADX INFO: renamed from: i */
    public static final DescriptorVisibility2 f5130i;

    /* JADX INFO: renamed from: j */
    public static final Set<DescriptorVisibility2> f5131j;

    /* JADX INFO: renamed from: k */
    public static final Map<DescriptorVisibility2, Integer> f5132k;

    /* JADX INFO: renamed from: l */
    public static final DescriptorVisibility2 f5133l;

    /* JADX INFO: renamed from: m */
    public static final ReceiverValue f5134m;

    /* JADX INFO: renamed from: n */
    public static final ReceiverValue f5135n;

    /* JADX INFO: renamed from: o */
    @Deprecated
    public static final ReceiverValue f5136o;

    /* JADX INFO: renamed from: p */
    public static final ModuleVisibilityHelper f5137p;

    /* JADX INFO: renamed from: q */
    public static final Map<Visibility2, DescriptorVisibility2> f5138q;

    /* JADX INFO: renamed from: R6.t$a */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class a implements ReceiverValue {
        @Override // p026C7.ReceiverValue
        public KotlinType2 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: R6.t$b */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class b implements ReceiverValue {
        @Override // p026C7.ReceiverValue
        public KotlinType2 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: R6.t$c */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class c implements ReceiverValue {
        @Override // p026C7.ReceiverValue
        public KotlinType2 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: R6.t$d */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class d extends DescriptorVisibility {
        public d(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        public static /* synthetic */ void m5852g(int i9) {
            Object[] objArr = new Object[3];
            if (i9 == 1) {
                objArr[0] = "what";
            } else if (i9 != 2) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1";
            if (i9 == 1 || i9 == 2) {
                objArr[2] = "isVisible";
            } else {
                objArr[2] = "hasContainingSourceFile";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p160R6.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo5853e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == 0) {
                m5852g(1);
            }
            if (declarationDescriptor == null) {
                m5852g(2);
            }
            if (DescriptorUtils.m25302J(declarationDescriptorWithVisibility) && m5854h(declarationDescriptor)) {
                return DescriptorVisibilities.m5847f(declarationDescriptorWithVisibility, declarationDescriptor);
            }
            if (declarationDescriptorWithVisibility instanceof ConstructorDescriptor) {
                ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParametersMo1806b = ((ConstructorDescriptor) declarationDescriptorWithVisibility).mo1806b();
                if (z9 && DescriptorUtils.m25299G(classifierDescriptorWithTypeParametersMo1806b) && DescriptorUtils.m25302J(classifierDescriptorWithTypeParametersMo1806b) && (declarationDescriptor instanceof ConstructorDescriptor) && DescriptorUtils.m25302J(declarationDescriptor.mo1806b()) && DescriptorVisibilities.m5847f(declarationDescriptorWithVisibility, declarationDescriptor)) {
                    return true;
                }
            }
            while (declarationDescriptorWithVisibility != 0) {
                declarationDescriptorWithVisibility = declarationDescriptorWithVisibility.mo1806b();
                if (((declarationDescriptorWithVisibility instanceof ClassDescriptor) && !DescriptorUtils.m25329x(declarationDescriptorWithVisibility)) || (declarationDescriptorWithVisibility instanceof PackageFragmentDescriptor)) {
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
                    return (declarationDescriptorWithVisibility instanceof PackageFragmentDescriptor) && ((PackageFragmentDescriptor) declarationDescriptorWithVisibility).mo5767d().equals(((PackageFragmentDescriptor) declarationDescriptor).mo5767d()) && DescriptorUtils.m25307b(declarationDescriptor, declarationDescriptorWithVisibility);
                }
                declarationDescriptor = declarationDescriptor.mo1806b();
            }
            return false;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m5854h(DeclarationDescriptor declarationDescriptor) {
            if (declarationDescriptor == null) {
                m5852g(0);
            }
            return DescriptorUtils.m25315j(declarationDescriptor) != InterfaceC1318c0.f5101a;
        }
    }

    /* JADX INFO: renamed from: R6.t$e */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class e extends DescriptorVisibility {
        public e(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m5855g(int i9) {
            Object[] objArr = new Object[3];
            if (i9 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p160R6.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo5853e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            DeclarationDescriptor declarationDescriptorM25322q;
            if (declarationDescriptorWithVisibility == null) {
                m5855g(0);
            }
            if (declarationDescriptor == null) {
                m5855g(1);
            }
            if (DescriptorVisibilities.f5122a.mo5853e(receiverValue, declarationDescriptorWithVisibility, declarationDescriptor, z9)) {
                if (receiverValue == DescriptorVisibilities.f5135n) {
                    return true;
                }
                if (receiverValue != DescriptorVisibilities.f5134m && (declarationDescriptorM25322q = DescriptorUtils.m25322q(declarationDescriptorWithVisibility, ClassDescriptor.class)) != null && (receiverValue instanceof ImplicitClassReceiver2)) {
                    return ((ImplicitClassReceiver2) receiverValue).mo677p().mo3423a().equals(declarationDescriptorM25322q.mo3423a());
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: R6.t$f */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class f extends DescriptorVisibility {
        public f(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m5856g(int i9) {
            Object[] objArr = new Object[3];
            if (i9 == 1) {
                objArr[0] = "from";
            } else if (i9 == 2) {
                objArr[0] = "whatDeclaration";
            } else if (i9 != 3) {
                objArr[0] = "what";
            } else {
                objArr[0] = "fromClass";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3";
            if (i9 == 2 || i9 == 3) {
                objArr[2] = "doesReceiverFitForProtectedVisibility";
            } else {
                objArr[2] = "isVisible";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p160R6.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo5853e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            ClassDescriptor classDescriptor;
            if (declarationDescriptorWithVisibility == null) {
                m5856g(0);
            }
            if (declarationDescriptor == null) {
                m5856g(1);
            }
            ClassDescriptor classDescriptor2 = (ClassDescriptor) DescriptorUtils.m25322q(declarationDescriptorWithVisibility, ClassDescriptor.class);
            ClassDescriptor classDescriptor3 = (ClassDescriptor) DescriptorUtils.m25323r(declarationDescriptor, ClassDescriptor.class, false);
            if (classDescriptor3 == null) {
                return false;
            }
            if (classDescriptor2 != null && DescriptorUtils.m25329x(classDescriptor2) && (classDescriptor = (ClassDescriptor) DescriptorUtils.m25322q(classDescriptor2, ClassDescriptor.class)) != null && DescriptorUtils.m25300H(classDescriptor3, classDescriptor)) {
                return true;
            }
            DeclarationDescriptorWithVisibility declarationDescriptorWithVisibilityM25305M = DescriptorUtils.m25305M(declarationDescriptorWithVisibility);
            ClassDescriptor classDescriptor4 = (ClassDescriptor) DescriptorUtils.m25322q(declarationDescriptorWithVisibilityM25305M, ClassDescriptor.class);
            if (classDescriptor4 == null) {
                return false;
            }
            if (DescriptorUtils.m25300H(classDescriptor3, classDescriptor4) && m5857h(receiverValue, declarationDescriptorWithVisibilityM25305M, classDescriptor3)) {
                return true;
            }
            return mo5853e(receiverValue, declarationDescriptorWithVisibility, classDescriptor3.mo1806b(), z9);
        }

        /* JADX INFO: renamed from: h */
        public final boolean m5857h(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, ClassDescriptor classDescriptor) {
            if (declarationDescriptorWithVisibility == null) {
                m5856g(2);
            }
            if (classDescriptor == null) {
                m5856g(3);
            }
            if (receiverValue == DescriptorVisibilities.f5136o) {
                return false;
            }
            if (!(declarationDescriptorWithVisibility instanceof CallableMemberDescriptor) || (declarationDescriptorWithVisibility instanceof ConstructorDescriptor) || receiverValue == DescriptorVisibilities.f5135n) {
                return true;
            }
            if (receiverValue == DescriptorVisibilities.f5134m || receiverValue == null) {
                return false;
            }
            KotlinType2 kotlinType2M678b = receiverValue instanceof SuperCallReceiverValue ? ((SuperCallReceiverValue) receiverValue).m678b() : receiverValue.getType();
            return DescriptorUtils.m25301I(kotlinType2M678b, classDescriptor) || dynamicTypes2.m2830a(kotlinType2M678b);
        }
    }

    /* JADX INFO: renamed from: R6.t$g */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class g extends DescriptorVisibility {
        public g(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m5858g(int i9) {
            Object[] objArr = new Object[3];
            if (i9 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p160R6.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo5853e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == null) {
                m5858g(0);
            }
            if (declarationDescriptor == null) {
                m5858g(1);
            }
            if (DescriptorUtils.m25312g(declarationDescriptor).mo3421K(DescriptorUtils.m25312g(declarationDescriptorWithVisibility))) {
                return DescriptorVisibilities.f5137p.mo5282a(declarationDescriptorWithVisibility, declarationDescriptor);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: R6.t$h */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class h extends DescriptorVisibility {
        public h(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m5859g(int i9) {
            Object[] objArr = new Object[3];
            if (i9 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p160R6.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo5853e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == null) {
                m5859g(0);
            }
            if (declarationDescriptor == null) {
                m5859g(1);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: R6.t$i */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class i extends DescriptorVisibility {
        public i(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m5860g(int i9) {
            Object[] objArr = new Object[3];
            if (i9 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p160R6.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo5853e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == null) {
                m5860g(0);
            }
            if (declarationDescriptor == null) {
                m5860g(1);
            }
            throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
        }
    }

    /* JADX INFO: renamed from: R6.t$j */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class j extends DescriptorVisibility {
        public j(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m5861g(int i9) {
            Object[] objArr = new Object[3];
            if (i9 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p160R6.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo5853e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == null) {
                m5861g(0);
            }
            if (declarationDescriptor == null) {
                m5861g(1);
            }
            throw new IllegalStateException("Visibility is unknown yet");
        }
    }

    /* JADX INFO: renamed from: R6.t$k */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class k extends DescriptorVisibility {
        public k(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m5862g(int i9) {
            Object[] objArr = new Object[3];
            if (i9 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p160R6.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo5853e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == null) {
                m5862g(0);
            }
            if (declarationDescriptor == null) {
                m5862g(1);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: R6.t$l */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    public static class l extends DescriptorVisibility {
        public l(Visibility2 visibility2) {
            super(visibility2);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m5863g(int i9) {
            Object[] objArr = new Object[3];
            if (i9 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p160R6.DescriptorVisibility2
        /* JADX INFO: renamed from: e */
        public boolean mo5853e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
            if (declarationDescriptorWithVisibility == null) {
                m5863g(0);
            }
            if (declarationDescriptor == null) {
                m5863g(1);
            }
            return false;
        }
    }

    static {
        d dVar = new d(Visibilities.e.f5114c);
        f5122a = dVar;
        e eVar = new e(Visibilities.f.f5115c);
        f5123b = eVar;
        f fVar = new f(Visibilities.g.f5116c);
        f5124c = fVar;
        g gVar = new g(Visibilities.b.f5111c);
        f5125d = gVar;
        h hVar = new h(Visibilities.h.f5117c);
        f5126e = hVar;
        i iVar = new i(Visibilities.d.f5113c);
        f5127f = iVar;
        j jVar = new j(Visibilities.a.f5110c);
        f5128g = jVar;
        k kVar = new k(Visibilities.c.f5112c);
        f5129h = kVar;
        l lVar = new l(Visibilities.i.f5118c);
        f5130i = lVar;
        f5131j = Collections.unmodifiableSet(Sets2.m22034i(dVar, eVar, gVar, iVar));
        HashMap mapM6158e = collections.m6158e(4);
        mapM6158e.put(eVar, 0);
        mapM6158e.put(dVar, 0);
        mapM6158e.put(gVar, 1);
        mapM6158e.put(fVar, 1);
        mapM6158e.put(hVar, 2);
        f5132k = Collections.unmodifiableMap(mapM6158e);
        f5133l = hVar;
        f5134m = new a();
        f5135n = new b();
        f5136o = new c();
        Iterator it = ServiceLoader.load(ModuleVisibilityHelper.class, ModuleVisibilityHelper.class.getClassLoader()).iterator();
        f5137p = it.hasNext() ? (ModuleVisibilityHelper) it.next() : ModuleVisibilityHelper.a.f4502a;
        f5138q = new HashMap();
        m5850i(dVar);
        m5850i(eVar);
        m5850i(fVar);
        m5850i(gVar);
        m5850i(hVar);
        m5850i(iVar);
        m5850i(jVar);
        m5850i(kVar);
        m5850i(lVar);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m5842a(int i9) {
        String str = i9 != 16 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i9 != 16 ? 3 : 2];
        if (i9 != 1 && i9 != 3 && i9 != 5 && i9 != 7) {
            switch (i9) {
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
        if (i9 != 16) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        } else {
            objArr[1] = "toDescriptorVisibility";
        }
        switch (i9) {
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
        if (i9 == 16) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Integer m5845d(DescriptorVisibility2 descriptorVisibility2, DescriptorVisibility2 descriptorVisibility3) {
        if (descriptorVisibility2 == null) {
            m5842a(12);
        }
        if (descriptorVisibility3 == null) {
            m5842a(13);
        }
        Integer numM5864a = descriptorVisibility2.m5864a(descriptorVisibility3);
        if (numM5864a != null) {
            return numM5864a;
        }
        Integer numM5864a2 = descriptorVisibility3.m5864a(descriptorVisibility2);
        if (numM5864a2 != null) {
            return Integer.valueOf(-numM5864a2.intValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static DeclarationDescriptorWithVisibility m5846e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
        DeclarationDescriptorWithVisibility declarationDescriptorWithVisibilityM5846e;
        if (declarationDescriptorWithVisibility == null) {
            m5842a(8);
        }
        if (declarationDescriptor == null) {
            m5842a(9);
        }
        for (DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility2 = (DeclarationDescriptorWithVisibility) declarationDescriptorWithVisibility.mo3423a(); declarationDescriptorWithVisibility2 != null && declarationDescriptorWithVisibility2.getVisibility() != f5127f; declarationDescriptorWithVisibility2 = (DeclarationDescriptorWithVisibility) DescriptorUtils.m25322q(declarationDescriptorWithVisibility2, DeclarationDescriptorWithVisibility.class)) {
            if (!declarationDescriptorWithVisibility2.getVisibility().mo5853e(receiverValue, declarationDescriptorWithVisibility2, declarationDescriptor, z9)) {
                return declarationDescriptorWithVisibility2;
            }
        }
        if (!(declarationDescriptorWithVisibility instanceof TypeAliasConstructorDescriptor) || (declarationDescriptorWithVisibilityM5846e = m5846e(receiverValue, ((TypeAliasConstructorDescriptor) declarationDescriptorWithVisibility).mo6660k0(), declarationDescriptor, z9)) == null) {
            return null;
        }
        return declarationDescriptorWithVisibilityM5846e;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m5847f(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        if (declarationDescriptor == null) {
            m5842a(6);
        }
        if (declarationDescriptor2 == null) {
            m5842a(7);
        }
        InterfaceC1318c0 interfaceC1318c0M25315j = DescriptorUtils.m25315j(declarationDescriptor2);
        if (interfaceC1318c0M25315j != InterfaceC1318c0.f5101a) {
            return interfaceC1318c0M25315j.equals(DescriptorUtils.m25315j(declarationDescriptor));
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m5848g(DescriptorVisibility2 descriptorVisibility2) {
        if (descriptorVisibility2 == null) {
            m5842a(14);
        }
        return descriptorVisibility2 == f5122a || descriptorVisibility2 == f5123b;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m5849h(DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z9) {
        if (declarationDescriptorWithVisibility == null) {
            m5842a(2);
        }
        if (declarationDescriptor == null) {
            m5842a(3);
        }
        return m5846e(f5135n, declarationDescriptorWithVisibility, declarationDescriptor, z9) == null;
    }

    /* JADX INFO: renamed from: i */
    public static void m5850i(DescriptorVisibility2 descriptorVisibility2) {
        f5138q.put(descriptorVisibility2.mo5835b(), descriptorVisibility2);
    }

    /* JADX INFO: renamed from: j */
    public static DescriptorVisibility2 m5851j(Visibility2 visibility2) {
        if (visibility2 == null) {
            m5842a(15);
        }
        DescriptorVisibility2 descriptorVisibility2 = f5138q.get(visibility2);
        if (descriptorVisibility2 != null) {
            return descriptorVisibility2;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + visibility2);
    }
}

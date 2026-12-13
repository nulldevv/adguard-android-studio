package p128M7;

import ch.qos.logback.core.joran.action.Action;
import java.util.Collections;
import java.util.List;
import p009A8.KotlinType4;
import p009A8.KotlinTypeFactory;
import p009A8.TypeSubstitution3;
import p009A8.TypeSubstitutor;
import p009A8.TypeUtils;
import p019B8.KotlinTypeRefiner;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptorVisitor;
import p098J7.ReceiverParameterDescriptor;
import p098J7.TypeAliasDescriptor;
import p368i8.Name2;
import p412m8.DescriptorUtils;
import p456q8.DescriptorUtils2;
import p488t7.InterfaceC10177a;
import p489t8.InnerClassesScopeWrapper;
import p489t8.MemberScope3;
import p489t8.SubstitutingScope;
import p553z8.StorageManager;
import p553z8.storage5;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: M7.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractClassDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractClassDescriptor extends ModuleAwareClassDescriptor {

    /* JADX INFO: renamed from: i */
    public final Name2 f6896i;

    /* JADX INFO: renamed from: j */
    public final storage5<KotlinType4> f6897j;

    /* JADX INFO: renamed from: k */
    public final storage5<MemberScope3> f6898k;

    /* JADX INFO: renamed from: l */
    public final storage5<ReceiverParameterDescriptor> f6899l;

    /* JADX INFO: renamed from: M7.a$a */
    /* JADX INFO: compiled from: AbstractClassDescriptor.java */
    public class a implements InterfaceC10177a<KotlinType4> {

        /* JADX INFO: renamed from: M7.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractClassDescriptor.java */
        public class C10958a implements Function1<KotlinTypeRefiner, KotlinType4> {
            public C10958a() {
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public KotlinType4 invoke(KotlinTypeRefiner kotlinTypeRefiner) {
                ClassifierDescriptor classifierDescriptorMo868f = kotlinTypeRefiner.mo868f(AbstractClassDescriptor.this);
                if (classifierDescriptorMo868f == null) {
                    return AbstractClassDescriptor.this.f6897j.invoke();
                }
                if (classifierDescriptorMo868f instanceof TypeAliasDescriptor) {
                    return KotlinTypeFactory.m298b((TypeAliasDescriptor) classifierDescriptorMo868f, TypeUtils.m575g(classifierDescriptorMo868f.mo4437h().getParameters()));
                }
                return classifierDescriptorMo868f instanceof ModuleAwareClassDescriptor ? TypeUtils.m589u(classifierDescriptorMo868f.mo4437h().mo289q(kotlinTypeRefiner), ((ModuleAwareClassDescriptor) classifierDescriptorMo868f).mo4442u0(kotlinTypeRefiner), this) : classifierDescriptorMo868f.mo6912r();
            }
        }

        public a() {
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public KotlinType4 invoke() {
            AbstractClassDescriptor abstractClassDescriptor = AbstractClassDescriptor.this;
            return TypeUtils.m590v(abstractClassDescriptor, abstractClassDescriptor.mo6917x0(), new C10958a());
        }
    }

    /* JADX INFO: renamed from: M7.a$b */
    /* JADX INFO: compiled from: AbstractClassDescriptor.java */
    public class b implements InterfaceC10177a<MemberScope3> {
        public b() {
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MemberScope3 invoke() {
            return new InnerClassesScopeWrapper(AbstractClassDescriptor.this.mo6917x0());
        }
    }

    /* JADX INFO: renamed from: M7.a$c */
    /* JADX INFO: compiled from: AbstractClassDescriptor.java */
    public class c implements InterfaceC10177a<ReceiverParameterDescriptor> {
        public c() {
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReceiverParameterDescriptor invoke() {
            return new LazyClassReceiverParameterDescriptor(AbstractClassDescriptor.this);
        }
    }

    public AbstractClassDescriptor(StorageManager storageManager, Name2 name2) {
        if (storageManager == null) {
            m7997A0(0);
        }
        if (name2 == null) {
            m7997A0(1);
        }
        this.f6896i = name2;
        this.f6897j = storageManager.mo40849f(new a());
        this.f6898k = storageManager.mo40849f(new b());
        this.f6899l = storageManager.mo40849f(new c());
    }

    /* JADX INFO: renamed from: A0 */
    private static /* synthetic */ void m7997A0(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i10 == 2) {
            objArr[1] = "getName";
        } else if (i10 == 3) {
            objArr[1] = "getOriginal";
        } else if (i10 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i10 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i10 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i10 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i10 == 19) {
            objArr[1] = "substitute";
        } else if (i10 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i10) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 6 && i10 != 9 && i10 != 12 && i10 != 14 && i10 != 16 && i10 != 17 && i10 != 19 && i10 != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: D0 */
    public List<ReceiverParameterDescriptor> mo6913D0() {
        List<ReceiverParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m7997A0(6);
        }
        return listEmptyList;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: F0 */
    public ReceiverParameterDescriptor mo6914F0() {
        ReceiverParameterDescriptor receiverParameterDescriptorInvoke = this.f6899l.invoke();
        if (receiverParameterDescriptorInvoke == null) {
            m7997A0(5);
        }
        return receiverParameterDescriptorInvoke;
    }

    @Override // p128M7.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: G */
    public MemberScope3 mo1393G(TypeSubstitution3 typeSubstitution3, KotlinTypeRefiner kotlinTypeRefiner) {
        if (typeSubstitution3 == null) {
            m7997A0(10);
        }
        if (kotlinTypeRefiner == null) {
            m7997A0(11);
        }
        if (!typeSubstitution3.mo277f()) {
            return new SubstitutingScope(mo4442u0(kotlinTypeRefiner), TypeSubstitutor.m540g(typeSubstitution3));
        }
        MemberScope3 memberScope3Mo4442u0 = mo4442u0(kotlinTypeRefiner);
        if (memberScope3Mo4442u0 == null) {
            m7997A0(12);
        }
        return memberScope3Mo4442u0;
    }

    @Override // p098J7.Substitutable
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo1395c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m7997A0(18);
        }
        return typeSubstitutor.m546k() ? this : new LazySubstitutingClassDescriptor(this, typeSubstitutor);
    }

    @Override // p098J7.Named2
    public Name2 getName() {
        Name2 name2 = this.f6896i;
        if (name2 == null) {
            m7997A0(2);
        }
        return name2;
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: p0 */
    public <R, D> R mo1432p0(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d10) {
        return declarationDescriptorVisitor.mo6943a(this, d10);
    }

    @Override // p098J7.ClassDescriptor, p098J7.ClassifierDescriptor
    /* JADX INFO: renamed from: r */
    public KotlinType4 mo6912r() {
        KotlinType4 kotlinType4Invoke = this.f6897j.invoke();
        if (kotlinType4Invoke == null) {
            m7997A0(20);
        }
        return kotlinType4Invoke;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: s0 */
    public MemberScope3 mo6915s0() {
        MemberScope3 memberScope3Invoke = this.f6898k.invoke();
        if (memberScope3Invoke == null) {
            m7997A0(4);
        }
        return memberScope3Invoke;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: x */
    public MemberScope3 mo6916x(TypeSubstitution3 typeSubstitution3) {
        if (typeSubstitution3 == null) {
            m7997A0(15);
        }
        MemberScope3 memberScope3Mo1393G = mo1393G(typeSubstitution3, DescriptorUtils2.m37642o(DescriptorUtils.m35185g(this)));
        if (memberScope3Mo1393G == null) {
            m7997A0(16);
        }
        return memberScope3Mo1393G;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: x0 */
    public MemberScope3 mo6917x0() {
        MemberScope3 memberScope3Mo4442u0 = mo4442u0(DescriptorUtils2.m37642o(DescriptorUtils.m35185g(this)));
        if (memberScope3Mo4442u0 == null) {
            m7997A0(17);
        }
        return memberScope3Mo4442u0;
    }

    @Override // p128M7.ModuleAwareClassDescriptor, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public ClassDescriptor mo1426a() {
        return this;
    }
}

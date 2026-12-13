package p187U6;

import ch.qos.logback.core.joran.action.Action;
import java.util.Collections;
import java.util.List;
import p016B6.InterfaceC0107a;
import p017B7.InnerClassesScopeWrapper;
import p017B7.MemberScope3;
import p017B7.SubstitutingScope;
import p071H7.StorageManager;
import p071H7.storage5;
import p080I7.KotlinType4;
import p080I7.KotlinTypeFactory;
import p080I7.TypeSubstitution3;
import p080I7.TypeSubstitutor;
import p080I7.TypeUtils;
import p089J7.KotlinTypeRefiner;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptorVisitor;
import p160R6.ReceiverParameterDescriptor;
import p160R6.TypeAliasDescriptor;
import p417q7.Name2;
import p457u7.DescriptorUtils;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: U6.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractClassDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractClassDescriptor extends ModuleAwareClassDescriptor {

    /* JADX INFO: renamed from: i */
    public final Name2 f5699i;

    /* JADX INFO: renamed from: j */
    public final storage5<KotlinType4> f5700j;

    /* JADX INFO: renamed from: k */
    public final storage5<MemberScope3> f5701k;

    /* JADX INFO: renamed from: l */
    public final storage5<ReceiverParameterDescriptor> f5702l;

    /* JADX INFO: renamed from: U6.a$a */
    /* JADX INFO: compiled from: AbstractClassDescriptor.java */
    public class a implements InterfaceC0107a<KotlinType4> {

        /* JADX INFO: renamed from: U6.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractClassDescriptor.java */
        public class C7723a implements Function1<KotlinTypeRefiner, KotlinType4> {
            public C7723a() {
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public KotlinType4 invoke(KotlinTypeRefiner kotlinTypeRefiner) {
                ClassifierDescriptor classifierDescriptorMo3054f = kotlinTypeRefiner.mo3054f(AbstractClassDescriptor.this);
                if (classifierDescriptorMo3054f == null) {
                    return AbstractClassDescriptor.this.f5700j.invoke();
                }
                if (classifierDescriptorMo3054f instanceof TypeAliasDescriptor) {
                    return KotlinTypeFactory.m2528b((TypeAliasDescriptor) classifierDescriptorMo3054f, TypeUtils.m2802g(classifierDescriptorMo3054f.mo1811h().getParameters()));
                }
                return classifierDescriptorMo3054f instanceof ModuleAwareClassDescriptor ? TypeUtils.m2816u(classifierDescriptorMo3054f.mo1811h().mo2521p(kotlinTypeRefiner), ((ModuleAwareClassDescriptor) classifierDescriptorMo3054f).mo1815n0(kotlinTypeRefiner), this) : classifierDescriptorMo3054f.mo1936r();
            }
        }

        public a() {
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public KotlinType4 invoke() {
            AbstractClassDescriptor abstractClassDescriptor = AbstractClassDescriptor.this;
            return TypeUtils.m2817v(abstractClassDescriptor, abstractClassDescriptor.mo5796B0(), new C7723a());
        }
    }

    /* JADX INFO: renamed from: U6.a$b */
    /* JADX INFO: compiled from: AbstractClassDescriptor.java */
    public class b implements InterfaceC0107a<MemberScope3> {
        public b() {
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MemberScope3 invoke() {
            return new InnerClassesScopeWrapper(AbstractClassDescriptor.this.mo5796B0());
        }
    }

    /* JADX INFO: renamed from: U6.a$c */
    /* JADX INFO: compiled from: AbstractClassDescriptor.java */
    public class c implements InterfaceC0107a<ReceiverParameterDescriptor> {
        public c() {
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReceiverParameterDescriptor invoke() {
            return new LazyClassReceiverParameterDescriptor(AbstractClassDescriptor.this);
        }
    }

    public AbstractClassDescriptor(StorageManager storageManager, Name2 name2) {
        if (storageManager == null) {
            m6693y0(0);
        }
        if (name2 == null) {
            m6693y0(1);
        }
        this.f5699i = name2;
        this.f5700j = storageManager.mo2302a(new a());
        this.f5701k = storageManager.mo2302a(new b());
        this.f5702l = storageManager.mo2302a(new c());
    }

    /* JADX INFO: renamed from: y0 */
    private static /* synthetic */ void m6693y0(int i9) {
        String str = (i9 == 2 || i9 == 3 || i9 == 4 || i9 == 5 || i9 == 6 || i9 == 9 || i9 == 12 || i9 == 14 || i9 == 16 || i9 == 17 || i9 == 19 || i9 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 2 || i9 == 3 || i9 == 4 || i9 == 5 || i9 == 6 || i9 == 9 || i9 == 12 || i9 == 14 || i9 == 16 || i9 == 17 || i9 == 19 || i9 == 20) ? 2 : 3];
        switch (i9) {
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
        if (i9 == 2) {
            objArr[1] = "getName";
        } else if (i9 == 3) {
            objArr[1] = "getOriginal";
        } else if (i9 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i9 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i9 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i9 == 9 || i9 == 12 || i9 == 14 || i9 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i9 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i9 == 19) {
            objArr[1] = "substitute";
        } else if (i9 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i9) {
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
        if (i9 != 2 && i9 != 3 && i9 != 4 && i9 != 5 && i9 != 6 && i9 != 9 && i9 != 12 && i9 != 14 && i9 != 16 && i9 != 17 && i9 != 19 && i9 != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: B0 */
    public MemberScope3 mo5796B0() {
        MemberScope3 memberScope3Mo1815n0 = mo1815n0(DescriptorUtils2.m26267o(DescriptorUtils.m25312g(this)));
        if (memberScope3Mo1815n0 == null) {
            m6693y0(17);
        }
        return memberScope3Mo1815n0;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: D */
    public MemberScope3 mo5797D(TypeSubstitution3 typeSubstitution3) {
        if (typeSubstitution3 == null) {
            m6693y0(15);
        }
        MemberScope3 memberScope3Mo3391E = mo3391E(typeSubstitution3, DescriptorUtils2.m26267o(DescriptorUtils.m25312g(this)));
        if (memberScope3Mo3391E == null) {
            m6693y0(16);
        }
        return memberScope3Mo3391E;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: D0 */
    public List<ReceiverParameterDescriptor> mo1787D0() {
        List<ReceiverParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m6693y0(6);
        }
        return listEmptyList;
    }

    @Override // p187U6.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: E */
    public MemberScope3 mo3391E(TypeSubstitution3 typeSubstitution3, KotlinTypeRefiner kotlinTypeRefiner) {
        if (typeSubstitution3 == null) {
            m6693y0(10);
        }
        if (kotlinTypeRefiner == null) {
            m6693y0(11);
        }
        if (!typeSubstitution3.mo2509f()) {
            return new SubstitutingScope(mo1815n0(kotlinTypeRefiner), TypeSubstitutor.m2767g(typeSubstitution3));
        }
        MemberScope3 memberScope3Mo1815n0 = mo1815n0(kotlinTypeRefiner);
        if (memberScope3Mo1815n0 == null) {
            m6693y0(12);
        }
        return memberScope3Mo1815n0;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: F0 */
    public ReceiverParameterDescriptor mo5798F0() {
        ReceiverParameterDescriptor receiverParameterDescriptorInvoke = this.f5702l.invoke();
        if (receiverParameterDescriptorInvoke == null) {
            m6693y0(5);
        }
        return receiverParameterDescriptorInvoke;
    }

    @Override // p160R6.Substitutable
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo1933c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m6693y0(18);
        }
        return typeSubstitutor.m2773k() ? this : new LazySubstitutingClassDescriptor(this, typeSubstitutor);
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: N */
    public <R, D> R mo3422N(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d9) {
        return declarationDescriptorVisitor.mo5828j(this, d9);
    }

    @Override // p160R6.Named2
    public Name2 getName() {
        Name2 name2 = this.f5699i;
        if (name2 == null) {
            m6693y0(2);
        }
        return name2;
    }

    @Override // p160R6.ClassDescriptor, p160R6.ClassifierDescriptor
    /* JADX INFO: renamed from: r */
    public KotlinType4 mo1936r() {
        KotlinType4 kotlinType4Invoke = this.f5700j.invoke();
        if (kotlinType4Invoke == null) {
            m6693y0(20);
        }
        return kotlinType4Invoke;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: w0 */
    public MemberScope3 mo5799w0() {
        MemberScope3 memberScope3Invoke = this.f5701k.invoke();
        if (memberScope3Invoke == null) {
            m6693y0(4);
        }
        return memberScope3Invoke;
    }

    @Override // p187U6.ModuleAwareClassDescriptor, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public ClassDescriptor mo3423a() {
        return this;
    }
}

package p187U6;

import ch.qos.logback.core.joran.action.Action;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p017B7.MemberScope2;
import p017B7.MemberScope3;
import p017B7.MemberScopeImpl;
import p071H7.StorageManager;
import p071H7.storage3;
import p071H7.storage5;
import p080I7.ClassTypeConstructorImpl;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.TypeConstructor;
import p089J7.KotlinTypeRefiner;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassConstructorDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassKind;
import p160R6.DeclarationDescriptor;
import p160R6.DescriptorVisibilities;
import p160R6.DescriptorVisibility2;
import p160R6.Modality;
import p160R6.PropertyDescriptor2;
import p160R6.SimpleFunctionDescriptor;
import p160R6.SourceElement;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueClassRepresentation;
import p169S6.Annotations3;
import p232Z6.LookupLocation2;
import p232Z6.LookupLocation3;
import p417q7.Name2;
import p457u7.OverridingStrategy;
import p457u7.OverridingUtil;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: U6.n, reason: use source file name */
/* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class EnumEntrySyntheticClassDescriptor extends ClassDescriptorBase {

    /* JADX INFO: renamed from: p */
    public final TypeConstructor f5746p;

    /* JADX INFO: renamed from: q */
    public final MemberScope3 f5747q;

    /* JADX INFO: renamed from: r */
    public final storage5<Set<Name2>> f5748r;

    /* JADX INFO: renamed from: s */
    public final Annotations3 f5749s;

    /* JADX INFO: renamed from: U6.n$a */
    /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
    public class a extends MemberScopeImpl {

        /* JADX INFO: renamed from: b */
        public final storage3<Name2, Collection<? extends SimpleFunctionDescriptor>> f5750b;

        /* JADX INFO: renamed from: c */
        public final storage3<Name2, Collection<? extends PropertyDescriptor2>> f5751c;

        /* JADX INFO: renamed from: d */
        public final storage5<Collection<DeclarationDescriptor>> f5752d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EnumEntrySyntheticClassDescriptor f5753e;

        /* JADX INFO: renamed from: U6.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
        public class C7724a implements Function1<Name2, Collection<? extends SimpleFunctionDescriptor>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ EnumEntrySyntheticClassDescriptor f5754e;

            public C7724a(EnumEntrySyntheticClassDescriptor enumEntrySyntheticClassDescriptor) {
                this.f5754e = enumEntrySyntheticClassDescriptor;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection<? extends SimpleFunctionDescriptor> invoke(Name2 name2) {
                return a.this.m6741m(name2);
            }
        }

        /* JADX INFO: renamed from: U6.n$a$b */
        /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
        public class b implements Function1<Name2, Collection<? extends PropertyDescriptor2>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ EnumEntrySyntheticClassDescriptor f5756e;

            public b(EnumEntrySyntheticClassDescriptor enumEntrySyntheticClassDescriptor) {
                this.f5756e = enumEntrySyntheticClassDescriptor;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection<? extends PropertyDescriptor2> invoke(Name2 name2) {
                return a.this.m6742n(name2);
            }
        }

        /* JADX INFO: renamed from: U6.n$a$c */
        /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
        public class c implements InterfaceC0107a<Collection<DeclarationDescriptor>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ EnumEntrySyntheticClassDescriptor f5758e;

            public c(EnumEntrySyntheticClassDescriptor enumEntrySyntheticClassDescriptor) {
                this.f5758e = enumEntrySyntheticClassDescriptor;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection<DeclarationDescriptor> invoke() {
                return a.this.m6740l();
            }
        }

        /* JADX INFO: renamed from: U6.n$a$d */
        /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
        public class d extends OverridingStrategy {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Set f5760a;

            public d(Set set) {
                this.f5760a = set;
            }

            /* JADX INFO: renamed from: f */
            public static /* synthetic */ void m6748f(int i9) {
                Object[] objArr = new Object[3];
                if (i9 == 1) {
                    objArr[0] = "fromSuper";
                } else if (i9 != 2) {
                    objArr[0] = "fakeOverride";
                } else {
                    objArr[0] = "fromCurrent";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
                if (i9 == 1 || i9 == 2) {
                    objArr[2] = "conflict";
                } else {
                    objArr[2] = "addFakeOverride";
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            @Override // p457u7.OverridingStrategy2
            /* JADX INFO: renamed from: a */
            public void mo426a(CallableMemberDescriptor callableMemberDescriptor) {
                if (callableMemberDescriptor == null) {
                    m6748f(0);
                }
                OverridingUtil.m25355K(callableMemberDescriptor, null);
                this.f5760a.add(callableMemberDescriptor);
            }

            @Override // p457u7.OverridingStrategy
            /* JADX INFO: renamed from: e */
            public void mo427e(CallableMemberDescriptor callableMemberDescriptor, CallableMemberDescriptor callableMemberDescriptor2) {
                if (callableMemberDescriptor == null) {
                    m6748f(1);
                }
                if (callableMemberDescriptor2 == null) {
                    m6748f(2);
                }
            }
        }

        public a(EnumEntrySyntheticClassDescriptor enumEntrySyntheticClassDescriptor, StorageManager storageManager) {
            if (storageManager == null) {
                m6736h(0);
            }
            this.f5753e = enumEntrySyntheticClassDescriptor;
            this.f5750b = storageManager.mo2308g(new C7724a(enumEntrySyntheticClassDescriptor));
            this.f5751c = storageManager.mo2308g(new b(enumEntrySyntheticClassDescriptor));
            this.f5752d = storageManager.mo2302a(new c(enumEntrySyntheticClassDescriptor));
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0014  */
        /* JADX INFO: renamed from: h */
        public static /* synthetic */ void m6736h(int i9) {
            String str;
            int i10;
            if (i9 != 3 && i9 != 7 && i9 != 9 && i9 != 12) {
                switch (i9) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                        str = "@NotNull method %s.%s must not return null";
                        break;
                    default:
                        str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                        break;
                }
            } else {
                str = "@NotNull method %s.%s must not return null";
            }
            if (i9 != 3 && i9 != 7 && i9 != 9 && i9 != 12) {
                switch (i9) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                        i10 = 2;
                        break;
                    default:
                        i10 = 3;
                        break;
                }
            } else {
                i10 = 2;
            }
            Object[] objArr = new Object[i10];
            switch (i9) {
                case 1:
                case 4:
                case 5:
                case 8:
                case 10:
                    objArr[0] = Action.NAME_ATTRIBUTE;
                    break;
                case 2:
                case 6:
                    objArr[0] = "location";
                    break;
                case 3:
                case 7:
                case 9:
                case 12:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                    break;
                case 11:
                    objArr[0] = "fromSupertypes";
                    break;
                case 13:
                    objArr[0] = "kindFilter";
                    break;
                case 14:
                    objArr[0] = "nameFilter";
                    break;
                case 20:
                    objArr[0] = "p";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i9 == 3) {
                objArr[1] = "getContributedVariables";
            } else if (i9 == 7) {
                objArr[1] = "getContributedFunctions";
            } else if (i9 == 9) {
                objArr[1] = "getSupertypeScope";
            } else if (i9 != 12) {
                switch (i9) {
                    case 15:
                        objArr[1] = "getContributedDescriptors";
                        break;
                    case 16:
                        objArr[1] = "computeAllDeclarations";
                        break;
                    case 17:
                        objArr[1] = "getFunctionNames";
                        break;
                    case 18:
                        objArr[1] = "getClassifierNames";
                        break;
                    case 19:
                        objArr[1] = "getVariableNames";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                        break;
                }
            } else {
                objArr[1] = "resolveFakeOverrides";
            }
            switch (i9) {
                case 1:
                case 2:
                    objArr[2] = "getContributedVariables";
                    break;
                case 3:
                case 7:
                case 9:
                case 12:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                case 4:
                    objArr[2] = "computeProperties";
                    break;
                case 5:
                case 6:
                    objArr[2] = "getContributedFunctions";
                    break;
                case 8:
                    objArr[2] = "computeFunctions";
                    break;
                case 10:
                case 11:
                    objArr[2] = "resolveFakeOverrides";
                    break;
                case 13:
                case 14:
                    objArr[2] = "getContributedDescriptors";
                    break;
                case 20:
                    objArr[2] = "printScopeStructure";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i9 != 3 && i9 != 7 && i9 != 9 && i9 != 12) {
                switch (i9) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                        break;
                    default:
                        throw new IllegalArgumentException(str2);
                }
            }
            throw new IllegalStateException(str2);
        }

        @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
        /* JADX INFO: renamed from: a */
        public Collection<? extends SimpleFunctionDescriptor> mo382a(Name2 name2, LookupLocation2 lookupLocation2) {
            if (name2 == null) {
                m6736h(5);
            }
            if (lookupLocation2 == null) {
                m6736h(6);
            }
            Collection<? extends SimpleFunctionDescriptor> collectionInvoke = this.f5750b.invoke(name2);
            if (collectionInvoke == null) {
                m6736h(7);
            }
            return collectionInvoke;
        }

        @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
        /* JADX INFO: renamed from: b */
        public Set<Name2> mo383b() {
            Set<Name2> set = (Set) this.f5753e.f5748r.invoke();
            if (set == null) {
                m6736h(17);
            }
            return set;
        }

        @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
        /* JADX INFO: renamed from: c */
        public Collection<? extends PropertyDescriptor2> mo384c(Name2 name2, LookupLocation2 lookupLocation2) {
            if (name2 == null) {
                m6736h(1);
            }
            if (lookupLocation2 == null) {
                m6736h(2);
            }
            Collection<? extends PropertyDescriptor2> collectionInvoke = this.f5751c.invoke(name2);
            if (collectionInvoke == null) {
                m6736h(3);
            }
            return collectionInvoke;
        }

        @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
        /* JADX INFO: renamed from: d */
        public Set<Name2> mo385d() {
            Set<Name2> set = (Set) this.f5753e.f5748r.invoke();
            if (set == null) {
                m6736h(19);
            }
            return set;
        }

        @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
        /* JADX INFO: renamed from: f */
        public Set<Name2> mo387f() {
            Set<Name2> setEmptySet = Collections.emptySet();
            if (setEmptySet == null) {
                m6736h(18);
            }
            return setEmptySet;
        }

        @Override // p017B7.MemberScopeImpl, p017B7.ResolutionScope
        /* JADX INFO: renamed from: g */
        public Collection<DeclarationDescriptor> mo388g(MemberScope2 memberScope2, Function1<? super Name2, Boolean> function1) {
            if (memberScope2 == null) {
                m6736h(13);
            }
            if (function1 == null) {
                m6736h(14);
            }
            Collection<DeclarationDescriptor> collectionInvoke = this.f5752d.invoke();
            if (collectionInvoke == null) {
                m6736h(15);
            }
            return collectionInvoke;
        }

        /* JADX INFO: renamed from: l */
        public final Collection<DeclarationDescriptor> m6740l() {
            HashSet hashSet = new HashSet();
            for (Name2 name2 : (Set) this.f5753e.f5748r.invoke()) {
                LookupLocation3 lookupLocation3 = LookupLocation3.FOR_NON_TRACKED_SCOPE;
                hashSet.addAll(mo382a(name2, lookupLocation3));
                hashSet.addAll(mo384c(name2, lookupLocation3));
            }
            return hashSet;
        }

        /* JADX INFO: renamed from: m */
        public final Collection<? extends SimpleFunctionDescriptor> m6741m(Name2 name2) {
            if (name2 == null) {
                m6736h(8);
            }
            return m6744p(name2, m6743o().mo382a(name2, LookupLocation3.FOR_NON_TRACKED_SCOPE));
        }

        /* JADX INFO: renamed from: n */
        public final Collection<? extends PropertyDescriptor2> m6742n(Name2 name2) {
            if (name2 == null) {
                m6736h(4);
            }
            return m6744p(name2, m6743o().mo384c(name2, LookupLocation3.FOR_NON_TRACKED_SCOPE));
        }

        /* JADX INFO: renamed from: o */
        public final MemberScope3 m6743o() {
            MemberScope3 memberScope3Mo2491o = this.f5753e.mo1811h().mo2520o().iterator().next().mo2491o();
            if (memberScope3Mo2491o == null) {
                m6736h(9);
            }
            return memberScope3Mo2491o;
        }

        /* JADX INFO: renamed from: p */
        public final <D extends CallableMemberDescriptor> Collection<? extends D> m6744p(Name2 name2, Collection<? extends D> collection) {
            if (name2 == null) {
                m6736h(10);
            }
            if (collection == null) {
                m6736h(11);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            OverridingUtil.f21024f.m25385v(name2, collection, Collections.emptySet(), this.f5753e, new d(linkedHashSet));
            return linkedHashSet;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnumEntrySyntheticClassDescriptor(StorageManager storageManager, ClassDescriptor classDescriptor, KotlinType2 kotlinType2, Name2 name2, storage5<Set<Name2>> storage5Var, Annotations3 annotations3, SourceElement sourceElement) {
        super(storageManager, classDescriptor, name2, sourceElement, false);
        if (storageManager == null) {
            m6735y0(6);
        }
        if (classDescriptor == null) {
            m6735y0(7);
        }
        if (kotlinType2 == null) {
            m6735y0(8);
        }
        if (name2 == null) {
            m6735y0(9);
        }
        if (storage5Var == null) {
            m6735y0(10);
        }
        if (annotations3 == null) {
            m6735y0(11);
        }
        if (sourceElement == null) {
            m6735y0(12);
        }
        this.f5749s = annotations3;
        this.f5746p = new ClassTypeConstructorImpl(this, Collections.emptyList(), Collections.singleton(kotlinType2), storageManager);
        this.f5747q = new a(this, storageManager);
        this.f5748r = storage5Var;
    }

    /* JADX INFO: renamed from: I0 */
    public static EnumEntrySyntheticClassDescriptor m6734I0(StorageManager storageManager, ClassDescriptor classDescriptor, Name2 name2, storage5<Set<Name2>> storage5Var, Annotations3 annotations3, SourceElement sourceElement) {
        if (storageManager == null) {
            m6735y0(0);
        }
        if (classDescriptor == null) {
            m6735y0(1);
        }
        if (name2 == null) {
            m6735y0(2);
        }
        if (storage5Var == null) {
            m6735y0(3);
        }
        if (annotations3 == null) {
            m6735y0(4);
        }
        if (sourceElement == null) {
            m6735y0(5);
        }
        return new EnumEntrySyntheticClassDescriptor(storageManager, classDescriptor, classDescriptor.mo1936r(), name2, storage5Var, annotations3, sourceElement);
    }

    /* JADX INFO: renamed from: y0 */
    private static /* synthetic */ void m6735y0(int i9) {
        String str;
        int i10;
        switch (i9) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i9) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                i10 = 2;
                break;
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i9) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 3:
            case 10:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case 11:
                objArr[0] = "annotations";
                break;
            case 5:
            case 12:
                objArr[0] = "source";
                break;
            case 6:
            default:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i9) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 23:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i9) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i9) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: C0 */
    public boolean mo1786C0() {
        return false;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: E0 */
    public boolean mo1788E0() {
        return false;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: G */
    public boolean mo1789G() {
        return false;
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: I */
    public boolean mo1790I() {
        return false;
    }

    @Override // p160R6.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: J */
    public boolean mo1791J() {
        return false;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: O */
    public ClassConstructorDescriptor mo1792O() {
        return null;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: P */
    public MemberScope3 mo1793P() {
        MemberScope3.b bVar = MemberScope3.b.f336b;
        if (bVar == null) {
            m6735y0(15);
        }
        return bVar;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: R */
    public ClassDescriptor mo1795R() {
        return null;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: g */
    public Collection<ClassConstructorDescriptor> mo1810g() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m6735y0(16);
        }
        return listEmptyList;
    }

    @Override // p169S6.Annotations2
    public Annotations3 getAnnotations() {
        Annotations3 annotations3 = this.f5749s;
        if (annotations3 == null) {
            m6735y0(21);
        }
        return annotations3;
    }

    @Override // p160R6.ClassDescriptor, p160R6.DeclarationDescriptorWithVisibility, p160R6.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 descriptorVisibility2 = DescriptorVisibilities.f5126e;
        if (descriptorVisibility2 == null) {
            m6735y0(20);
        }
        return descriptorVisibility2;
    }

    @Override // p160R6.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public TypeConstructor mo1811h() {
        TypeConstructor typeConstructor = this.f5746p;
        if (typeConstructor == null) {
            m6735y0(17);
        }
        return typeConstructor;
    }

    @Override // p160R6.ClassDescriptor
    public boolean isInline() {
        return false;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: j */
    public ClassKind mo1812j() {
        ClassKind classKind = ClassKind.ENUM_ENTRY;
        if (classKind == null) {
            m6735y0(18);
        }
        return classKind;
    }

    @Override // p160R6.ClassDescriptor, p160R6.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1813k() {
        Modality modality = Modality.FINAL;
        if (modality == null) {
            m6735y0(19);
        }
        return modality;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: l */
    public Collection<ClassDescriptor> mo1814l() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m6735y0(23);
        }
        return listEmptyList;
    }

    @Override // p187U6.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: n0 */
    public MemberScope3 mo1815n0(KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            m6735y0(13);
        }
        MemberScope3 memberScope3 = this.f5747q;
        if (memberScope3 == null) {
            m6735y0(14);
        }
        return memberScope3;
    }

    @Override // p160R6.ClassDescriptor, p160R6.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: t */
    public List<TypeParameterDescriptor> mo1816t() {
        List<TypeParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m6735y0(22);
        }
        return listEmptyList;
    }

    public String toString() {
        return "enum entry " + getName();
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: v */
    public boolean mo1817v() {
        return false;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: x0 */
    public ValueClassRepresentation<KotlinType4> mo1818x0() {
        return null;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: z */
    public boolean mo1819z() {
        return false;
    }
}

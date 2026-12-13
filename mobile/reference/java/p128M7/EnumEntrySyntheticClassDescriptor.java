package p128M7;

import ch.qos.logback.core.joran.action.Action;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p009A8.ClassTypeConstructorImpl;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.TypeConstructor;
import p019B8.KotlinTypeRefiner;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassKind;
import p098J7.DeclarationDescriptor;
import p098J7.DescriptorVisibilities;
import p098J7.DescriptorVisibility2;
import p098J7.Modality;
import p098J7.PropertyDescriptor2;
import p098J7.SimpleFunctionDescriptor;
import p098J7.SourceElement;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueClassRepresentation;
import p108K7.Annotations3;
import p178R7.LookupLocation2;
import p178R7.LookupLocation3;
import p368i8.Name2;
import p412m8.OverridingStrategy;
import p412m8.OverridingUtil;
import p488t7.InterfaceC10177a;
import p489t8.MemberScope2;
import p489t8.MemberScope3;
import p489t8.MemberScopeImpl;
import p553z8.StorageManager;
import p553z8.storage3;
import p553z8.storage5;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: M7.n, reason: use source file name */
/* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class EnumEntrySyntheticClassDescriptor extends ClassDescriptorBase {

    /* JADX INFO: renamed from: p */
    public final TypeConstructor f6943p;

    /* JADX INFO: renamed from: q */
    public final MemberScope3 f6944q;

    /* JADX INFO: renamed from: r */
    public final storage5<Set<Name2>> f6945r;

    /* JADX INFO: renamed from: s */
    public final Annotations3 f6946s;

    /* JADX INFO: renamed from: M7.n$a */
    /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
    public class a extends MemberScopeImpl {

        /* JADX INFO: renamed from: b */
        public final storage3<Name2, Collection<? extends SimpleFunctionDescriptor>> f6947b;

        /* JADX INFO: renamed from: c */
        public final storage3<Name2, Collection<? extends PropertyDescriptor2>> f6948c;

        /* JADX INFO: renamed from: d */
        public final storage5<Collection<DeclarationDescriptor>> f6949d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EnumEntrySyntheticClassDescriptor f6950e;

        /* JADX INFO: renamed from: M7.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
        public class C10959a implements Function1<Name2, Collection<? extends SimpleFunctionDescriptor>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ EnumEntrySyntheticClassDescriptor f6951e;

            public C10959a(EnumEntrySyntheticClassDescriptor enumEntrySyntheticClassDescriptor) {
                this.f6951e = enumEntrySyntheticClassDescriptor;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection<? extends SimpleFunctionDescriptor> invoke(Name2 name2) {
                return a.this.m8047m(name2);
            }
        }

        /* JADX INFO: renamed from: M7.n$a$b */
        /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
        public class b implements Function1<Name2, Collection<? extends PropertyDescriptor2>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ EnumEntrySyntheticClassDescriptor f6953e;

            public b(EnumEntrySyntheticClassDescriptor enumEntrySyntheticClassDescriptor) {
                this.f6953e = enumEntrySyntheticClassDescriptor;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection<? extends PropertyDescriptor2> invoke(Name2 name2) {
                return a.this.m8048n(name2);
            }
        }

        /* JADX INFO: renamed from: M7.n$a$c */
        /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
        public class c implements InterfaceC10177a<Collection<DeclarationDescriptor>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ EnumEntrySyntheticClassDescriptor f6955e;

            public c(EnumEntrySyntheticClassDescriptor enumEntrySyntheticClassDescriptor) {
                this.f6955e = enumEntrySyntheticClassDescriptor;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection<DeclarationDescriptor> invoke() {
                return a.this.m8046l();
            }
        }

        /* JADX INFO: renamed from: M7.n$a$d */
        /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
        public class d extends OverridingStrategy {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Set f6957a;

            public d(Set set) {
                this.f6957a = set;
            }

            /* JADX INFO: renamed from: f */
            public static /* synthetic */ void m8054f(int i10) {
                Object[] objArr = new Object[3];
                if (i10 == 1) {
                    objArr[0] = "fromSuper";
                } else if (i10 != 2) {
                    objArr[0] = "fakeOverride";
                } else {
                    objArr[0] = "fromCurrent";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
                if (i10 == 1 || i10 == 2) {
                    objArr[2] = "conflict";
                } else {
                    objArr[2] = "addFakeOverride";
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            @Override // p412m8.OverridingStrategy2
            /* JADX INFO: renamed from: a */
            public void mo8055a(CallableMemberDescriptor callableMemberDescriptor) {
                if (callableMemberDescriptor == null) {
                    m8054f(0);
                }
                OverridingUtil.m35228K(callableMemberDescriptor, null);
                this.f6957a.add(callableMemberDescriptor);
            }

            @Override // p412m8.OverridingStrategy
            /* JADX INFO: renamed from: e */
            public void mo8056e(CallableMemberDescriptor callableMemberDescriptor, CallableMemberDescriptor callableMemberDescriptor2) {
                if (callableMemberDescriptor == null) {
                    m8054f(1);
                }
                if (callableMemberDescriptor2 == null) {
                    m8054f(2);
                }
            }
        }

        public a(EnumEntrySyntheticClassDescriptor enumEntrySyntheticClassDescriptor, StorageManager storageManager) {
            if (storageManager == null) {
                m8042h(0);
            }
            this.f6950e = enumEntrySyntheticClassDescriptor;
            this.f6947b = storageManager.mo40851h(new C10959a(enumEntrySyntheticClassDescriptor));
            this.f6948c = storageManager.mo40851h(new b(enumEntrySyntheticClassDescriptor));
            this.f6949d = storageManager.mo40849f(new c(enumEntrySyntheticClassDescriptor));
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0014  */
        /* JADX INFO: renamed from: h */
        public static /* synthetic */ void m8042h(int i10) {
            String str;
            int i11;
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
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
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                        i11 = 2;
                        break;
                    default:
                        i11 = 3;
                        break;
                }
            } else {
                i11 = 2;
            }
            Object[] objArr = new Object[i11];
            switch (i10) {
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
            if (i10 == 3) {
                objArr[1] = "getContributedVariables";
            } else if (i10 == 7) {
                objArr[1] = "getContributedFunctions";
            } else if (i10 == 9) {
                objArr[1] = "getSupertypeScope";
            } else if (i10 != 12) {
                switch (i10) {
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
            switch (i10) {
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
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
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

        @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
        /* JADX INFO: renamed from: a */
        public Collection<? extends PropertyDescriptor2> mo1452a(Name2 name2, LookupLocation2 lookupLocation2) {
            if (name2 == null) {
                m8042h(1);
            }
            if (lookupLocation2 == null) {
                m8042h(2);
            }
            Collection<? extends PropertyDescriptor2> collectionInvoke = this.f6948c.invoke(name2);
            if (collectionInvoke == null) {
                m8042h(3);
            }
            return collectionInvoke;
        }

        @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
        /* JADX INFO: renamed from: b */
        public Set<Name2> mo1453b() {
            Set<Name2> set = (Set) this.f6950e.f6945r.invoke();
            if (set == null) {
                m8042h(17);
            }
            return set;
        }

        @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
        /* JADX INFO: renamed from: c */
        public Collection<? extends SimpleFunctionDescriptor> mo1454c(Name2 name2, LookupLocation2 lookupLocation2) {
            if (name2 == null) {
                m8042h(5);
            }
            if (lookupLocation2 == null) {
                m8042h(6);
            }
            Collection<? extends SimpleFunctionDescriptor> collectionInvoke = this.f6947b.invoke(name2);
            if (collectionInvoke == null) {
                m8042h(7);
            }
            return collectionInvoke;
        }

        @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
        /* JADX INFO: renamed from: d */
        public Set<Name2> mo1455d() {
            Set<Name2> set = (Set) this.f6950e.f6945r.invoke();
            if (set == null) {
                m8042h(19);
            }
            return set;
        }

        @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
        /* JADX INFO: renamed from: f */
        public Set<Name2> mo1457f() {
            Set<Name2> setEmptySet = Collections.emptySet();
            if (setEmptySet == null) {
                m8042h(18);
            }
            return setEmptySet;
        }

        @Override // p489t8.MemberScopeImpl, p489t8.ResolutionScope
        /* JADX INFO: renamed from: g */
        public Collection<DeclarationDescriptor> mo1458g(MemberScope2 memberScope2, Function1<? super Name2, Boolean> function1) {
            if (memberScope2 == null) {
                m8042h(13);
            }
            if (function1 == null) {
                m8042h(14);
            }
            Collection<DeclarationDescriptor> collectionInvoke = this.f6949d.invoke();
            if (collectionInvoke == null) {
                m8042h(15);
            }
            return collectionInvoke;
        }

        /* JADX INFO: renamed from: l */
        public final Collection<DeclarationDescriptor> m8046l() {
            HashSet hashSet = new HashSet();
            for (Name2 name2 : (Set) this.f6950e.f6945r.invoke()) {
                LookupLocation3 lookupLocation3 = LookupLocation3.FOR_NON_TRACKED_SCOPE;
                hashSet.addAll(mo1454c(name2, lookupLocation3));
                hashSet.addAll(mo1452a(name2, lookupLocation3));
            }
            return hashSet;
        }

        /* JADX INFO: renamed from: m */
        public final Collection<? extends SimpleFunctionDescriptor> m8047m(Name2 name2) {
            if (name2 == null) {
                m8042h(8);
            }
            return m8050p(name2, m8049o().mo1454c(name2, LookupLocation3.FOR_NON_TRACKED_SCOPE));
        }

        /* JADX INFO: renamed from: n */
        public final Collection<? extends PropertyDescriptor2> m8048n(Name2 name2) {
            if (name2 == null) {
                m8042h(4);
            }
            return m8050p(name2, m8049o().mo1452a(name2, LookupLocation3.FOR_NON_TRACKED_SCOPE));
        }

        /* JADX INFO: renamed from: o */
        public final MemberScope3 m8049o() {
            MemberScope3 memberScope3Mo259p = this.f6950e.mo4437h().mo288p().iterator().next().mo259p();
            if (memberScope3Mo259p == null) {
                m8042h(9);
            }
            return memberScope3Mo259p;
        }

        /* JADX INFO: renamed from: p */
        public final <D extends CallableMemberDescriptor> Collection<? extends D> m8050p(Name2 name2, Collection<? extends D> collection) {
            if (name2 == null) {
                m8042h(10);
            }
            if (collection == null) {
                m8042h(11);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            OverridingUtil.f37450f.m35258v(name2, collection, Collections.emptySet(), this.f6950e, new d(linkedHashSet));
            return linkedHashSet;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnumEntrySyntheticClassDescriptor(StorageManager storageManager, ClassDescriptor classDescriptor, KotlinType2 kotlinType2, Name2 name2, storage5<Set<Name2>> storage5Var, Annotations3 annotations3, SourceElement sourceElement) {
        super(storageManager, classDescriptor, name2, sourceElement, false);
        if (storageManager == null) {
            m8039A0(6);
        }
        if (classDescriptor == null) {
            m8039A0(7);
        }
        if (kotlinType2 == null) {
            m8039A0(8);
        }
        if (name2 == null) {
            m8039A0(9);
        }
        if (storage5Var == null) {
            m8039A0(10);
        }
        if (annotations3 == null) {
            m8039A0(11);
        }
        if (sourceElement == null) {
            m8039A0(12);
        }
        this.f6946s = annotations3;
        this.f6943p = new ClassTypeConstructorImpl(this, Collections.emptyList(), Collections.singleton(kotlinType2), storageManager);
        this.f6944q = new a(this, storageManager);
        this.f6945r = storage5Var;
    }

    /* JADX INFO: renamed from: A0 */
    private static /* synthetic */ void m8039A0(int i10) {
        String str;
        int i11;
        switch (i10) {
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
        switch (i10) {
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
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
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
        switch (i10) {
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
        switch (i10) {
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
        switch (i10) {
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

    /* JADX INFO: renamed from: I0 */
    public static EnumEntrySyntheticClassDescriptor m8041I0(StorageManager storageManager, ClassDescriptor classDescriptor, Name2 name2, storage5<Set<Name2>> storage5Var, Annotations3 annotations3, SourceElement sourceElement) {
        if (storageManager == null) {
            m8039A0(0);
        }
        if (classDescriptor == null) {
            m8039A0(1);
        }
        if (name2 == null) {
            m8039A0(2);
        }
        if (storage5Var == null) {
            m8039A0(3);
        }
        if (annotations3 == null) {
            m8039A0(4);
        }
        if (sourceElement == null) {
            m8039A0(5);
        }
        return new EnumEntrySyntheticClassDescriptor(storageManager, classDescriptor, classDescriptor.mo6912r(), name2, storage5Var, annotations3, sourceElement);
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: B */
    public boolean mo4420B() {
        return false;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: E0 */
    public boolean mo4421E0() {
        return false;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: I */
    public boolean mo4422I() {
        return false;
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: J */
    public boolean mo1436J() {
        return false;
    }

    @Override // p098J7.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: K */
    public boolean mo4423K() {
        return false;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: N */
    public ClassConstructorDescriptor mo4424N() {
        return null;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: O */
    public MemberScope3 mo4426O() {
        MemberScope3.b bVar = MemberScope3.b.f40053b;
        if (bVar == null) {
            m8039A0(15);
        }
        return bVar;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: Q */
    public ClassDescriptor mo4429Q() {
        return null;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: g */
    public Collection<ClassConstructorDescriptor> mo4436g() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m8039A0(16);
        }
        return listEmptyList;
    }

    @Override // p108K7.Annotations2
    public Annotations3 getAnnotations() {
        Annotations3 annotations3 = this.f6946s;
        if (annotations3 == null) {
            m8039A0(21);
        }
        return annotations3;
    }

    @Override // p098J7.ClassDescriptor, p098J7.DeclarationDescriptorWithVisibility, p098J7.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 descriptorVisibility2 = DescriptorVisibilities.f5889e;
        if (descriptorVisibility2 == null) {
            m8039A0(20);
        }
        return descriptorVisibility2;
    }

    @Override // p098J7.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public TypeConstructor mo4437h() {
        TypeConstructor typeConstructor = this.f6943p;
        if (typeConstructor == null) {
            m8039A0(17);
        }
        return typeConstructor;
    }

    @Override // p098J7.ClassDescriptor
    public boolean isInline() {
        return false;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: j */
    public ClassKind mo4438j() {
        ClassKind classKind = ClassKind.ENUM_ENTRY;
        if (classKind == null) {
            m8039A0(18);
        }
        return classKind;
    }

    @Override // p098J7.ClassDescriptor, p098J7.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1448k() {
        Modality modality = Modality.FINAL;
        if (modality == null) {
            m8039A0(19);
        }
        return modality;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: m */
    public Collection<ClassDescriptor> mo4439m() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m8039A0(23);
        }
        return listEmptyList;
    }

    @Override // p098J7.ClassDescriptor, p098J7.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: t */
    public List<TypeParameterDescriptor> mo4440t() {
        List<TypeParameterDescriptor> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            m8039A0(22);
        }
        return listEmptyList;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: t0 */
    public ValueClassRepresentation<KotlinType4> mo4441t0() {
        return null;
    }

    public String toString() {
        return "enum entry " + getName();
    }

    @Override // p128M7.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: u0 */
    public MemberScope3 mo4442u0(KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            m8039A0(13);
        }
        MemberScope3 memberScope3 = this.f6944q;
        if (memberScope3 == null) {
            m8039A0(14);
        }
        return memberScope3;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: w */
    public boolean mo4443w() {
        return false;
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: y0 */
    public boolean mo1451y0() {
        return false;
    }
}

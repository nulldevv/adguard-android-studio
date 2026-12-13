package p543y8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p008A7.KDeclarationContainer;
import p009A8.AbstractClassTypeConstructor;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.TypeConstructor;
import p019B8.KotlinTypeRefiner;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassKind;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DescriptorVisibility2;
import p098J7.InlineClassRepresentation;
import p098J7.Modality;
import p098J7.NotFoundClasses;
import p098J7.PropertyDescriptor2;
import p098J7.ReceiverParameterDescriptor;
import p098J7.ScopesHolderForClass;
import p098J7.SimpleFunctionDescriptor;
import p098J7.SourceElement;
import p098J7.SupertypeLoopChecker;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueClassRepresentation;
import p098J7.ValueParameterDescriptor;
import p098J7.descriptorUtil2;
import p098J7.typeParameterUtils3;
import p108K7.AnnotationDescriptor;
import p108K7.Annotations3;
import p128M7.AbstractClassDescriptor;
import p128M7.ClassConstructorDescriptorImpl;
import p128M7.EnumEntrySyntheticClassDescriptor;
import p128M7.FunctionDescriptorImpl;
import p128M7.ReceiverParameterDescriptorImpl;
import p168Q7.utils4;
import p178R7.LookupLocation2;
import p178R7.LookupLocation3;
import p313d8.C7959c;
import p313d8.C7960d;
import p313d8.C7963g;
import p313d8.C7965i;
import p313d8.C7970n;
import p313d8.C7973q;
import p313d8.C7974r;
import p313d8.C7975s;
import p313d8.C7976t;
import p313d8.C7979w;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7.MutableCollections;
import p334f7._Collections;
import p334f7._Sets;
import p335f8.BinaryVersion;
import p335f8.Flags2;
import p335f8.NameResolver;
import p335f8.TypeTable;
import p335f8.VersionRequirement;
import p335f8.protoTypeTableUtil;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.Name2;
import p412m8.DescriptorFactory;
import p412m8.OverridingStrategy;
import p412m8.OverridingUtil;
import p412m8.SealedClassInheritorsProvider;
import p456q8.DescriptorUtils2;
import p488t7.InterfaceC10177a;
import p489t8.MemberScope2;
import p489t8.MemberScope3;
import p489t8.MemberScopeImpl;
import p489t8.ResolutionScope;
import p489t8.StaticScopeForKotlinEnum;
import p500u8.ContextClassReceiver;
import p522w8.ErrorReporter;
import p522w8.MemberDeserializer;
import p522w8.NameResolverUtil;
import p522w8.ProtoContainer;
import p522w8.ProtoEnumFlags;
import p522w8.ProtoEnumFlagsUtils;
import p522w8.TypeDeserializer2;
import p522w8.ValueClassUtil;
import p522w8.context5;
import p522w8.context6;
import p552z7._Ranges;
import p553z8.storage4;
import p553z8.storage5;
import p553z8.storage6;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReference;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: y8.d, reason: use source file name */
/* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializedClassDescriptor extends AbstractClassDescriptor implements DeclarationDescriptor {

    /* JADX INFO: renamed from: A */
    public final storage5<Collection<ClassConstructorDescriptor>> f42113A;

    /* JADX INFO: renamed from: B */
    public final storage6<ClassDescriptor> f42114B;

    /* JADX INFO: renamed from: C */
    public final storage5<Collection<ClassDescriptor>> f42115C;

    /* JADX INFO: renamed from: D */
    public final storage6<ValueClassRepresentation<KotlinType4>> f42116D;

    /* JADX INFO: renamed from: E */
    public final ProtoContainer.a f42117E;

    /* JADX INFO: renamed from: F */
    public final Annotations3 f42118F;

    /* JADX INFO: renamed from: m */
    public final C7959c f42119m;

    /* JADX INFO: renamed from: n */
    public final BinaryVersion f42120n;

    /* JADX INFO: renamed from: o */
    public final SourceElement f42121o;

    /* JADX INFO: renamed from: p */
    public final ClassId f42122p;

    /* JADX INFO: renamed from: q */
    public final Modality f42123q;

    /* JADX INFO: renamed from: r */
    public final DescriptorVisibility2 f42124r;

    /* JADX INFO: renamed from: s */
    public final ClassKind f42125s;

    /* JADX INFO: renamed from: t */
    public final context6 f42126t;

    /* JADX INFO: renamed from: u */
    public final MemberScopeImpl f42127u;

    /* JADX INFO: renamed from: v */
    public final b f42128v;

    /* JADX INFO: renamed from: w */
    public final ScopesHolderForClass<a> f42129w;

    /* JADX INFO: renamed from: x */
    public final c f42130x;

    /* JADX INFO: renamed from: y */
    public final DeclarationDescriptor f42131y;

    /* JADX INFO: renamed from: z */
    public final storage6<ClassConstructorDescriptor> f42132z;

    /* JADX INFO: renamed from: y8.d$a */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public final class a extends DeserializedMemberScope {

        /* JADX INFO: renamed from: g */
        public final KotlinTypeRefiner f42133g;

        /* JADX INFO: renamed from: h */
        public final storage5<Collection<DeclarationDescriptor>> f42134h;

        /* JADX INFO: renamed from: i */
        public final storage5<Collection<KotlinType2>> f42135i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ DeserializedClassDescriptor f42136j;

        /* JADX INFO: renamed from: y8.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
        public static final class C11741a extends Lambda implements InterfaceC10177a<List<? extends Name2>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<Name2> f42137e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11741a(List<Name2> list) {
                super(0);
                this.f42137e = list;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends Name2> invoke() {
                return this.f42137e;
            }
        }

        /* JADX INFO: renamed from: y8.d$a$b */
        /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
        public static final class b extends Lambda implements InterfaceC10177a<Collection<? extends DeclarationDescriptor>> {
            public b() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Collection<DeclarationDescriptor> invoke() {
                return a.this.m40514j(MemberScope2.f40024o, MemberScope3.f40049a.m38218a(), LookupLocation3.WHEN_GET_ALL_DESCRIPTORS);
            }
        }

        /* JADX INFO: renamed from: y8.d$a$c */
        /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
        public static final class c extends OverridingStrategy {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ List<D> f42139a;

            public c(List<D> list) {
                this.f42139a = list;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // p412m8.OverridingStrategy2
            /* JADX INFO: renamed from: a */
            public void mo8055a(CallableMemberDescriptor fakeOverride) {
                Intrinsics3.m34267g(fakeOverride, "fakeOverride");
                OverridingUtil.m35228K(fakeOverride, null);
                this.f42139a.add((D) fakeOverride);
            }

            @Override // p412m8.OverridingStrategy
            /* JADX INFO: renamed from: e */
            public void mo8056e(CallableMemberDescriptor fromSuper, CallableMemberDescriptor fromCurrent) {
                Intrinsics3.m34267g(fromSuper, "fromSuper");
                Intrinsics3.m34267g(fromCurrent, "fromCurrent");
                if (fromCurrent instanceof FunctionDescriptorImpl) {
                    ((FunctionDescriptorImpl) fromCurrent).m8066R0(descriptorUtil2.f5902a, fromSuper);
                }
            }
        }

        /* JADX INFO: renamed from: y8.d$a$d */
        /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
        public static final class d extends Lambda implements InterfaceC10177a<Collection<? extends KotlinType2>> {
            public d() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Collection<KotlinType2> invoke() {
                return a.this.f42133g.mo869g(a.this.m40484B());
            }
        }

        public a(DeserializedClassDescriptor deserializedClassDescriptor, KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f42136j = deserializedClassDescriptor;
            context6 context6VarM40473W0 = deserializedClassDescriptor.m40473W0();
            List<C7965i> listM26620I0 = deserializedClassDescriptor.m40474X0().m26620I0();
            Intrinsics3.m34266f(listM26620I0, "getFunctionList(...)");
            List<C7970n> listM26634W0 = deserializedClassDescriptor.m40474X0().m26634W0();
            Intrinsics3.m34266f(listM26634W0, "getPropertyList(...)");
            List<C7974r> listM26643e1 = deserializedClassDescriptor.m40474X0().m26643e1();
            Intrinsics3.m34266f(listM26643e1, "getTypeAliasList(...)");
            List<Integer> listM26631T0 = deserializedClassDescriptor.m40474X0().m26631T0();
            Intrinsics3.m34266f(listM26631T0, "getNestedClassNameList(...)");
            NameResolver nameResolverM39681g = deserializedClassDescriptor.m40473W0().m39681g();
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM26631T0, 10));
            Iterator<T> it = listM26631T0.iterator();
            while (it.hasNext()) {
                arrayList.add(NameResolverUtil.m39716b(nameResolverM39681g, ((Number) it.next()).intValue()));
            }
            super(context6VarM40473W0, listM26620I0, listM26634W0, listM26643e1, new C11741a(arrayList));
            this.f42133g = kotlinTypeRefiner;
            this.f42134h = m40517p().m39682h().mo40849f(new b());
            this.f42135i = m40517p().m39682h().mo40849f(new d());
        }

        /* JADX INFO: renamed from: A */
        public final <D extends CallableMemberDescriptor> void m40483A(Name2 name2, Collection<? extends D> collection, List<D> list) {
            m40517p().m39677c().m39659n().mo889a().m35258v(name2, collection, new ArrayList(list), m40484B(), new c(list));
        }

        /* JADX INFO: renamed from: B */
        public final DeserializedClassDescriptor m40484B() {
            return this.f42136j;
        }

        /* JADX INFO: renamed from: C */
        public void m40485C(Name2 name, LookupLocation2 location) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(location, "location");
            utils4.m10248a(m40517p().m39677c().m39661p(), location, m40484B(), name);
        }

        @Override // p543y8.DeserializedMemberScope, p489t8.MemberScopeImpl, p489t8.MemberScope3
        /* JADX INFO: renamed from: a */
        public Collection<PropertyDescriptor2> mo1452a(Name2 name, LookupLocation2 location) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(location, "location");
            m40485C(name, location);
            return super.mo1452a(name, location);
        }

        @Override // p543y8.DeserializedMemberScope, p489t8.MemberScopeImpl, p489t8.MemberScope3
        /* JADX INFO: renamed from: c */
        public Collection<SimpleFunctionDescriptor> mo1454c(Name2 name, LookupLocation2 location) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(location, "location");
            m40485C(name, location);
            return super.mo1454c(name, location);
        }

        @Override // p543y8.DeserializedMemberScope, p489t8.MemberScopeImpl, p489t8.ResolutionScope
        /* JADX INFO: renamed from: e */
        public ClassifierDescriptor mo1456e(Name2 name, LookupLocation2 location) {
            ClassDescriptor classDescriptorM40502f;
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(location, "location");
            m40485C(name, location);
            c cVar = m40484B().f42130x;
            return (cVar == null || (classDescriptorM40502f = cVar.m40502f(name)) == null) ? super.mo1456e(name, location) : classDescriptorM40502f;
        }

        @Override // p489t8.MemberScopeImpl, p489t8.ResolutionScope
        /* JADX INFO: renamed from: g */
        public Collection<DeclarationDescriptor> mo1458g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
            Intrinsics3.m34267g(kindFilter, "kindFilter");
            Intrinsics3.m34267g(nameFilter, "nameFilter");
            return this.f42134h.invoke();
        }

        @Override // p543y8.DeserializedMemberScope
        /* JADX INFO: renamed from: i */
        public void mo40486i(Collection<DeclarationDescriptor> result, Function1<? super Name2, Boolean> nameFilter) {
            Intrinsics3.m34267g(result, "result");
            Intrinsics3.m34267g(nameFilter, "nameFilter");
            c cVar = m40484B().f42130x;
            Collection<ClassDescriptor> collectionM40500d = cVar != null ? cVar.m40500d() : null;
            if (collectionM40500d == null) {
                collectionM40500d = Collections4.m28624m();
            }
            result.addAll(collectionM40500d);
        }

        @Override // p543y8.DeserializedMemberScope
        /* JADX INFO: renamed from: k */
        public void mo40487k(Name2 name, List<SimpleFunctionDescriptor> functions) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(functions, "functions");
            ArrayList arrayList = new ArrayList();
            Iterator<KotlinType2> it = this.f42135i.invoke().iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().mo259p().mo1454c(name, LookupLocation3.FOR_ALREADY_TRACKED));
            }
            functions.addAll(m40517p().m39677c().m39648c().mo6434b(name, this.f42136j));
            m40483A(name, arrayList, functions);
        }

        @Override // p543y8.DeserializedMemberScope
        /* JADX INFO: renamed from: l */
        public void mo40488l(Name2 name, List<PropertyDescriptor2> descriptors) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(descriptors, "descriptors");
            ArrayList arrayList = new ArrayList();
            Iterator<KotlinType2> it = this.f42135i.invoke().iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().mo259p().mo1452a(name, LookupLocation3.FOR_ALREADY_TRACKED));
            }
            m40483A(name, arrayList, descriptors);
        }

        @Override // p543y8.DeserializedMemberScope
        /* JADX INFO: renamed from: m */
        public ClassId mo40489m(Name2 name) {
            Intrinsics3.m34267g(name, "name");
            ClassId classIdM29856d = this.f42136j.f42122p.m29856d(name);
            Intrinsics3.m34266f(classIdM29856d, "createNestedClassId(...)");
            return classIdM29856d;
        }

        @Override // p543y8.DeserializedMemberScope
        /* JADX INFO: renamed from: s */
        public Set<Name2> mo40490s() {
            List<KotlinType2> listMo288p = m40484B().f42128v.mo288p();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listMo288p.iterator();
            while (it.hasNext()) {
                Set<Name2> setMo1457f = ((KotlinType2) it.next()).mo259p().mo1457f();
                if (setMo1457f == null) {
                    return null;
                }
                MutableCollections.m28640C(linkedHashSet, setMo1457f);
            }
            return linkedHashSet;
        }

        @Override // p543y8.DeserializedMemberScope
        /* JADX INFO: renamed from: t */
        public Set<Name2> mo40491t() {
            List<KotlinType2> listMo288p = m40484B().f42128v.mo288p();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listMo288p.iterator();
            while (it.hasNext()) {
                MutableCollections.m28640C(linkedHashSet, ((KotlinType2) it.next()).mo259p().mo1453b());
            }
            linkedHashSet.addAll(m40517p().m39677c().m39648c().mo6437e(this.f42136j));
            return linkedHashSet;
        }

        @Override // p543y8.DeserializedMemberScope
        /* JADX INFO: renamed from: u */
        public Set<Name2> mo40492u() {
            List<KotlinType2> listMo288p = m40484B().f42128v.mo288p();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listMo288p.iterator();
            while (it.hasNext()) {
                MutableCollections.m28640C(linkedHashSet, ((KotlinType2) it.next()).mo259p().mo1455d());
            }
            return linkedHashSet;
        }

        @Override // p543y8.DeserializedMemberScope
        /* JADX INFO: renamed from: x */
        public boolean mo40493x(SimpleFunctionDescriptor function) {
            Intrinsics3.m34267g(function, "function");
            return m40517p().m39677c().m39665t().mo6436d(this.f42136j, function);
        }
    }

    /* JADX INFO: renamed from: y8.d$b */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public final class b extends AbstractClassTypeConstructor {

        /* JADX INFO: renamed from: d */
        public final storage5<List<TypeParameterDescriptor>> f42141d;

        /* JADX INFO: renamed from: y8.d$b$a */
        /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
        public static final class a extends Lambda implements InterfaceC10177a<List<? extends TypeParameterDescriptor>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DeserializedClassDescriptor f42143e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DeserializedClassDescriptor deserializedClassDescriptor) {
                super(0);
                this.f42143e = deserializedClassDescriptor;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends TypeParameterDescriptor> invoke() {
                return typeParameterUtils3.m6925d(this.f42143e);
            }
        }

        public b() {
            super(DeserializedClassDescriptor.this.m40473W0().m39682h());
            this.f42141d = DeserializedClassDescriptor.this.m40473W0().m39682h().mo40849f(new a(DeserializedClassDescriptor.this));
        }

        @Override // p009A8.TypeConstructor
        public List<TypeParameterDescriptor> getParameters() {
            return this.f42141d.invoke();
        }

        @Override // p009A8.AbstractTypeConstructor
        /* JADX INFO: renamed from: h */
        public Collection<KotlinType2> mo444h() {
            String strM29900d;
            FqName fqNameM29854b;
            List<C7973q> listM28701o = protoTypeTableUtil.m28701o(DeserializedClassDescriptor.this.m40474X0(), DeserializedClassDescriptor.this.m40473W0().m39684j());
            DeserializedClassDescriptor deserializedClassDescriptor = DeserializedClassDescriptor.this;
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28701o, 10));
            Iterator<T> it = listM28701o.iterator();
            while (it.hasNext()) {
                arrayList.add(deserializedClassDescriptor.m40473W0().m39683i().m39606q((C7973q) it.next()));
            }
            List listM28174H0 = _Collections.m28174H0(arrayList, DeserializedClassDescriptor.this.m40473W0().m39677c().m39648c().mo6433a(DeserializedClassDescriptor.this));
            ArrayList<NotFoundClasses.b> arrayList2 = new ArrayList();
            Iterator it2 = listM28174H0.iterator();
            while (it2.hasNext()) {
                ClassifierDescriptor classifierDescriptorMo290r = ((KotlinType2) it2.next()).mo253J0().mo290r();
                NotFoundClasses.b bVar = classifierDescriptorMo290r instanceof NotFoundClasses.b ? (NotFoundClasses.b) classifierDescriptorMo290r : null;
                if (bVar != null) {
                    arrayList2.add(bVar);
                }
            }
            if (!arrayList2.isEmpty()) {
                ErrorReporter errorReporterM39655j = DeserializedClassDescriptor.this.m40473W0().m39677c().m39655j();
                DeserializedClassDescriptor deserializedClassDescriptor2 = DeserializedClassDescriptor.this;
                ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(arrayList2, 10));
                for (NotFoundClasses.b bVar2 : arrayList2) {
                    ClassId classIdM37638k = DescriptorUtils2.m37638k(bVar2);
                    if (classIdM37638k == null || (fqNameM29854b = classIdM37638k.m29854b()) == null || (strM29900d = fqNameM29854b.m29865b()) == null) {
                        strM29900d = bVar2.getName().m29900d();
                    }
                    arrayList3.add(strM29900d);
                }
                errorReporterM39655j.mo9318a(deserializedClassDescriptor2, arrayList3);
            }
            return _Collections.m28194Z0(listM28174H0);
        }

        @Override // p009A8.AbstractTypeConstructor
        /* JADX INFO: renamed from: l */
        public SupertypeLoopChecker mo446l() {
            return SupertypeLoopChecker.a.f5865a;
        }

        @Override // p009A8.TypeConstructor
        /* JADX INFO: renamed from: s */
        public boolean mo291s() {
            return true;
        }

        public String toString() {
            String string = DeserializedClassDescriptor.this.getName().toString();
            Intrinsics3.m34266f(string, "toString(...)");
            return string;
        }

        @Override // p009A8.AbstractClassTypeConstructor
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public DeserializedClassDescriptor mo290r() {
            return DeserializedClassDescriptor.this;
        }
    }

    /* JADX INFO: renamed from: y8.d$c */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public final class c {

        /* JADX INFO: renamed from: a */
        public final Map<Name2, C7963g> f42144a;

        /* JADX INFO: renamed from: b */
        public final storage4<Name2, ClassDescriptor> f42145b;

        /* JADX INFO: renamed from: c */
        public final storage5<Set<Name2>> f42146c;

        /* JADX INFO: renamed from: y8.d$c$a */
        /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
        public static final class a extends Lambda implements Function1<Name2, ClassDescriptor> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DeserializedClassDescriptor f42149i;

            /* JADX INFO: renamed from: y8.d$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
            public static final class C11742a extends Lambda implements InterfaceC10177a<List<? extends AnnotationDescriptor>> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DeserializedClassDescriptor f42150e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C7963g f42151i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11742a(DeserializedClassDescriptor deserializedClassDescriptor, C7963g c7963g) {
                    super(0);
                    this.f42150e = deserializedClassDescriptor;
                    this.f42151i = c7963g;
                }

                @Override // p488t7.InterfaceC10177a
                public final List<? extends AnnotationDescriptor> invoke() {
                    return _Collections.m28194Z0(this.f42150e.m40473W0().m39677c().m39649d().mo15739b(this.f42150e.m40478b1(), this.f42151i));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DeserializedClassDescriptor deserializedClassDescriptor) {
                super(1);
                this.f42149i = deserializedClassDescriptor;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ClassDescriptor invoke(Name2 name) {
                Intrinsics3.m34267g(name, "name");
                C7963g c7963g = (C7963g) c.this.f42144a.get(name);
                if (c7963g == null) {
                    return null;
                }
                DeserializedClassDescriptor deserializedClassDescriptor = this.f42149i;
                return EnumEntrySyntheticClassDescriptor.m8041I0(deserializedClassDescriptor.m40473W0().m39682h(), deserializedClassDescriptor, name, c.this.f42146c, new DeserializedAnnotations(deserializedClassDescriptor.m40473W0().m39682h(), new C11742a(deserializedClassDescriptor, c7963g)), SourceElement.f5860a);
            }
        }

        /* JADX INFO: renamed from: y8.d$c$b */
        /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
        public static final class b extends Lambda implements InterfaceC10177a<Set<? extends Name2>> {
            public b() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Set<Name2> invoke() {
                return c.this.m40501e();
            }
        }

        public c() {
            List<C7963g> listM26615D0 = DeserializedClassDescriptor.this.m40474X0().m26615D0();
            Intrinsics3.m34266f(listM26615D0, "getEnumEntryList(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(listM26615D0, 10)), 16));
            for (Object obj : listM26615D0) {
                linkedHashMap.put(NameResolverUtil.m39716b(DeserializedClassDescriptor.this.m40473W0().m39681g(), ((C7963g) obj).m26800F()), obj);
            }
            this.f42144a = linkedHashMap;
            this.f42145b = DeserializedClassDescriptor.this.m40473W0().m39682h().mo40852i(new a(DeserializedClassDescriptor.this));
            this.f42146c = DeserializedClassDescriptor.this.m40473W0().m39682h().mo40849f(new b());
        }

        /* JADX INFO: renamed from: d */
        public final Collection<ClassDescriptor> m40500d() {
            Set<Name2> setKeySet = this.f42144a.keySet();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                ClassDescriptor classDescriptorM40502f = m40502f((Name2) it.next());
                if (classDescriptorM40502f != null) {
                    arrayList.add(classDescriptorM40502f);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: e */
        public final Set<Name2> m40501e() {
            HashSet hashSet = new HashSet();
            Iterator<KotlinType2> it = DeserializedClassDescriptor.this.mo4437h().mo288p().iterator();
            while (it.hasNext()) {
                for (DeclarationDescriptor declarationDescriptor : ResolutionScope.a.m38221a(it.next().mo259p(), null, null, 3, null)) {
                    if ((declarationDescriptor instanceof SimpleFunctionDescriptor) || (declarationDescriptor instanceof PropertyDescriptor2)) {
                        hashSet.add(declarationDescriptor.getName());
                    }
                }
            }
            List<C7965i> listM26620I0 = DeserializedClassDescriptor.this.m40474X0().m26620I0();
            Intrinsics3.m34266f(listM26620I0, "getFunctionList(...)");
            DeserializedClassDescriptor deserializedClassDescriptor = DeserializedClassDescriptor.this;
            Iterator<T> it2 = listM26620I0.iterator();
            while (it2.hasNext()) {
                hashSet.add(NameResolverUtil.m39716b(deserializedClassDescriptor.m40473W0().m39681g(), ((C7965i) it2.next()).m26898e0()));
            }
            List<C7970n> listM26634W0 = DeserializedClassDescriptor.this.m40474X0().m26634W0();
            Intrinsics3.m34266f(listM26634W0, "getPropertyList(...)");
            DeserializedClassDescriptor deserializedClassDescriptor2 = DeserializedClassDescriptor.this;
            Iterator<T> it3 = listM26634W0.iterator();
            while (it3.hasNext()) {
                hashSet.add(NameResolverUtil.m39716b(deserializedClassDescriptor2.m40473W0().m39681g(), ((C7970n) it3.next()).m27060d0()));
            }
            return _Sets.m28329l(hashSet, hashSet);
        }

        /* JADX INFO: renamed from: f */
        public final ClassDescriptor m40502f(Name2 name) {
            Intrinsics3.m34267g(name, "name");
            return this.f42145b.invoke(name);
        }
    }

    /* JADX INFO: renamed from: y8.d$d */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public static final class d extends Lambda implements InterfaceC10177a<List<? extends AnnotationDescriptor>> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends AnnotationDescriptor> invoke() {
            return _Collections.m28194Z0(DeserializedClassDescriptor.this.m40473W0().m39677c().m39649d().mo15740d(DeserializedClassDescriptor.this.m40478b1()));
        }
    }

    /* JADX INFO: renamed from: y8.d$e */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public static final class e extends Lambda implements InterfaceC10177a<ClassDescriptor> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ClassDescriptor invoke() {
            return DeserializedClassDescriptor.this.m40467Q0();
        }
    }

    /* JADX INFO: renamed from: y8.d$f */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public /* synthetic */ class f extends FunctionReference implements Function1<C7973q, KotlinType4> {
        public f(Object obj) {
            super(1, obj);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke(C7973q p10) {
            Intrinsics3.m34267g(p10, "p0");
            return TypeDeserializer2.m39593n((TypeDeserializer2) this.receiver, p10, false, 2, null);
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "simpleType";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(Intrinsics3.a.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "computeValueClassRepresentation$simpleType(Lorg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer;Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;)Lorg/jetbrains/kotlin/types/SimpleType;";
        }
    }

    /* JADX INFO: renamed from: y8.d$g */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public /* synthetic */ class g extends FunctionReference implements Function1<Name2, KotlinType4> {
        public g(Object obj) {
            super(1, obj);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke(Name2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            return ((DeserializedClassDescriptor) this.receiver).m40479c1(p10);
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "getValueClassPropertyType";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(DeserializedClassDescriptor.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;";
        }
    }

    /* JADX INFO: renamed from: y8.d$h */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public static final class h extends Lambda implements InterfaceC10177a<Collection<? extends ClassConstructorDescriptor>> {
        public h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<ClassConstructorDescriptor> invoke() {
            return DeserializedClassDescriptor.this.m40468R0();
        }
    }

    /* JADX INFO: renamed from: y8.d$i */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public /* synthetic */ class i extends FunctionReference implements Function1<KotlinTypeRefiner, a> {
        public i(Object obj) {
            super(1, obj);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final a invoke(KotlinTypeRefiner p10) {
            Intrinsics3.m34267g(p10, "p0");
            return new a((DeserializedClassDescriptor) this.receiver, p10);
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "<init>";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(a.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V";
        }
    }

    /* JADX INFO: renamed from: y8.d$j */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public static final class j extends Lambda implements InterfaceC10177a<ClassConstructorDescriptor> {
        public j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ClassConstructorDescriptor invoke() {
            return DeserializedClassDescriptor.this.m40469S0();
        }
    }

    /* JADX INFO: renamed from: y8.d$k */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public static final class k extends Lambda implements InterfaceC10177a<Collection<? extends ClassDescriptor>> {
        public k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<ClassDescriptor> invoke() {
            return DeserializedClassDescriptor.this.m40471U0();
        }
    }

    /* JADX INFO: renamed from: y8.d$l */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public static final class l extends Lambda implements InterfaceC10177a<ValueClassRepresentation<KotlinType4>> {
        public l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ValueClassRepresentation<KotlinType4> invoke() {
            return DeserializedClassDescriptor.this.m40472V0();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedClassDescriptor(context6 outerContext, C7959c classProto, NameResolver nameResolver, BinaryVersion metadataVersion, SourceElement sourceElement) {
        MemberScopeImpl staticScopeForKotlinEnum;
        super(outerContext.m39682h(), NameResolverUtil.m39715a(nameResolver, classProto.m26617F0()).m29860j());
        Intrinsics3.m34267g(outerContext, "outerContext");
        Intrinsics3.m34267g(classProto, "classProto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(metadataVersion, "metadataVersion");
        Intrinsics3.m34267g(sourceElement, "sourceElement");
        this.f42119m = classProto;
        this.f42120n = metadataVersion;
        this.f42121o = sourceElement;
        this.f42122p = NameResolverUtil.m39715a(nameResolver, classProto.m26617F0());
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f41545a;
        this.f42123q = protoEnumFlags.m39584b(Flags2.f31966e.mo28671d(classProto.m26616E0()));
        this.f42124r = ProtoEnumFlagsUtils.m39587a(protoEnumFlags, Flags2.f31965d.mo28671d(classProto.m26616E0()));
        ClassKind classKindM39583a = protoEnumFlags.m39583a(Flags2.f31967f.mo28671d(classProto.m26616E0()));
        this.f42125s = classKindM39583a;
        List<C7975s> listM26646h1 = classProto.m26646h1();
        Intrinsics3.m34266f(listM26646h1, "getTypeParameterList(...)");
        C7976t c7976tM26647i1 = classProto.m26647i1();
        Intrinsics3.m34266f(c7976tM26647i1, "getTypeTable(...)");
        TypeTable typeTable = new TypeTable(c7976tM26647i1);
        VersionRequirement.a aVar = VersionRequirement.f31995b;
        C7979w c7979wM26649k1 = classProto.m26649k1();
        Intrinsics3.m34266f(c7979wM26649k1, "getVersionRequirementTable(...)");
        context6 context6VarM39676a = outerContext.m39676a(this, listM26646h1, nameResolver, typeTable, aVar.m28709a(c7979wM26649k1), metadataVersion);
        this.f42126t = context6VarM39676a;
        ClassKind classKind = ClassKind.ENUM_CLASS;
        if (classKindM39583a == classKind) {
            Boolean boolMo28671d = Flags2.f31974m.mo28671d(classProto.m26616E0());
            Intrinsics3.m34266f(boolMo28671d, "get(...)");
            staticScopeForKotlinEnum = new StaticScopeForKotlinEnum(context6VarM39676a.m39682h(), this, boolMo28671d.booleanValue() || Intrinsics3.m34262b(context6VarM39676a.m39677c().m39654i().mo39693a(), Boolean.TRUE));
        } else {
            staticScopeForKotlinEnum = MemberScope3.b.f40053b;
        }
        this.f42127u = staticScopeForKotlinEnum;
        this.f42128v = new b();
        this.f42129w = ScopesHolderForClass.f5851e.m6902a(this, context6VarM39676a.m39682h(), context6VarM39676a.m39677c().m39659n().mo890d(), new i(this));
        this.f42130x = classKindM39583a == classKind ? new c() : null;
        DeclarationDescriptor declarationDescriptorM39679e = outerContext.m39679e();
        this.f42131y = declarationDescriptorM39679e;
        this.f42132z = context6VarM39676a.m39682h().mo40844a(new j());
        this.f42113A = context6VarM39676a.m39682h().mo40849f(new h());
        this.f42114B = context6VarM39676a.m39682h().mo40844a(new e());
        this.f42115C = context6VarM39676a.m39682h().mo40849f(new k());
        this.f42116D = context6VarM39676a.m39682h().mo40844a(new l());
        NameResolver nameResolverM39681g = context6VarM39676a.m39681g();
        TypeTable typeTableM39684j = context6VarM39676a.m39684j();
        DeserializedClassDescriptor deserializedClassDescriptor = declarationDescriptorM39679e instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) declarationDescriptorM39679e : null;
        this.f42117E = new ProtoContainer.a(classProto, nameResolverM39681g, typeTableM39684j, sourceElement, deserializedClassDescriptor != null ? deserializedClassDescriptor.f42117E : null);
        this.f42118F = !Flags2.f31964c.mo28671d(classProto.m26616E0()).booleanValue() ? Annotations3.f6132a.m7218b() : new DeserializedAnnotations2(context6VarM39676a.m39682h(), new d());
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: B */
    public boolean mo4420B() {
        Boolean boolMo28671d = Flags2.f31973l.mo28671d(this.f42119m.m26616E0());
        Intrinsics3.m34266f(boolMo28671d, "get(...)");
        return boolMo28671d.booleanValue();
    }

    @Override // p128M7.AbstractClassDescriptor, p098J7.ClassDescriptor
    /* JADX INFO: renamed from: D0 */
    public List<ReceiverParameterDescriptor> mo6913D0() {
        List<C7973q> listM28688b = protoTypeTableUtil.m28688b(this.f42119m, this.f42126t.m39684j());
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28688b, 10));
        Iterator<T> it = listM28688b.iterator();
        while (it.hasNext()) {
            arrayList.add(new ReceiverParameterDescriptorImpl(mo6914F0(), new ContextClassReceiver(this, this.f42126t.m39683i().m39606q((C7973q) it.next()), null, null), Annotations3.f6132a.m7218b()));
        }
        return arrayList;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: E0 */
    public boolean mo4421E0() {
        Boolean boolMo28671d = Flags2.f31969h.mo28671d(this.f42119m.m26616E0());
        Intrinsics3.m34266f(boolMo28671d, "get(...)");
        return boolMo28671d.booleanValue();
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: I */
    public boolean mo4422I() {
        Boolean boolMo28671d = Flags2.f31972k.mo28671d(this.f42119m.m26616E0());
        Intrinsics3.m34266f(boolMo28671d, "get(...)");
        return boolMo28671d.booleanValue() && this.f42120n.m28664c(1, 4, 2);
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: J */
    public boolean mo1436J() {
        Boolean boolMo28671d = Flags2.f31971j.mo28671d(this.f42119m.m26616E0());
        Intrinsics3.m34266f(boolMo28671d, "get(...)");
        return boolMo28671d.booleanValue();
    }

    @Override // p098J7.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: K */
    public boolean mo4423K() {
        Boolean boolMo28671d = Flags2.f31968g.mo28671d(this.f42119m.m26616E0());
        Intrinsics3.m34266f(boolMo28671d, "get(...)");
        return boolMo28671d.booleanValue();
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: N */
    public ClassConstructorDescriptor mo4424N() {
        return this.f42132z.invoke();
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: Q */
    public ClassDescriptor mo4429Q() {
        return this.f42114B.invoke();
    }

    /* JADX INFO: renamed from: Q0 */
    public final ClassDescriptor m40467Q0() {
        if (!this.f42119m.m26650l1()) {
            return null;
        }
        ClassifierDescriptor classifierDescriptorMo1456e = m40475Y0().mo1456e(NameResolverUtil.m39716b(this.f42126t.m39681g(), this.f42119m.m26656r0()), LookupLocation3.FROM_DESERIALIZATION);
        if (classifierDescriptorMo1456e instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo1456e;
        }
        return null;
    }

    /* JADX INFO: renamed from: R0 */
    public final Collection<ClassConstructorDescriptor> m40468R0() {
        return _Collections.m28174H0(_Collections.m28174H0(m40470T0(), Collections4.m28628q(mo4424N())), this.f42126t.m39677c().m39648c().mo6435c(this));
    }

    /* JADX INFO: renamed from: S0 */
    public final ClassConstructorDescriptor m40469S0() {
        Object next;
        if (this.f42125s.isSingleton()) {
            ClassConstructorDescriptorImpl classConstructorDescriptorImplM35159l = DescriptorFactory.m35159l(this, SourceElement.f5860a);
            classConstructorDescriptorImplM35159l.m8077d1(mo6912r());
            return classConstructorDescriptorImplM35159l;
        }
        List<C7960d> listM26661u0 = this.f42119m.m26661u0();
        Intrinsics3.m34266f(listM26661u0, "getConstructorList(...)");
        Iterator<T> it = listM26661u0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(!Flags2.f31975n.mo28671d(((C7960d) next).m26715J()).booleanValue()));
        C7960d c7960d = (C7960d) next;
        if (c7960d != null) {
            return this.f42126t.m39680f().m39704i(c7960d, true);
        }
        return null;
    }

    /* JADX INFO: renamed from: T0 */
    public final List<ClassConstructorDescriptor> m40470T0() {
        List<C7960d> listM26661u0 = this.f42119m.m26661u0();
        Intrinsics3.m34266f(listM26661u0, "getConstructorList(...)");
        ArrayList<C7960d> arrayList = new ArrayList();
        for (Object obj : listM26661u0) {
            Boolean boolMo28671d = Flags2.f31975n.mo28671d(((C7960d) obj).m26715J());
            Intrinsics3.m34266f(boolMo28671d, "get(...)");
            if (boolMo28671d.booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
        for (C7960d c7960d : arrayList) {
            MemberDeserializer memberDeserializerM39680f = this.f42126t.m39680f();
            Intrinsics3.m34264d(c7960d);
            arrayList2.add(memberDeserializerM39680f.m39704i(c7960d, false));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: U0 */
    public final Collection<ClassDescriptor> m40471U0() {
        if (this.f42123q != Modality.SEALED) {
            return Collections4.m28624m();
        }
        List<Integer> listM26635X0 = this.f42119m.m26635X0();
        Intrinsics3.m34264d(listM26635X0);
        if (!(!listM26635X0.isEmpty())) {
            return SealedClassInheritorsProvider.f37435a.m35131a(this, false);
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : listM26635X0) {
            context5 context5VarM39677c = this.f42126t.m39677c();
            NameResolver nameResolverM39681g = this.f42126t.m39681g();
            Intrinsics3.m34264d(num);
            ClassDescriptor classDescriptorM39647b = context5VarM39677c.m39647b(NameResolverUtil.m39715a(nameResolverM39681g, num.intValue()));
            if (classDescriptorM39647b != null) {
                arrayList.add(classDescriptorM39647b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: V0 */
    public final ValueClassRepresentation<KotlinType4> m40472V0() {
        if (!isInline() && !mo4422I()) {
            return null;
        }
        ValueClassRepresentation<KotlinType4> valueClassRepresentationM39615a = ValueClassUtil.m39615a(this.f42119m, this.f42126t.m39681g(), this.f42126t.m39684j(), new f(this.f42126t.m39683i()), new g(this));
        if (valueClassRepresentationM39615a != null) {
            return valueClassRepresentationM39615a;
        }
        if (this.f42120n.m28664c(1, 5, 1)) {
            return null;
        }
        ClassConstructorDescriptor classConstructorDescriptorMo4424N = mo4424N();
        if (classConstructorDescriptorMo4424N == null) {
            throw new IllegalStateException(("Inline class has no primary constructor: " + this).toString());
        }
        List<ValueParameterDescriptor> listMo1444i = classConstructorDescriptorMo4424N.mo1444i();
        Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
        Name2 name = ((ValueParameterDescriptor) _Collections.m28214l0(listMo1444i)).getName();
        Intrinsics3.m34266f(name, "getName(...)");
        KotlinType4 kotlinType4M40479c1 = m40479c1(name);
        if (kotlinType4M40479c1 != null) {
            return new InlineClassRepresentation(name, kotlinType4M40479c1);
        }
        throw new IllegalStateException(("Value class has no underlying property: " + this).toString());
    }

    /* JADX INFO: renamed from: W0 */
    public final context6 m40473W0() {
        return this.f42126t;
    }

    /* JADX INFO: renamed from: X0 */
    public final C7959c m40474X0() {
        return this.f42119m;
    }

    /* JADX INFO: renamed from: Y0 */
    public final a m40475Y0() {
        return (a) this.f42129w.m6900c(this.f42126t.m39677c().m39659n().mo890d());
    }

    /* JADX INFO: renamed from: Z0 */
    public final BinaryVersion m40476Z0() {
        return this.f42120n;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public MemberScopeImpl mo4426O() {
        return this.f42127u;
    }

    @Override // p098J7.ClassDescriptor, p098J7.DeclarationDescriptorNonRoot, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1427b() {
        return this.f42131y;
    }

    /* JADX INFO: renamed from: b1 */
    public final ProtoContainer.a m40478b1() {
        return this.f42117E;
    }

    /* JADX INFO: renamed from: c1 */
    public final KotlinType4 m40479c1(Name2 name2) {
        Iterator<T> it = m40475Y0().mo1452a(name2, LookupLocation3.FROM_DESERIALIZATION).iterator();
        boolean z9 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z9) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (((PropertyDescriptor2) next).mo1442e0() == null) {
                if (!z9) {
                    z9 = true;
                    obj = next;
                }
            }
            obj = null;
            break;
        }
        PropertyDescriptor2 propertyDescriptor2 = (PropertyDescriptor2) obj;
        return (KotlinType4) (propertyDescriptor2 != null ? propertyDescriptor2.getType() : null);
    }

    /* JADX INFO: renamed from: d1 */
    public final boolean m40480d1(Name2 name) {
        Intrinsics3.m34267g(name, "name");
        return m40475Y0().m40518q().contains(name);
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: g */
    public Collection<ClassConstructorDescriptor> mo4436g() {
        return this.f42113A.invoke();
    }

    @Override // p108K7.Annotations2
    public Annotations3 getAnnotations() {
        return this.f42118F;
    }

    @Override // p098J7.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        return this.f42121o;
    }

    @Override // p098J7.ClassDescriptor, p098J7.DeclarationDescriptorWithVisibility, p098J7.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        return this.f42124r;
    }

    @Override // p098J7.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public TypeConstructor mo4437h() {
        return this.f42128v;
    }

    @Override // p098J7.MemberDescriptor
    public boolean isExternal() {
        Boolean boolMo28671d = Flags2.f31970i.mo28671d(this.f42119m.m26616E0());
        Intrinsics3.m34266f(boolMo28671d, "get(...)");
        return boolMo28671d.booleanValue();
    }

    @Override // p098J7.ClassDescriptor
    public boolean isInline() {
        Boolean boolMo28671d = Flags2.f31972k.mo28671d(this.f42119m.m26616E0());
        Intrinsics3.m34266f(boolMo28671d, "get(...)");
        return boolMo28671d.booleanValue() && this.f42120n.m28666e(1, 4, 1);
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: j */
    public ClassKind mo4438j() {
        return this.f42125s;
    }

    @Override // p098J7.ClassDescriptor, p098J7.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1448k() {
        return this.f42123q;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: m */
    public Collection<ClassDescriptor> mo4439m() {
        return this.f42115C.invoke();
    }

    @Override // p098J7.ClassDescriptor, p098J7.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: t */
    public List<TypeParameterDescriptor> mo4440t() {
        return this.f42126t.m39683i().m39601j();
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: t0 */
    public ValueClassRepresentation<KotlinType4> mo4441t0() {
        return this.f42116D.invoke();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("deserialized ");
        sb.append(mo1436J() ? "expect " : "");
        sb.append("class ");
        sb.append(getName());
        return sb.toString();
    }

    @Override // p128M7.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: u0 */
    public MemberScope3 mo4442u0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f42129w.m6900c(kotlinTypeRefiner);
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: w */
    public boolean mo4443w() {
        return Flags2.f31967f.mo28671d(this.f42119m.m26616E0()) == C7959c.c.COMPANION_OBJECT;
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: y0 */
    public boolean mo1451y0() {
        return false;
    }
}

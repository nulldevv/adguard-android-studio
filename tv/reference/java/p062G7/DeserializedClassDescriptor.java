package p062G7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p017B7.MemberScope2;
import p017B7.MemberScope3;
import p017B7.MemberScopeImpl;
import p017B7.ResolutionScope;
import p017B7.StaticScopeForKotlinEnum;
import p026C7.ContextClassReceiver;
import p044E7.ErrorReporter;
import p044E7.MemberDeserializer;
import p044E7.NameResolverUtil;
import p044E7.ProtoContainer;
import p044E7.ProtoEnumFlags;
import p044E7.ProtoEnumFlagsUtils;
import p044E7.TypeDeserializer2;
import p044E7.ValueClassUtil;
import p044E7.context;
import p044E7.context2;
import p070H6._Ranges;
import p071H7.storage4;
import p071H7.storage5;
import p071H7.storage6;
import p079I6.KDeclarationContainer;
import p080I7.AbstractClassTypeConstructor;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.TypeConstructor;
import p089J7.KotlinTypeRefiner;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassConstructorDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassKind;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DescriptorVisibility2;
import p160R6.InlineClassRepresentation;
import p160R6.Modality;
import p160R6.NotFoundClasses;
import p160R6.PropertyDescriptor2;
import p160R6.ReceiverParameterDescriptor;
import p160R6.ScopesHolderForClass;
import p160R6.SimpleFunctionDescriptor;
import p160R6.SourceElement;
import p160R6.SupertypeLoopChecker;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueClassRepresentation;
import p160R6.ValueParameterDescriptor;
import p160R6.descriptorUtil2;
import p160R6.typeParameterUtils3;
import p169S6.AnnotationDescriptor;
import p169S6.Annotations3;
import p187U6.AbstractClassDescriptor;
import p187U6.ClassConstructorDescriptorImpl;
import p187U6.EnumEntrySyntheticClassDescriptor;
import p187U6.FunctionDescriptorImpl;
import p187U6.ReceiverParameterDescriptorImpl;
import p223Y6.utils4;
import p232Z6.LookupLocation2;
import p232Z6.LookupLocation3;
import p367l7.C6529c;
import p367l7.C6530d;
import p367l7.C6533g;
import p367l7.C6535i;
import p367l7.C6540n;
import p367l7.C6543q;
import p367l7.C6544r;
import p367l7.C6545s;
import p367l7.C6546t;
import p367l7.C6549w;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.MapsJVM;
import p386n6.MutableCollections;
import p386n6._Collections;
import p386n6._Sets;
import p387n7.BinaryVersion;
import p387n7.Flags2;
import p387n7.NameResolver;
import p387n7.TypeTable;
import p387n7.VersionRequirement;
import p387n7.protoTypeTableUtil;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.Name2;
import p457u7.DescriptorFactory;
import p457u7.OverridingStrategy;
import p457u7.OverridingUtil;
import p457u7.SealedClassInheritorsProvider;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReference;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: G7.d, reason: use source file name */
/* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DeserializedClassDescriptor extends AbstractClassDescriptor implements DeclarationDescriptor {

    /* JADX INFO: renamed from: A */
    public final storage5<Collection<ClassConstructorDescriptor>> f1514A;

    /* JADX INFO: renamed from: B */
    public final storage6<ClassDescriptor> f1515B;

    /* JADX INFO: renamed from: C */
    public final storage5<Collection<ClassDescriptor>> f1516C;

    /* JADX INFO: renamed from: D */
    public final storage6<ValueClassRepresentation<KotlinType4>> f1517D;

    /* JADX INFO: renamed from: E */
    public final ProtoContainer.a f1518E;

    /* JADX INFO: renamed from: F */
    public final Annotations3 f1519F;

    /* JADX INFO: renamed from: m */
    public final C6529c f1520m;

    /* JADX INFO: renamed from: n */
    public final BinaryVersion f1521n;

    /* JADX INFO: renamed from: o */
    public final SourceElement f1522o;

    /* JADX INFO: renamed from: p */
    public final ClassId f1523p;

    /* JADX INFO: renamed from: q */
    public final Modality f1524q;

    /* JADX INFO: renamed from: r */
    public final DescriptorVisibility2 f1525r;

    /* JADX INFO: renamed from: s */
    public final ClassKind f1526s;

    /* JADX INFO: renamed from: t */
    public final context2 f1527t;

    /* JADX INFO: renamed from: u */
    public final MemberScopeImpl f1528u;

    /* JADX INFO: renamed from: v */
    public final b f1529v;

    /* JADX INFO: renamed from: w */
    public final ScopesHolderForClass<a> f1530w;

    /* JADX INFO: renamed from: x */
    public final c f1531x;

    /* JADX INFO: renamed from: y */
    public final DeclarationDescriptor f1532y;

    /* JADX INFO: renamed from: z */
    public final storage6<ClassConstructorDescriptor> f1533z;

    /* JADX INFO: renamed from: G7.d$a */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public final class a extends DeserializedMemberScope {

        /* JADX INFO: renamed from: g */
        public final KotlinTypeRefiner f1534g;

        /* JADX INFO: renamed from: h */
        public final storage5<Collection<DeclarationDescriptor>> f1535h;

        /* JADX INFO: renamed from: i */
        public final storage5<Collection<KotlinType2>> f1536i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ DeserializedClassDescriptor f1537j;

        /* JADX INFO: renamed from: G7.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
        public static final class C7676a extends Lambda implements InterfaceC0107a<List<? extends Name2>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<Name2> f1538e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7676a(List<Name2> list) {
                super(0);
                this.f1538e = list;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends Name2> invoke() {
                return this.f1538e;
            }
        }

        /* JADX INFO: renamed from: G7.d$a$b */
        /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
        public static final class b extends Lambda implements InterfaceC0107a<Collection<? extends DeclarationDescriptor>> {
            public b() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Collection<DeclarationDescriptor> invoke() {
                return a.this.m1859j(MemberScope2.f307o, MemberScope3.f332a.m430a(), LookupLocation3.WHEN_GET_ALL_DESCRIPTORS);
            }
        }

        /* JADX INFO: renamed from: G7.d$a$c */
        /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
        public static final class c extends OverridingStrategy {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ List<D> f1540a;

            public c(List<D> list) {
                this.f1540a = list;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // p457u7.OverridingStrategy2
            /* JADX INFO: renamed from: a */
            public void mo426a(CallableMemberDescriptor fakeOverride) {
                Intrinsics.m19859f(fakeOverride, "fakeOverride");
                OverridingUtil.m25355K(fakeOverride, null);
                this.f1540a.add((D) fakeOverride);
            }

            @Override // p457u7.OverridingStrategy
            /* JADX INFO: renamed from: e */
            public void mo427e(CallableMemberDescriptor fromSuper, CallableMemberDescriptor fromCurrent) {
                Intrinsics.m19859f(fromSuper, "fromSuper");
                Intrinsics.m19859f(fromCurrent, "fromCurrent");
                if (fromCurrent instanceof FunctionDescriptorImpl) {
                    ((FunctionDescriptorImpl) fromCurrent).m6758R0(descriptorUtil2.f5139a, fromSuper);
                }
            }
        }

        /* JADX INFO: renamed from: G7.d$a$d */
        /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
        public static final class d extends Lambda implements InterfaceC0107a<Collection<? extends KotlinType2>> {
            public d() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Collection<KotlinType2> invoke() {
                return a.this.f1534g.mo3055g(a.this.m1823B());
            }
        }

        public a(DeserializedClassDescriptor deserializedClassDescriptor, KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f1537j = deserializedClassDescriptor;
            context2 context2VarM1801W0 = deserializedClassDescriptor.m1801W0();
            List<C6535i> listM20233I0 = deserializedClassDescriptor.m1802X0().m20233I0();
            Intrinsics.m19858e(listM20233I0, "getFunctionList(...)");
            List<C6540n> listM20247W0 = deserializedClassDescriptor.m1802X0().m20247W0();
            Intrinsics.m19858e(listM20247W0, "getPropertyList(...)");
            List<C6544r> listM20256e1 = deserializedClassDescriptor.m1802X0().m20256e1();
            Intrinsics.m19858e(listM20256e1, "getTypeAliasList(...)");
            List<Integer> listM20244T0 = deserializedClassDescriptor.m1802X0().m20244T0();
            Intrinsics.m19858e(listM20244T0, "getNestedClassNameList(...)");
            NameResolver nameResolverM1317g = deserializedClassDescriptor.m1801W0().m1317g();
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM20244T0, 10));
            Iterator<T> it = listM20244T0.iterator();
            while (it.hasNext()) {
                arrayList.add(NameResolverUtil.m1357b(nameResolverM1317g, ((Number) it.next()).intValue()));
            }
            super(context2VarM1801W0, listM20233I0, listM20247W0, listM20256e1, new C7676a(arrayList));
            this.f1534g = kotlinTypeRefiner;
            this.f1535h = m1862p().m1318h().mo2302a(new b());
            this.f1536i = m1862p().m1318h().mo2302a(new d());
        }

        /* JADX INFO: renamed from: A */
        public final <D extends CallableMemberDescriptor> void m1822A(Name2 name2, Collection<? extends D> collection, List<D> list) {
            m1862p().m1313c().m1295n().mo3075a().m25385v(name2, collection, new ArrayList(list), m1823B(), new c(list));
        }

        /* JADX INFO: renamed from: B */
        public final DeserializedClassDescriptor m1823B() {
            return this.f1537j;
        }

        /* JADX INFO: renamed from: C */
        public void m1824C(Name2 name, LookupLocation2 location) {
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(location, "location");
            utils4.m8298a(m1862p().m1313c().m1297p(), location, m1823B(), name);
        }

        @Override // p062G7.DeserializedMemberScope, p017B7.MemberScopeImpl, p017B7.MemberScope3
        /* JADX INFO: renamed from: a */
        public Collection<SimpleFunctionDescriptor> mo382a(Name2 name, LookupLocation2 location) {
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(location, "location");
            m1824C(name, location);
            return super.mo382a(name, location);
        }

        @Override // p062G7.DeserializedMemberScope, p017B7.MemberScopeImpl, p017B7.MemberScope3
        /* JADX INFO: renamed from: c */
        public Collection<PropertyDescriptor2> mo384c(Name2 name, LookupLocation2 location) {
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(location, "location");
            m1824C(name, location);
            return super.mo384c(name, location);
        }

        @Override // p062G7.DeserializedMemberScope, p017B7.MemberScopeImpl, p017B7.ResolutionScope
        /* JADX INFO: renamed from: e */
        public ClassifierDescriptor mo386e(Name2 name, LookupLocation2 location) {
            ClassDescriptor classDescriptorM1846f;
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(location, "location");
            m1824C(name, location);
            c cVar = m1823B().f1531x;
            return (cVar == null || (classDescriptorM1846f = cVar.m1846f(name)) == null) ? super.mo386e(name, location) : classDescriptorM1846f;
        }

        @Override // p017B7.MemberScopeImpl, p017B7.ResolutionScope
        /* JADX INFO: renamed from: g */
        public Collection<DeclarationDescriptor> mo388g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
            Intrinsics.m19859f(kindFilter, "kindFilter");
            Intrinsics.m19859f(nameFilter, "nameFilter");
            return this.f1535h.invoke();
        }

        @Override // p062G7.DeserializedMemberScope
        /* JADX INFO: renamed from: i */
        public void mo1825i(Collection<DeclarationDescriptor> result, Function1<? super Name2, Boolean> nameFilter) {
            Intrinsics.m19859f(result, "result");
            Intrinsics.m19859f(nameFilter, "nameFilter");
            c cVar = m1823B().f1531x;
            Collection<ClassDescriptor> collectionM1844d = cVar != null ? cVar.m1844d() : null;
            if (collectionM1844d == null) {
                collectionM1844d = Collections5.m22325m();
            }
            result.addAll(collectionM1844d);
        }

        @Override // p062G7.DeserializedMemberScope
        /* JADX INFO: renamed from: k */
        public void mo1826k(Name2 name, List<SimpleFunctionDescriptor> functions) {
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(functions, "functions");
            ArrayList arrayList = new ArrayList();
            Iterator<KotlinType2> it = this.f1536i.invoke().iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().mo2491o().mo382a(name, LookupLocation3.FOR_ALREADY_TRACKED));
            }
            functions.addAll(m1862p().m1313c().m1284c().mo5587d(name, this.f1537j));
            m1822A(name, arrayList, functions);
        }

        @Override // p062G7.DeserializedMemberScope
        /* JADX INFO: renamed from: l */
        public void mo1827l(Name2 name, List<PropertyDescriptor2> descriptors) {
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(descriptors, "descriptors");
            ArrayList arrayList = new ArrayList();
            Iterator<KotlinType2> it = this.f1536i.invoke().iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().mo2491o().mo384c(name, LookupLocation3.FOR_ALREADY_TRACKED));
            }
            m1822A(name, arrayList, descriptors);
        }

        @Override // p062G7.DeserializedMemberScope
        /* JADX INFO: renamed from: m */
        public ClassId mo1828m(Name2 name) {
            Intrinsics.m19859f(name, "name");
            ClassId classIdM23553d = this.f1537j.f1523p.m23553d(name);
            Intrinsics.m19858e(classIdM23553d, "createNestedClassId(...)");
            return classIdM23553d;
        }

        @Override // p062G7.DeserializedMemberScope
        /* JADX INFO: renamed from: s */
        public Set<Name2> mo1829s() {
            List<KotlinType2> listMo2520o = m1823B().f1529v.mo2520o();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listMo2520o.iterator();
            while (it.hasNext()) {
                Set<Name2> setMo387f = ((KotlinType2) it.next()).mo2491o().mo387f();
                if (setMo387f == null) {
                    return null;
                }
                MutableCollections.m22341C(linkedHashSet, setMo387f);
            }
            return linkedHashSet;
        }

        @Override // p062G7.DeserializedMemberScope
        /* JADX INFO: renamed from: t */
        public Set<Name2> mo1830t() {
            List<KotlinType2> listMo2520o = m1823B().f1529v.mo2520o();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listMo2520o.iterator();
            while (it.hasNext()) {
                MutableCollections.m22341C(linkedHashSet, ((KotlinType2) it.next()).mo2491o().mo383b());
            }
            linkedHashSet.addAll(m1862p().m1313c().m1284c().mo5588e(this.f1537j));
            return linkedHashSet;
        }

        @Override // p062G7.DeserializedMemberScope
        /* JADX INFO: renamed from: u */
        public Set<Name2> mo1831u() {
            List<KotlinType2> listMo2520o = m1823B().f1529v.mo2520o();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listMo2520o.iterator();
            while (it.hasNext()) {
                MutableCollections.m22341C(linkedHashSet, ((KotlinType2) it.next()).mo2491o().mo385d());
            }
            return linkedHashSet;
        }

        @Override // p062G7.DeserializedMemberScope
        /* JADX INFO: renamed from: x */
        public boolean mo1832x(SimpleFunctionDescriptor function) {
            Intrinsics.m19859f(function, "function");
            return m1862p().m1313c().m1301t().mo5586c(this.f1537j, function);
        }
    }

    /* JADX INFO: renamed from: G7.d$b */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public final class b extends AbstractClassTypeConstructor {

        /* JADX INFO: renamed from: d */
        public final storage5<List<TypeParameterDescriptor>> f1542d;

        /* JADX INFO: renamed from: G7.d$b$a */
        /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
        public static final class a extends Lambda implements InterfaceC0107a<List<? extends TypeParameterDescriptor>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DeserializedClassDescriptor f1544e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DeserializedClassDescriptor deserializedClassDescriptor) {
                super(0);
                this.f1544e = deserializedClassDescriptor;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends TypeParameterDescriptor> invoke() {
                return typeParameterUtils3.m5804d(this.f1544e);
            }
        }

        public b() {
            super(DeserializedClassDescriptor.this.m1801W0().m1318h());
            this.f1542d = DeserializedClassDescriptor.this.m1801W0().m1318h().mo2302a(new a(DeserializedClassDescriptor.this));
        }

        @Override // p080I7.TypeConstructor
        public List<TypeParameterDescriptor> getParameters() {
            return this.f1542d.invoke();
        }

        @Override // p080I7.AbstractTypeConstructor
        /* JADX INFO: renamed from: h */
        public Collection<KotlinType2> mo1835h() {
            String strM23597e;
            FqName fqNameM23551b;
            List<C6543q> listM22402o = protoTypeTableUtil.m22402o(DeserializedClassDescriptor.this.m1802X0(), DeserializedClassDescriptor.this.m1801W0().m1320j());
            DeserializedClassDescriptor deserializedClassDescriptor = DeserializedClassDescriptor.this;
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM22402o, 10));
            Iterator<T> it = listM22402o.iterator();
            while (it.hasNext()) {
                arrayList.add(deserializedClassDescriptor.m1801W0().m1319i().m1225q((C6543q) it.next()));
            }
            List listM21882H0 = _Collections.m21882H0(arrayList, DeserializedClassDescriptor.this.m1801W0().m1313c().m1284c().mo5585b(DeserializedClassDescriptor.this));
            ArrayList<NotFoundClasses.b> arrayList2 = new ArrayList();
            Iterator it2 = listM21882H0.iterator();
            while (it2.hasNext()) {
                ClassifierDescriptor classifierDescriptorMo1839w = ((KotlinType2) it2.next()).mo2485J0().mo1839w();
                NotFoundClasses.b bVar = classifierDescriptorMo1839w instanceof NotFoundClasses.b ? (NotFoundClasses.b) classifierDescriptorMo1839w : null;
                if (bVar != null) {
                    arrayList2.add(bVar);
                }
            }
            if (!arrayList2.isEmpty()) {
                ErrorReporter errorReporterM1291j = DeserializedClassDescriptor.this.m1801W0().m1313c().m1291j();
                DeserializedClassDescriptor deserializedClassDescriptor2 = DeserializedClassDescriptor.this;
                ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(arrayList2, 10));
                for (NotFoundClasses.b bVar2 : arrayList2) {
                    ClassId classIdM26263k = DescriptorUtils2.m26263k(bVar2);
                    if (classIdM26263k == null || (fqNameM23551b = classIdM26263k.m23551b()) == null || (strM23597e = fqNameM23551b.m23562b()) == null) {
                        strM23597e = bVar2.getName().m23597e();
                    }
                    arrayList3.add(strM23597e);
                }
                errorReporterM1291j.mo1331a(deserializedClassDescriptor2, arrayList3);
            }
            return _Collections.m21902Z0(listM21882H0);
        }

        @Override // p080I7.AbstractTypeConstructor
        /* JADX INFO: renamed from: l */
        public SupertypeLoopChecker mo1836l() {
            return SupertypeLoopChecker.a.f5102a;
        }

        @Override // p080I7.TypeConstructor
        /* JADX INFO: renamed from: r */
        public boolean mo1838r() {
            return true;
        }

        public String toString() {
            String string = DeserializedClassDescriptor.this.getName().toString();
            Intrinsics.m19858e(string, "toString(...)");
            return string;
        }

        @Override // p080I7.AbstractClassTypeConstructor
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DeserializedClassDescriptor mo1839w() {
            return DeserializedClassDescriptor.this;
        }
    }

    /* JADX INFO: renamed from: G7.d$c */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public final class c {

        /* JADX INFO: renamed from: a */
        public final Map<Name2, C6533g> f1545a;

        /* JADX INFO: renamed from: b */
        public final storage4<Name2, ClassDescriptor> f1546b;

        /* JADX INFO: renamed from: c */
        public final storage5<Set<Name2>> f1547c;

        /* JADX INFO: renamed from: G7.d$c$a */
        /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
        public static final class a extends Lambda implements Function1<Name2, ClassDescriptor> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DeserializedClassDescriptor f1550i;

            /* JADX INFO: renamed from: G7.d$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
            public static final class C7677a extends Lambda implements InterfaceC0107a<List<? extends AnnotationDescriptor>> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DeserializedClassDescriptor f1551e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C6533g f1552i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7677a(DeserializedClassDescriptor deserializedClassDescriptor, C6533g c6533g) {
                    super(0);
                    this.f1551e = deserializedClassDescriptor;
                    this.f1552i = c6533g;
                }

                @Override // p016B6.InterfaceC0107a
                public final List<? extends AnnotationDescriptor> invoke() {
                    return _Collections.m21902Z0(this.f1551e.m1801W0().m1313c().m1285d().mo1251e(this.f1551e.m1807b1(), this.f1552i));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DeserializedClassDescriptor deserializedClassDescriptor) {
                super(1);
                this.f1550i = deserializedClassDescriptor;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ClassDescriptor invoke(Name2 name) {
                Intrinsics.m19859f(name, "name");
                C6533g c6533g = (C6533g) c.this.f1545a.get(name);
                if (c6533g == null) {
                    return null;
                }
                DeserializedClassDescriptor deserializedClassDescriptor = this.f1550i;
                return EnumEntrySyntheticClassDescriptor.m6734I0(deserializedClassDescriptor.m1801W0().m1318h(), deserializedClassDescriptor, name, c.this.f1547c, new DeserializedAnnotations(deserializedClassDescriptor.m1801W0().m1318h(), new C7677a(deserializedClassDescriptor, c6533g)), SourceElement.f5097a);
            }
        }

        /* JADX INFO: renamed from: G7.d$c$b */
        /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
        public static final class b extends Lambda implements InterfaceC0107a<Set<? extends Name2>> {
            public b() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Set<Name2> invoke() {
                return c.this.m1845e();
            }
        }

        public c() {
            List<C6533g> listM20228D0 = DeserializedClassDescriptor.this.m1802X0().m20228D0();
            Intrinsics.m19858e(listM20228D0, "getEnumEntryList(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(listM20228D0, 10)), 16));
            for (Object obj : listM20228D0) {
                linkedHashMap.put(NameResolverUtil.m1357b(DeserializedClassDescriptor.this.m1801W0().m1317g(), ((C6533g) obj).m20413F()), obj);
            }
            this.f1545a = linkedHashMap;
            this.f1546b = DeserializedClassDescriptor.this.m1801W0().m1318h().mo2310i(new a(DeserializedClassDescriptor.this));
            this.f1547c = DeserializedClassDescriptor.this.m1801W0().m1318h().mo2302a(new b());
        }

        /* JADX INFO: renamed from: d */
        public final Collection<ClassDescriptor> m1844d() {
            Set<Name2> setKeySet = this.f1545a.keySet();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                ClassDescriptor classDescriptorM1846f = m1846f((Name2) it.next());
                if (classDescriptorM1846f != null) {
                    arrayList.add(classDescriptorM1846f);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: e */
        public final Set<Name2> m1845e() {
            HashSet hashSet = new HashSet();
            Iterator<KotlinType2> it = DeserializedClassDescriptor.this.mo1811h().mo2520o().iterator();
            while (it.hasNext()) {
                for (DeclarationDescriptor declarationDescriptor : ResolutionScope.a.m433a(it.next().mo2491o(), null, null, 3, null)) {
                    if ((declarationDescriptor instanceof SimpleFunctionDescriptor) || (declarationDescriptor instanceof PropertyDescriptor2)) {
                        hashSet.add(declarationDescriptor.getName());
                    }
                }
            }
            List<C6535i> listM20233I0 = DeserializedClassDescriptor.this.m1802X0().m20233I0();
            Intrinsics.m19858e(listM20233I0, "getFunctionList(...)");
            DeserializedClassDescriptor deserializedClassDescriptor = DeserializedClassDescriptor.this;
            Iterator<T> it2 = listM20233I0.iterator();
            while (it2.hasNext()) {
                hashSet.add(NameResolverUtil.m1357b(deserializedClassDescriptor.m1801W0().m1317g(), ((C6535i) it2.next()).m20511e0()));
            }
            List<C6540n> listM20247W0 = DeserializedClassDescriptor.this.m1802X0().m20247W0();
            Intrinsics.m19858e(listM20247W0, "getPropertyList(...)");
            DeserializedClassDescriptor deserializedClassDescriptor2 = DeserializedClassDescriptor.this;
            Iterator<T> it3 = listM20247W0.iterator();
            while (it3.hasNext()) {
                hashSet.add(NameResolverUtil.m1357b(deserializedClassDescriptor2.m1801W0().m1317g(), ((C6540n) it3.next()).m20673d0()));
            }
            return _Sets.m22037l(hashSet, hashSet);
        }

        /* JADX INFO: renamed from: f */
        public final ClassDescriptor m1846f(Name2 name) {
            Intrinsics.m19859f(name, "name");
            return this.f1546b.invoke(name);
        }
    }

    /* JADX INFO: renamed from: G7.d$d */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public static final class d extends Lambda implements InterfaceC0107a<List<? extends AnnotationDescriptor>> {
        public d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends AnnotationDescriptor> invoke() {
            return _Collections.m21902Z0(DeserializedClassDescriptor.this.m1801W0().m1313c().m1285d().mo1249c(DeserializedClassDescriptor.this.m1807b1()));
        }
    }

    /* JADX INFO: renamed from: G7.d$e */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public static final class e extends Lambda implements InterfaceC0107a<ClassDescriptor> {
        public e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ClassDescriptor invoke() {
            return DeserializedClassDescriptor.this.m1794Q0();
        }
    }

    /* JADX INFO: renamed from: G7.d$f */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public /* synthetic */ class f extends FunctionReference implements Function1<C6543q, KotlinType4> {
        public f(Object obj) {
            super(1, obj);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "simpleType";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(Intrinsics.a.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "computeValueClassRepresentation$simpleType(Lorg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer;Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;)Lorg/jetbrains/kotlin/types/SimpleType;";
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke(C6543q p9) {
            Intrinsics.m19859f(p9, "p0");
            return TypeDeserializer2.m1212n((TypeDeserializer2) this.receiver, p9, false, 2, null);
        }
    }

    /* JADX INFO: renamed from: G7.d$g */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public /* synthetic */ class g extends FunctionReference implements Function1<Name2, KotlinType4> {
        public g(Object obj) {
            super(1, obj);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "getValueClassPropertyType";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(DeserializedClassDescriptor.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;";
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke(Name2 p9) {
            Intrinsics.m19859f(p9, "p0");
            return ((DeserializedClassDescriptor) this.receiver).m1808c1(p9);
        }
    }

    /* JADX INFO: renamed from: G7.d$h */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public static final class h extends Lambda implements InterfaceC0107a<Collection<? extends ClassConstructorDescriptor>> {
        public h() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<ClassConstructorDescriptor> invoke() {
            return DeserializedClassDescriptor.this.m1796R0();
        }
    }

    /* JADX INFO: renamed from: G7.d$i */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public /* synthetic */ class i extends FunctionReference implements Function1<KotlinTypeRefiner, a> {
        public i(Object obj) {
            super(1, obj);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "<init>";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(a.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V";
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final a invoke(KotlinTypeRefiner p9) {
            Intrinsics.m19859f(p9, "p0");
            return new a((DeserializedClassDescriptor) this.receiver, p9);
        }
    }

    /* JADX INFO: renamed from: G7.d$j */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public static final class j extends Lambda implements InterfaceC0107a<ClassConstructorDescriptor> {
        public j() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ClassConstructorDescriptor invoke() {
            return DeserializedClassDescriptor.this.m1797S0();
        }
    }

    /* JADX INFO: renamed from: G7.d$k */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public static final class k extends Lambda implements InterfaceC0107a<Collection<? extends ClassDescriptor>> {
        public k() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<ClassDescriptor> invoke() {
            return DeserializedClassDescriptor.this.m1799U0();
        }
    }

    /* JADX INFO: renamed from: G7.d$l */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    public static final class l extends Lambda implements InterfaceC0107a<ValueClassRepresentation<KotlinType4>> {
        public l() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ValueClassRepresentation<KotlinType4> invoke() {
            return DeserializedClassDescriptor.this.m1800V0();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedClassDescriptor(context2 outerContext, C6529c classProto, NameResolver nameResolver, BinaryVersion metadataVersion, SourceElement sourceElement) {
        MemberScopeImpl staticScopeForKotlinEnum;
        super(outerContext.m1318h(), NameResolverUtil.m1356a(nameResolver, classProto.m20230F0()).m23557j());
        Intrinsics.m19859f(outerContext, "outerContext");
        Intrinsics.m19859f(classProto, "classProto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(metadataVersion, "metadataVersion");
        Intrinsics.m19859f(sourceElement, "sourceElement");
        this.f1520m = classProto;
        this.f1521n = metadataVersion;
        this.f1522o = sourceElement;
        this.f1523p = NameResolverUtil.m1356a(nameResolver, classProto.m20230F0());
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f1003a;
        this.f1524q = protoEnumFlags.m1203b(Flags2.f18856e.mo22372d(classProto.m20229E0()));
        this.f1525r = ProtoEnumFlagsUtils.m1206a(protoEnumFlags, Flags2.f18855d.mo22372d(classProto.m20229E0()));
        ClassKind classKindM1202a = protoEnumFlags.m1202a(Flags2.f18857f.mo22372d(classProto.m20229E0()));
        this.f1526s = classKindM1202a;
        List<C6545s> listM20259h1 = classProto.m20259h1();
        Intrinsics.m19858e(listM20259h1, "getTypeParameterList(...)");
        C6546t c6546tM20260i1 = classProto.m20260i1();
        Intrinsics.m19858e(c6546tM20260i1, "getTypeTable(...)");
        TypeTable typeTable = new TypeTable(c6546tM20260i1);
        VersionRequirement.a aVar = VersionRequirement.f18885b;
        C6549w c6549wM20262k1 = classProto.m20262k1();
        Intrinsics.m19858e(c6549wM20262k1, "getVersionRequirementTable(...)");
        context2 context2VarM1312a = outerContext.m1312a(this, listM20259h1, nameResolver, typeTable, aVar.m22410a(c6549wM20262k1), metadataVersion);
        this.f1527t = context2VarM1312a;
        ClassKind classKind = ClassKind.ENUM_CLASS;
        if (classKindM1202a == classKind) {
            Boolean boolMo22372d = Flags2.f18864m.mo22372d(classProto.m20229E0());
            Intrinsics.m19858e(boolMo22372d, "get(...)");
            staticScopeForKotlinEnum = new StaticScopeForKotlinEnum(context2VarM1312a.m1318h(), this, boolMo22372d.booleanValue() || Intrinsics.m19854a(context2VarM1312a.m1313c().m1290i().mo1330a(), Boolean.TRUE));
        } else {
            staticScopeForKotlinEnum = MemberScope3.b.f336b;
        }
        this.f1528u = staticScopeForKotlinEnum;
        this.f1529v = new b();
        this.f1530w = ScopesHolderForClass.f5088e.m5786a(this, context2VarM1312a.m1318h(), context2VarM1312a.m1313c().m1295n().mo3076d(), new i(this));
        this.f1531x = classKindM1202a == classKind ? new c() : null;
        DeclarationDescriptor declarationDescriptorM1315e = outerContext.m1315e();
        this.f1532y = declarationDescriptorM1315e;
        this.f1533z = context2VarM1312a.m1318h().mo2305d(new j());
        this.f1514A = context2VarM1312a.m1318h().mo2302a(new h());
        this.f1515B = context2VarM1312a.m1318h().mo2305d(new e());
        this.f1516C = context2VarM1312a.m1318h().mo2302a(new k());
        this.f1517D = context2VarM1312a.m1318h().mo2305d(new l());
        NameResolver nameResolverM1317g = context2VarM1312a.m1317g();
        TypeTable typeTableM1320j = context2VarM1312a.m1320j();
        DeserializedClassDescriptor deserializedClassDescriptor = declarationDescriptorM1315e instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) declarationDescriptorM1315e : null;
        this.f1518E = new ProtoContainer.a(classProto, nameResolverM1317g, typeTableM1320j, sourceElement, deserializedClassDescriptor != null ? deserializedClassDescriptor.f1518E : null);
        this.f1519F = !Flags2.f18854c.mo22372d(classProto.m20229E0()).booleanValue() ? Annotations3.f5341b.m6144b() : new DeserializedAnnotations2(context2VarM1312a.m1318h(), new d());
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: C0 */
    public boolean mo1786C0() {
        return false;
    }

    @Override // p187U6.AbstractClassDescriptor, p160R6.ClassDescriptor
    /* JADX INFO: renamed from: D0 */
    public List<ReceiverParameterDescriptor> mo1787D0() {
        List<C6543q> listM22389b = protoTypeTableUtil.m22389b(this.f1520m, this.f1527t.m1320j());
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM22389b, 10));
        Iterator<T> it = listM22389b.iterator();
        while (it.hasNext()) {
            arrayList.add(new ReceiverParameterDescriptorImpl(mo5798F0(), new ContextClassReceiver(this, this.f1527t.m1319i().m1225q((C6543q) it.next()), null, null), Annotations3.f5341b.m6144b()));
        }
        return arrayList;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: E0 */
    public boolean mo1788E0() {
        Boolean boolMo22372d = Flags2.f18859h.mo22372d(this.f1520m.m20229E0());
        Intrinsics.m19858e(boolMo22372d, "get(...)");
        return boolMo22372d.booleanValue();
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: G */
    public boolean mo1789G() {
        Boolean boolMo22372d = Flags2.f18862k.mo22372d(this.f1520m.m20229E0());
        Intrinsics.m19858e(boolMo22372d, "get(...)");
        return boolMo22372d.booleanValue() && this.f1521n.m22365c(1, 4, 2);
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: I */
    public boolean mo1790I() {
        Boolean boolMo22372d = Flags2.f18861j.mo22372d(this.f1520m.m20229E0());
        Intrinsics.m19858e(boolMo22372d, "get(...)");
        return boolMo22372d.booleanValue();
    }

    @Override // p160R6.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: J */
    public boolean mo1791J() {
        Boolean boolMo22372d = Flags2.f18858g.mo22372d(this.f1520m.m20229E0());
        Intrinsics.m19858e(boolMo22372d, "get(...)");
        return boolMo22372d.booleanValue();
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: O */
    public ClassConstructorDescriptor mo1792O() {
        return this.f1533z.invoke();
    }

    /* JADX INFO: renamed from: Q0 */
    public final ClassDescriptor m1794Q0() {
        if (!this.f1520m.m20263l1()) {
            return null;
        }
        ClassifierDescriptor classifierDescriptorMo386e = m1803Y0().mo386e(NameResolverUtil.m1357b(this.f1527t.m1317g(), this.f1520m.m20269r0()), LookupLocation3.FROM_DESERIALIZATION);
        if (classifierDescriptorMo386e instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo386e;
        }
        return null;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: R */
    public ClassDescriptor mo1795R() {
        return this.f1515B.invoke();
    }

    /* JADX INFO: renamed from: R0 */
    public final Collection<ClassConstructorDescriptor> m1796R0() {
        return _Collections.m21882H0(_Collections.m21882H0(m1798T0(), Collections5.m22329q(mo1792O())), this.f1527t.m1313c().m1284c().mo5584a(this));
    }

    /* JADX INFO: renamed from: S0 */
    public final ClassConstructorDescriptor m1797S0() {
        Object next;
        if (this.f1526s.isSingleton()) {
            ClassConstructorDescriptorImpl classConstructorDescriptorImplM25286l = DescriptorFactory.m25286l(this, SourceElement.f5097a);
            classConstructorDescriptorImplM25286l.m6769d1(mo1936r());
            return classConstructorDescriptorImplM25286l;
        }
        List<C6530d> listM20274u0 = this.f1520m.m20274u0();
        Intrinsics.m19858e(listM20274u0, "getConstructorList(...)");
        Iterator<T> it = listM20274u0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(!Flags2.f18865n.mo22372d(((C6530d) next).m20328J()).booleanValue()));
        C6530d c6530d = (C6530d) next;
        if (c6530d != null) {
            return this.f1527t.m1316f().m1345i(c6530d, true);
        }
        return null;
    }

    /* JADX INFO: renamed from: T0 */
    public final List<ClassConstructorDescriptor> m1798T0() {
        List<C6530d> listM20274u0 = this.f1520m.m20274u0();
        Intrinsics.m19858e(listM20274u0, "getConstructorList(...)");
        ArrayList<C6530d> arrayList = new ArrayList();
        for (Object obj : listM20274u0) {
            Boolean boolMo22372d = Flags2.f18865n.mo22372d(((C6530d) obj).m20328J());
            Intrinsics.m19858e(boolMo22372d, "get(...)");
            if (boolMo22372d.booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(arrayList, 10));
        for (C6530d c6530d : arrayList) {
            MemberDeserializer memberDeserializerM1316f = this.f1527t.m1316f();
            Intrinsics.m19856c(c6530d);
            arrayList2.add(memberDeserializerM1316f.m1345i(c6530d, false));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: U0 */
    public final Collection<ClassDescriptor> m1799U0() {
        if (this.f1524q != Modality.SEALED) {
            return Collections5.m22325m();
        }
        List<Integer> listM20248X0 = this.f1520m.m20248X0();
        Intrinsics.m19856c(listM20248X0);
        if (!(!listM20248X0.isEmpty())) {
            return SealedClassInheritorsProvider.f21009a.m25258a(this, false);
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : listM20248X0) {
            context contextVarM1313c = this.f1527t.m1313c();
            NameResolver nameResolverM1317g = this.f1527t.m1317g();
            Intrinsics.m19856c(num);
            ClassDescriptor classDescriptorM1283b = contextVarM1313c.m1283b(NameResolverUtil.m1356a(nameResolverM1317g, num.intValue()));
            if (classDescriptorM1283b != null) {
                arrayList.add(classDescriptorM1283b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: V0 */
    public final ValueClassRepresentation<KotlinType4> m1800V0() {
        if (!isInline() && !mo1789G()) {
            return null;
        }
        ValueClassRepresentation<KotlinType4> valueClassRepresentationM1234a = ValueClassUtil.m1234a(this.f1520m, this.f1527t.m1317g(), this.f1527t.m1320j(), new f(this.f1527t.m1319i()), new g(this));
        if (valueClassRepresentationM1234a != null) {
            return valueClassRepresentationM1234a;
        }
        if (this.f1521n.m22365c(1, 5, 1)) {
            return null;
        }
        ClassConstructorDescriptor classConstructorDescriptorMo1792O = mo1792O();
        if (classConstructorDescriptorMo1792O == null) {
            throw new IllegalStateException(("Inline class has no primary constructor: " + this).toString());
        }
        List<ValueParameterDescriptor> listMo3437i = classConstructorDescriptorMo1792O.mo3437i();
        Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
        Name2 name = ((ValueParameterDescriptor) _Collections.m21923m0(listMo3437i)).getName();
        Intrinsics.m19858e(name, "getName(...)");
        KotlinType4 kotlinType4M1808c1 = m1808c1(name);
        if (kotlinType4M1808c1 != null) {
            return new InlineClassRepresentation(name, kotlinType4M1808c1);
        }
        throw new IllegalStateException(("Value class has no underlying property: " + this).toString());
    }

    /* JADX INFO: renamed from: W0 */
    public final context2 m1801W0() {
        return this.f1527t;
    }

    /* JADX INFO: renamed from: X0 */
    public final C6529c m1802X0() {
        return this.f1520m;
    }

    /* JADX INFO: renamed from: Y0 */
    public final a m1803Y0() {
        return (a) this.f1530w.m5784c(this.f1527t.m1313c().m1295n().mo3076d());
    }

    /* JADX INFO: renamed from: Z0 */
    public final BinaryVersion m1804Z0() {
        return this.f1521n;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public MemberScopeImpl mo1793P() {
        return this.f1528u;
    }

    @Override // p160R6.ClassDescriptor, p160R6.DeclarationDescriptorNonRoot, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1806b() {
        return this.f1532y;
    }

    /* JADX INFO: renamed from: b1 */
    public final ProtoContainer.a m1807b1() {
        return this.f1518E;
    }

    /* JADX INFO: renamed from: c1 */
    public final KotlinType4 m1808c1(Name2 name2) {
        Iterator<T> it = m1803Y0().mo384c(name2, LookupLocation3.FROM_DESERIALIZATION).iterator();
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
            if (((PropertyDescriptor2) next).mo3436h0() == null) {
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
    public final boolean m1809d1(Name2 name) {
        Intrinsics.m19859f(name, "name");
        return m1803Y0().m1863q().contains(name);
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: g */
    public Collection<ClassConstructorDescriptor> mo1810g() {
        return this.f1514A.invoke();
    }

    @Override // p169S6.Annotations2
    public Annotations3 getAnnotations() {
        return this.f1519F;
    }

    @Override // p160R6.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        return this.f1522o;
    }

    @Override // p160R6.ClassDescriptor, p160R6.DeclarationDescriptorWithVisibility, p160R6.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        return this.f1525r;
    }

    @Override // p160R6.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public TypeConstructor mo1811h() {
        return this.f1529v;
    }

    @Override // p160R6.MemberDescriptor
    public boolean isExternal() {
        Boolean boolMo22372d = Flags2.f18860i.mo22372d(this.f1520m.m20229E0());
        Intrinsics.m19858e(boolMo22372d, "get(...)");
        return boolMo22372d.booleanValue();
    }

    @Override // p160R6.ClassDescriptor
    public boolean isInline() {
        Boolean boolMo22372d = Flags2.f18862k.mo22372d(this.f1520m.m20229E0());
        Intrinsics.m19858e(boolMo22372d, "get(...)");
        return boolMo22372d.booleanValue() && this.f1521n.m22367e(1, 4, 1);
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: j */
    public ClassKind mo1812j() {
        return this.f1526s;
    }

    @Override // p160R6.ClassDescriptor, p160R6.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1813k() {
        return this.f1524q;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: l */
    public Collection<ClassDescriptor> mo1814l() {
        return this.f1516C.invoke();
    }

    @Override // p187U6.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: n0 */
    public MemberScope3 mo1815n0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f1530w.m5784c(kotlinTypeRefiner);
    }

    @Override // p160R6.ClassDescriptor, p160R6.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: t */
    public List<TypeParameterDescriptor> mo1816t() {
        return this.f1527t.m1319i().m1220j();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("deserialized ");
        sb.append(mo1790I() ? "expect " : "");
        sb.append("class ");
        sb.append(getName());
        return sb.toString();
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: v */
    public boolean mo1817v() {
        return Flags2.f18857f.mo22372d(this.f1520m.m20229E0()) == C6529c.c.COMPANION_OBJECT;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: x0 */
    public ValueClassRepresentation<KotlinType4> mo1818x0() {
        return this.f1517D.invoke();
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: z */
    public boolean mo1819z() {
        Boolean boolMo22372d = Flags2.f18863l.mo22372d(this.f1520m.m20229E0());
        Intrinsics.m19858e(boolMo22372d, "get(...)");
        return boolMo22372d.booleanValue();
    }
}

package p062G7;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p017B7.MemberScope2;
import p017B7.MemberScopeImpl;
import p044E7.MemberDeserializer;
import p044E7.NameResolverUtil;
import p044E7.context2;
import p070H6._Ranges;
import p071H7.storage3;
import p071H7.storage4;
import p071H7.storage5;
import p071H7.storage6;
import p071H7.storage7;
import p079I6.KProperty4;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.SimpleFunctionDescriptor;
import p160R6.TypeAliasDescriptor;
import p170S7.collections;
import p188U7.C1583n;
import p188U7._Sequences;
import p232Z6.LookupLocation2;
import p367l7.C6535i;
import p367l7.C6540n;
import p367l7.C6544r;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.MapsJVM;
import p386n6.MutableCollections;
import p386n6.MutableCollectionsJVM;
import p386n6._Collections;
import p386n6._Sets;
import p417q7.ClassId;
import p417q7.Name2;
import p437s7.AbstractMessageLite2;
import p437s7.MessageLite2;
import p437s7.Parser9;
import p457u7.MemberComparator;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: G7.h, reason: use source file name */
/* JADX INFO: compiled from: DeserializedMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DeserializedMemberScope extends MemberScopeImpl {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ KProperty4<Object>[] f1560f = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(DeserializedMemberScope.class), "classNames", "getClassNames$deserialization()Ljava/util/Set;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(DeserializedMemberScope.class), "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;"))};

    /* JADX INFO: renamed from: b */
    public final context2 f1561b;

    /* JADX INFO: renamed from: c */
    public final a f1562c;

    /* JADX INFO: renamed from: d */
    public final storage5 f1563d;

    /* JADX INFO: renamed from: e */
    public final storage6 f1564e;

    /* JADX INFO: renamed from: G7.h$a */
    /* JADX INFO: compiled from: DeserializedMemberScope.kt */
    public interface a {
        /* JADX INFO: renamed from: a */
        Collection<SimpleFunctionDescriptor> mo1867a(Name2 name2, LookupLocation2 lookupLocation2);

        /* JADX INFO: renamed from: b */
        Set<Name2> mo1868b();

        /* JADX INFO: renamed from: c */
        Collection<PropertyDescriptor2> mo1869c(Name2 name2, LookupLocation2 lookupLocation2);

        /* JADX INFO: renamed from: d */
        Set<Name2> mo1870d();

        /* JADX INFO: renamed from: e */
        void mo1871e(Collection<DeclarationDescriptor> collection, MemberScope2 memberScope2, Function1<? super Name2, Boolean> function1, LookupLocation2 lookupLocation2);

        /* JADX INFO: renamed from: f */
        Set<Name2> mo1872f();

        /* JADX INFO: renamed from: g */
        TypeAliasDescriptor mo1873g(Name2 name2);
    }

    /* JADX INFO: renamed from: G7.h$b */
    /* JADX INFO: compiled from: DeserializedMemberScope.kt */
    public final class b implements a {

        /* JADX INFO: renamed from: o */
        public static final /* synthetic */ KProperty4<Object>[] f1565o = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(b.class), "declaredFunctions", "getDeclaredFunctions()Ljava/util/List;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(b.class), "declaredProperties", "getDeclaredProperties()Ljava/util/List;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(b.class), "allTypeAliases", "getAllTypeAliases()Ljava/util/List;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(b.class), "allFunctions", "getAllFunctions()Ljava/util/List;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(b.class), "allProperties", "getAllProperties()Ljava/util/List;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(b.class), "typeAliasesByName", "getTypeAliasesByName()Ljava/util/Map;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(b.class), "functionsByName", "getFunctionsByName()Ljava/util/Map;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(b.class), "propertiesByName", "getPropertiesByName()Ljava/util/Map;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(b.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(b.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};

        /* JADX INFO: renamed from: a */
        public final List<C6535i> f1566a;

        /* JADX INFO: renamed from: b */
        public final List<C6540n> f1567b;

        /* JADX INFO: renamed from: c */
        public final List<C6544r> f1568c;

        /* JADX INFO: renamed from: d */
        public final storage5 f1569d;

        /* JADX INFO: renamed from: e */
        public final storage5 f1570e;

        /* JADX INFO: renamed from: f */
        public final storage5 f1571f;

        /* JADX INFO: renamed from: g */
        public final storage5 f1572g;

        /* JADX INFO: renamed from: h */
        public final storage5 f1573h;

        /* JADX INFO: renamed from: i */
        public final storage5 f1574i;

        /* JADX INFO: renamed from: j */
        public final storage5 f1575j;

        /* JADX INFO: renamed from: k */
        public final storage5 f1576k;

        /* JADX INFO: renamed from: l */
        public final storage5 f1577l;

        /* JADX INFO: renamed from: m */
        public final storage5 f1578m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ DeserializedMemberScope f1579n;

        /* JADX INFO: renamed from: G7.h$b$a */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class a extends Lambda implements InterfaceC0107a<List<? extends SimpleFunctionDescriptor>> {
            public a() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends SimpleFunctionDescriptor> invoke() {
                return _Collections.m21882H0(b.this.m1889D(), b.this.m1894t());
            }
        }

        /* JADX INFO: renamed from: G7.h$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class C7678b extends Lambda implements InterfaceC0107a<List<? extends PropertyDescriptor2>> {
            public C7678b() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends PropertyDescriptor2> invoke() {
                return _Collections.m21882H0(b.this.m1890E(), b.this.m1895u());
            }
        }

        /* JADX INFO: renamed from: G7.h$b$c */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class c extends Lambda implements InterfaceC0107a<List<? extends TypeAliasDescriptor>> {
            public c() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends TypeAliasDescriptor> invoke() {
                return b.this.m1900z();
            }
        }

        /* JADX INFO: renamed from: G7.h$b$d */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class d extends Lambda implements InterfaceC0107a<List<? extends SimpleFunctionDescriptor>> {
            public d() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends SimpleFunctionDescriptor> invoke() {
                return b.this.m1896v();
            }
        }

        /* JADX INFO: renamed from: G7.h$b$e */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class e extends Lambda implements InterfaceC0107a<List<? extends PropertyDescriptor2>> {
            public e() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends PropertyDescriptor2> invoke() {
                return b.this.m1899y();
            }
        }

        /* JADX INFO: renamed from: G7.h$b$f */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class f extends Lambda implements InterfaceC0107a<Set<? extends Name2>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DeserializedMemberScope f1586i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(DeserializedMemberScope deserializedMemberScope) {
                super(0);
                this.f1586i = deserializedMemberScope;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Set<Name2> invoke() {
                b bVar = b.this;
                List list = bVar.f1566a;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                DeserializedMemberScope deserializedMemberScope = bVar.f1579n;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(NameResolverUtil.m1357b(deserializedMemberScope.m1862p().m1317g(), ((C6535i) ((MessageLite2) it.next())).m20511e0()));
                }
                return _Sets.m22037l(linkedHashSet, this.f1586i.mo1830t());
            }
        }

        /* JADX INFO: renamed from: G7.h$b$g */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class g extends Lambda implements InterfaceC0107a<Map<Name2, ? extends List<? extends SimpleFunctionDescriptor>>> {
            public g() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public final Map<Name2, ? extends List<? extends SimpleFunctionDescriptor>> invoke() {
                List listM1886A = b.this.m1886A();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : listM1886A) {
                    Name2 name = ((SimpleFunctionDescriptor) obj).getName();
                    Intrinsics.m19858e(name, "getName(...)");
                    Object arrayList = linkedHashMap.get(name);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(name, arrayList);
                    }
                    ((List) arrayList).add(obj);
                }
                return linkedHashMap;
            }
        }

        /* JADX INFO: renamed from: G7.h$b$h */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class h extends Lambda implements InterfaceC0107a<Map<Name2, ? extends List<? extends PropertyDescriptor2>>> {
            public h() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public final Map<Name2, ? extends List<? extends PropertyDescriptor2>> invoke() {
                List listM1887B = b.this.m1887B();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : listM1887B) {
                    Name2 name = ((PropertyDescriptor2) obj).getName();
                    Intrinsics.m19858e(name, "getName(...)");
                    Object arrayList = linkedHashMap.get(name);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(name, arrayList);
                    }
                    ((List) arrayList).add(obj);
                }
                return linkedHashMap;
            }
        }

        /* JADX INFO: renamed from: G7.h$b$i */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class i extends Lambda implements InterfaceC0107a<Map<Name2, ? extends TypeAliasDescriptor>> {
            public i() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public final Map<Name2, ? extends TypeAliasDescriptor> invoke() {
                List listM1888C = b.this.m1888C();
                LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(listM1888C, 10)), 16));
                for (Object obj : listM1888C) {
                    Name2 name = ((TypeAliasDescriptor) obj).getName();
                    Intrinsics.m19858e(name, "getName(...)");
                    linkedHashMap.put(name, obj);
                }
                return linkedHashMap;
            }
        }

        /* JADX INFO: renamed from: G7.h$b$j */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class j extends Lambda implements InterfaceC0107a<Set<? extends Name2>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DeserializedMemberScope f1591i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(DeserializedMemberScope deserializedMemberScope) {
                super(0);
                this.f1591i = deserializedMemberScope;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Set<Name2> invoke() {
                b bVar = b.this;
                List list = bVar.f1567b;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                DeserializedMemberScope deserializedMemberScope = bVar.f1579n;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(NameResolverUtil.m1357b(deserializedMemberScope.m1862p().m1317g(), ((C6540n) ((MessageLite2) it.next())).m20673d0()));
                }
                return _Sets.m22037l(linkedHashSet, this.f1591i.mo1831u());
            }
        }

        public b(DeserializedMemberScope deserializedMemberScope, List<C6535i> functionList, List<C6540n> propertyList, List<C6544r> typeAliasList) {
            Intrinsics.m19859f(functionList, "functionList");
            Intrinsics.m19859f(propertyList, "propertyList");
            Intrinsics.m19859f(typeAliasList, "typeAliasList");
            this.f1579n = deserializedMemberScope;
            this.f1566a = functionList;
            this.f1567b = propertyList;
            this.f1568c = deserializedMemberScope.m1862p().m1313c().m1288g().mo1310g() ? typeAliasList : Collections5.m22325m();
            this.f1569d = deserializedMemberScope.m1862p().m1318h().mo2302a(new d());
            this.f1570e = deserializedMemberScope.m1862p().m1318h().mo2302a(new e());
            this.f1571f = deserializedMemberScope.m1862p().m1318h().mo2302a(new c());
            this.f1572g = deserializedMemberScope.m1862p().m1318h().mo2302a(new a());
            this.f1573h = deserializedMemberScope.m1862p().m1318h().mo2302a(new C7678b());
            this.f1574i = deserializedMemberScope.m1862p().m1318h().mo2302a(new i());
            this.f1575j = deserializedMemberScope.m1862p().m1318h().mo2302a(new g());
            this.f1576k = deserializedMemberScope.m1862p().m1318h().mo2302a(new h());
            this.f1577l = deserializedMemberScope.m1862p().m1318h().mo2302a(new f(deserializedMemberScope));
            this.f1578m = deserializedMemberScope.m1862p().m1318h().mo2302a(new j(deserializedMemberScope));
        }

        /* JADX INFO: renamed from: A */
        public final List<SimpleFunctionDescriptor> m1886A() {
            return (List) storage7.m2346a(this.f1572g, this, f1565o[3]);
        }

        /* JADX INFO: renamed from: B */
        public final List<PropertyDescriptor2> m1887B() {
            return (List) storage7.m2346a(this.f1573h, this, f1565o[4]);
        }

        /* JADX INFO: renamed from: C */
        public final List<TypeAliasDescriptor> m1888C() {
            return (List) storage7.m2346a(this.f1571f, this, f1565o[2]);
        }

        /* JADX INFO: renamed from: D */
        public final List<SimpleFunctionDescriptor> m1889D() {
            return (List) storage7.m2346a(this.f1569d, this, f1565o[0]);
        }

        /* JADX INFO: renamed from: E */
        public final List<PropertyDescriptor2> m1890E() {
            return (List) storage7.m2346a(this.f1570e, this, f1565o[1]);
        }

        /* JADX INFO: renamed from: F */
        public final Map<Name2, Collection<SimpleFunctionDescriptor>> m1891F() {
            return (Map) storage7.m2346a(this.f1575j, this, f1565o[6]);
        }

        /* JADX INFO: renamed from: G */
        public final Map<Name2, Collection<PropertyDescriptor2>> m1892G() {
            return (Map) storage7.m2346a(this.f1576k, this, f1565o[7]);
        }

        /* JADX INFO: renamed from: H */
        public final Map<Name2, TypeAliasDescriptor> m1893H() {
            return (Map) storage7.m2346a(this.f1574i, this, f1565o[5]);
        }

        @Override // p062G7.DeserializedMemberScope.a
        /* JADX INFO: renamed from: a */
        public Collection<SimpleFunctionDescriptor> mo1867a(Name2 name, LookupLocation2 location) {
            Collection<SimpleFunctionDescriptor> collection;
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(location, "location");
            return (mo1868b().contains(name) && (collection = m1891F().get(name)) != null) ? collection : Collections5.m22325m();
        }

        @Override // p062G7.DeserializedMemberScope.a
        /* JADX INFO: renamed from: b */
        public Set<Name2> mo1868b() {
            return (Set) storage7.m2346a(this.f1577l, this, f1565o[8]);
        }

        @Override // p062G7.DeserializedMemberScope.a
        /* JADX INFO: renamed from: c */
        public Collection<PropertyDescriptor2> mo1869c(Name2 name, LookupLocation2 location) {
            Collection<PropertyDescriptor2> collection;
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(location, "location");
            return (mo1870d().contains(name) && (collection = m1892G().get(name)) != null) ? collection : Collections5.m22325m();
        }

        @Override // p062G7.DeserializedMemberScope.a
        /* JADX INFO: renamed from: d */
        public Set<Name2> mo1870d() {
            return (Set) storage7.m2346a(this.f1578m, this, f1565o[9]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p062G7.DeserializedMemberScope.a
        /* JADX INFO: renamed from: e */
        public void mo1871e(Collection<DeclarationDescriptor> result, MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter, LookupLocation2 location) {
            Intrinsics.m19859f(result, "result");
            Intrinsics.m19859f(kindFilter, "kindFilter");
            Intrinsics.m19859f(nameFilter, "nameFilter");
            Intrinsics.m19859f(location, "location");
            if (kindFilter.m405a(MemberScope2.f295c.m417i())) {
                for (Object obj : m1887B()) {
                    Name2 name = ((PropertyDescriptor2) obj).getName();
                    Intrinsics.m19858e(name, "getName(...)");
                    if (nameFilter.invoke(name).booleanValue()) {
                        result.add(obj);
                    }
                }
            }
            if (kindFilter.m405a(MemberScope2.f295c.m412d())) {
                for (Object obj2 : m1886A()) {
                    Name2 name2 = ((SimpleFunctionDescriptor) obj2).getName();
                    Intrinsics.m19858e(name2, "getName(...)");
                    if (nameFilter.invoke(name2).booleanValue()) {
                        result.add(obj2);
                    }
                }
            }
        }

        @Override // p062G7.DeserializedMemberScope.a
        /* JADX INFO: renamed from: f */
        public Set<Name2> mo1872f() {
            List<C6544r> list = this.f1568c;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            DeserializedMemberScope deserializedMemberScope = this.f1579n;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(NameResolverUtil.m1357b(deserializedMemberScope.m1862p().m1317g(), ((C6544r) ((MessageLite2) it.next())).m20922X()));
            }
            return linkedHashSet;
        }

        @Override // p062G7.DeserializedMemberScope.a
        /* JADX INFO: renamed from: g */
        public TypeAliasDescriptor mo1873g(Name2 name) {
            Intrinsics.m19859f(name, "name");
            return m1893H().get(name);
        }

        /* JADX INFO: renamed from: t */
        public final List<SimpleFunctionDescriptor> m1894t() {
            Set<Name2> setMo1830t = this.f1579n.mo1830t();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setMo1830t.iterator();
            while (it.hasNext()) {
                MutableCollections.m22341C(arrayList, m1897w((Name2) it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: u */
        public final List<PropertyDescriptor2> m1895u() {
            Set<Name2> setMo1831u = this.f1579n.mo1831u();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setMo1831u.iterator();
            while (it.hasNext()) {
                MutableCollections.m22341C(arrayList, m1898x((Name2) it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: v */
        public final List<SimpleFunctionDescriptor> m1896v() {
            List<C6535i> list = this.f1566a;
            DeserializedMemberScope deserializedMemberScope = this.f1579n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                SimpleFunctionDescriptor simpleFunctionDescriptorM1346j = deserializedMemberScope.m1862p().m1316f().m1346j((C6535i) ((MessageLite2) it.next()));
                if (!deserializedMemberScope.mo1832x(simpleFunctionDescriptorM1346j)) {
                    simpleFunctionDescriptorM1346j = null;
                }
                if (simpleFunctionDescriptorM1346j != null) {
                    arrayList.add(simpleFunctionDescriptorM1346j);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: w */
        public final List<SimpleFunctionDescriptor> m1897w(Name2 name2) {
            List<SimpleFunctionDescriptor> listM1889D = m1889D();
            DeserializedMemberScope deserializedMemberScope = this.f1579n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM1889D) {
                if (Intrinsics.m19854a(((DeclarationDescriptor) obj).getName(), name2)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            deserializedMemberScope.mo1826k(name2, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        /* JADX INFO: renamed from: x */
        public final List<PropertyDescriptor2> m1898x(Name2 name2) {
            List<PropertyDescriptor2> listM1890E = m1890E();
            DeserializedMemberScope deserializedMemberScope = this.f1579n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM1890E) {
                if (Intrinsics.m19854a(((DeclarationDescriptor) obj).getName(), name2)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            deserializedMemberScope.mo1827l(name2, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        /* JADX INFO: renamed from: y */
        public final List<PropertyDescriptor2> m1899y() {
            List<C6540n> list = this.f1567b;
            DeserializedMemberScope deserializedMemberScope = this.f1579n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                PropertyDescriptor2 propertyDescriptor2M1348l = deserializedMemberScope.m1862p().m1316f().m1348l((C6540n) ((MessageLite2) it.next()));
                if (propertyDescriptor2M1348l != null) {
                    arrayList.add(propertyDescriptor2M1348l);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: z */
        public final List<TypeAliasDescriptor> m1900z() {
            List<C6544r> list = this.f1568c;
            DeserializedMemberScope deserializedMemberScope = this.f1579n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                TypeAliasDescriptor typeAliasDescriptorM1349m = deserializedMemberScope.m1862p().m1316f().m1349m((C6544r) ((MessageLite2) it.next()));
                if (typeAliasDescriptorM1349m != null) {
                    arrayList.add(typeAliasDescriptorM1349m);
                }
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: G7.h$c */
    /* JADX INFO: compiled from: DeserializedMemberScope.kt */
    public final class c implements a {

        /* JADX INFO: renamed from: j */
        public static final /* synthetic */ KProperty4<Object>[] f1592j = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(c.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(c.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};

        /* JADX INFO: renamed from: a */
        public final Map<Name2, byte[]> f1593a;

        /* JADX INFO: renamed from: b */
        public final Map<Name2, byte[]> f1594b;

        /* JADX INFO: renamed from: c */
        public final Map<Name2, byte[]> f1595c;

        /* JADX INFO: renamed from: d */
        public final storage3<Name2, Collection<SimpleFunctionDescriptor>> f1596d;

        /* JADX INFO: renamed from: e */
        public final storage3<Name2, Collection<PropertyDescriptor2>> f1597e;

        /* JADX INFO: renamed from: f */
        public final storage4<Name2, TypeAliasDescriptor> f1598f;

        /* JADX INFO: renamed from: g */
        public final storage5 f1599g;

        /* JADX INFO: renamed from: h */
        public final storage5 f1600h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DeserializedMemberScope f1601i;

        /* JADX INFO: renamed from: G7.h$c$a */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class a extends Lambda implements InterfaceC0107a {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Parser9 f1602e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ByteArrayInputStream f1603i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DeserializedMemberScope f1604j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Parser9 parser9, ByteArrayInputStream byteArrayInputStream, DeserializedMemberScope deserializedMemberScope) {
                super(0);
                this.f1602e = parser9;
                this.f1603i = byteArrayInputStream;
                this.f1604j = deserializedMemberScope;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MessageLite2 invoke() {
                return (MessageLite2) this.f1602e.mo23922d(this.f1603i, this.f1604j.m1862p().m1313c().m1292k());
            }
        }

        /* JADX INFO: renamed from: G7.h$c$b */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class b extends Lambda implements InterfaceC0107a<Set<? extends Name2>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DeserializedMemberScope f1606i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(DeserializedMemberScope deserializedMemberScope) {
                super(0);
                this.f1606i = deserializedMemberScope;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Set<Name2> invoke() {
                return _Sets.m22037l(c.this.f1593a.keySet(), this.f1606i.mo1830t());
            }
        }

        /* JADX INFO: renamed from: G7.h$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class C7679c extends Lambda implements Function1<Name2, Collection<? extends SimpleFunctionDescriptor>> {
            public C7679c() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Collection<SimpleFunctionDescriptor> invoke(Name2 it) {
                Intrinsics.m19859f(it, "it");
                return c.this.m1908m(it);
            }
        }

        /* JADX INFO: renamed from: G7.h$c$d */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class d extends Lambda implements Function1<Name2, Collection<? extends PropertyDescriptor2>> {
            public d() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Collection<PropertyDescriptor2> invoke(Name2 it) {
                Intrinsics.m19859f(it, "it");
                return c.this.m1909n(it);
            }
        }

        /* JADX INFO: renamed from: G7.h$c$e */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class e extends Lambda implements Function1<Name2, TypeAliasDescriptor> {
            public e() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TypeAliasDescriptor invoke(Name2 it) {
                Intrinsics.m19859f(it, "it");
                return c.this.m1910o(it);
            }
        }

        /* JADX INFO: renamed from: G7.h$c$f */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class f extends Lambda implements InterfaceC0107a<Set<? extends Name2>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DeserializedMemberScope f1611i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(DeserializedMemberScope deserializedMemberScope) {
                super(0);
                this.f1611i = deserializedMemberScope;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Set<Name2> invoke() {
                return _Sets.m22037l(c.this.f1594b.keySet(), this.f1611i.mo1831u());
            }
        }

        public c(DeserializedMemberScope deserializedMemberScope, List<C6535i> functionList, List<C6540n> propertyList, List<C6544r> typeAliasList) throws IOException {
            Map<Name2, byte[]> mapM21986h;
            Intrinsics.m19859f(functionList, "functionList");
            Intrinsics.m19859f(propertyList, "propertyList");
            Intrinsics.m19859f(typeAliasList, "typeAliasList");
            this.f1601i = deserializedMemberScope;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : functionList) {
                Name2 name2M1357b = NameResolverUtil.m1357b(deserializedMemberScope.m1862p().m1317g(), ((C6535i) ((MessageLite2) obj)).m20511e0());
                Object arrayList = linkedHashMap.get(name2M1357b);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(name2M1357b, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            this.f1593a = m1911p(linkedHashMap);
            DeserializedMemberScope deserializedMemberScope2 = this.f1601i;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : propertyList) {
                Name2 name2M1357b2 = NameResolverUtil.m1357b(deserializedMemberScope2.m1862p().m1317g(), ((C6540n) ((MessageLite2) obj2)).m20673d0());
                Object arrayList2 = linkedHashMap2.get(name2M1357b2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(name2M1357b2, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            this.f1594b = m1911p(linkedHashMap2);
            if (this.f1601i.m1862p().m1313c().m1288g().mo1310g()) {
                DeserializedMemberScope deserializedMemberScope3 = this.f1601i;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Object obj3 : typeAliasList) {
                    Name2 name2M1357b3 = NameResolverUtil.m1357b(deserializedMemberScope3.m1862p().m1317g(), ((C6544r) ((MessageLite2) obj3)).m20922X());
                    Object arrayList3 = linkedHashMap3.get(name2M1357b3);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap3.put(name2M1357b3, arrayList3);
                    }
                    ((List) arrayList3).add(obj3);
                }
                mapM21986h = m1911p(linkedHashMap3);
            } else {
                mapM21986h = Maps2.m21986h();
            }
            this.f1595c = mapM21986h;
            this.f1596d = this.f1601i.m1862p().m1318h().mo2308g(new C7679c());
            this.f1597e = this.f1601i.m1862p().m1318h().mo2308g(new d());
            this.f1598f = this.f1601i.m1862p().m1318h().mo2310i(new e());
            this.f1599g = this.f1601i.m1862p().m1318h().mo2302a(new b(this.f1601i));
            this.f1600h = this.f1601i.m1862p().m1318h().mo2302a(new f(this.f1601i));
        }

        @Override // p062G7.DeserializedMemberScope.a
        /* JADX INFO: renamed from: a */
        public Collection<SimpleFunctionDescriptor> mo1867a(Name2 name, LookupLocation2 location) {
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(location, "location");
            return !mo1868b().contains(name) ? Collections5.m22325m() : this.f1596d.invoke(name);
        }

        @Override // p062G7.DeserializedMemberScope.a
        /* JADX INFO: renamed from: b */
        public Set<Name2> mo1868b() {
            return (Set) storage7.m2346a(this.f1599g, this, f1592j[0]);
        }

        @Override // p062G7.DeserializedMemberScope.a
        /* JADX INFO: renamed from: c */
        public Collection<PropertyDescriptor2> mo1869c(Name2 name, LookupLocation2 location) {
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(location, "location");
            return !mo1870d().contains(name) ? Collections5.m22325m() : this.f1597e.invoke(name);
        }

        @Override // p062G7.DeserializedMemberScope.a
        /* JADX INFO: renamed from: d */
        public Set<Name2> mo1870d() {
            return (Set) storage7.m2346a(this.f1600h, this, f1592j[1]);
        }

        @Override // p062G7.DeserializedMemberScope.a
        /* JADX INFO: renamed from: e */
        public void mo1871e(Collection<DeclarationDescriptor> result, MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter, LookupLocation2 location) {
            Intrinsics.m19859f(result, "result");
            Intrinsics.m19859f(kindFilter, "kindFilter");
            Intrinsics.m19859f(nameFilter, "nameFilter");
            Intrinsics.m19859f(location, "location");
            if (kindFilter.m405a(MemberScope2.f295c.m417i())) {
                Set<Name2> setMo1870d = mo1870d();
                ArrayList arrayList = new ArrayList();
                for (Name2 name2 : setMo1870d) {
                    if (nameFilter.invoke(name2).booleanValue()) {
                        arrayList.addAll(mo1869c(name2, location));
                    }
                }
                MemberComparator INSTANCE = MemberComparator.f21022e;
                Intrinsics.m19858e(INSTANCE, "INSTANCE");
                MutableCollectionsJVM.m22340B(arrayList, INSTANCE);
                result.addAll(arrayList);
            }
            if (kindFilter.m405a(MemberScope2.f295c.m412d())) {
                Set<Name2> setMo1868b = mo1868b();
                ArrayList arrayList2 = new ArrayList();
                for (Name2 name3 : setMo1868b) {
                    if (nameFilter.invoke(name3).booleanValue()) {
                        arrayList2.addAll(mo1867a(name3, location));
                    }
                }
                MemberComparator INSTANCE2 = MemberComparator.f21022e;
                Intrinsics.m19858e(INSTANCE2, "INSTANCE");
                MutableCollectionsJVM.m22340B(arrayList2, INSTANCE2);
                result.addAll(arrayList2);
            }
        }

        @Override // p062G7.DeserializedMemberScope.a
        /* JADX INFO: renamed from: f */
        public Set<Name2> mo1872f() {
            return this.f1595c.keySet();
        }

        @Override // p062G7.DeserializedMemberScope.a
        /* JADX INFO: renamed from: g */
        public TypeAliasDescriptor mo1873g(Name2 name) {
            Intrinsics.m19859f(name, "name");
            return this.f1598f.invoke(name);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x002a  */
        /* JADX INFO: renamed from: m */
        public final Collection<SimpleFunctionDescriptor> m1908m(Name2 name2) {
            List<C6535i> listM22325m;
            Map<Name2, byte[]> map = this.f1593a;
            Parser9<C6535i> PARSER = C6535i.f17760D;
            Intrinsics.m19858e(PARSER, "PARSER");
            DeserializedMemberScope deserializedMemberScope = this.f1601i;
            byte[] bArr = map.get(name2);
            if (bArr != null) {
                listM22325m = _Sequences.m6910E(C1583n.m6902h(new a(PARSER, new ByteArrayInputStream(bArr), this.f1601i)));
                if (listM22325m == null) {
                    listM22325m = Collections5.m22325m();
                }
            } else {
                listM22325m = Collections5.m22325m();
            }
            ArrayList arrayList = new ArrayList(listM22325m.size());
            for (C6535i c6535i : listM22325m) {
                MemberDeserializer memberDeserializerM1316f = deserializedMemberScope.m1862p().m1316f();
                Intrinsics.m19856c(c6535i);
                SimpleFunctionDescriptor simpleFunctionDescriptorM1346j = memberDeserializerM1316f.m1346j(c6535i);
                if (!deserializedMemberScope.mo1832x(simpleFunctionDescriptorM1346j)) {
                    simpleFunctionDescriptorM1346j = null;
                }
                if (simpleFunctionDescriptorM1346j != null) {
                    arrayList.add(simpleFunctionDescriptorM1346j);
                }
            }
            deserializedMemberScope.mo1826k(name2, arrayList);
            return collections.m6156c(arrayList);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x002a  */
        /* JADX INFO: renamed from: n */
        public final Collection<PropertyDescriptor2> m1909n(Name2 name2) {
            List<C6540n> listM22325m;
            Map<Name2, byte[]> map = this.f1594b;
            Parser9<C6540n> PARSER = C6540n.f17828D;
            Intrinsics.m19858e(PARSER, "PARSER");
            DeserializedMemberScope deserializedMemberScope = this.f1601i;
            byte[] bArr = map.get(name2);
            if (bArr != null) {
                listM22325m = _Sequences.m6910E(C1583n.m6902h(new a(PARSER, new ByteArrayInputStream(bArr), this.f1601i)));
                if (listM22325m == null) {
                    listM22325m = Collections5.m22325m();
                }
            } else {
                listM22325m = Collections5.m22325m();
            }
            ArrayList arrayList = new ArrayList(listM22325m.size());
            for (C6540n c6540n : listM22325m) {
                MemberDeserializer memberDeserializerM1316f = deserializedMemberScope.m1862p().m1316f();
                Intrinsics.m19856c(c6540n);
                PropertyDescriptor2 propertyDescriptor2M1348l = memberDeserializerM1316f.m1348l(c6540n);
                if (propertyDescriptor2M1348l != null) {
                    arrayList.add(propertyDescriptor2M1348l);
                }
            }
            deserializedMemberScope.mo1827l(name2, arrayList);
            return collections.m6156c(arrayList);
        }

        /* JADX INFO: renamed from: o */
        public final TypeAliasDescriptor m1910o(Name2 name2) {
            C6544r c6544rM20914o0;
            byte[] bArr = this.f1595c.get(name2);
            if (bArr == null || (c6544rM20914o0 = C6544r.m20914o0(new ByteArrayInputStream(bArr), this.f1601i.m1862p().m1313c().m1292k())) == null) {
                return null;
            }
            return this.f1601i.m1862p().m1316f().m1349m(c6544rM20914o0);
        }

        /* JADX INFO: renamed from: p */
        public final Map<Name2, byte[]> m1911p(Map<Name2, ? extends Collection<? extends AbstractMessageLite2>> map) throws IOException {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m21982d(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Iterable iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList(Iterables2.m22336x(iterable, 10));
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    ((AbstractMessageLite2) it2.next()).m23918h(byteArrayOutputStream);
                    arrayList.add(Unit.f18551a);
                }
                linkedHashMap.put(key, byteArrayOutputStream.toByteArray());
            }
            return linkedHashMap;
        }
    }

    /* JADX INFO: renamed from: G7.h$d */
    /* JADX INFO: compiled from: DeserializedMemberScope.kt */
    public static final class d extends Lambda implements InterfaceC0107a<Set<? extends Name2>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a<Collection<Name2>> f1612e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC0107a<? extends Collection<Name2>> interfaceC0107a) {
            super(0);
            this.f1612e = interfaceC0107a;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<Name2> invoke() {
            return _Collections.m21910d1(this.f1612e.invoke());
        }
    }

    /* JADX INFO: renamed from: G7.h$e */
    /* JADX INFO: compiled from: DeserializedMemberScope.kt */
    public static final class e extends Lambda implements InterfaceC0107a<Set<? extends Name2>> {
        public e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<Name2> invoke() {
            Set<Name2> setMo1829s = DeserializedMemberScope.this.mo1829s();
            if (setMo1829s == null) {
                return null;
            }
            return _Sets.m22037l(_Sets.m22037l(DeserializedMemberScope.this.m1863q(), DeserializedMemberScope.this.f1562c.mo1872f()), setMo1829s);
        }
    }

    public DeserializedMemberScope(context2 c9, List<C6535i> functionList, List<C6540n> propertyList, List<C6544r> typeAliasList, InterfaceC0107a<? extends Collection<Name2>> classNames) {
        Intrinsics.m19859f(c9, "c");
        Intrinsics.m19859f(functionList, "functionList");
        Intrinsics.m19859f(propertyList, "propertyList");
        Intrinsics.m19859f(typeAliasList, "typeAliasList");
        Intrinsics.m19859f(classNames, "classNames");
        this.f1561b = c9;
        this.f1562c = m1860n(functionList, propertyList, typeAliasList);
        this.f1563d = c9.m1318h().mo2302a(new d(classNames));
        this.f1564e = c9.m1318h().mo2305d(new e());
    }

    @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<SimpleFunctionDescriptor> mo382a(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return this.f1562c.mo1867a(name, location);
    }

    @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo383b() {
        return this.f1562c.mo1868b();
    }

    @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<PropertyDescriptor2> mo384c(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return this.f1562c.mo1869c(name, location);
    }

    @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo385d() {
        return this.f1562c.mo1870d();
    }

    @Override // p017B7.MemberScopeImpl, p017B7.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo386e(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        if (mo1866w(name)) {
            return m1861o(name);
        }
        if (this.f1562c.mo1872f().contains(name)) {
            return m1865v(name);
        }
        return null;
    }

    @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo387f() {
        return m1864r();
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo1825i(Collection<DeclarationDescriptor> collection, Function1<? super Name2, Boolean> function1);

    /* JADX INFO: renamed from: j */
    public final Collection<DeclarationDescriptor> m1859j(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter, LookupLocation2 location) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        Intrinsics.m19859f(location, "location");
        ArrayList arrayList = new ArrayList(0);
        MemberScope2.a aVar = MemberScope2.f295c;
        if (kindFilter.m405a(aVar.m415g())) {
            mo1825i(arrayList, nameFilter);
        }
        this.f1562c.mo1871e(arrayList, kindFilter, nameFilter, location);
        if (kindFilter.m405a(aVar.m411c())) {
            for (Name2 name2 : m1863q()) {
                if (nameFilter.invoke(name2).booleanValue()) {
                    collections.m6154a(arrayList, m1861o(name2));
                }
            }
        }
        if (kindFilter.m405a(MemberScope2.f295c.m416h())) {
            for (Name2 name3 : this.f1562c.mo1872f()) {
                if (nameFilter.invoke(name3).booleanValue()) {
                    collections.m6154a(arrayList, this.f1562c.mo1873g(name3));
                }
            }
        }
        return collections.m6156c(arrayList);
    }

    /* JADX INFO: renamed from: k */
    public void mo1826k(Name2 name, List<SimpleFunctionDescriptor> functions) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(functions, "functions");
    }

    /* JADX INFO: renamed from: l */
    public void mo1827l(Name2 name, List<PropertyDescriptor2> descriptors) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(descriptors, "descriptors");
    }

    /* JADX INFO: renamed from: m */
    public abstract ClassId mo1828m(Name2 name2);

    /* JADX INFO: renamed from: n */
    public final a m1860n(List<C6535i> list, List<C6540n> list2, List<C6544r> list3) {
        return this.f1561b.m1313c().m1288g().mo1304a() ? new b(this, list, list2, list3) : new c(this, list, list2, list3);
    }

    /* JADX INFO: renamed from: o */
    public final ClassDescriptor m1861o(Name2 name2) {
        return this.f1561b.m1313c().m1283b(mo1828m(name2));
    }

    /* JADX INFO: renamed from: p */
    public final context2 m1862p() {
        return this.f1561b;
    }

    /* JADX INFO: renamed from: q */
    public final Set<Name2> m1863q() {
        return (Set) storage7.m2346a(this.f1563d, this, f1560f[0]);
    }

    /* JADX INFO: renamed from: r */
    public final Set<Name2> m1864r() {
        return (Set) storage7.m2347b(this.f1564e, this, f1560f[1]);
    }

    /* JADX INFO: renamed from: s */
    public abstract Set<Name2> mo1829s();

    /* JADX INFO: renamed from: t */
    public abstract Set<Name2> mo1830t();

    /* JADX INFO: renamed from: u */
    public abstract Set<Name2> mo1831u();

    /* JADX INFO: renamed from: v */
    public final TypeAliasDescriptor m1865v(Name2 name2) {
        return this.f1562c.mo1873g(name2);
    }

    /* JADX INFO: renamed from: w */
    public boolean mo1866w(Name2 name) {
        Intrinsics.m19859f(name, "name");
        return m1863q().contains(name);
    }

    /* JADX INFO: renamed from: x */
    public boolean mo1832x(SimpleFunctionDescriptor function) {
        Intrinsics.m19859f(function, "function");
        return true;
    }
}

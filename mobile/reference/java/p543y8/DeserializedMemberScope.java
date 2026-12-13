package p543y8;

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
import p008A7.KProperty4;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.SimpleFunctionDescriptor;
import p098J7.TypeAliasDescriptor;
import p109K8.collections;
import p129M8.C1287n;
import p129M8._Sequences;
import p178R7.LookupLocation2;
import p313d8.C7965i;
import p313d8.C7970n;
import p313d8.C7974r;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p334f7.MutableCollections;
import p334f7.MutableCollectionsJVM;
import p334f7._Collections;
import p334f7._Sets;
import p368i8.ClassId;
import p368i8.Name2;
import p390k8.AbstractMessageLite2;
import p390k8.InterfaceC9292s;
import p390k8.MessageLite2;
import p412m8.MemberComparator;
import p488t7.InterfaceC10177a;
import p489t8.MemberScope2;
import p489t8.MemberScopeImpl;
import p522w8.MemberDeserializer;
import p522w8.NameResolverUtil;
import p522w8.context6;
import p552z7._Ranges;
import p553z8.storage3;
import p553z8.storage4;
import p553z8.storage5;
import p553z8.storage6;
import p553z8.storage7;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: y8.h, reason: use source file name */
/* JADX INFO: compiled from: DeserializedMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DeserializedMemberScope extends MemberScopeImpl {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ KProperty4<Object>[] f42159f = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(DeserializedMemberScope.class), "classNames", "getClassNames$deserialization()Ljava/util/Set;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(DeserializedMemberScope.class), "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;"))};

    /* JADX INFO: renamed from: b */
    public final context6 f42160b;

    /* JADX INFO: renamed from: c */
    public final a f42161c;

    /* JADX INFO: renamed from: d */
    public final storage5 f42162d;

    /* JADX INFO: renamed from: e */
    public final storage6 f42163e;

    /* JADX INFO: renamed from: y8.h$a */
    /* JADX INFO: compiled from: DeserializedMemberScope.kt */
    public interface a {
        /* JADX INFO: renamed from: a */
        Collection<PropertyDescriptor2> mo40522a(Name2 name2, LookupLocation2 lookupLocation2);

        /* JADX INFO: renamed from: b */
        Set<Name2> mo40523b();

        /* JADX INFO: renamed from: c */
        Collection<SimpleFunctionDescriptor> mo40524c(Name2 name2, LookupLocation2 lookupLocation2);

        /* JADX INFO: renamed from: d */
        Set<Name2> mo40525d();

        /* JADX INFO: renamed from: e */
        TypeAliasDescriptor mo40526e(Name2 name2);

        /* JADX INFO: renamed from: f */
        void mo40527f(Collection<DeclarationDescriptor> collection, MemberScope2 memberScope2, Function1<? super Name2, Boolean> function1, LookupLocation2 lookupLocation2);

        /* JADX INFO: renamed from: g */
        Set<Name2> mo40528g();
    }

    /* JADX INFO: renamed from: y8.h$b */
    /* JADX INFO: compiled from: DeserializedMemberScope.kt */
    public final class b implements a {

        /* JADX INFO: renamed from: o */
        public static final /* synthetic */ KProperty4<Object>[] f42164o = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(b.class), "declaredFunctions", "getDeclaredFunctions()Ljava/util/List;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(b.class), "declaredProperties", "getDeclaredProperties()Ljava/util/List;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(b.class), "allTypeAliases", "getAllTypeAliases()Ljava/util/List;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(b.class), "allFunctions", "getAllFunctions()Ljava/util/List;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(b.class), "allProperties", "getAllProperties()Ljava/util/List;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(b.class), "typeAliasesByName", "getTypeAliasesByName()Ljava/util/Map;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(b.class), "functionsByName", "getFunctionsByName()Ljava/util/Map;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(b.class), "propertiesByName", "getPropertiesByName()Ljava/util/Map;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(b.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(b.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};

        /* JADX INFO: renamed from: a */
        public final List<C7965i> f42165a;

        /* JADX INFO: renamed from: b */
        public final List<C7970n> f42166b;

        /* JADX INFO: renamed from: c */
        public final List<C7974r> f42167c;

        /* JADX INFO: renamed from: d */
        public final storage5 f42168d;

        /* JADX INFO: renamed from: e */
        public final storage5 f42169e;

        /* JADX INFO: renamed from: f */
        public final storage5 f42170f;

        /* JADX INFO: renamed from: g */
        public final storage5 f42171g;

        /* JADX INFO: renamed from: h */
        public final storage5 f42172h;

        /* JADX INFO: renamed from: i */
        public final storage5 f42173i;

        /* JADX INFO: renamed from: j */
        public final storage5 f42174j;

        /* JADX INFO: renamed from: k */
        public final storage5 f42175k;

        /* JADX INFO: renamed from: l */
        public final storage5 f42176l;

        /* JADX INFO: renamed from: m */
        public final storage5 f42177m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ DeserializedMemberScope f42178n;

        /* JADX INFO: renamed from: y8.h$b$a */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class a extends Lambda implements InterfaceC10177a<List<? extends SimpleFunctionDescriptor>> {
            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends SimpleFunctionDescriptor> invoke() {
                return _Collections.m28174H0(b.this.m40544D(), b.this.m40549t());
            }
        }

        /* JADX INFO: renamed from: y8.h$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class C11743b extends Lambda implements InterfaceC10177a<List<? extends PropertyDescriptor2>> {
            public C11743b() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends PropertyDescriptor2> invoke() {
                return _Collections.m28174H0(b.this.m40545E(), b.this.m40550u());
            }
        }

        /* JADX INFO: renamed from: y8.h$b$c */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class c extends Lambda implements InterfaceC10177a<List<? extends TypeAliasDescriptor>> {
            public c() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends TypeAliasDescriptor> invoke() {
                return b.this.m40555z();
            }
        }

        /* JADX INFO: renamed from: y8.h$b$d */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class d extends Lambda implements InterfaceC10177a<List<? extends SimpleFunctionDescriptor>> {
            public d() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends SimpleFunctionDescriptor> invoke() {
                return b.this.m40551v();
            }
        }

        /* JADX INFO: renamed from: y8.h$b$e */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class e extends Lambda implements InterfaceC10177a<List<? extends PropertyDescriptor2>> {
            public e() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends PropertyDescriptor2> invoke() {
                return b.this.m40554y();
            }
        }

        /* JADX INFO: renamed from: y8.h$b$f */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class f extends Lambda implements InterfaceC10177a<Set<? extends Name2>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DeserializedMemberScope f42185i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(DeserializedMemberScope deserializedMemberScope) {
                super(0);
                this.f42185i = deserializedMemberScope;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Set<Name2> invoke() {
                b bVar = b.this;
                List list = bVar.f42165a;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                DeserializedMemberScope deserializedMemberScope = bVar.f42178n;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(NameResolverUtil.m39716b(deserializedMemberScope.m40517p().m39681g(), ((C7965i) ((MessageLite2) it.next())).m26898e0()));
                }
                return _Sets.m28329l(linkedHashSet, this.f42185i.mo40491t());
            }
        }

        /* JADX INFO: renamed from: y8.h$b$g */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class g extends Lambda implements InterfaceC10177a<Map<Name2, ? extends List<? extends SimpleFunctionDescriptor>>> {
            public g() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final Map<Name2, ? extends List<? extends SimpleFunctionDescriptor>> invoke() {
                List listM40541A = b.this.m40541A();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : listM40541A) {
                    Name2 name = ((SimpleFunctionDescriptor) obj).getName();
                    Intrinsics3.m34266f(name, "getName(...)");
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

        /* JADX INFO: renamed from: y8.h$b$h */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class h extends Lambda implements InterfaceC10177a<Map<Name2, ? extends List<? extends PropertyDescriptor2>>> {
            public h() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final Map<Name2, ? extends List<? extends PropertyDescriptor2>> invoke() {
                List listM40542B = b.this.m40542B();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : listM40542B) {
                    Name2 name = ((PropertyDescriptor2) obj).getName();
                    Intrinsics3.m34266f(name, "getName(...)");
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

        /* JADX INFO: renamed from: y8.h$b$i */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class i extends Lambda implements InterfaceC10177a<Map<Name2, ? extends TypeAliasDescriptor>> {
            public i() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final Map<Name2, ? extends TypeAliasDescriptor> invoke() {
                List listM40543C = b.this.m40543C();
                LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(listM40543C, 10)), 16));
                for (Object obj : listM40543C) {
                    Name2 name = ((TypeAliasDescriptor) obj).getName();
                    Intrinsics3.m34266f(name, "getName(...)");
                    linkedHashMap.put(name, obj);
                }
                return linkedHashMap;
            }
        }

        /* JADX INFO: renamed from: y8.h$b$j */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class j extends Lambda implements InterfaceC10177a<Set<? extends Name2>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DeserializedMemberScope f42190i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(DeserializedMemberScope deserializedMemberScope) {
                super(0);
                this.f42190i = deserializedMemberScope;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Set<Name2> invoke() {
                b bVar = b.this;
                List list = bVar.f42166b;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                DeserializedMemberScope deserializedMemberScope = bVar.f42178n;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(NameResolverUtil.m39716b(deserializedMemberScope.m40517p().m39681g(), ((C7970n) ((MessageLite2) it.next())).m27060d0()));
                }
                return _Sets.m28329l(linkedHashSet, this.f42190i.mo40492u());
            }
        }

        public b(DeserializedMemberScope deserializedMemberScope, List<C7965i> functionList, List<C7970n> propertyList, List<C7974r> typeAliasList) {
            Intrinsics3.m34267g(functionList, "functionList");
            Intrinsics3.m34267g(propertyList, "propertyList");
            Intrinsics3.m34267g(typeAliasList, "typeAliasList");
            this.f42178n = deserializedMemberScope;
            this.f42165a = functionList;
            this.f42166b = propertyList;
            this.f42167c = deserializedMemberScope.m40517p().m39677c().m39652g().mo39674g() ? typeAliasList : Collections4.m28624m();
            this.f42168d = deserializedMemberScope.m40517p().m39682h().mo40849f(new d());
            this.f42169e = deserializedMemberScope.m40517p().m39682h().mo40849f(new e());
            this.f42170f = deserializedMemberScope.m40517p().m39682h().mo40849f(new c());
            this.f42171g = deserializedMemberScope.m40517p().m39682h().mo40849f(new a());
            this.f42172h = deserializedMemberScope.m40517p().m39682h().mo40849f(new C11743b());
            this.f42173i = deserializedMemberScope.m40517p().m39682h().mo40849f(new i());
            this.f42174j = deserializedMemberScope.m40517p().m39682h().mo40849f(new g());
            this.f42175k = deserializedMemberScope.m40517p().m39682h().mo40849f(new h());
            this.f42176l = deserializedMemberScope.m40517p().m39682h().mo40849f(new f(deserializedMemberScope));
            this.f42177m = deserializedMemberScope.m40517p().m39682h().mo40849f(new j(deserializedMemberScope));
        }

        /* JADX INFO: renamed from: A */
        public final List<SimpleFunctionDescriptor> m40541A() {
            return (List) storage7.m40888a(this.f42171g, this, f42164o[3]);
        }

        /* JADX INFO: renamed from: B */
        public final List<PropertyDescriptor2> m40542B() {
            return (List) storage7.m40888a(this.f42172h, this, f42164o[4]);
        }

        /* JADX INFO: renamed from: C */
        public final List<TypeAliasDescriptor> m40543C() {
            return (List) storage7.m40888a(this.f42170f, this, f42164o[2]);
        }

        /* JADX INFO: renamed from: D */
        public final List<SimpleFunctionDescriptor> m40544D() {
            return (List) storage7.m40888a(this.f42168d, this, f42164o[0]);
        }

        /* JADX INFO: renamed from: E */
        public final List<PropertyDescriptor2> m40545E() {
            return (List) storage7.m40888a(this.f42169e, this, f42164o[1]);
        }

        /* JADX INFO: renamed from: F */
        public final Map<Name2, Collection<SimpleFunctionDescriptor>> m40546F() {
            return (Map) storage7.m40888a(this.f42174j, this, f42164o[6]);
        }

        /* JADX INFO: renamed from: G */
        public final Map<Name2, Collection<PropertyDescriptor2>> m40547G() {
            return (Map) storage7.m40888a(this.f42175k, this, f42164o[7]);
        }

        /* JADX INFO: renamed from: H */
        public final Map<Name2, TypeAliasDescriptor> m40548H() {
            return (Map) storage7.m40888a(this.f42173i, this, f42164o[5]);
        }

        @Override // p543y8.DeserializedMemberScope.a
        /* JADX INFO: renamed from: a */
        public Collection<PropertyDescriptor2> mo40522a(Name2 name, LookupLocation2 location) {
            Collection<PropertyDescriptor2> collection;
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(location, "location");
            return (mo40525d().contains(name) && (collection = m40547G().get(name)) != null) ? collection : Collections4.m28624m();
        }

        @Override // p543y8.DeserializedMemberScope.a
        /* JADX INFO: renamed from: b */
        public Set<Name2> mo40523b() {
            return (Set) storage7.m40888a(this.f42176l, this, f42164o[8]);
        }

        @Override // p543y8.DeserializedMemberScope.a
        /* JADX INFO: renamed from: c */
        public Collection<SimpleFunctionDescriptor> mo40524c(Name2 name, LookupLocation2 location) {
            Collection<SimpleFunctionDescriptor> collection;
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(location, "location");
            return (mo40523b().contains(name) && (collection = m40546F().get(name)) != null) ? collection : Collections4.m28624m();
        }

        @Override // p543y8.DeserializedMemberScope.a
        /* JADX INFO: renamed from: d */
        public Set<Name2> mo40525d() {
            return (Set) storage7.m40888a(this.f42177m, this, f42164o[9]);
        }

        @Override // p543y8.DeserializedMemberScope.a
        /* JADX INFO: renamed from: e */
        public TypeAliasDescriptor mo40526e(Name2 name) {
            Intrinsics3.m34267g(name, "name");
            return m40548H().get(name);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p543y8.DeserializedMemberScope.a
        /* JADX INFO: renamed from: f */
        public void mo40527f(Collection<DeclarationDescriptor> result, MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter, LookupLocation2 location) {
            Intrinsics3.m34267g(result, "result");
            Intrinsics3.m34267g(kindFilter, "kindFilter");
            Intrinsics3.m34267g(nameFilter, "nameFilter");
            Intrinsics3.m34267g(location, "location");
            if (kindFilter.m38196a(MemberScope2.f40012c.m38208i())) {
                for (Object obj : m40542B()) {
                    Name2 name = ((PropertyDescriptor2) obj).getName();
                    Intrinsics3.m34266f(name, "getName(...)");
                    if (nameFilter.invoke(name).booleanValue()) {
                        result.add(obj);
                    }
                }
            }
            if (kindFilter.m38196a(MemberScope2.f40012c.m38203d())) {
                for (Object obj2 : m40541A()) {
                    Name2 name2 = ((SimpleFunctionDescriptor) obj2).getName();
                    Intrinsics3.m34266f(name2, "getName(...)");
                    if (nameFilter.invoke(name2).booleanValue()) {
                        result.add(obj2);
                    }
                }
            }
        }

        @Override // p543y8.DeserializedMemberScope.a
        /* JADX INFO: renamed from: g */
        public Set<Name2> mo40528g() {
            List<C7974r> list = this.f42167c;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            DeserializedMemberScope deserializedMemberScope = this.f42178n;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(NameResolverUtil.m39716b(deserializedMemberScope.m40517p().m39681g(), ((C7974r) ((MessageLite2) it.next())).m27309W()));
            }
            return linkedHashSet;
        }

        /* JADX INFO: renamed from: t */
        public final List<SimpleFunctionDescriptor> m40549t() {
            Set<Name2> setMo40491t = this.f42178n.mo40491t();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setMo40491t.iterator();
            while (it.hasNext()) {
                MutableCollections.m28640C(arrayList, m40552w((Name2) it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: u */
        public final List<PropertyDescriptor2> m40550u() {
            Set<Name2> setMo40492u = this.f42178n.mo40492u();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setMo40492u.iterator();
            while (it.hasNext()) {
                MutableCollections.m28640C(arrayList, m40553x((Name2) it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: v */
        public final List<SimpleFunctionDescriptor> m40551v() {
            List<C7965i> list = this.f42165a;
            DeserializedMemberScope deserializedMemberScope = this.f42178n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                SimpleFunctionDescriptor simpleFunctionDescriptorM39705j = deserializedMemberScope.m40517p().m39680f().m39705j((C7965i) ((MessageLite2) it.next()));
                if (!deserializedMemberScope.mo40493x(simpleFunctionDescriptorM39705j)) {
                    simpleFunctionDescriptorM39705j = null;
                }
                if (simpleFunctionDescriptorM39705j != null) {
                    arrayList.add(simpleFunctionDescriptorM39705j);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: w */
        public final List<SimpleFunctionDescriptor> m40552w(Name2 name2) {
            List<SimpleFunctionDescriptor> listM40544D = m40544D();
            DeserializedMemberScope deserializedMemberScope = this.f42178n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM40544D) {
                if (Intrinsics3.m34262b(((DeclarationDescriptor) obj).getName(), name2)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            deserializedMemberScope.mo40487k(name2, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        /* JADX INFO: renamed from: x */
        public final List<PropertyDescriptor2> m40553x(Name2 name2) {
            List<PropertyDescriptor2> listM40545E = m40545E();
            DeserializedMemberScope deserializedMemberScope = this.f42178n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM40545E) {
                if (Intrinsics3.m34262b(((DeclarationDescriptor) obj).getName(), name2)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            deserializedMemberScope.mo40488l(name2, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        /* JADX INFO: renamed from: y */
        public final List<PropertyDescriptor2> m40554y() {
            List<C7970n> list = this.f42166b;
            DeserializedMemberScope deserializedMemberScope = this.f42178n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                PropertyDescriptor2 propertyDescriptor2M39707l = deserializedMemberScope.m40517p().m39680f().m39707l((C7970n) ((MessageLite2) it.next()));
                if (propertyDescriptor2M39707l != null) {
                    arrayList.add(propertyDescriptor2M39707l);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: z */
        public final List<TypeAliasDescriptor> m40555z() {
            List<C7974r> list = this.f42167c;
            DeserializedMemberScope deserializedMemberScope = this.f42178n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                TypeAliasDescriptor typeAliasDescriptorM39708m = deserializedMemberScope.m40517p().m39680f().m39708m((C7974r) ((MessageLite2) it.next()));
                if (typeAliasDescriptorM39708m != null) {
                    arrayList.add(typeAliasDescriptorM39708m);
                }
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: y8.h$c */
    /* JADX INFO: compiled from: DeserializedMemberScope.kt */
    public final class c implements a {

        /* JADX INFO: renamed from: j */
        public static final /* synthetic */ KProperty4<Object>[] f42191j = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(c.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(c.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};

        /* JADX INFO: renamed from: a */
        public final Map<Name2, byte[]> f42192a;

        /* JADX INFO: renamed from: b */
        public final Map<Name2, byte[]> f42193b;

        /* JADX INFO: renamed from: c */
        public final Map<Name2, byte[]> f42194c;

        /* JADX INFO: renamed from: d */
        public final storage3<Name2, Collection<SimpleFunctionDescriptor>> f42195d;

        /* JADX INFO: renamed from: e */
        public final storage3<Name2, Collection<PropertyDescriptor2>> f42196e;

        /* JADX INFO: renamed from: f */
        public final storage4<Name2, TypeAliasDescriptor> f42197f;

        /* JADX INFO: renamed from: g */
        public final storage5 f42198g;

        /* JADX INFO: renamed from: h */
        public final storage5 f42199h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DeserializedMemberScope f42200i;

        /* JADX INFO: renamed from: y8.h$c$a */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class a extends Lambda implements InterfaceC10177a {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC9292s f42201e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ByteArrayInputStream f42202i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DeserializedMemberScope f42203j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC9292s interfaceC9292s, ByteArrayInputStream byteArrayInputStream, DeserializedMemberScope deserializedMemberScope) {
                super(0);
                this.f42201e = interfaceC9292s;
                this.f42202i = byteArrayInputStream;
                this.f42203j = deserializedMemberScope;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MessageLite2 invoke() {
                return (MessageLite2) this.f42201e.mo33861b(this.f42202i, this.f42203j.m40517p().m39677c().m39656k());
            }
        }

        /* JADX INFO: renamed from: y8.h$c$b */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class b extends Lambda implements InterfaceC10177a<Set<? extends Name2>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DeserializedMemberScope f42205i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(DeserializedMemberScope deserializedMemberScope) {
                super(0);
                this.f42205i = deserializedMemberScope;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Set<Name2> invoke() {
                return _Sets.m28329l(c.this.f42192a.keySet(), this.f42205i.mo40491t());
            }
        }

        /* JADX INFO: renamed from: y8.h$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class C11744c extends Lambda implements Function1<Name2, Collection<? extends SimpleFunctionDescriptor>> {
            public C11744c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Collection<SimpleFunctionDescriptor> invoke(Name2 it) {
                Intrinsics3.m34267g(it, "it");
                return c.this.m40563m(it);
            }
        }

        /* JADX INFO: renamed from: y8.h$c$d */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class d extends Lambda implements Function1<Name2, Collection<? extends PropertyDescriptor2>> {
            public d() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Collection<PropertyDescriptor2> invoke(Name2 it) {
                Intrinsics3.m34267g(it, "it");
                return c.this.m40564n(it);
            }
        }

        /* JADX INFO: renamed from: y8.h$c$e */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class e extends Lambda implements Function1<Name2, TypeAliasDescriptor> {
            public e() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TypeAliasDescriptor invoke(Name2 it) {
                Intrinsics3.m34267g(it, "it");
                return c.this.m40565o(it);
            }
        }

        /* JADX INFO: renamed from: y8.h$c$f */
        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class f extends Lambda implements InterfaceC10177a<Set<? extends Name2>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DeserializedMemberScope f42210i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(DeserializedMemberScope deserializedMemberScope) {
                super(0);
                this.f42210i = deserializedMemberScope;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Set<Name2> invoke() {
                return _Sets.m28329l(c.this.f42193b.keySet(), this.f42210i.mo40492u());
            }
        }

        public c(DeserializedMemberScope deserializedMemberScope, List<C7965i> functionList, List<C7970n> propertyList, List<C7974r> typeAliasList) throws IOException {
            Map<Name2, byte[]> mapM28278h;
            Intrinsics3.m34267g(functionList, "functionList");
            Intrinsics3.m34267g(propertyList, "propertyList");
            Intrinsics3.m34267g(typeAliasList, "typeAliasList");
            this.f42200i = deserializedMemberScope;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : functionList) {
                Name2 name2M39716b = NameResolverUtil.m39716b(deserializedMemberScope.m40517p().m39681g(), ((C7965i) ((MessageLite2) obj)).m26898e0());
                Object arrayList = linkedHashMap.get(name2M39716b);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(name2M39716b, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            this.f42192a = m40566p(linkedHashMap);
            DeserializedMemberScope deserializedMemberScope2 = this.f42200i;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : propertyList) {
                Name2 name2M39716b2 = NameResolverUtil.m39716b(deserializedMemberScope2.m40517p().m39681g(), ((C7970n) ((MessageLite2) obj2)).m27060d0());
                Object arrayList2 = linkedHashMap2.get(name2M39716b2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(name2M39716b2, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            this.f42193b = m40566p(linkedHashMap2);
            if (this.f42200i.m40517p().m39677c().m39652g().mo39674g()) {
                DeserializedMemberScope deserializedMemberScope3 = this.f42200i;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Object obj3 : typeAliasList) {
                    Name2 name2M39716b3 = NameResolverUtil.m39716b(deserializedMemberScope3.m40517p().m39681g(), ((C7974r) ((MessageLite2) obj3)).m27309W());
                    Object arrayList3 = linkedHashMap3.get(name2M39716b3);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap3.put(name2M39716b3, arrayList3);
                    }
                    ((List) arrayList3).add(obj3);
                }
                mapM28278h = m40566p(linkedHashMap3);
            } else {
                mapM28278h = Maps2.m28278h();
            }
            this.f42194c = mapM28278h;
            this.f42195d = this.f42200i.m40517p().m39682h().mo40851h(new C11744c());
            this.f42196e = this.f42200i.m40517p().m39682h().mo40851h(new d());
            this.f42197f = this.f42200i.m40517p().m39682h().mo40852i(new e());
            this.f42198g = this.f42200i.m40517p().m39682h().mo40849f(new b(this.f42200i));
            this.f42199h = this.f42200i.m40517p().m39682h().mo40849f(new f(this.f42200i));
        }

        @Override // p543y8.DeserializedMemberScope.a
        /* JADX INFO: renamed from: a */
        public Collection<PropertyDescriptor2> mo40522a(Name2 name, LookupLocation2 location) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(location, "location");
            return !mo40525d().contains(name) ? Collections4.m28624m() : this.f42196e.invoke(name);
        }

        @Override // p543y8.DeserializedMemberScope.a
        /* JADX INFO: renamed from: b */
        public Set<Name2> mo40523b() {
            return (Set) storage7.m40888a(this.f42198g, this, f42191j[0]);
        }

        @Override // p543y8.DeserializedMemberScope.a
        /* JADX INFO: renamed from: c */
        public Collection<SimpleFunctionDescriptor> mo40524c(Name2 name, LookupLocation2 location) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(location, "location");
            return !mo40523b().contains(name) ? Collections4.m28624m() : this.f42195d.invoke(name);
        }

        @Override // p543y8.DeserializedMemberScope.a
        /* JADX INFO: renamed from: d */
        public Set<Name2> mo40525d() {
            return (Set) storage7.m40888a(this.f42199h, this, f42191j[1]);
        }

        @Override // p543y8.DeserializedMemberScope.a
        /* JADX INFO: renamed from: e */
        public TypeAliasDescriptor mo40526e(Name2 name) {
            Intrinsics3.m34267g(name, "name");
            return this.f42197f.invoke(name);
        }

        @Override // p543y8.DeserializedMemberScope.a
        /* JADX INFO: renamed from: f */
        public void mo40527f(Collection<DeclarationDescriptor> result, MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter, LookupLocation2 location) {
            Intrinsics3.m34267g(result, "result");
            Intrinsics3.m34267g(kindFilter, "kindFilter");
            Intrinsics3.m34267g(nameFilter, "nameFilter");
            Intrinsics3.m34267g(location, "location");
            if (kindFilter.m38196a(MemberScope2.f40012c.m38208i())) {
                Set<Name2> setMo40525d = mo40525d();
                ArrayList arrayList = new ArrayList();
                for (Name2 name2 : setMo40525d) {
                    if (nameFilter.invoke(name2).booleanValue()) {
                        arrayList.addAll(mo40522a(name2, location));
                    }
                }
                MemberComparator INSTANCE = MemberComparator.f37448e;
                Intrinsics3.m34266f(INSTANCE, "INSTANCE");
                MutableCollectionsJVM.m28639B(arrayList, INSTANCE);
                result.addAll(arrayList);
            }
            if (kindFilter.m38196a(MemberScope2.f40012c.m38203d())) {
                Set<Name2> setMo40523b = mo40523b();
                ArrayList arrayList2 = new ArrayList();
                for (Name2 name3 : setMo40523b) {
                    if (nameFilter.invoke(name3).booleanValue()) {
                        arrayList2.addAll(mo40524c(name3, location));
                    }
                }
                MemberComparator INSTANCE2 = MemberComparator.f37448e;
                Intrinsics3.m34266f(INSTANCE2, "INSTANCE");
                MutableCollectionsJVM.m28639B(arrayList2, INSTANCE2);
                result.addAll(arrayList2);
            }
        }

        @Override // p543y8.DeserializedMemberScope.a
        /* JADX INFO: renamed from: g */
        public Set<Name2> mo40528g() {
            return this.f42194c.keySet();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x002a  */
        /* JADX INFO: renamed from: m */
        public final Collection<SimpleFunctionDescriptor> m40563m(Name2 name2) {
            List<C7965i> listM28624m;
            Map<Name2, byte[]> map = this.f42192a;
            InterfaceC9292s<C7965i> PARSER = C7965i.f26971D;
            Intrinsics3.m34266f(PARSER, "PARSER");
            DeserializedMemberScope deserializedMemberScope = this.f42200i;
            byte[] bArr = map.get(name2);
            if (bArr != null) {
                listM28624m = _Sequences.m8222F(C1287n.m8214i(new a(PARSER, new ByteArrayInputStream(bArr), this.f42200i)));
                if (listM28624m == null) {
                    listM28624m = Collections4.m28624m();
                }
            } else {
                listM28624m = Collections4.m28624m();
            }
            ArrayList arrayList = new ArrayList(listM28624m.size());
            for (C7965i c7965i : listM28624m) {
                MemberDeserializer memberDeserializerM39680f = deserializedMemberScope.m40517p().m39680f();
                Intrinsics3.m34264d(c7965i);
                SimpleFunctionDescriptor simpleFunctionDescriptorM39705j = memberDeserializerM39680f.m39705j(c7965i);
                if (!deserializedMemberScope.mo40493x(simpleFunctionDescriptorM39705j)) {
                    simpleFunctionDescriptorM39705j = null;
                }
                if (simpleFunctionDescriptorM39705j != null) {
                    arrayList.add(simpleFunctionDescriptorM39705j);
                }
            }
            deserializedMemberScope.mo40487k(name2, arrayList);
            return collections.m7230c(arrayList);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x002a  */
        /* JADX INFO: renamed from: n */
        public final Collection<PropertyDescriptor2> m40564n(Name2 name2) {
            List<C7970n> listM28624m;
            Map<Name2, byte[]> map = this.f42193b;
            InterfaceC9292s<C7970n> PARSER = C7970n.f27039D;
            Intrinsics3.m34266f(PARSER, "PARSER");
            DeserializedMemberScope deserializedMemberScope = this.f42200i;
            byte[] bArr = map.get(name2);
            if (bArr != null) {
                listM28624m = _Sequences.m8222F(C1287n.m8214i(new a(PARSER, new ByteArrayInputStream(bArr), this.f42200i)));
                if (listM28624m == null) {
                    listM28624m = Collections4.m28624m();
                }
            } else {
                listM28624m = Collections4.m28624m();
            }
            ArrayList arrayList = new ArrayList(listM28624m.size());
            for (C7970n c7970n : listM28624m) {
                MemberDeserializer memberDeserializerM39680f = deserializedMemberScope.m40517p().m39680f();
                Intrinsics3.m34264d(c7970n);
                PropertyDescriptor2 propertyDescriptor2M39707l = memberDeserializerM39680f.m39707l(c7970n);
                if (propertyDescriptor2M39707l != null) {
                    arrayList.add(propertyDescriptor2M39707l);
                }
            }
            deserializedMemberScope.mo40488l(name2, arrayList);
            return collections.m7230c(arrayList);
        }

        /* JADX INFO: renamed from: o */
        public final TypeAliasDescriptor m40565o(Name2 name2) {
            C7974r c7974rM27301o0;
            byte[] bArr = this.f42194c.get(name2);
            if (bArr == null || (c7974rM27301o0 = C7974r.m27301o0(new ByteArrayInputStream(bArr), this.f42200i.m40517p().m39677c().m39656k())) == null) {
                return null;
            }
            return this.f42200i.m40517p().m39680f().m39708m(c7974rM27301o0);
        }

        /* JADX INFO: renamed from: p */
        public final Map<Name2, byte[]> m40566p(Map<Name2, ? extends Collection<? extends AbstractMessageLite2>> map) throws IOException {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m28274d(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Iterable iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(iterable, 10));
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    ((AbstractMessageLite2) it2.next()).m33858h(byteArrayOutputStream);
                    arrayList.add(Unit.f31232a);
                }
                linkedHashMap.put(key, byteArrayOutputStream.toByteArray());
            }
            return linkedHashMap;
        }
    }

    /* JADX INFO: renamed from: y8.h$d */
    /* JADX INFO: compiled from: DeserializedMemberScope.kt */
    public static final class d extends Lambda implements InterfaceC10177a<Set<? extends Name2>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Collection<Name2>> f42211e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC10177a<? extends Collection<Name2>> interfaceC10177a) {
            super(0);
            this.f42211e = interfaceC10177a;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<Name2> invoke() {
            return _Collections.m28202d1(this.f42211e.invoke());
        }
    }

    /* JADX INFO: renamed from: y8.h$e */
    /* JADX INFO: compiled from: DeserializedMemberScope.kt */
    public static final class e extends Lambda implements InterfaceC10177a<Set<? extends Name2>> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<Name2> invoke() {
            Set<Name2> setMo40490s = DeserializedMemberScope.this.mo40490s();
            if (setMo40490s == null) {
                return null;
            }
            return _Sets.m28329l(_Sets.m28329l(DeserializedMemberScope.this.m40518q(), DeserializedMemberScope.this.f42161c.mo40528g()), setMo40490s);
        }
    }

    public DeserializedMemberScope(context6 c10, List<C7965i> functionList, List<C7970n> propertyList, List<C7974r> typeAliasList, InterfaceC10177a<? extends Collection<Name2>> classNames) {
        Intrinsics3.m34267g(c10, "c");
        Intrinsics3.m34267g(functionList, "functionList");
        Intrinsics3.m34267g(propertyList, "propertyList");
        Intrinsics3.m34267g(typeAliasList, "typeAliasList");
        Intrinsics3.m34267g(classNames, "classNames");
        this.f42160b = c10;
        this.f42161c = m40515n(functionList, propertyList, typeAliasList);
        this.f42162d = c10.m39682h().mo40849f(new d(classNames));
        this.f42163e = c10.m39682h().mo40844a(new e());
    }

    @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<PropertyDescriptor2> mo1452a(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return this.f42161c.mo40522a(name, location);
    }

    @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: b */
    public Set<Name2> mo1453b() {
        return this.f42161c.mo40523b();
    }

    @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<SimpleFunctionDescriptor> mo1454c(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return this.f42161c.mo40524c(name, location);
    }

    @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: d */
    public Set<Name2> mo1455d() {
        return this.f42161c.mo40525d();
    }

    @Override // p489t8.MemberScopeImpl, p489t8.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo1456e(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        if (mo40521w(name)) {
            return m40516o(name);
        }
        if (this.f42161c.mo40528g().contains(name)) {
            return m40520v(name);
        }
        return null;
    }

    @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: f */
    public Set<Name2> mo1457f() {
        return m40519r();
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo40486i(Collection<DeclarationDescriptor> collection, Function1<? super Name2, Boolean> function1);

    /* JADX INFO: renamed from: j */
    public final Collection<DeclarationDescriptor> m40514j(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter, LookupLocation2 location) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        Intrinsics3.m34267g(location, "location");
        ArrayList arrayList = new ArrayList(0);
        MemberScope2.a aVar = MemberScope2.f40012c;
        if (kindFilter.m38196a(aVar.m38206g())) {
            mo40486i(arrayList, nameFilter);
        }
        this.f42161c.mo40527f(arrayList, kindFilter, nameFilter, location);
        if (kindFilter.m38196a(aVar.m38202c())) {
            for (Name2 name2 : m40518q()) {
                if (nameFilter.invoke(name2).booleanValue()) {
                    collections.m7228a(arrayList, m40516o(name2));
                }
            }
        }
        if (kindFilter.m38196a(MemberScope2.f40012c.m38207h())) {
            for (Name2 name3 : this.f42161c.mo40528g()) {
                if (nameFilter.invoke(name3).booleanValue()) {
                    collections.m7228a(arrayList, this.f42161c.mo40526e(name3));
                }
            }
        }
        return collections.m7230c(arrayList);
    }

    /* JADX INFO: renamed from: k */
    public void mo40487k(Name2 name, List<SimpleFunctionDescriptor> functions) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(functions, "functions");
    }

    /* JADX INFO: renamed from: l */
    public void mo40488l(Name2 name, List<PropertyDescriptor2> descriptors) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(descriptors, "descriptors");
    }

    /* JADX INFO: renamed from: m */
    public abstract ClassId mo40489m(Name2 name2);

    /* JADX INFO: renamed from: n */
    public final a m40515n(List<C7965i> list, List<C7970n> list2, List<C7974r> list3) {
        return this.f42160b.m39677c().m39652g().mo39668a() ? new b(this, list, list2, list3) : new c(this, list, list2, list3);
    }

    /* JADX INFO: renamed from: o */
    public final ClassDescriptor m40516o(Name2 name2) {
        return this.f42160b.m39677c().m39647b(mo40489m(name2));
    }

    /* JADX INFO: renamed from: p */
    public final context6 m40517p() {
        return this.f42160b;
    }

    /* JADX INFO: renamed from: q */
    public final Set<Name2> m40518q() {
        return (Set) storage7.m40888a(this.f42162d, this, f42159f[0]);
    }

    /* JADX INFO: renamed from: r */
    public final Set<Name2> m40519r() {
        return (Set) storage7.m40889b(this.f42163e, this, f42159f[1]);
    }

    /* JADX INFO: renamed from: s */
    public abstract Set<Name2> mo40490s();

    /* JADX INFO: renamed from: t */
    public abstract Set<Name2> mo40491t();

    /* JADX INFO: renamed from: u */
    public abstract Set<Name2> mo40492u();

    /* JADX INFO: renamed from: v */
    public final TypeAliasDescriptor m40520v(Name2 name2) {
        return this.f42161c.mo40526e(name2);
    }

    /* JADX INFO: renamed from: w */
    public boolean mo40521w(Name2 name) {
        Intrinsics3.m34267g(name, "name");
        return m40518q().contains(name);
    }

    /* JADX INFO: renamed from: x */
    public boolean mo40493x(SimpleFunctionDescriptor function) {
        Intrinsics3.m34267g(function, "function");
        return true;
    }
}

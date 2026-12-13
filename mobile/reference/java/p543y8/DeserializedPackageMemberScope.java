package p543y8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.PackageFragmentDescriptor;
import p118L7.ClassDescriptorFactory;
import p168Q7.utils4;
import p178R7.LookupLocation2;
import p178R7.LookupLocation3;
import p313d8.C7965i;
import p313d8.C7968l;
import p313d8.C7970n;
import p313d8.C7974r;
import p313d8.C7976t;
import p313d8.C7979w;
import p334f7.MutableCollections;
import p334f7.Sets2;
import p334f7._Collections;
import p335f8.BinaryVersion;
import p335f8.NameResolver;
import p335f8.TypeTable;
import p335f8.VersionRequirement;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.Name2;
import p488t7.InterfaceC10177a;
import p489t8.MemberScope2;
import p522w8.context5;
import p522w8.context6;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y8.i, reason: use source file name */
/* JADX INFO: compiled from: DeserializedPackageMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public class DeserializedPackageMemberScope extends DeserializedMemberScope {

    /* JADX INFO: renamed from: g */
    public final PackageFragmentDescriptor f42213g;

    /* JADX INFO: renamed from: h */
    public final String f42214h;

    /* JADX INFO: renamed from: i */
    public final FqName f42215i;

    public DeserializedPackageMemberScope(PackageFragmentDescriptor packageDescriptor, C7968l proto, NameResolver nameResolver, BinaryVersion metadataVersion, DeserializedContainerSource2 deserializedContainerSource2, context5 components, String debugName, InterfaceC10177a<? extends Collection<Name2>> classNames) {
        Intrinsics3.m34267g(packageDescriptor, "packageDescriptor");
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(metadataVersion, "metadataVersion");
        Intrinsics3.m34267g(components, "components");
        Intrinsics3.m34267g(debugName, "debugName");
        Intrinsics3.m34267g(classNames, "classNames");
        C7976t c7976tM26970V = proto.m26970V();
        Intrinsics3.m34266f(c7976tM26970V, "getTypeTable(...)");
        TypeTable typeTable = new TypeTable(c7976tM26970V);
        VersionRequirement.a aVar = VersionRequirement.f31995b;
        C7979w c7979wM26971W = proto.m26971W();
        Intrinsics3.m34266f(c7979wM26971W, "getVersionRequirementTable(...)");
        context6 context6VarM39646a = components.m39646a(packageDescriptor, nameResolver, typeTable, aVar.m28709a(c7979wM26971W), metadataVersion, deserializedContainerSource2);
        List<C7965i> listM26963O = proto.m26963O();
        Intrinsics3.m34266f(listM26963O, "getFunctionList(...)");
        List<C7970n> listM26966R = proto.m26966R();
        Intrinsics3.m34266f(listM26966R, "getPropertyList(...)");
        List<C7974r> listM26969U = proto.m26969U();
        Intrinsics3.m34266f(listM26969U, "getTypeAliasList(...)");
        super(context6VarM39646a, listM26963O, listM26966R, listM26969U, classNames);
        this.f42213g = packageDescriptor;
        this.f42214h = debugName;
        this.f42215i = packageDescriptor.mo6879d();
    }

    @Override // p543y8.DeserializedMemberScope, p489t8.MemberScopeImpl, p489t8.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo1456e(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        m40576z(name, location);
        return super.mo1456e(name, location);
    }

    @Override // p543y8.DeserializedMemberScope
    /* JADX INFO: renamed from: i */
    public void mo40486i(Collection<DeclarationDescriptor> result, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(result, "result");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
    }

    @Override // p543y8.DeserializedMemberScope
    /* JADX INFO: renamed from: m */
    public ClassId mo40489m(Name2 name) {
        Intrinsics3.m34267g(name, "name");
        return new ClassId(this.f42215i, name);
    }

    @Override // p543y8.DeserializedMemberScope
    /* JADX INFO: renamed from: s */
    public Set<Name2> mo40490s() {
        return Sets2.m28321d();
    }

    @Override // p543y8.DeserializedMemberScope
    /* JADX INFO: renamed from: t */
    public Set<Name2> mo40491t() {
        return Sets2.m28321d();
    }

    public String toString() {
        return this.f42214h;
    }

    @Override // p543y8.DeserializedMemberScope
    /* JADX INFO: renamed from: u */
    public Set<Name2> mo40492u() {
        return Sets2.m28321d();
    }

    @Override // p543y8.DeserializedMemberScope
    /* JADX INFO: renamed from: w */
    public boolean mo40521w(Name2 name) {
        Intrinsics3.m34267g(name, "name");
        if (!super.mo40521w(name)) {
            Iterable<ClassDescriptorFactory> iterableM39657l = m40517p().m39677c().m39657l();
            if (!(iterableM39657l instanceof Collection) || !((Collection) iterableM39657l).isEmpty()) {
                Iterator<ClassDescriptorFactory> it = iterableM39657l.iterator();
                while (it.hasNext()) {
                    if (it.next().mo4412b(this.f42215i, name)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p489t8.MemberScopeImpl, p489t8.ResolutionScope
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public List<DeclarationDescriptor> mo1458g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        Collection<DeclarationDescriptor> collectionM40514j = m40514j(kindFilter, nameFilter, LookupLocation3.WHEN_GET_ALL_DESCRIPTORS);
        Iterable<ClassDescriptorFactory> iterableM39657l = m40517p().m39677c().m39657l();
        ArrayList arrayList = new ArrayList();
        Iterator<ClassDescriptorFactory> it = iterableM39657l.iterator();
        while (it.hasNext()) {
            MutableCollections.m28640C(arrayList, it.next().mo4411a(this.f42215i));
        }
        return _Collections.m28174H0(collectionM40514j, arrayList);
    }

    /* JADX INFO: renamed from: z */
    public void m40576z(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        utils4.m10249b(m40517p().m39677c().m39661p(), location, this.f42213g, name);
    }
}

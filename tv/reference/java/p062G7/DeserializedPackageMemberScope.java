package p062G7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p017B7.MemberScope2;
import p044E7.context;
import p044E7.context2;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.PackageFragmentDescriptor;
import p178T6.ClassDescriptorFactory;
import p223Y6.utils4;
import p232Z6.LookupLocation2;
import p232Z6.LookupLocation3;
import p367l7.C6535i;
import p367l7.C6538l;
import p367l7.C6540n;
import p367l7.C6544r;
import p367l7.C6546t;
import p367l7.C6549w;
import p386n6.MutableCollections;
import p386n6.Sets2;
import p386n6._Collections;
import p387n7.BinaryVersion;
import p387n7.NameResolver;
import p387n7.TypeTable;
import p387n7.VersionRequirement;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G7.i, reason: use source file name */
/* JADX INFO: compiled from: DeserializedPackageMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public class DeserializedPackageMemberScope extends DeserializedMemberScope {

    /* JADX INFO: renamed from: g */
    public final PackageFragmentDescriptor f1614g;

    /* JADX INFO: renamed from: h */
    public final String f1615h;

    /* JADX INFO: renamed from: i */
    public final FqName f1616i;

    public DeserializedPackageMemberScope(PackageFragmentDescriptor packageDescriptor, C6538l proto, NameResolver nameResolver, BinaryVersion metadataVersion, DeserializedContainerSource2 deserializedContainerSource2, context components, String debugName, InterfaceC0107a<? extends Collection<Name2>> classNames) {
        Intrinsics.m19859f(packageDescriptor, "packageDescriptor");
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(metadataVersion, "metadataVersion");
        Intrinsics.m19859f(components, "components");
        Intrinsics.m19859f(debugName, "debugName");
        Intrinsics.m19859f(classNames, "classNames");
        C6546t c6546tM20583V = proto.m20583V();
        Intrinsics.m19858e(c6546tM20583V, "getTypeTable(...)");
        TypeTable typeTable = new TypeTable(c6546tM20583V);
        VersionRequirement.a aVar = VersionRequirement.f18885b;
        C6549w c6549wM20584X = proto.m20584X();
        Intrinsics.m19858e(c6549wM20584X, "getVersionRequirementTable(...)");
        context2 context2VarM1282a = components.m1282a(packageDescriptor, nameResolver, typeTable, aVar.m22410a(c6549wM20584X), metadataVersion, deserializedContainerSource2);
        List<C6535i> listM20576O = proto.m20576O();
        Intrinsics.m19858e(listM20576O, "getFunctionList(...)");
        List<C6540n> listM20579R = proto.m20579R();
        Intrinsics.m19858e(listM20579R, "getPropertyList(...)");
        List<C6544r> listM20582U = proto.m20582U();
        Intrinsics.m19858e(listM20582U, "getTypeAliasList(...)");
        super(context2VarM1282a, listM20576O, listM20579R, listM20582U, classNames);
        this.f1614g = packageDescriptor;
        this.f1615h = debugName;
        this.f1616i = packageDescriptor.mo5767d();
    }

    @Override // p062G7.DeserializedMemberScope, p017B7.MemberScopeImpl, p017B7.ResolutionScope
    /* JADX INFO: renamed from: e */
    public ClassifierDescriptor mo386e(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        m1921z(name, location);
        return super.mo386e(name, location);
    }

    @Override // p062G7.DeserializedMemberScope
    /* JADX INFO: renamed from: i */
    public void mo1825i(Collection<DeclarationDescriptor> result, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(result, "result");
        Intrinsics.m19859f(nameFilter, "nameFilter");
    }

    @Override // p062G7.DeserializedMemberScope
    /* JADX INFO: renamed from: m */
    public ClassId mo1828m(Name2 name) {
        Intrinsics.m19859f(name, "name");
        return new ClassId(this.f1616i, name);
    }

    @Override // p062G7.DeserializedMemberScope
    /* JADX INFO: renamed from: s */
    public Set<Name2> mo1829s() {
        return Sets2.m22029d();
    }

    @Override // p062G7.DeserializedMemberScope
    /* JADX INFO: renamed from: t */
    public Set<Name2> mo1830t() {
        return Sets2.m22029d();
    }

    public String toString() {
        return this.f1615h;
    }

    @Override // p062G7.DeserializedMemberScope
    /* JADX INFO: renamed from: u */
    public Set<Name2> mo1831u() {
        return Sets2.m22029d();
    }

    @Override // p062G7.DeserializedMemberScope
    /* JADX INFO: renamed from: w */
    public boolean mo1866w(Name2 name) {
        Intrinsics.m19859f(name, "name");
        if (!super.mo1866w(name)) {
            Iterable<ClassDescriptorFactory> iterableM1293l = m1862p().m1313c().m1293l();
            if (!(iterableM1293l instanceof Collection) || !((Collection) iterableM1293l).isEmpty()) {
                Iterator<ClassDescriptorFactory> it = iterableM1293l.iterator();
                while (it.hasNext()) {
                    if (it.next().mo5224a(this.f1616i, name)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p017B7.MemberScopeImpl, p017B7.ResolutionScope
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public List<DeclarationDescriptor> mo388g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        Collection<DeclarationDescriptor> collectionM1859j = m1859j(kindFilter, nameFilter, LookupLocation3.WHEN_GET_ALL_DESCRIPTORS);
        Iterable<ClassDescriptorFactory> iterableM1293l = m1862p().m1313c().m1293l();
        ArrayList arrayList = new ArrayList();
        Iterator<ClassDescriptorFactory> it = iterableM1293l.iterator();
        while (it.hasNext()) {
            MutableCollections.m22341C(arrayList, it.next().mo5225b(this.f1616i));
        }
        return _Collections.m21882H0(collectionM1859j, arrayList);
    }

    /* JADX INFO: renamed from: z */
    public void m1921z(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        utils4.m8299b(m1862p().m1313c().m1297p(), location, this.f1614g, name);
    }
}

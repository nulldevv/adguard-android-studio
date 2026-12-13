package p489t8;

import java.util.Collection;
import java.util.List;
import p008A7.KProperty4;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassKind;
import p098J7.ClassifierDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.SimpleFunctionDescriptor;
import p109K8.SmartList;
import p178R7.LookupLocation2;
import p334f7.Collections4;
import p334f7._Collections;
import p368i8.Name2;
import p412m8.DescriptorFactory;
import p488t7.InterfaceC10177a;
import p553z8.StorageManager;
import p553z8.storage5;
import p553z8.storage7;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: t8.l, reason: use source file name */
/* JADX INFO: compiled from: StaticScopeForKotlinEnum.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class StaticScopeForKotlinEnum extends MemberScopeImpl {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ KProperty4<Object>[] f40054f = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(StaticScopeForKotlinEnum.class), "functions", "getFunctions()Ljava/util/List;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(StaticScopeForKotlinEnum.class), "properties", "getProperties()Ljava/util/List;"))};

    /* JADX INFO: renamed from: b */
    public final ClassDescriptor f40055b;

    /* JADX INFO: renamed from: c */
    public final boolean f40056c;

    /* JADX INFO: renamed from: d */
    public final storage5 f40057d;

    /* JADX INFO: renamed from: e */
    public final storage5 f40058e;

    /* JADX INFO: renamed from: t8.l$a */
    /* JADX INFO: compiled from: StaticScopeForKotlinEnum.kt */
    public static final class a extends Lambda implements InterfaceC10177a<List<? extends SimpleFunctionDescriptor>> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends SimpleFunctionDescriptor> invoke() {
            return Collections4.m28627p(DescriptorFactory.m35154g(StaticScopeForKotlinEnum.this.f40055b), DescriptorFactory.m35155h(StaticScopeForKotlinEnum.this.f40055b));
        }
    }

    /* JADX INFO: renamed from: t8.l$b */
    /* JADX INFO: compiled from: StaticScopeForKotlinEnum.kt */
    public static final class b extends Lambda implements InterfaceC10177a<List<? extends PropertyDescriptor2>> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends PropertyDescriptor2> invoke() {
            return StaticScopeForKotlinEnum.this.f40056c ? Collections4.m28628q(DescriptorFactory.m35153f(StaticScopeForKotlinEnum.this.f40055b)) : Collections4.m28624m();
        }
    }

    public StaticScopeForKotlinEnum(StorageManager storageManager, ClassDescriptor containingClass, boolean z9) {
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(containingClass, "containingClass");
        this.f40055b = containingClass;
        this.f40056c = z9;
        containingClass.mo4438j();
        ClassKind classKind = ClassKind.CLASS;
        this.f40057d = storageManager.mo40849f(new a());
        this.f40058e = storageManager.mo40849f(new b());
    }

    @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: a */
    public Collection<PropertyDescriptor2> mo1452a(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        List<PropertyDescriptor2> listM38228n = m38228n();
        SmartList smartList = new SmartList();
        for (Object obj : listM38228n) {
            if (Intrinsics3.m34262b(((PropertyDescriptor2) obj).getName(), name)) {
                smartList.add(obj);
            }
        }
        return smartList;
    }

    @Override // p489t8.MemberScopeImpl, p489t8.ResolutionScope
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ ClassifierDescriptor mo1456e(Name2 name2, LookupLocation2 lookupLocation2) {
        return (ClassifierDescriptor) m38224j(name2, lookupLocation2);
    }

    /* JADX INFO: renamed from: j */
    public Void m38224j(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        return null;
    }

    @Override // p489t8.MemberScopeImpl, p489t8.ResolutionScope
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public List<CallableMemberDescriptor> mo1458g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(kindFilter, "kindFilter");
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        return _Collections.m28174H0(m38227m(), m38228n());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p489t8.MemberScopeImpl, p489t8.MemberScope3
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public SmartList<SimpleFunctionDescriptor> mo1454c(Name2 name, LookupLocation2 location) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(location, "location");
        List<SimpleFunctionDescriptor> listM38227m = m38227m();
        SmartList<SimpleFunctionDescriptor> smartList = new SmartList<>();
        for (Object obj : listM38227m) {
            if (Intrinsics3.m34262b(((SimpleFunctionDescriptor) obj).getName(), name)) {
                smartList.add(obj);
            }
        }
        return smartList;
    }

    /* JADX INFO: renamed from: m */
    public final List<SimpleFunctionDescriptor> m38227m() {
        return (List) storage7.m40888a(this.f40057d, this, f40054f[0]);
    }

    /* JADX INFO: renamed from: n */
    public final List<PropertyDescriptor2> m38228n() {
        return (List) storage7.m40888a(this.f40058e, this, f40054f[1]);
    }
}

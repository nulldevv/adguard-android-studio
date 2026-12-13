package p017B7;

import java.util.Collection;
import java.util.List;
import p016B6.InterfaceC0107a;
import p071H7.StorageManager;
import p071H7.storage5;
import p071H7.storage7;
import p079I6.KProperty4;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassKind;
import p160R6.ClassifierDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.SimpleFunctionDescriptor;
import p170S7.SmartList;
import p232Z6.LookupLocation2;
import p386n6.Collections5;
import p386n6._Collections;
import p417q7.Name2;
import p457u7.DescriptorFactory;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: B7.l, reason: use source file name */
/* JADX INFO: compiled from: StaticScopeForKotlinEnum.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class StaticScopeForKotlinEnum extends MemberScopeImpl {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ KProperty4<Object>[] f337f = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(StaticScopeForKotlinEnum.class), "functions", "getFunctions()Ljava/util/List;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(StaticScopeForKotlinEnum.class), "properties", "getProperties()Ljava/util/List;"))};

    /* JADX INFO: renamed from: b */
    public final ClassDescriptor f338b;

    /* JADX INFO: renamed from: c */
    public final boolean f339c;

    /* JADX INFO: renamed from: d */
    public final storage5 f340d;

    /* JADX INFO: renamed from: e */
    public final storage5 f341e;

    /* JADX INFO: renamed from: B7.l$a */
    /* JADX INFO: compiled from: StaticScopeForKotlinEnum.kt */
    public static final class a extends Lambda implements InterfaceC0107a<List<? extends SimpleFunctionDescriptor>> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends SimpleFunctionDescriptor> invoke() {
            return Collections5.m22328p(DescriptorFactory.m25281g(StaticScopeForKotlinEnum.this.f338b), DescriptorFactory.m25282h(StaticScopeForKotlinEnum.this.f338b));
        }
    }

    /* JADX INFO: renamed from: B7.l$b */
    /* JADX INFO: compiled from: StaticScopeForKotlinEnum.kt */
    public static final class b extends Lambda implements InterfaceC0107a<List<? extends PropertyDescriptor2>> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends PropertyDescriptor2> invoke() {
            return StaticScopeForKotlinEnum.this.f339c ? Collections5.m22329q(DescriptorFactory.m25280f(StaticScopeForKotlinEnum.this.f338b)) : Collections5.m22325m();
        }
    }

    public StaticScopeForKotlinEnum(StorageManager storageManager, ClassDescriptor containingClass, boolean z9) {
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(containingClass, "containingClass");
        this.f338b = containingClass;
        this.f339c = z9;
        containingClass.mo1812j();
        ClassKind classKind = ClassKind.CLASS;
        this.f340d = storageManager.mo2302a(new a());
        this.f341e = storageManager.mo2302a(new b());
    }

    @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: c */
    public Collection<PropertyDescriptor2> mo384c(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        List<PropertyDescriptor2> listM440n = m440n();
        SmartList smartList = new SmartList();
        for (Object obj : listM440n) {
            if (Intrinsics.m19854a(((PropertyDescriptor2) obj).getName(), name)) {
                smartList.add(obj);
            }
        }
        return smartList;
    }

    @Override // p017B7.MemberScopeImpl, p017B7.ResolutionScope
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ ClassifierDescriptor mo386e(Name2 name2, LookupLocation2 lookupLocation2) {
        return (ClassifierDescriptor) m436j(name2, lookupLocation2);
    }

    /* JADX INFO: renamed from: j */
    public Void m436j(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        return null;
    }

    @Override // p017B7.MemberScopeImpl, p017B7.ResolutionScope
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public List<CallableMemberDescriptor> mo388g(MemberScope2 kindFilter, Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(kindFilter, "kindFilter");
        Intrinsics.m19859f(nameFilter, "nameFilter");
        return _Collections.m21882H0(m439m(), m440n());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p017B7.MemberScopeImpl, p017B7.MemberScope3
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public SmartList<SimpleFunctionDescriptor> mo382a(Name2 name, LookupLocation2 location) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(location, "location");
        List<SimpleFunctionDescriptor> listM439m = m439m();
        SmartList<SimpleFunctionDescriptor> smartList = new SmartList<>();
        for (Object obj : listM439m) {
            if (Intrinsics.m19854a(((SimpleFunctionDescriptor) obj).getName(), name)) {
                smartList.add(obj);
            }
        }
        return smartList;
    }

    /* JADX INFO: renamed from: m */
    public final List<SimpleFunctionDescriptor> m439m() {
        return (List) storage7.m2346a(this.f340d, this, f337f[0]);
    }

    /* JADX INFO: renamed from: n */
    public final List<PropertyDescriptor2> m440n() {
        return (List) storage7.m2346a(this.f341e, this, f337f[1]);
    }
}

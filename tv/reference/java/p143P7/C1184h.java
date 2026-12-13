package p143P7;

import java.util.Arrays;
import java.util.Collection;
import p160R6.FunctionDescriptor;
import p197V7.Regex4;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: P7.h */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C1184h {

    /* JADX INFO: renamed from: a */
    public final Name2 f4488a;

    /* JADX INFO: renamed from: b */
    public final Regex4 f4489b;

    /* JADX INFO: renamed from: c */
    public final Collection<Name2> f4490c;

    /* JADX INFO: renamed from: d */
    public final Function1<FunctionDescriptor, String> f4491d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC1182f[] f4492e;

    /* JADX INFO: renamed from: P7.h$a */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends Lambda implements Function1 {

        /* JADX INFO: renamed from: e */
        public static final a f4493e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(FunctionDescriptor functionDescriptor) {
            Intrinsics.m19859f(functionDescriptor, "$this$null");
            return null;
        }
    }

    /* JADX INFO: renamed from: P7.h$b */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends Lambda implements Function1 {

        /* JADX INFO: renamed from: e */
        public static final b f4494e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(FunctionDescriptor functionDescriptor) {
            Intrinsics.m19859f(functionDescriptor, "$this$null");
            return null;
        }
    }

    /* JADX INFO: renamed from: P7.h$c */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class c extends Lambda implements Function1 {

        /* JADX INFO: renamed from: e */
        public static final c f4495e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(FunctionDescriptor functionDescriptor) {
            Intrinsics.m19859f(functionDescriptor, "$this$null");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1184h(Name2 name2, Regex4 regex4, Collection<Name2> collection, Function1<? super FunctionDescriptor, String> function1, InterfaceC1182f... interfaceC1182fArr) {
        this.f4488a = name2;
        this.f4489b = regex4;
        this.f4490c = collection;
        this.f4491d = function1;
        this.f4492e = interfaceC1182fArr;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC1183g m5274a(FunctionDescriptor functionDescriptor) {
        Intrinsics.m19859f(functionDescriptor, "functionDescriptor");
        for (InterfaceC1182f interfaceC1182f : this.f4492e) {
            String strMo5271b = interfaceC1182f.mo5271b(functionDescriptor);
            if (strMo5271b != null) {
                return new AbstractC1183g.b(strMo5271b);
            }
        }
        String strInvoke = this.f4491d.invoke(functionDescriptor);
        return strInvoke != null ? new AbstractC1183g.b(strInvoke) : AbstractC1183g.c.f4487b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5275b(FunctionDescriptor functionDescriptor) {
        Intrinsics.m19859f(functionDescriptor, "functionDescriptor");
        if (this.f4488a != null && !Intrinsics.m19854a(functionDescriptor.getName(), this.f4488a)) {
            return false;
        }
        if (this.f4489b != null) {
            String strM23597e = functionDescriptor.getName().m23597e();
            Intrinsics.m19858e(strM23597e, "asString(...)");
            if (!this.f4489b.m7021e(strM23597e)) {
                return false;
            }
        }
        Collection<Name2> collection = this.f4490c;
        return collection == null || collection.contains(functionDescriptor.getName());
    }

    public /* synthetic */ C1184h(Name2 name2, InterfaceC1182f[] interfaceC1182fArr, Function1 function1, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(name2, interfaceC1182fArr, (Function1<? super FunctionDescriptor, String>) ((i9 & 4) != 0 ? a.f4493e : function1));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1184h(Name2 name, InterfaceC1182f[] checks, Function1<? super FunctionDescriptor, String> additionalChecks) {
        this(name, (Regex4) null, (Collection<Name2>) null, additionalChecks, (InterfaceC1182f[]) Arrays.copyOf(checks, checks.length));
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(checks, "checks");
        Intrinsics.m19859f(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ C1184h(Regex4 regex4, InterfaceC1182f[] interfaceC1182fArr, Function1 function1, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(regex4, interfaceC1182fArr, (Function1<? super FunctionDescriptor, String>) ((i9 & 4) != 0 ? b.f4494e : function1));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1184h(Regex4 regex, InterfaceC1182f[] checks, Function1<? super FunctionDescriptor, String> additionalChecks) {
        this((Name2) null, regex, (Collection<Name2>) null, additionalChecks, (InterfaceC1182f[]) Arrays.copyOf(checks, checks.length));
        Intrinsics.m19859f(regex, "regex");
        Intrinsics.m19859f(checks, "checks");
        Intrinsics.m19859f(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ C1184h(Collection collection, InterfaceC1182f[] interfaceC1182fArr, Function1 function1, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((Collection<Name2>) collection, interfaceC1182fArr, (Function1<? super FunctionDescriptor, String>) ((i9 & 4) != 0 ? c.f4495e : function1));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1184h(Collection<Name2> nameList, InterfaceC1182f[] checks, Function1<? super FunctionDescriptor, String> additionalChecks) {
        this((Name2) null, (Regex4) null, nameList, additionalChecks, (InterfaceC1182f[]) Arrays.copyOf(checks, checks.length));
        Intrinsics.m19859f(nameList, "nameList");
        Intrinsics.m19859f(checks, "checks");
        Intrinsics.m19859f(additionalChecks, "additionalChecks");
    }
}

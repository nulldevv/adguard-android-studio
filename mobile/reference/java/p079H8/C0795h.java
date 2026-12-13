package p079H8;

import java.util.Arrays;
import java.util.Collection;
import p098J7.FunctionDescriptor;
import p139N8.Regex4;
import p368i8.Name2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: H8.h */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0795h {

    /* JADX INFO: renamed from: a */
    public final Name2 f3290a;

    /* JADX INFO: renamed from: b */
    public final Regex4 f3291b;

    /* JADX INFO: renamed from: c */
    public final Collection<Name2> f3292c;

    /* JADX INFO: renamed from: d */
    public final Function1<FunctionDescriptor, String> f3293d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC0793f[] f3294e;

    /* JADX INFO: renamed from: H8.h$a */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends Lambda implements Function1 {

        /* JADX INFO: renamed from: e */
        public static final a f3295e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(FunctionDescriptor functionDescriptor) {
            Intrinsics3.m34267g(functionDescriptor, "$this$null");
            return null;
        }
    }

    /* JADX INFO: renamed from: H8.h$b */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends Lambda implements Function1 {

        /* JADX INFO: renamed from: e */
        public static final b f3296e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(FunctionDescriptor functionDescriptor) {
            Intrinsics3.m34267g(functionDescriptor, "$this$null");
            return null;
        }
    }

    /* JADX INFO: renamed from: H8.h$c */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class c extends Lambda implements Function1 {

        /* JADX INFO: renamed from: e */
        public static final c f3297e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(FunctionDescriptor functionDescriptor) {
            Intrinsics3.m34267g(functionDescriptor, "$this$null");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0795h(Name2 name2, Regex4 regex4, Collection<Name2> collection, Function1<? super FunctionDescriptor, String> function1, InterfaceC0793f... interfaceC0793fArr) {
        this.f3290a = name2;
        this.f3291b = regex4;
        this.f3292c = collection;
        this.f3293d = function1;
        this.f3294e = interfaceC0793fArr;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC0794g m4477a(FunctionDescriptor functionDescriptor) {
        Intrinsics3.m34267g(functionDescriptor, "functionDescriptor");
        for (InterfaceC0793f interfaceC0793f : this.f3294e) {
            String strMo4473a = interfaceC0793f.mo4473a(functionDescriptor);
            if (strMo4473a != null) {
                return new AbstractC0794g.b(strMo4473a);
            }
        }
        String strInvoke = this.f3293d.invoke(functionDescriptor);
        return strInvoke != null ? new AbstractC0794g.b(strInvoke) : AbstractC0794g.c.f3289b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4478b(FunctionDescriptor functionDescriptor) {
        Intrinsics3.m34267g(functionDescriptor, "functionDescriptor");
        if (this.f3290a != null && !Intrinsics3.m34262b(functionDescriptor.getName(), this.f3290a)) {
            return false;
        }
        if (this.f3291b != null) {
            String strM29900d = functionDescriptor.getName().m29900d();
            Intrinsics3.m34266f(strM29900d, "asString(...)");
            if (!this.f3291b.m8871e(strM29900d)) {
                return false;
            }
        }
        Collection<Name2> collection = this.f3292c;
        return collection == null || collection.contains(functionDescriptor.getName());
    }

    public /* synthetic */ C0795h(Name2 name2, InterfaceC0793f[] interfaceC0793fArr, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(name2, interfaceC0793fArr, (Function1<? super FunctionDescriptor, String>) ((i10 & 4) != 0 ? a.f3295e : function1));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0795h(Name2 name, InterfaceC0793f[] checks, Function1<? super FunctionDescriptor, String> additionalChecks) {
        this(name, (Regex4) null, (Collection<Name2>) null, additionalChecks, (InterfaceC0793f[]) Arrays.copyOf(checks, checks.length));
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(checks, "checks");
        Intrinsics3.m34267g(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ C0795h(Regex4 regex4, InterfaceC0793f[] interfaceC0793fArr, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(regex4, interfaceC0793fArr, (Function1<? super FunctionDescriptor, String>) ((i10 & 4) != 0 ? b.f3296e : function1));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0795h(Regex4 regex, InterfaceC0793f[] checks, Function1<? super FunctionDescriptor, String> additionalChecks) {
        this((Name2) null, regex, (Collection<Name2>) null, additionalChecks, (InterfaceC0793f[]) Arrays.copyOf(checks, checks.length));
        Intrinsics3.m34267g(regex, "regex");
        Intrinsics3.m34267g(checks, "checks");
        Intrinsics3.m34267g(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ C0795h(Collection collection, InterfaceC0793f[] interfaceC0793fArr, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((Collection<Name2>) collection, interfaceC0793fArr, (Function1<? super FunctionDescriptor, String>) ((i10 & 4) != 0 ? c.f3297e : function1));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0795h(Collection<Name2> nameList, InterfaceC0793f[] checks, Function1<? super FunctionDescriptor, String> additionalChecks) {
        this((Name2) null, (Regex4) null, nameList, additionalChecks, (InterfaceC0793f[]) Arrays.copyOf(checks, checks.length));
        Intrinsics3.m34267g(nameList, "nameList");
        Intrinsics3.m34267g(checks, "checks");
        Intrinsics3.m34267g(additionalChecks, "additionalChecks");
    }
}

package p079H8;

import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p068G7.KotlinBuiltIns;
import p098J7.FunctionDescriptor;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: H8.r */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0805r implements InterfaceC0793f {

    /* JADX INFO: renamed from: a */
    public final String f3367a;

    /* JADX INFO: renamed from: b */
    public final Function1<KotlinBuiltIns, KotlinType2> f3368b;

    /* JADX INFO: renamed from: c */
    public final String f3369c;

    /* JADX INFO: renamed from: H8.r$a */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends AbstractC0805r {

        /* JADX INFO: renamed from: d */
        public static final a f3370d = new a();

        /* JADX INFO: renamed from: H8.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: modifierChecks.kt */
        public static final class C10900a extends Lambda implements Function1<KotlinBuiltIns, KotlinType2> {

            /* JADX INFO: renamed from: e */
            public static final C10900a f3371e = new C10900a();

            public C10900a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final KotlinType2 invoke(KotlinBuiltIns kotlinBuiltIns) {
                Intrinsics3.m34267g(kotlinBuiltIns, "$this$null");
                KotlinType4 kotlinType4M3990n = kotlinBuiltIns.m3990n();
                Intrinsics3.m34266f(kotlinType4M3990n, "getBooleanType(...)");
                return kotlinType4M3990n;
            }
        }

        public a() {
            super("Boolean", C10900a.f3371e, null);
        }
    }

    /* JADX INFO: renamed from: H8.r$b */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends AbstractC0805r {

        /* JADX INFO: renamed from: d */
        public static final b f3372d = new b();

        /* JADX INFO: renamed from: H8.r$b$a */
        /* JADX INFO: compiled from: modifierChecks.kt */
        public static final class a extends Lambda implements Function1<KotlinBuiltIns, KotlinType2> {

            /* JADX INFO: renamed from: e */
            public static final a f3373e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final KotlinType2 invoke(KotlinBuiltIns kotlinBuiltIns) {
                Intrinsics3.m34267g(kotlinBuiltIns, "$this$null");
                KotlinType4 kotlinType4M3961D = kotlinBuiltIns.m3961D();
                Intrinsics3.m34266f(kotlinType4M3961D, "getIntType(...)");
                return kotlinType4M3961D;
            }
        }

        public b() {
            super("Int", a.f3373e, null);
        }
    }

    /* JADX INFO: renamed from: H8.r$c */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class c extends AbstractC0805r {

        /* JADX INFO: renamed from: d */
        public static final c f3374d = new c();

        /* JADX INFO: renamed from: H8.r$c$a */
        /* JADX INFO: compiled from: modifierChecks.kt */
        public static final class a extends Lambda implements Function1<KotlinBuiltIns, KotlinType2> {

            /* JADX INFO: renamed from: e */
            public static final a f3375e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final KotlinType2 invoke(KotlinBuiltIns kotlinBuiltIns) {
                Intrinsics3.m34267g(kotlinBuiltIns, "$this$null");
                KotlinType4 kotlinType4M3981Z = kotlinBuiltIns.m3981Z();
                Intrinsics3.m34266f(kotlinType4M3981Z, "getUnitType(...)");
                return kotlinType4M3981Z;
            }
        }

        public c() {
            super("Unit", a.f3375e, null);
        }
    }

    public /* synthetic */ AbstractC0805r(String str, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, function1);
    }

    @Override // p079H8.InterfaceC0793f
    /* JADX INFO: renamed from: a */
    public String mo4473a(FunctionDescriptor functionDescriptor) {
        return InterfaceC0793f.a.m4475a(this, functionDescriptor);
    }

    @Override // p079H8.InterfaceC0793f
    /* JADX INFO: renamed from: b */
    public boolean mo4474b(FunctionDescriptor functionDescriptor) {
        Intrinsics3.m34267g(functionDescriptor, "functionDescriptor");
        return Intrinsics3.m34262b(functionDescriptor.getReturnType(), this.f3368b.invoke(DescriptorUtils2.m37637j(functionDescriptor)));
    }

    @Override // p079H8.InterfaceC0793f
    public String getDescription() {
        return this.f3369c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC0805r(String str, Function1<? super KotlinBuiltIns, ? extends KotlinType2> function1) {
        this.f3367a = str;
        this.f3368b = function1;
        this.f3369c = "must return " + str;
    }
}

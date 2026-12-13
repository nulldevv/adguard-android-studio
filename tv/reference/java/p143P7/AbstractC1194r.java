package p143P7;

import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p133O6.KotlinBuiltIns;
import p160R6.FunctionDescriptor;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: P7.r */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1194r implements InterfaceC1182f {

    /* JADX INFO: renamed from: a */
    public final String f4565a;

    /* JADX INFO: renamed from: b */
    public final Function1<KotlinBuiltIns, KotlinType2> f4566b;

    /* JADX INFO: renamed from: c */
    public final String f4567c;

    /* JADX INFO: renamed from: P7.r$a */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends AbstractC1194r {

        /* JADX INFO: renamed from: d */
        public static final a f4568d = new a();

        /* JADX INFO: renamed from: P7.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: modifierChecks.kt */
        public static final class C7710a extends Lambda implements Function1<KotlinBuiltIns, KotlinType2> {

            /* JADX INFO: renamed from: e */
            public static final C7710a f4569e = new C7710a();

            public C7710a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final KotlinType2 invoke(KotlinBuiltIns kotlinBuiltIns) {
                Intrinsics.m19859f(kotlinBuiltIns, "$this$null");
                KotlinType4 kotlinType4M4931n = kotlinBuiltIns.m4931n();
                Intrinsics.m19858e(kotlinType4M4931n, "getBooleanType(...)");
                return kotlinType4M4931n;
            }
        }

        public a() {
            super("Boolean", C7710a.f4569e, null);
        }
    }

    /* JADX INFO: renamed from: P7.r$b */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends AbstractC1194r {

        /* JADX INFO: renamed from: d */
        public static final b f4570d = new b();

        /* JADX INFO: renamed from: P7.r$b$a */
        /* JADX INFO: compiled from: modifierChecks.kt */
        public static final class a extends Lambda implements Function1<KotlinBuiltIns, KotlinType2> {

            /* JADX INFO: renamed from: e */
            public static final a f4571e = new a();

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final KotlinType2 invoke(KotlinBuiltIns kotlinBuiltIns) {
                Intrinsics.m19859f(kotlinBuiltIns, "$this$null");
                KotlinType4 kotlinType4M4902D = kotlinBuiltIns.m4902D();
                Intrinsics.m19858e(kotlinType4M4902D, "getIntType(...)");
                return kotlinType4M4902D;
            }
        }

        public b() {
            super("Int", a.f4571e, null);
        }
    }

    /* JADX INFO: renamed from: P7.r$c */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class c extends AbstractC1194r {

        /* JADX INFO: renamed from: d */
        public static final c f4572d = new c();

        /* JADX INFO: renamed from: P7.r$c$a */
        /* JADX INFO: compiled from: modifierChecks.kt */
        public static final class a extends Lambda implements Function1<KotlinBuiltIns, KotlinType2> {

            /* JADX INFO: renamed from: e */
            public static final a f4573e = new a();

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final KotlinType2 invoke(KotlinBuiltIns kotlinBuiltIns) {
                Intrinsics.m19859f(kotlinBuiltIns, "$this$null");
                KotlinType4 kotlinType4M4922Z = kotlinBuiltIns.m4922Z();
                Intrinsics.m19858e(kotlinType4M4922Z, "getUnitType(...)");
                return kotlinType4M4922Z;
            }
        }

        public c() {
            super("Unit", a.f4573e, null);
        }
    }

    public /* synthetic */ AbstractC1194r(String str, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, function1);
    }

    @Override // p143P7.InterfaceC1182f
    /* JADX INFO: renamed from: a */
    public boolean mo5270a(FunctionDescriptor functionDescriptor) {
        Intrinsics.m19859f(functionDescriptor, "functionDescriptor");
        return Intrinsics.m19854a(functionDescriptor.getReturnType(), this.f4566b.invoke(DescriptorUtils2.m26262j(functionDescriptor)));
    }

    @Override // p143P7.InterfaceC1182f
    /* JADX INFO: renamed from: b */
    public String mo5271b(FunctionDescriptor functionDescriptor) {
        return InterfaceC1182f.a.m5272a(this, functionDescriptor);
    }

    @Override // p143P7.InterfaceC1182f
    public String getDescription() {
        return this.f4567c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1194r(String str, Function1<? super KotlinBuiltIns, ? extends KotlinType2> function1) {
        this.f4565a = str;
        this.f4566b = function1;
        this.f4567c = "must return " + str;
    }
}

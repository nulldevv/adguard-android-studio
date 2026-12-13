package p079H8;

import p098J7.FunctionDescriptor;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H8.t */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0807t implements InterfaceC0793f {

    /* JADX INFO: renamed from: a */
    public final String f3379a;

    /* JADX INFO: renamed from: H8.t$a */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends AbstractC0807t {

        /* JADX INFO: renamed from: b */
        public final int f3380b;

        public a(int i10) {
            StringBuilder sb = new StringBuilder();
            sb.append("must have at least ");
            sb.append(i10);
            sb.append(" value parameter");
            sb.append(i10 > 1 ? "s" : "");
            super(sb.toString(), null);
            this.f3380b = i10;
        }

        @Override // p079H8.InterfaceC0793f
        /* JADX INFO: renamed from: b */
        public boolean mo4474b(FunctionDescriptor functionDescriptor) {
            Intrinsics3.m34267g(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo1444i().size() >= this.f3380b;
        }
    }

    /* JADX INFO: renamed from: H8.t$b */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends AbstractC0807t {

        /* JADX INFO: renamed from: b */
        public final int f3381b;

        public b(int i10) {
            super("must have exactly " + i10 + " value parameters", null);
            this.f3381b = i10;
        }

        @Override // p079H8.InterfaceC0793f
        /* JADX INFO: renamed from: b */
        public boolean mo4474b(FunctionDescriptor functionDescriptor) {
            Intrinsics3.m34267g(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo1444i().size() == this.f3381b;
        }
    }

    /* JADX INFO: renamed from: H8.t$c */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class c extends AbstractC0807t {

        /* JADX INFO: renamed from: b */
        public static final c f3382b = new c();

        public c() {
            super("must have no value parameters", null);
        }

        @Override // p079H8.InterfaceC0793f
        /* JADX INFO: renamed from: b */
        public boolean mo4474b(FunctionDescriptor functionDescriptor) {
            Intrinsics3.m34267g(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo1444i().isEmpty();
        }
    }

    /* JADX INFO: renamed from: H8.t$d */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class d extends AbstractC0807t {

        /* JADX INFO: renamed from: b */
        public static final d f3383b = new d();

        public d() {
            super("must have a single value parameter", null);
        }

        @Override // p079H8.InterfaceC0793f
        /* JADX INFO: renamed from: b */
        public boolean mo4474b(FunctionDescriptor functionDescriptor) {
            Intrinsics3.m34267g(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo1444i().size() == 1;
        }
    }

    public /* synthetic */ AbstractC0807t(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // p079H8.InterfaceC0793f
    /* JADX INFO: renamed from: a */
    public String mo4473a(FunctionDescriptor functionDescriptor) {
        return InterfaceC0793f.a.m4475a(this, functionDescriptor);
    }

    @Override // p079H8.InterfaceC0793f
    public String getDescription() {
        return this.f3379a;
    }

    public AbstractC0807t(String str) {
        this.f3379a = str;
    }
}

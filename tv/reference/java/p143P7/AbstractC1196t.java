package p143P7;

import p160R6.FunctionDescriptor;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P7.t */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1196t implements InterfaceC1182f {

    /* JADX INFO: renamed from: a */
    public final String f4577a;

    /* JADX INFO: renamed from: P7.t$a */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends AbstractC1196t {

        /* JADX INFO: renamed from: b */
        public final int f4578b;

        public a(int i9) {
            StringBuilder sb = new StringBuilder();
            sb.append("must have at least ");
            sb.append(i9);
            sb.append(" value parameter");
            sb.append(i9 > 1 ? "s" : "");
            super(sb.toString(), null);
            this.f4578b = i9;
        }

        @Override // p143P7.InterfaceC1182f
        /* JADX INFO: renamed from: a */
        public boolean mo5270a(FunctionDescriptor functionDescriptor) {
            Intrinsics.m19859f(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo3437i().size() >= this.f4578b;
        }
    }

    /* JADX INFO: renamed from: P7.t$b */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends AbstractC1196t {

        /* JADX INFO: renamed from: b */
        public final int f4579b;

        public b(int i9) {
            super("must have exactly " + i9 + " value parameters", null);
            this.f4579b = i9;
        }

        @Override // p143P7.InterfaceC1182f
        /* JADX INFO: renamed from: a */
        public boolean mo5270a(FunctionDescriptor functionDescriptor) {
            Intrinsics.m19859f(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo3437i().size() == this.f4579b;
        }
    }

    /* JADX INFO: renamed from: P7.t$c */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class c extends AbstractC1196t {

        /* JADX INFO: renamed from: b */
        public static final c f4580b = new c();

        public c() {
            super("must have no value parameters", null);
        }

        @Override // p143P7.InterfaceC1182f
        /* JADX INFO: renamed from: a */
        public boolean mo5270a(FunctionDescriptor functionDescriptor) {
            Intrinsics.m19859f(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo3437i().isEmpty();
        }
    }

    /* JADX INFO: renamed from: P7.t$d */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class d extends AbstractC1196t {

        /* JADX INFO: renamed from: b */
        public static final d f4581b = new d();

        public d() {
            super("must have a single value parameter", null);
        }

        @Override // p143P7.InterfaceC1182f
        /* JADX INFO: renamed from: a */
        public boolean mo5270a(FunctionDescriptor functionDescriptor) {
            Intrinsics.m19859f(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo3437i().size() == 1;
        }
    }

    public /* synthetic */ AbstractC1196t(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // p143P7.InterfaceC1182f
    /* JADX INFO: renamed from: b */
    public String mo5271b(FunctionDescriptor functionDescriptor) {
        return InterfaceC1182f.a.m5272a(this, functionDescriptor);
    }

    @Override // p143P7.InterfaceC1182f
    public String getDescription() {
        return this.f4577a;
    }

    public AbstractC1196t(String str) {
        this.f4577a = str;
    }
}

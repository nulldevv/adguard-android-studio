package p143P7;

import p160R6.FunctionDescriptor;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P7.k */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1187k implements InterfaceC1182f {

    /* JADX INFO: renamed from: a */
    public final String f4499a;

    /* JADX INFO: renamed from: P7.k$a */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends AbstractC1187k {

        /* JADX INFO: renamed from: b */
        public static final a f4500b = new a();

        public a() {
            super("must be a member function", null);
        }

        @Override // p143P7.InterfaceC1182f
        /* JADX INFO: renamed from: a */
        public boolean mo5270a(FunctionDescriptor functionDescriptor) {
            Intrinsics.m19859f(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo3433b0() != null;
        }
    }

    /* JADX INFO: renamed from: P7.k$b */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends AbstractC1187k {

        /* JADX INFO: renamed from: b */
        public static final b f4501b = new b();

        public b() {
            super("must be a member or an extension function", null);
        }

        @Override // p143P7.InterfaceC1182f
        /* JADX INFO: renamed from: a */
        public boolean mo5270a(FunctionDescriptor functionDescriptor) {
            Intrinsics.m19859f(functionDescriptor, "functionDescriptor");
            return (functionDescriptor.mo3433b0() == null && functionDescriptor.mo3436h0() == null) ? false : true;
        }
    }

    public /* synthetic */ AbstractC1187k(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // p143P7.InterfaceC1182f
    /* JADX INFO: renamed from: b */
    public String mo5271b(FunctionDescriptor functionDescriptor) {
        return InterfaceC1182f.a.m5272a(this, functionDescriptor);
    }

    @Override // p143P7.InterfaceC1182f
    public String getDescription() {
        return this.f4499a;
    }

    public AbstractC1187k(String str) {
        this.f4499a = str;
    }
}

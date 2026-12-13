package p079H8;

import p098J7.FunctionDescriptor;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H8.k */
/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0798k implements InterfaceC0793f {

    /* JADX INFO: renamed from: a */
    public final String f3301a;

    /* JADX INFO: renamed from: H8.k$a */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends AbstractC0798k {

        /* JADX INFO: renamed from: b */
        public static final a f3302b = new a();

        public a() {
            super("must be a member function", null);
        }

        @Override // p079H8.InterfaceC0793f
        /* JADX INFO: renamed from: b */
        public boolean mo4474b(FunctionDescriptor functionDescriptor) {
            Intrinsics3.m34267g(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo1439Z() != null;
        }
    }

    /* JADX INFO: renamed from: H8.k$b */
    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends AbstractC0798k {

        /* JADX INFO: renamed from: b */
        public static final b f3303b = new b();

        public b() {
            super("must be a member or an extension function", null);
        }

        @Override // p079H8.InterfaceC0793f
        /* JADX INFO: renamed from: b */
        public boolean mo4474b(FunctionDescriptor functionDescriptor) {
            Intrinsics3.m34267g(functionDescriptor, "functionDescriptor");
            return (functionDescriptor.mo1439Z() == null && functionDescriptor.mo1442e0() == null) ? false : true;
        }
    }

    public /* synthetic */ AbstractC0798k(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // p079H8.InterfaceC0793f
    /* JADX INFO: renamed from: a */
    public String mo4473a(FunctionDescriptor functionDescriptor) {
        return InterfaceC0793f.a.m4475a(this, functionDescriptor);
    }

    @Override // p079H8.InterfaceC0793f
    public String getDescription() {
        return this.f3301a;
    }

    public AbstractC0798k(String str) {
        this.f3301a = str;
    }
}

package p188S7;

import java.util.Map;
import p368i8.FqName;
import p368i8.FqNamesUtil;
import p553z8.LockBasedStorageManager;
import p553z8.storage4;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S7.E, reason: use source file name */
/* JADX INFO: compiled from: JavaNullabilityAnnotationSettings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaNullabilityAnnotationSettings2<T> implements JavaNullabilityAnnotationSettings<T> {

    /* JADX INFO: renamed from: b */
    public final Map<FqName, T> f9450b;

    /* JADX INFO: renamed from: c */
    public final LockBasedStorageManager f9451c;

    /* JADX INFO: renamed from: d */
    public final storage4<FqName, T> f9452d;

    /* JADX INFO: renamed from: S7.E$a */
    /* JADX INFO: compiled from: JavaNullabilityAnnotationSettings.kt */
    public static final class a extends Lambda implements Function1<FqName, T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ JavaNullabilityAnnotationSettings2<T> f9453e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(JavaNullabilityAnnotationSettings2<T> javaNullabilityAnnotationSettings2) {
            super(1);
            this.f9453e = javaNullabilityAnnotationSettings2;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final T invoke(FqName fqName) {
            Intrinsics3.m34264d(fqName);
            return (T) FqNamesUtil.m29888a(fqName, this.f9453e.m10866b());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JavaNullabilityAnnotationSettings2(Map<FqName, ? extends T> states) {
        Intrinsics3.m34267g(states, "states");
        this.f9450b = states;
        LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("Java nullability annotation states");
        this.f9451c = lockBasedStorageManager;
        storage4<FqName, T> storage4VarMo40852i = lockBasedStorageManager.mo40852i(new a(this));
        Intrinsics3.m34266f(storage4VarMo40852i, "createMemoizedFunctionWithNullableValues(...)");
        this.f9452d = storage4VarMo40852i;
    }

    @Override // p188S7.JavaNullabilityAnnotationSettings
    /* JADX INFO: renamed from: a */
    public T mo10864a(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        return this.f9452d.invoke(fqName);
    }

    /* JADX INFO: renamed from: b */
    public final Map<FqName, T> m10866b() {
        return this.f9450b;
    }
}

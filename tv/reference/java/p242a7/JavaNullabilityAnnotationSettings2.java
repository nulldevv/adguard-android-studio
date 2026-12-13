package p242a7;

import java.util.Map;
import p071H7.LockBasedStorageManager;
import p071H7.storage4;
import p417q7.FqName;
import p417q7.FqNamesUtil;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: a7.E, reason: use source file name */
/* JADX INFO: compiled from: JavaNullabilityAnnotationSettings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaNullabilityAnnotationSettings2<T> implements JavaNullabilityAnnotationSettings<T> {

    /* JADX INFO: renamed from: b */
    public final Map<FqName, T> f7014b;

    /* JADX INFO: renamed from: c */
    public final LockBasedStorageManager f7015c;

    /* JADX INFO: renamed from: d */
    public final storage4<FqName, T> f7016d;

    /* JADX INFO: renamed from: a7.E$a */
    /* JADX INFO: compiled from: JavaNullabilityAnnotationSettings.kt */
    public static final class a extends Lambda implements Function1<FqName, T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ JavaNullabilityAnnotationSettings2<T> f7017e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(JavaNullabilityAnnotationSettings2<T> javaNullabilityAnnotationSettings2) {
            super(1);
            this.f7017e = javaNullabilityAnnotationSettings2;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final T invoke(FqName fqName) {
            Intrinsics.m19856c(fqName);
            return (T) FqNamesUtil.m23585a(fqName, this.f7017e.m8737b());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JavaNullabilityAnnotationSettings2(Map<FqName, ? extends T> states) {
        Intrinsics.m19859f(states, "states");
        this.f7014b = states;
        LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("Java nullability annotation states");
        this.f7015c = lockBasedStorageManager;
        storage4<FqName, T> storage4VarMo2310i = lockBasedStorageManager.mo2310i(new a(this));
        Intrinsics.m19858e(storage4VarMo2310i, "createMemoizedFunctionWithNullableValues(...)");
        this.f7016d = storage4VarMo2310i;
    }

    @Override // p242a7.JavaNullabilityAnnotationSettings
    /* JADX INFO: renamed from: a */
    public T mo8735a(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        return this.f7016d.invoke(fqName);
    }

    /* JADX INFO: renamed from: b */
    public final Map<FqName, T> m8737b() {
        return this.f7014b;
    }
}

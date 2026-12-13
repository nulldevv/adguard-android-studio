package p568kotlin.jvm.internal;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Collection;
import p008A7.KCallable;
import p477s7.KotlinReflectionNotSupportedError;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: kotlin.jvm.internal.x, reason: use source file name */
/* JADX INFO: compiled from: PackageReference.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001e\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00190\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m34209d2 = {"Lkotlin/jvm/internal/x;", "Lkotlin/jvm/internal/e;", "Ljava/lang/Class;", "jClass", "", "moduleName", "<init>", "(Ljava/lang/Class;Ljava/lang/String;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "e", "Ljava/lang/Class;", "k", "()Ljava/lang/Class;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "", "LA7/c;", "a", "()Ljava/util/Collection;", "members", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PackageReference implements ClassBasedDeclarationContainer {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Class<?> jClass;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String moduleName;

    public PackageReference(Class<?> jClass, String moduleName) {
        Intrinsics3.m34267g(jClass, "jClass");
        Intrinsics3.m34267g(moduleName, "moduleName");
        this.jClass = jClass;
        this.moduleName = moduleName;
    }

    @Override // p008A7.KDeclarationContainer
    /* JADX INFO: renamed from: a */
    public Collection<KCallable<?>> mo222a() {
        throw new KotlinReflectionNotSupportedError();
    }

    public boolean equals(Object other) {
        return (other instanceof PackageReference) && Intrinsics3.m34262b(mo1960k(), ((PackageReference) other).mo1960k());
    }

    public int hashCode() {
        return mo1960k().hashCode();
    }

    @Override // p568kotlin.jvm.internal.ClassBasedDeclarationContainer
    /* JADX INFO: renamed from: k */
    public Class<?> mo1960k() {
        return this.jClass;
    }

    public String toString() {
        return mo1960k().toString() + " (Kotlin reflection is not available)";
    }
}

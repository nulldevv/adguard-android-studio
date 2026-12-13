package p506v3;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: v3.f, reason: use source file name */
/* JADX INFO: compiled from: DIDependencyNotFoundException.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lv3/f;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "scopeName", "className", "", "classHash", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "di_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DIDependencyNotFoundException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DIDependencyNotFoundException(String scopeName, String className, int i10) {
        super("Dependency for the class '" + className + "' (hash=" + i10 + ") hasn't been found, scope: " + scopeName);
        Intrinsics3.m34267g(scopeName, "scopeName");
        Intrinsics3.m34267g(className, "className");
    }
}

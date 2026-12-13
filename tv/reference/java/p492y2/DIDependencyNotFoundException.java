package p492y2;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y2.f, reason: use source file name */
/* JADX INFO: compiled from: DIDependencyNotFoundException.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"Ly2/f;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "scopeName", "className", "", "classHash", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "di_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DIDependencyNotFoundException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DIDependencyNotFoundException(String scopeName, String className, int i9) {
        super("Dependency for the class '" + className + "' (hash=" + i9 + ") hasn't been found, scope: " + scopeName);
        Intrinsics.m19859f(scopeName, "scopeName");
        Intrinsics.m19859f(className, "className");
    }
}

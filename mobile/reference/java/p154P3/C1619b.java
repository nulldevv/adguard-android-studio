package p154P3;

import java.io.IOException;
import p323e7.UninitializedPropertyAccessException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P3.b */
/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LP3/b;", "Ljava/io/IOException;", "Le7/D;", "e", "<init>", "(Le7/D;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C1619b extends IOException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1619b(UninitializedPropertyAccessException e10) {
        super("Base url was not specified: " + e10);
        Intrinsics3.m34267g(e10, "e");
    }
}

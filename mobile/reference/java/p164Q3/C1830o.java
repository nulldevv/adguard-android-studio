package p164Q3;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: Q3.o */
/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LQ3/o;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "statusCode", "<init>", "(I)V", "e", "I", "getStatusCode", "()I", "http_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C1830o extends Exception {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int statusCode;

    public C1830o(int i10) {
        super("Response status is " + i10);
        this.statusCode = i10;
    }
}

package p174T2;

import p522kotlin.Metadata;

/* JADX INFO: renamed from: T2.o */
/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LT2/o;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "statusCode", "<init>", "(I)V", "e", "I", "getStatusCode", "()I", "http_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C1475o extends Exception {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int statusCode;

    public C1475o(int i9) {
        super("Response status is " + i9);
        this.statusCode = i9;
    }
}

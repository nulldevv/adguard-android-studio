package p488x8;

import java.io.IOException;

/* JADX INFO: renamed from: x8.f1, reason: use source file name */
/* JADX INFO: compiled from: WireParseException.java */
/* JADX INFO: loaded from: classes3.dex */
public class WireParseException extends IOException {
    public WireParseException() {
    }

    public WireParseException(String str) {
        super(str);
    }

    public WireParseException(String str, Throwable th) {
        super(str);
        initCause(th);
    }
}

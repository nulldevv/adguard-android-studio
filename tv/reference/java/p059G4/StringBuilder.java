package p059G4;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G4.b, reason: use source file name */
/* JADX INFO: compiled from: StringBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"LG4/b;", "LG4/c;", "", "initialString", "<init>", "(Ljava/lang/String;)V", "()V", "", "value", "e", "(Ljava/lang/Object;)LG4/b;", "f", "()LG4/b;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class StringBuilder extends StringBuilderBase {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringBuilder(String initialString) {
        super(initialString);
        Intrinsics.m19859f(initialString, "initialString");
    }

    /* JADX INFO: renamed from: e */
    public final StringBuilder m1738e(Object value) {
        Intrinsics.m19859f(value, "value");
        m1740a(value);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final StringBuilder m1739f() {
        m1741b();
        return this;
    }

    public StringBuilder() {
        this("");
    }
}

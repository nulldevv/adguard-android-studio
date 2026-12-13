package p106K5;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K5.b, reason: use source file name */
/* JADX INFO: compiled from: StringBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"LK5/b;", "LK5/c;", "", "initialString", "<init>", "(Ljava/lang/String;)V", "()V", "", "value", "e", "(Ljava/lang/Object;)LK5/b;", "f", "()LK5/b;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class StringBuilder extends StringBuilderBase {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringBuilder(String initialString) {
        super(initialString);
        Intrinsics3.m34267g(initialString, "initialString");
    }

    /* JADX INFO: renamed from: e */
    public final StringBuilder m7199e(Object value) {
        Intrinsics3.m34267g(value, "value");
        m7201a(value);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final StringBuilder m7200f() {
        m7202b();
        return this;
    }

    public StringBuilder() {
        this("");
    }
}

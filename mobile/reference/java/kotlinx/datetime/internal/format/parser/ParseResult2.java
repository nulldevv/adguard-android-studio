package kotlinx.datetime.internal.format.parser;

import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.parser.ParseError, reason: use source file name */
/* JADX INFO: compiled from: ParseResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/internal/format/parser/ParseError;", "", "", "position", "Lkotlin/Function0;", "", "message", "<init>", "(ILt7/a;)V", "I", "getPosition", "()I", "Lt7/a;", "getMessage", "()Lt7/a;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ParseResult2 {
    private final InterfaceC10177a<String> message;
    private final int position;

    public ParseResult2(int i10, InterfaceC10177a<String> message) {
        Intrinsics3.m34267g(message, "message");
        this.position = i10;
        this.message = message;
    }

    public final InterfaceC10177a<String> getMessage() {
        return this.message;
    }

    public final int getPosition() {
        return this.position;
    }
}

package com.squareup.wire;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: com.squareup.wire.y, reason: use source file name */
/* JADX INFO: compiled from: Syntax.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m19802d2 = {"Lcom/squareup/wire/y;", "", "", TypedValues.Custom.S_STRING, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "Companion", "a", "PROTO_2", "PROTO_3", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum Syntax {
    PROTO_2("proto2"),
    PROTO_3("proto3");

    private final String string;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    Syntax(String str) {
        this.string = str;
    }

    public static EnumEntries<Syntax> getEntries() {
        return $ENTRIES;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.string;
    }
}

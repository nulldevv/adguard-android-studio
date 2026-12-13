package com.squareup.wire;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.squareup.wire.Message2;
import com.squareup.wire.Message2.a;
import java.io.Serializable;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.squareup.wire.n, reason: use source file name */
/* JADX INFO: compiled from: MessageSerializedForm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \u0010*\u0014\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001*\u0014\b\u0001\u0010\u0004*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u00020\u0005:\u0001\u0011B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m34209d2 = {"Lcom/squareup/wire/n;", "Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "Ljava/io/Serializable;", "", "bytes", "Ljava/lang/Class;", "messageClass", "<init>", "([BLjava/lang/Class;)V", "e", "[B", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Class;", "j", "a", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MessageSerializedForm<M extends Message2<M, B>, B extends Message2.a<M, B>> implements Serializable {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final byte[] bytes;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Class<M> messageClass;

    public MessageSerializedForm(byte[] bytes, Class<M> messageClass) {
        Intrinsics3.m34267g(bytes, "bytes");
        Intrinsics3.m34267g(messageClass, "messageClass");
        this.bytes = bytes;
        this.messageClass = messageClass;
    }
}

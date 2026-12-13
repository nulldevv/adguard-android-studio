package com.squareup.wire;

import com.squareup.wire.WireEnum;
import p047E6.C0482d;
import p477s7.JvmClassMapping;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: com.squareup.wire.c, reason: use source file name */
/* JADX INFO: compiled from: EnumAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B)\b\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\t\u0010\nB)\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\t\u0010\fB\u0017\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\t\u0010\rB\u001f\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u000eB\u0017\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\t\u0010\u000fB\u001f\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u001bJ\u0017\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0011\u001a\u00020\u0012H$¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m34209d2 = {"Lcom/squareup/wire/c;", "Lcom/squareup/wire/z;", "E", "Lcom/squareup/wire/q;", "Lkotlin/reflect/KClass;", "type", "Lcom/squareup/wire/y;", "syntax", "identity", "<init>", "(Lkotlin/reflect/KClass;Lcom/squareup/wire/y;Lcom/squareup/wire/z;)V", "Ljava/lang/Class;", "(Ljava/lang/Class;Lcom/squareup/wire/y;Lcom/squareup/wire/z;)V", "(Ljava/lang/Class;)V", "(Ljava/lang/Class;Lcom/squareup/wire/y;)V", "(Lkotlin/reflect/KClass;)V", "(Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V", "value", "", "encodedSize", "(Lcom/squareup/wire/z;)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "encode", "(Lcom/squareup/wire/u;Lcom/squareup/wire/z;)V", "Lcom/squareup/wire/w;", "(Lcom/squareup/wire/w;Lcom/squareup/wire/z;)V", "Lcom/squareup/wire/t;", "reader", "decode", "(Lcom/squareup/wire/t;)Lcom/squareup/wire/z;", "redact", "(Lcom/squareup/wire/z;)Lcom/squareup/wire/z;", "fromValue", "(I)Lcom/squareup/wire/z;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class EnumAdapter<E extends WireEnum> extends AbstractC7871q<E> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnumAdapter(KClass<E> type, Syntax syntax, E e10) {
        super(FieldEncoding.VARINT, (KClass<?>) type, (String) null, syntax, e10);
        Intrinsics3.m34267g(type, "type");
        Intrinsics3.m34267g(syntax, "syntax");
    }

    public abstract E fromValue(int value);

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnumAdapter(Class<E> type, Syntax syntax, E e10) {
        this(JvmClassMapping.m37986e(type), syntax, e10);
        Intrinsics3.m34267g(type, "type");
        Intrinsics3.m34267g(syntax, "syntax");
    }

    @Override // com.squareup.wire.AbstractC7871q
    public E decode(ProtoReader reader) {
        Intrinsics3.m34267g(reader, "reader");
        int iM26277q = reader.m26277q();
        E e10 = (E) fromValue(iM26277q);
        if (e10 != null) {
            return e10;
        }
        throw new AbstractC7871q.b(iM26277q, getType());
    }

    @Override // com.squareup.wire.AbstractC7871q
    public int encodedSize(E value) {
        Intrinsics3.m34267g(value, "value");
        return ProtoWriter.INSTANCE.m26296h(value.getValue());
    }

    @Override // com.squareup.wire.AbstractC7871q
    public E redact(E value) {
        Intrinsics3.m34267g(value, "value");
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnumAdapter(Class<E> type) {
        this((KClass<WireEnum>) JvmClassMapping.m37986e(type), Syntax.PROTO_2, C0482d.m2952d(type));
        Intrinsics3.m34267g(type, "type");
    }

    @Override // com.squareup.wire.AbstractC7871q
    public void encode(ProtoWriter writer, E value) {
        Intrinsics3.m34267g(writer, "writer");
        Intrinsics3.m34267g(value, "value");
        writer.m26287g(value.getValue());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnumAdapter(Class<E> type, Syntax syntax) {
        this((KClass<WireEnum>) JvmClassMapping.m37986e(type), syntax, C0482d.m2952d(type));
        Intrinsics3.m34267g(type, "type");
        Intrinsics3.m34267g(syntax, "syntax");
    }

    @Override // com.squareup.wire.AbstractC7871q
    public void encode(ReverseProtoWriter writer, E value) {
        Intrinsics3.m34267g(writer, "writer");
        Intrinsics3.m34267g(value, "value");
        writer.m26320o(value.getValue());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnumAdapter(KClass<E> type) {
        this(type, Syntax.PROTO_2, C0482d.m2952d(JvmClassMapping.m37983b(type)));
        Intrinsics3.m34267g(type, "type");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnumAdapter(KClass<E> type, Syntax syntax) {
        this(type, syntax, C0482d.m2952d(JvmClassMapping.m37983b(type)));
        Intrinsics3.m34267g(type, "type");
        Intrinsics3.m34267g(syntax, "syntax");
    }
}

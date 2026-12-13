package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.W, reason: use source file name */
/* JADX INFO: compiled from: MessageSetSchema.java */
/* JADX INFO: loaded from: classes3.dex */
public final class MessageSetSchema<T> implements Schema<T> {

    /* JADX INFO: renamed from: a */
    public final MessageLite f26173a;

    /* JADX INFO: renamed from: b */
    public final UnknownFieldSchema<?, ?> f26174b;

    /* JADX INFO: renamed from: c */
    public final boolean f26175c;

    /* JADX INFO: renamed from: d */
    public final ExtensionSchema<?> f26176d;

    public MessageSetSchema(UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MessageLite messageLite) {
        this.f26174b = unknownFieldSchema;
        this.f26175c = extensionSchema.mo25695e(messageLite);
        this.f26176d = extensionSchema;
        this.f26173a = messageLite;
    }

    /* JADX INFO: renamed from: k */
    private <UT, UB> int m25157k(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t10) {
        return unknownFieldSchema.mo25659i(unknownFieldSchema.mo25657g(t10));
    }

    /* JADX INFO: renamed from: l */
    private <UT, UB, ET extends FieldSet.b<ET>> void m25158l(UnknownFieldSchema<UT, UB> unknownFieldSchema, ExtensionSchema<ET> extensionSchema, T t10, Reader reader, ExtensionRegistryLite extensionRegistryLite) {
        UB ubMo25656f = unknownFieldSchema.mo25656f(t10);
        FieldSet<ET> fieldSetMo25694d = extensionSchema.mo25694d(t10);
        while (reader.mo25252A() != Integer.MAX_VALUE) {
            try {
                if (!m25160n(reader, extensionRegistryLite, extensionSchema, fieldSetMo25694d, unknownFieldSchema, ubMo25656f)) {
                    return;
                }
            } finally {
                unknownFieldSchema.mo25665o(t10, ubMo25656f);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static <T> MessageSetSchema<T> m25159m(UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MessageLite messageLite) {
        return new MessageSetSchema<>(unknownFieldSchema, extensionSchema, messageLite);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: a */
    public void mo25116a(T t10, T t11) {
        SchemaUtil.m25407G(this.f26174b, t10, t11);
        if (this.f26175c) {
            SchemaUtil.m25405E(this.f26176d, t10, t11);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: b */
    public void mo25117b(T t10) {
        this.f26174b.mo25660j(t10);
        this.f26176d.mo25696f(t10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: c */
    public final boolean mo25118c(T t10) {
        return this.f26176d.mo25693c(t10).m25853o();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cb A[EDGE_INSN: B:58:0x00cb->B:34:0x00cb BREAK  A[LOOP:1: B:18:0x006d->B:61:0x006d], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: d */
    public void mo25119d(T t10, byte[] bArr, int i10, int i11, ArrayDecoders.b bVar) throws InvalidProtocolBufferException {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t10;
        UnknownFieldSetLite unknownFieldSetLiteM25677k = generatedMessageLite.unknownFields;
        if (unknownFieldSetLiteM25677k == UnknownFieldSetLite.m25673c()) {
            unknownFieldSetLiteM25677k = UnknownFieldSetLite.m25677k();
            generatedMessageLite.unknownFields = unknownFieldSetLiteM25677k;
        }
        FieldSet<GeneratedMessageLite.d> fieldSetM25925V = ((GeneratedMessageLite.c) t10).m25925V();
        GeneratedMessageLite.e eVar = null;
        while (i10 < i11) {
            int iM25198I = ArrayDecoders.m25198I(bArr, i10, bVar);
            int i12 = bVar.f26188a;
            if (i12 == WireFormat.f26339a) {
                int i13 = 0;
                ByteString3 byteString3 = null;
                while (iM25198I < i11) {
                    iM25198I = ArrayDecoders.m25198I(bArr, iM25198I, bVar);
                    int i14 = bVar.f26188a;
                    int iM25863a = WireFormat.m25863a(i14);
                    int iM25864b = WireFormat.m25864b(i14);
                    if (iM25863a != 2) {
                        if (iM25863a == 3) {
                            if (eVar != null) {
                                iM25198I = ArrayDecoders.m25221p(Protobuf.m25186a().m25188c(eVar.m25929b().getClass()), bArr, iM25198I, i11, bVar);
                                fieldSetM25925V.m25858x(eVar.f26359b, bVar.f26190c);
                            } else if (iM25864b == 2) {
                                iM25198I = ArrayDecoders.m25207b(bArr, iM25198I, bVar);
                                byteString3 = (ByteString3) bVar.f26190c;
                            }
                        }
                        if (i14 == WireFormat.f26340b) {
                            break;
                        } else {
                            iM25198I = ArrayDecoders.m25205P(i14, bArr, iM25198I, i11, bVar);
                        }
                    } else if (iM25864b == 0) {
                        iM25198I = ArrayDecoders.m25198I(bArr, iM25198I, bVar);
                        i13 = bVar.f26188a;
                        eVar = (GeneratedMessageLite.e) this.f26176d.mo25692b(bVar.f26191d, this.f26173a, i13);
                    } else {
                        if (i14 == WireFormat.f26340b) {
                            break;
                            break;
                        }
                        iM25198I = ArrayDecoders.m25205P(i14, bArr, iM25198I, i11, bVar);
                    }
                }
                if (byteString3 != null) {
                    unknownFieldSetLiteM25677k.m25688n(WireFormat.m25865c(i13, 2), byteString3);
                }
                i10 = iM25198I;
            } else if (WireFormat.m25864b(i12) == 2) {
                GeneratedMessageLite.e eVar2 = (GeneratedMessageLite.e) this.f26176d.mo25692b(bVar.f26191d, this.f26173a, WireFormat.m25863a(i12));
                if (eVar2 != null) {
                    i10 = ArrayDecoders.m25221p(Protobuf.m25186a().m25188c(eVar2.m25929b().getClass()), bArr, iM25198I, i11, bVar);
                    fieldSetM25925V.m25858x(eVar2.f26359b, bVar.f26190c);
                } else {
                    i10 = ArrayDecoders.m25196G(i12, bArr, iM25198I, i11, unknownFieldSetLiteM25677k, bVar);
                }
                eVar = eVar2;
            } else {
                i10 = ArrayDecoders.m25205P(i12, bArr, iM25198I, i11, bVar);
            }
        }
        if (i10 != i11) {
            throw InvalidProtocolBufferException.m24975h();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: e */
    public void mo25120e(T t10, Writer writer) {
        Iterator itM25854s = this.f26176d.mo25693c(t10).m25854s();
        while (itM25854s.hasNext()) {
            Map.Entry entry = (Map.Entry) itM25854s.next();
            FieldSet.b bVar = (FieldSet.b) entry.getKey();
            if (bVar.mo25861b() != WireFormat.c.MESSAGE || bVar.isRepeated() || bVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof LazyField.b) {
                writer.mo25605c(bVar.getNumber(), ((LazyField.b) entry).m24983a().m24989e());
            } else {
                writer.mo25605c(bVar.getNumber(), entry.getValue());
            }
        }
        m25161o(this.f26174b, t10, writer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: f */
    public void mo25122f(T t10, Reader reader, ExtensionRegistryLite extensionRegistryLite) {
        m25158l(this.f26174b, this.f26176d, t10, reader, extensionRegistryLite);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: g */
    public boolean mo25124g(T t10, T t11) {
        if (!this.f26174b.mo25657g(t10).equals(this.f26174b.mo25657g(t11))) {
            return false;
        }
        if (this.f26175c) {
            return this.f26176d.mo25693c(t10).equals(this.f26176d.mo25693c(t11));
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: h */
    public int mo25126h(T t10) {
        int iM25157k = m25157k(this.f26174b, t10);
        return this.f26175c ? iM25157k + this.f26176d.mo25693c(t10).m25848j() : iM25157k;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: i */
    public T mo25128i() {
        MessageLite messageLite = this.f26173a;
        return messageLite instanceof GeneratedMessageLite ? (T) ((GeneratedMessageLite) messageLite).m25900K() : (T) messageLite.mo25060d().mo25067p0();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: j */
    public int mo25130j(T t10) {
        int iHashCode = this.f26174b.mo25657g(t10).hashCode();
        return this.f26175c ? (iHashCode * 53) + this.f26176d.mo25693c(t10).hashCode() : iHashCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public final <UT, UB, ET extends FieldSet.b<ET>> boolean m25160n(Reader reader, ExtensionRegistryLite extensionRegistryLite, ExtensionSchema<ET> extensionSchema, FieldSet<ET> fieldSet, UnknownFieldSchema<UT, UB> unknownFieldSchema, UB ub) throws InvalidProtocolBufferException {
        int tag = reader.getTag();
        if (tag != WireFormat.f26339a) {
            if (WireFormat.m25864b(tag) != 2) {
                return reader.mo25258G();
            }
            Object objMo25692b = extensionSchema.mo25692b(extensionRegistryLite, this.f26173a, WireFormat.m25863a(tag));
            if (objMo25692b == null) {
                return unknownFieldSchema.m25663m(ub, reader);
            }
            extensionSchema.mo25698h(reader, objMo25692b, extensionRegistryLite, fieldSet);
            return true;
        }
        Object objMo25692b2 = null;
        int iMo25280n = 0;
        ByteString3 byteString3Mo25255D = null;
        while (reader.mo25252A() != Integer.MAX_VALUE) {
            int tag2 = reader.getTag();
            if (tag2 == WireFormat.f26341c) {
                iMo25280n = reader.mo25280n();
                objMo25692b2 = extensionSchema.mo25692b(extensionRegistryLite, this.f26173a, iMo25280n);
            } else if (tag2 == WireFormat.f26342d) {
                if (objMo25692b2 != null) {
                    extensionSchema.mo25698h(reader, objMo25692b2, extensionRegistryLite, fieldSet);
                } else {
                    byteString3Mo25255D = reader.mo25255D();
                }
            } else if (!reader.mo25258G()) {
                break;
            }
        }
        if (reader.getTag() != WireFormat.f26340b) {
            throw InvalidProtocolBufferException.m24969b();
        }
        if (byteString3Mo25255D != null) {
            if (objMo25692b2 != null) {
                extensionSchema.mo25699i(byteString3Mo25255D, objMo25692b2, extensionRegistryLite, fieldSet);
            } else {
                unknownFieldSchema.mo25654d(ub, iMo25280n, byteString3Mo25255D);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final <UT, UB> void m25161o(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t10, Writer writer) {
        unknownFieldSchema.mo25669s(unknownFieldSchema.mo25657g(t10), writer);
    }
}

package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.W, reason: use source file name */
/* JADX INFO: compiled from: MessageSetSchema.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MessageSetSchema<T> implements Schema<T> {

    /* JADX INFO: renamed from: a */
    public final MessageLite f11786a;

    /* JADX INFO: renamed from: b */
    public final UnknownFieldSchema<?, ?> f11787b;

    /* JADX INFO: renamed from: c */
    public final boolean f11788c;

    /* JADX INFO: renamed from: d */
    public final ExtensionSchema<?> f11789d;

    public MessageSetSchema(UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MessageLite messageLite) {
        this.f11787b = unknownFieldSchema;
        this.f11788c = extensionSchema.mo13716e(messageLite);
        this.f11789d = extensionSchema;
        this.f11786a = messageLite;
    }

    /* JADX INFO: renamed from: k */
    private <UT, UB> int m13178k(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t9) {
        return unknownFieldSchema.mo13680i(unknownFieldSchema.mo13678g(t9));
    }

    /* JADX INFO: renamed from: l */
    private <UT, UB, ET extends FieldSet.b<ET>> void m13179l(UnknownFieldSchema<UT, UB> unknownFieldSchema, ExtensionSchema<ET> extensionSchema, T t9, Reader reader, ExtensionRegistryLite extensionRegistryLite) {
        UB ubMo13677f = unknownFieldSchema.mo13677f(t9);
        FieldSet<ET> fieldSetMo13715d = extensionSchema.mo13715d(t9);
        while (reader.mo13273A() != Integer.MAX_VALUE) {
            try {
                if (!m13181n(reader, extensionRegistryLite, extensionSchema, fieldSetMo13715d, unknownFieldSchema, ubMo13677f)) {
                    return;
                }
            } finally {
                unknownFieldSchema.mo13686o(t9, ubMo13677f);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static <T> MessageSetSchema<T> m13180m(UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MessageLite messageLite) {
        return new MessageSetSchema<>(unknownFieldSchema, extensionSchema, messageLite);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: a */
    public void mo13137a(T t9, T t10) {
        SchemaUtil.m13428G(this.f11787b, t9, t10);
        if (this.f11788c) {
            SchemaUtil.m13426E(this.f11789d, t9, t10);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: b */
    public void mo13138b(T t9) {
        this.f11787b.mo13681j(t9);
        this.f11789d.mo13717f(t9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: c */
    public final boolean mo13139c(T t9) {
        return this.f11789d.mo13714c(t9).m13874o();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cb A[EDGE_INSN: B:58:0x00cb->B:34:0x00cb BREAK  A[LOOP:1: B:18:0x006d->B:61:0x006d], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: d */
    public void mo13140d(T t9, byte[] bArr, int i9, int i10, ArrayDecoders.b bVar) throws InvalidProtocolBufferException {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t9;
        UnknownFieldSetLite unknownFieldSetLiteM13698k = generatedMessageLite.unknownFields;
        if (unknownFieldSetLiteM13698k == UnknownFieldSetLite.m13694c()) {
            unknownFieldSetLiteM13698k = UnknownFieldSetLite.m13698k();
            generatedMessageLite.unknownFields = unknownFieldSetLiteM13698k;
        }
        FieldSet<GeneratedMessageLite.d> fieldSetM13946V = ((GeneratedMessageLite.c) t9).m13946V();
        GeneratedMessageLite.e eVar = null;
        while (i9 < i10) {
            int iM13219I = ArrayDecoders.m13219I(bArr, i9, bVar);
            int i11 = bVar.f11801a;
            if (i11 == WireFormat.f11952a) {
                int i12 = 0;
                ByteString byteString = null;
                while (iM13219I < i10) {
                    iM13219I = ArrayDecoders.m13219I(bArr, iM13219I, bVar);
                    int i13 = bVar.f11801a;
                    int iM13884a = WireFormat.m13884a(i13);
                    int iM13885b = WireFormat.m13885b(i13);
                    if (iM13884a != 2) {
                        if (iM13884a == 3) {
                            if (eVar != null) {
                                iM13219I = ArrayDecoders.m13242p(Protobuf.m13207a().m13209c(eVar.m13950b().getClass()), bArr, iM13219I, i10, bVar);
                                fieldSetM13946V.m13879x(eVar.f11972b, bVar.f11803c);
                            } else if (iM13885b == 2) {
                                iM13219I = ArrayDecoders.m13228b(bArr, iM13219I, bVar);
                                byteString = (ByteString) bVar.f11803c;
                            }
                        }
                        if (i13 == WireFormat.f11953b) {
                            break;
                        } else {
                            iM13219I = ArrayDecoders.m13226P(i13, bArr, iM13219I, i10, bVar);
                        }
                    } else if (iM13885b == 0) {
                        iM13219I = ArrayDecoders.m13219I(bArr, iM13219I, bVar);
                        i12 = bVar.f11801a;
                        eVar = (GeneratedMessageLite.e) this.f11789d.mo13713b(bVar.f11804d, this.f11786a, i12);
                    } else {
                        if (i13 == WireFormat.f11953b) {
                            break;
                            break;
                        }
                        iM13219I = ArrayDecoders.m13226P(i13, bArr, iM13219I, i10, bVar);
                    }
                }
                if (byteString != null) {
                    unknownFieldSetLiteM13698k.m13709n(WireFormat.m13886c(i12, 2), byteString);
                }
                i9 = iM13219I;
            } else if (WireFormat.m13885b(i11) == 2) {
                GeneratedMessageLite.e eVar2 = (GeneratedMessageLite.e) this.f11789d.mo13713b(bVar.f11804d, this.f11786a, WireFormat.m13884a(i11));
                if (eVar2 != null) {
                    i9 = ArrayDecoders.m13242p(Protobuf.m13207a().m13209c(eVar2.m13950b().getClass()), bArr, iM13219I, i10, bVar);
                    fieldSetM13946V.m13879x(eVar2.f11972b, bVar.f11803c);
                } else {
                    i9 = ArrayDecoders.m13217G(i11, bArr, iM13219I, i10, unknownFieldSetLiteM13698k, bVar);
                }
                eVar = eVar2;
            } else {
                i9 = ArrayDecoders.m13226P(i11, bArr, iM13219I, i10, bVar);
            }
        }
        if (i9 != i10) {
            throw InvalidProtocolBufferException.m12996h();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: e */
    public void mo13141e(T t9, Writer writer) {
        Iterator itM13875s = this.f11789d.mo13714c(t9).m13875s();
        while (itM13875s.hasNext()) {
            Map.Entry entry = (Map.Entry) itM13875s.next();
            FieldSet.b bVar = (FieldSet.b) entry.getKey();
            if (bVar.mo13882b() != WireFormat.c.MESSAGE || bVar.isRepeated() || bVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof LazyField.b) {
                writer.mo13626c(bVar.getNumber(), ((LazyField.b) entry).m13004a().m13010e());
            } else {
                writer.mo13626c(bVar.getNumber(), entry.getValue());
            }
        }
        m13182o(this.f11787b, t9, writer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: f */
    public void mo13143f(T t9, Reader reader, ExtensionRegistryLite extensionRegistryLite) {
        m13179l(this.f11787b, this.f11789d, t9, reader, extensionRegistryLite);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: g */
    public boolean mo13145g(T t9, T t10) {
        if (!this.f11787b.mo13678g(t9).equals(this.f11787b.mo13678g(t10))) {
            return false;
        }
        if (this.f11788c) {
            return this.f11789d.mo13714c(t9).equals(this.f11789d.mo13714c(t10));
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: h */
    public int mo13147h(T t9) {
        int iM13178k = m13178k(this.f11787b, t9);
        return this.f11788c ? iM13178k + this.f11789d.mo13714c(t9).m13869j() : iM13178k;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: i */
    public T mo13149i() {
        MessageLite messageLite = this.f11786a;
        return messageLite instanceof GeneratedMessageLite ? (T) ((GeneratedMessageLite) messageLite).m13921K() : (T) messageLite.mo13081d().mo13088o0();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    /* JADX INFO: renamed from: j */
    public int mo13151j(T t9) {
        int iHashCode = this.f11787b.mo13678g(t9).hashCode();
        return this.f11788c ? (iHashCode * 53) + this.f11789d.mo13714c(t9).hashCode() : iHashCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public final <UT, UB, ET extends FieldSet.b<ET>> boolean m13181n(Reader reader, ExtensionRegistryLite extensionRegistryLite, ExtensionSchema<ET> extensionSchema, FieldSet<ET> fieldSet, UnknownFieldSchema<UT, UB> unknownFieldSchema, UB ub) throws InvalidProtocolBufferException {
        int tag = reader.getTag();
        if (tag != WireFormat.f11952a) {
            if (WireFormat.m13885b(tag) != 2) {
                return reader.mo13279G();
            }
            Object objMo13713b = extensionSchema.mo13713b(extensionRegistryLite, this.f11786a, WireFormat.m13884a(tag));
            if (objMo13713b == null) {
                return unknownFieldSchema.m13684m(ub, reader);
            }
            extensionSchema.mo13719h(reader, objMo13713b, extensionRegistryLite, fieldSet);
            return true;
        }
        Object objMo13713b2 = null;
        int iMo13301n = 0;
        ByteString byteStringMo13276D = null;
        while (reader.mo13273A() != Integer.MAX_VALUE) {
            int tag2 = reader.getTag();
            if (tag2 == WireFormat.f11954c) {
                iMo13301n = reader.mo13301n();
                objMo13713b2 = extensionSchema.mo13713b(extensionRegistryLite, this.f11786a, iMo13301n);
            } else if (tag2 == WireFormat.f11955d) {
                if (objMo13713b2 != null) {
                    extensionSchema.mo13719h(reader, objMo13713b2, extensionRegistryLite, fieldSet);
                } else {
                    byteStringMo13276D = reader.mo13276D();
                }
            } else if (!reader.mo13279G()) {
                break;
            }
        }
        if (reader.getTag() != WireFormat.f11953b) {
            throw InvalidProtocolBufferException.m12990b();
        }
        if (byteStringMo13276D != null) {
            if (objMo13713b2 != null) {
                extensionSchema.mo13720i(byteStringMo13276D, objMo13713b2, extensionRegistryLite, fieldSet);
            } else {
                unknownFieldSchema.mo13675d(ub, iMo13301n, byteStringMo13276D);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final <UT, UB> void m13182o(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t9, Writer writer) {
        unknownFieldSchema.mo13690s(unknownFieldSchema.mo13678g(t9), writer);
    }
}

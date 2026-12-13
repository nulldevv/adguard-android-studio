package com.google.crypto.tink.shaded.protobuf;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.r, reason: use source file name */
/* JADX INFO: compiled from: ExtensionSchemaLite.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ExtensionSchemaLite extends ExtensionSchema<GeneratedMessageLite.d> {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.r$a */
    /* JADX INFO: compiled from: ExtensionSchemaLite.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26299a;

        static {
            int[] iArr = new int[WireFormat.b.values().length];
            f26299a = iArr;
            try {
                iArr[WireFormat.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26299a[WireFormat.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26299a[WireFormat.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26299a[WireFormat.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26299a[WireFormat.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26299a[WireFormat.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26299a[WireFormat.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26299a[WireFormat.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26299a[WireFormat.b.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f26299a[WireFormat.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f26299a[WireFormat.b.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f26299a[WireFormat.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f26299a[WireFormat.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f26299a[WireFormat.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f26299a[WireFormat.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f26299a[WireFormat.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f26299a[WireFormat.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f26299a[WireFormat.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: a */
    public int mo25691a(Map.Entry<?, ?> entry) {
        return ((GeneratedMessageLite.d) entry.getKey()).getNumber();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: b */
    public Object mo25692b(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i10) {
        return extensionRegistryLite.m25672a(messageLite, i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: c */
    public FieldSet<GeneratedMessageLite.d> mo25693c(Object obj) {
        return ((GeneratedMessageLite.c) obj).extensions;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: d */
    public FieldSet<GeneratedMessageLite.d> mo25694d(Object obj) {
        return ((GeneratedMessageLite.c) obj).m25925V();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: e */
    public boolean mo25695e(MessageLite messageLite) {
        return messageLite instanceof GeneratedMessageLite.c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: f */
    public void mo25696f(Object obj) {
        mo25693c(obj).m25855t();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: g */
    public <UT, UB> UB mo25697g(Object obj, Reader reader, Object obj2, ExtensionRegistryLite extensionRegistryLite, FieldSet<GeneratedMessageLite.d> fieldSet, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        Object objValueOf;
        Object objM25847i;
        ArrayList arrayList;
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj2;
        int iM25930c = eVar.m25930c();
        if (eVar.f26359b.isRepeated() && eVar.f26359b.isPacked()) {
            switch (a.f26299a[eVar.m25928a().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    reader.mo25262K(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    reader.mo25256E(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    reader.mo25281o(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    reader.mo25279m(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    reader.mo25283q(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    reader.mo25266O(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    reader.mo25286t(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    reader.mo25290x(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    reader.mo25273g(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    reader.mo25271e(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    reader.mo25282p(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    reader.mo25267a(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    reader.mo25272f(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    reader.mo25284r(arrayList);
                    ub = (UB) SchemaUtil.m25457z(obj, iM25930c, arrayList, eVar.f26359b.m25927d(), ub, unknownFieldSchema);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f26359b.mo25860a());
            }
            fieldSet.m25858x(eVar.f26359b, arrayList);
        } else {
            if (eVar.m25928a() != WireFormat.b.ENUM) {
                switch (a.f26299a[eVar.m25928a().ordinal()]) {
                    case 1:
                        objValueOf = Double.valueOf(reader.readDouble());
                        break;
                    case 2:
                        objValueOf = Float.valueOf(reader.readFloat());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(reader.mo25264M());
                        break;
                    case 4:
                        objValueOf = Long.valueOf(reader.mo25269c());
                        break;
                    case 5:
                        objValueOf = Integer.valueOf(reader.mo25257F());
                        break;
                    case 6:
                        objValueOf = Long.valueOf(reader.mo25270d());
                        break;
                    case 7:
                        objValueOf = Integer.valueOf(reader.mo25275i());
                        break;
                    case 8:
                        objValueOf = Boolean.valueOf(reader.mo25276j());
                        break;
                    case 9:
                        objValueOf = Integer.valueOf(reader.mo25280n());
                        break;
                    case 10:
                        objValueOf = Integer.valueOf(reader.mo25259H());
                        break;
                    case 11:
                        objValueOf = Long.valueOf(reader.mo25278l());
                        break;
                    case 12:
                        objValueOf = Integer.valueOf(reader.mo25287u());
                        break;
                    case 13:
                        objValueOf = Long.valueOf(reader.mo25288v());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        objValueOf = reader.mo25255D();
                        break;
                    case 16:
                        objValueOf = reader.mo25291y();
                        break;
                    case 17:
                        if (!eVar.m25931d()) {
                            Object objM25847i2 = fieldSet.m25847i(eVar.f26359b);
                            if (objM25847i2 instanceof GeneratedMessageLite) {
                                Schema schemaM25189d = Protobuf.m25186a().m25189d(objM25847i2);
                                if (!((GeneratedMessageLite) objM25847i2).m25896E()) {
                                    Object objMo25128i = schemaM25189d.mo25128i();
                                    schemaM25189d.mo25116a(objMo25128i, objM25847i2);
                                    fieldSet.m25858x(eVar.f26359b, objMo25128i);
                                    objM25847i2 = objMo25128i;
                                }
                                reader.mo25277k(objM25847i2, schemaM25189d, extensionRegistryLite);
                                return ub;
                            }
                        }
                        objValueOf = reader.mo25289w(eVar.m25929b().getClass(), extensionRegistryLite);
                        break;
                    case 18:
                        if (!eVar.m25931d()) {
                            Object objM25847i3 = fieldSet.m25847i(eVar.f26359b);
                            if (objM25847i3 instanceof GeneratedMessageLite) {
                                Schema schemaM25189d2 = Protobuf.m25186a().m25189d(objM25847i3);
                                if (!((GeneratedMessageLite) objM25847i3).m25896E()) {
                                    Object objMo25128i2 = schemaM25189d2.mo25128i();
                                    schemaM25189d2.mo25116a(objMo25128i2, objM25847i3);
                                    fieldSet.m25858x(eVar.f26359b, objMo25128i2);
                                    objM25847i3 = objMo25128i2;
                                }
                                reader.mo25268b(objM25847i3, schemaM25189d2, extensionRegistryLite);
                                return ub;
                            }
                        }
                        objValueOf = reader.mo25292z(eVar.m25929b().getClass(), extensionRegistryLite);
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                int iMo25257F = reader.mo25257F();
                if (eVar.f26359b.m25927d().mo24964a(iMo25257F) == null) {
                    return (UB) SchemaUtil.m25412L(obj, iM25930c, iMo25257F, ub, unknownFieldSchema);
                }
                objValueOf = Integer.valueOf(iMo25257F);
            }
            if (eVar.m25931d()) {
                fieldSet.m25844a(eVar.f26359b, objValueOf);
            } else {
                int i10 = a.f26299a[eVar.m25928a().ordinal()];
                if ((i10 == 17 || i10 == 18) && (objM25847i = fieldSet.m25847i(eVar.f26359b)) != null) {
                    objValueOf = Internal2.m24961h(objM25847i, objValueOf);
                }
                fieldSet.m25858x(eVar.f26359b, objValueOf);
            }
        }
        return ub;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: h */
    public void mo25698h(Reader reader, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<GeneratedMessageLite.d> fieldSet) {
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj;
        fieldSet.m25858x(eVar.f26359b, reader.mo25292z(eVar.m25929b().getClass(), extensionRegistryLite));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: i */
    public void mo25699i(ByteString3 byteString3, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<GeneratedMessageLite.d> fieldSet) {
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj;
        MessageLite.a aVarMo25060d = eVar.m25929b().mo25060d();
        CodedInputStream codedInputStreamMo25311q = byteString3.mo25311q();
        aVarMo25060d.mo25174k(codedInputStreamMo25311q, extensionRegistryLite);
        fieldSet.m25858x(eVar.f26359b, aVarMo25060d.mo25067p0());
        codedInputStreamMo25311q.mo25337a(0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: j */
    public void mo25700j(Writer writer, Map.Entry<?, ?> entry) {
        GeneratedMessageLite.d dVar = (GeneratedMessageLite.d) entry.getKey();
        if (!dVar.isRepeated()) {
            switch (a.f26299a[dVar.mo25860a().ordinal()]) {
                case 1:
                    writer.mo25607e(dVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    writer.mo25592G(dVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    writer.mo25620r(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    writer.mo25616n(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    writer.mo25625w(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    writer.mo25612j(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    writer.mo25606d(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    writer.mo25621s(dVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    writer.mo25604b(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    writer.mo25623u(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    writer.mo25628z(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    writer.mo25599N(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    writer.mo25591F(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    writer.mo25625w(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    writer.mo25588C(dVar.getNumber(), (ByteString3) entry.getValue());
                    break;
                case 16:
                    writer.mo25615m(dVar.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    writer.mo25617o(dVar.getNumber(), entry.getValue(), Protobuf.m25186a().m25188c(entry.getValue().getClass()));
                    break;
                case 18:
                    writer.mo25609g(dVar.getNumber(), entry.getValue(), Protobuf.m25186a().m25188c(entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.f26299a[dVar.mo25860a().ordinal()]) {
            case 1:
                SchemaUtil.m25416P(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 2:
                SchemaUtil.m25420T(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 3:
                SchemaUtil.m25423W(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 4:
                SchemaUtil.m25436e0(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 5:
                SchemaUtil.m25422V(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 6:
                SchemaUtil.m25419S(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 7:
                SchemaUtil.m25418R(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 8:
                SchemaUtil.m25414N(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 9:
                SchemaUtil.m25434d0(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 10:
                SchemaUtil.m25425Y(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 11:
                SchemaUtil.m25426Z(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 12:
                SchemaUtil.m25428a0(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 13:
                SchemaUtil.m25430b0(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 14:
                SchemaUtil.m25422V(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 15:
                SchemaUtil.m25415O(dVar.getNumber(), (List) entry.getValue(), writer);
                break;
            case 16:
                SchemaUtil.m25432c0(dVar.getNumber(), (List) entry.getValue(), writer);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    SchemaUtil.m25421U(dVar.getNumber(), (List) entry.getValue(), writer, Protobuf.m25186a().m25188c(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    SchemaUtil.m25424X(dVar.getNumber(), (List) entry.getValue(), writer, Protobuf.m25186a().m25188c(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}

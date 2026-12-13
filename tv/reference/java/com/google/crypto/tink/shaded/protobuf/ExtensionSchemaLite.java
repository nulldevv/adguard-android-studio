package com.google.crypto.tink.shaded.protobuf;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.r, reason: use source file name */
/* JADX INFO: compiled from: ExtensionSchemaLite.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ExtensionSchemaLite extends ExtensionSchema<GeneratedMessageLite.d> {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.r$a */
    /* JADX INFO: compiled from: ExtensionSchemaLite.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11912a;

        static {
            int[] iArr = new int[WireFormat.b.values().length];
            f11912a = iArr;
            try {
                iArr[WireFormat.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11912a[WireFormat.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11912a[WireFormat.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11912a[WireFormat.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11912a[WireFormat.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11912a[WireFormat.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11912a[WireFormat.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11912a[WireFormat.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11912a[WireFormat.b.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11912a[WireFormat.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11912a[WireFormat.b.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11912a[WireFormat.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f11912a[WireFormat.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f11912a[WireFormat.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f11912a[WireFormat.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f11912a[WireFormat.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f11912a[WireFormat.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f11912a[WireFormat.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: a */
    public int mo13712a(Map.Entry<?, ?> entry) {
        return ((GeneratedMessageLite.d) entry.getKey()).getNumber();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: b */
    public Object mo13713b(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i9) {
        return extensionRegistryLite.m13693a(messageLite, i9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: c */
    public FieldSet<GeneratedMessageLite.d> mo13714c(Object obj) {
        return ((GeneratedMessageLite.c) obj).extensions;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: d */
    public FieldSet<GeneratedMessageLite.d> mo13715d(Object obj) {
        return ((GeneratedMessageLite.c) obj).m13946V();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: e */
    public boolean mo13716e(MessageLite messageLite) {
        return messageLite instanceof GeneratedMessageLite.c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: f */
    public void mo13717f(Object obj) {
        mo13714c(obj).m13876t();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: g */
    public <UT, UB> UB mo13718g(Object obj, Reader reader, Object obj2, ExtensionRegistryLite extensionRegistryLite, FieldSet<GeneratedMessageLite.d> fieldSet, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        Object objValueOf;
        Object objM13868i;
        ArrayList arrayList;
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj2;
        int iM13951c = eVar.m13951c();
        if (eVar.f11972b.isRepeated() && eVar.f11972b.isPacked()) {
            switch (a.f11912a[eVar.m13949a().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    reader.mo13283K(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    reader.mo13277E(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    reader.mo13302o(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    reader.mo13300m(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    reader.mo13304q(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    reader.mo13287O(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    reader.mo13307t(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    reader.mo13311x(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    reader.mo13294g(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    reader.mo13292e(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    reader.mo13303p(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    reader.mo13288a(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    reader.mo13293f(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    reader.mo13305r(arrayList);
                    ub = (UB) SchemaUtil.m13478z(obj, iM13951c, arrayList, eVar.f11972b.m13948e(), ub, unknownFieldSchema);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f11972b.mo13881a());
            }
            fieldSet.m13879x(eVar.f11972b, arrayList);
        } else {
            if (eVar.m13949a() != WireFormat.b.ENUM) {
                switch (a.f11912a[eVar.m13949a().ordinal()]) {
                    case 1:
                        objValueOf = Double.valueOf(reader.readDouble());
                        break;
                    case 2:
                        objValueOf = Float.valueOf(reader.readFloat());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(reader.mo13285M());
                        break;
                    case 4:
                        objValueOf = Long.valueOf(reader.mo13290c());
                        break;
                    case 5:
                        objValueOf = Integer.valueOf(reader.mo13278F());
                        break;
                    case 6:
                        objValueOf = Long.valueOf(reader.mo13291d());
                        break;
                    case 7:
                        objValueOf = Integer.valueOf(reader.mo13296i());
                        break;
                    case 8:
                        objValueOf = Boolean.valueOf(reader.mo13297j());
                        break;
                    case 9:
                        objValueOf = Integer.valueOf(reader.mo13301n());
                        break;
                    case 10:
                        objValueOf = Integer.valueOf(reader.mo13280H());
                        break;
                    case 11:
                        objValueOf = Long.valueOf(reader.mo13299l());
                        break;
                    case 12:
                        objValueOf = Integer.valueOf(reader.mo13308u());
                        break;
                    case 13:
                        objValueOf = Long.valueOf(reader.mo13309v());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        objValueOf = reader.mo13276D();
                        break;
                    case 16:
                        objValueOf = reader.mo13312y();
                        break;
                    case 17:
                        if (!eVar.m13952d()) {
                            Object objM13868i2 = fieldSet.m13868i(eVar.f11972b);
                            if (objM13868i2 instanceof GeneratedMessageLite) {
                                Schema schemaM13210d = Protobuf.m13207a().m13210d(objM13868i2);
                                if (!((GeneratedMessageLite) objM13868i2).m13917E()) {
                                    Object objMo13149i = schemaM13210d.mo13149i();
                                    schemaM13210d.mo13137a(objMo13149i, objM13868i2);
                                    fieldSet.m13879x(eVar.f11972b, objMo13149i);
                                    objM13868i2 = objMo13149i;
                                }
                                reader.mo13298k(objM13868i2, schemaM13210d, extensionRegistryLite);
                                return ub;
                            }
                        }
                        objValueOf = reader.mo13310w(eVar.m13950b().getClass(), extensionRegistryLite);
                        break;
                    case 18:
                        if (!eVar.m13952d()) {
                            Object objM13868i3 = fieldSet.m13868i(eVar.f11972b);
                            if (objM13868i3 instanceof GeneratedMessageLite) {
                                Schema schemaM13210d2 = Protobuf.m13207a().m13210d(objM13868i3);
                                if (!((GeneratedMessageLite) objM13868i3).m13917E()) {
                                    Object objMo13149i2 = schemaM13210d2.mo13149i();
                                    schemaM13210d2.mo13137a(objMo13149i2, objM13868i3);
                                    fieldSet.m13879x(eVar.f11972b, objMo13149i2);
                                    objM13868i3 = objMo13149i2;
                                }
                                reader.mo13289b(objM13868i3, schemaM13210d2, extensionRegistryLite);
                                return ub;
                            }
                        }
                        objValueOf = reader.mo13313z(eVar.m13950b().getClass(), extensionRegistryLite);
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                int iMo13278F = reader.mo13278F();
                if (eVar.f11972b.m13948e().mo12985a(iMo13278F) == null) {
                    return (UB) SchemaUtil.m13433L(obj, iM13951c, iMo13278F, ub, unknownFieldSchema);
                }
                objValueOf = Integer.valueOf(iMo13278F);
            }
            if (eVar.m13952d()) {
                fieldSet.m13865a(eVar.f11972b, objValueOf);
            } else {
                int i9 = a.f11912a[eVar.m13949a().ordinal()];
                if ((i9 == 17 || i9 == 18) && (objM13868i = fieldSet.m13868i(eVar.f11972b)) != null) {
                    objValueOf = Internal2.m12982h(objM13868i, objValueOf);
                }
                fieldSet.m13879x(eVar.f11972b, objValueOf);
            }
        }
        return ub;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: h */
    public void mo13719h(Reader reader, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<GeneratedMessageLite.d> fieldSet) {
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj;
        fieldSet.m13879x(eVar.f11972b, reader.mo13313z(eVar.m13950b().getClass(), extensionRegistryLite));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: i */
    public void mo13720i(ByteString byteString, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<GeneratedMessageLite.d> fieldSet) {
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj;
        MessageLite.a aVarMo13081d = eVar.m13950b().mo13081d();
        CodedInputStream codedInputStreamMo13332r = byteString.mo13332r();
        aVarMo13081d.mo13195k(codedInputStreamMo13332r, extensionRegistryLite);
        fieldSet.m13879x(eVar.f11972b, aVarMo13081d.mo13088o0());
        codedInputStreamMo13332r.mo13358a(0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    /* JADX INFO: renamed from: j */
    public void mo13721j(Writer writer, Map.Entry<?, ?> entry) {
        GeneratedMessageLite.d dVar = (GeneratedMessageLite.d) entry.getKey();
        if (!dVar.isRepeated()) {
            switch (a.f11912a[dVar.mo13881a().ordinal()]) {
                case 1:
                    writer.mo13628e(dVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    writer.mo13613G(dVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    writer.mo13641r(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    writer.mo13637n(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    writer.mo13646w(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    writer.mo13633j(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    writer.mo13627d(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    writer.mo13642s(dVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    writer.mo13625b(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    writer.mo13644u(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    writer.mo13649z(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    writer.mo13620N(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    writer.mo13612F(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    writer.mo13646w(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    writer.mo13609C(dVar.getNumber(), (ByteString) entry.getValue());
                    break;
                case 16:
                    writer.mo13636m(dVar.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    writer.mo13638o(dVar.getNumber(), entry.getValue(), Protobuf.m13207a().m13209c(entry.getValue().getClass()));
                    break;
                case 18:
                    writer.mo13630g(dVar.getNumber(), entry.getValue(), Protobuf.m13207a().m13209c(entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.f11912a[dVar.mo13881a().ordinal()]) {
            case 1:
                SchemaUtil.m13437P(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 2:
                SchemaUtil.m13441T(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 3:
                SchemaUtil.m13444W(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 4:
                SchemaUtil.m13457e0(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 5:
                SchemaUtil.m13443V(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 6:
                SchemaUtil.m13440S(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 7:
                SchemaUtil.m13439R(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 8:
                SchemaUtil.m13435N(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 9:
                SchemaUtil.m13455d0(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 10:
                SchemaUtil.m13446Y(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 11:
                SchemaUtil.m13447Z(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 12:
                SchemaUtil.m13449a0(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 13:
                SchemaUtil.m13451b0(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 14:
                SchemaUtil.m13443V(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 15:
                SchemaUtil.m13436O(dVar.getNumber(), (List) entry.getValue(), writer);
                break;
            case 16:
                SchemaUtil.m13453c0(dVar.getNumber(), (List) entry.getValue(), writer);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    SchemaUtil.m13442U(dVar.getNumber(), (List) entry.getValue(), writer, Protobuf.m13207a().m13209c(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    SchemaUtil.m13445X(dVar.getNumber(), (List) entry.getValue(), writer, Protobuf.m13207a().m13209c(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}

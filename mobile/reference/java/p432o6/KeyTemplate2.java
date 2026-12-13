package p432o6;

import com.google.crypto.tink.shaded.protobuf.AbstractMessageLite;
import com.google.crypto.tink.shaded.protobuf.ByteString3;
import com.google.crypto.tink.shaded.protobuf.CodedInputStream;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.InterfaceC7789a0;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder;

/* JADX INFO: renamed from: o6.G, reason: use source file name */
/* JADX INFO: compiled from: KeyTemplate.java */
/* JADX INFO: loaded from: classes3.dex */
public final class KeyTemplate2 extends GeneratedMessageLite<KeyTemplate2, b> implements MessageLiteOrBuilder {
    private static final KeyTemplate2 DEFAULT_INSTANCE;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 3;
    private static volatile InterfaceC7789a0<KeyTemplate2> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int outputPrefixType_;
    private String typeUrl_ = "";
    private ByteString3 value_ = ByteString3.f26202i;

    /* JADX INFO: renamed from: o6.G$a */
    /* JADX INFO: compiled from: KeyTemplate.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38802a;

        static {
            int[] iArr = new int[GeneratedMessageLite.f.values().length];
            f38802a = iArr;
            try {
                iArr[GeneratedMessageLite.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38802a[GeneratedMessageLite.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38802a[GeneratedMessageLite.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f38802a[GeneratedMessageLite.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f38802a[GeneratedMessageLite.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f38802a[GeneratedMessageLite.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f38802a[GeneratedMessageLite.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: o6.G$b */
    /* JADX INFO: compiled from: KeyTemplate.java */
    public static final class b extends GeneratedMessageLite.a<KeyTemplate2, b> implements MessageLiteOrBuilder {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* JADX INFO: renamed from: A */
        public b m36382A(ByteString3 byteString3) {
            m25918q();
            ((KeyTemplate2) this.f26351i).m36377h0(byteString3);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a, com.google.crypto.tink.shaded.protobuf.MessageLite.a
        /* JADX INFO: renamed from: N */
        public /* bridge */ /* synthetic */ MessageLite.a mo25174k(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return super.mo25065N(codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ MessageLite mo25068a() {
            return super.mo25068a();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.MessageLite.a
        public /* bridge */ /* synthetic */ MessageLite build() {
            return super.build();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ Object mo25172i() {
            return super.clone();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a, com.google.crypto.tink.shaded.protobuf.MessageLite.a
        /* JADX INFO: renamed from: f0 */
        public /* bridge */ /* synthetic */ MessageLite.a mo25066f0(MessageLite messageLite) {
            return super.mo25066f0(messageLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a
        /* JADX INFO: renamed from: i */
        public /* bridge */ /* synthetic */ AbstractMessageLite.a mo25172i() {
            return super.clone();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a
        /* JADX INFO: renamed from: j */
        public /* bridge */ /* synthetic */ AbstractMessageLite.a mo25173j(AbstractMessageLite abstractMessageLite) {
            return super.mo25173j((GeneratedMessageLite) abstractMessageLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a
        /* JADX INFO: renamed from: k */
        public /* bridge */ /* synthetic */ AbstractMessageLite.a mo25174k(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return super.mo25065N(codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.MessageLite.a
        /* JADX INFO: renamed from: p0 */
        public /* bridge */ /* synthetic */ MessageLite mo25067p0() {
            return super.mo25067p0();
        }

        /* JADX INFO: renamed from: y */
        public b m36383y(OutputPrefixType outputPrefixType) {
            m25918q();
            ((KeyTemplate2) this.f26351i).m36381e0(outputPrefixType);
            return this;
        }

        /* JADX INFO: renamed from: z */
        public b m36384z(String str) {
            m25918q();
            ((KeyTemplate2) this.f26351i).m36376g0(str);
            return this;
        }

        public b() {
            super(KeyTemplate2.DEFAULT_INSTANCE);
        }
    }

    static {
        KeyTemplate2 keyTemplate2 = new KeyTemplate2();
        DEFAULT_INSTANCE = keyTemplate2;
        GeneratedMessageLite.m25890S(KeyTemplate2.class, keyTemplate2);
    }

    /* JADX INFO: renamed from: Z */
    public static KeyTemplate2 m36374Z() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: d0 */
    public static b m36375d0() {
        return DEFAULT_INSTANCE.m25908t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public void m36376g0(String str) {
        str.getClass();
        this.typeUrl_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public void m36377h0(ByteString3 byteString3) {
        byteString3.getClass();
        this.value_ = byteString3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ MessageLite mo25068a() {
        return super.mo25068a();
    }

    /* JADX INFO: renamed from: a0 */
    public OutputPrefixType m36378a0() {
        OutputPrefixType outputPrefixTypeForNumber = OutputPrefixType.forNumber(this.outputPrefixType_);
        return outputPrefixTypeForNumber == null ? OutputPrefixType.UNRECOGNIZED : outputPrefixTypeForNumber;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ MessageLite.a mo25058b() {
        return super.mo25058b();
    }

    /* JADX INFO: renamed from: b0 */
    public String m36379b0() {
        return this.typeUrl_;
    }

    /* JADX INFO: renamed from: c0 */
    public ByteString3 m36380c0() {
        return this.value_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ MessageLite.a mo25060d() {
        return super.mo25060d();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m36381e0(OutputPrefixType outputPrefixType) {
        this.outputPrefixType_ = outputPrefixType.getNumber();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    /* JADX INFO: renamed from: w */
    public final Object mo25911w(GeneratedMessageLite.f fVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.f38802a[fVar.ordinal()]) {
            case 1:
                return new KeyTemplate2();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m25883J(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "outputPrefixType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC7789a0<KeyTemplate2> bVar = PARSER;
                if (bVar == null) {
                    synchronized (KeyTemplate2.class) {
                        try {
                            bVar = PARSER;
                            if (bVar == null) {
                                bVar = new GeneratedMessageLite.b<>(DEFAULT_INSTANCE);
                                PARSER = bVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}

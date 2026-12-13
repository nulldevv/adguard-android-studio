package p432o6;

import com.google.crypto.tink.shaded.protobuf.AbstractMessageLite;
import com.google.crypto.tink.shaded.protobuf.ByteString3;
import com.google.crypto.tink.shaded.protobuf.CodedInputStream;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.InterfaceC7789a0;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder;

/* JADX INFO: renamed from: o6.M, reason: use source file name */
/* JADX INFO: compiled from: KmsEnvelopeAeadKey.java */
/* JADX INFO: loaded from: classes3.dex */
public final class KmsEnvelopeAeadKey extends GeneratedMessageLite<KmsEnvelopeAeadKey, b> implements MessageLiteOrBuilder {
    private static final KmsEnvelopeAeadKey DEFAULT_INSTANCE;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC7789a0<KmsEnvelopeAeadKey> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private KmsEnvelopeAeadKeyFormat params_;
    private int version_;

    /* JADX INFO: renamed from: o6.M$a */
    /* JADX INFO: compiled from: KmsEnvelopeAeadKey.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38808a;

        static {
            int[] iArr = new int[GeneratedMessageLite.f.values().length];
            f38808a = iArr;
            try {
                iArr[GeneratedMessageLite.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38808a[GeneratedMessageLite.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38808a[GeneratedMessageLite.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f38808a[GeneratedMessageLite.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f38808a[GeneratedMessageLite.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f38808a[GeneratedMessageLite.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f38808a[GeneratedMessageLite.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: o6.M$b */
    /* JADX INFO: compiled from: KmsEnvelopeAeadKey.java */
    public static final class b extends GeneratedMessageLite.a<KmsEnvelopeAeadKey, b> implements MessageLiteOrBuilder {
        public /* synthetic */ b(a aVar) {
            this();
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
        public b m36472y(KmsEnvelopeAeadKeyFormat kmsEnvelopeAeadKeyFormat) {
            m25918q();
            ((KmsEnvelopeAeadKey) this.f26351i).m36471c0(kmsEnvelopeAeadKeyFormat);
            return this;
        }

        /* JADX INFO: renamed from: z */
        public b m36473z(int i10) {
            m25918q();
            ((KmsEnvelopeAeadKey) this.f26351i).m36468d0(i10);
            return this;
        }

        public b() {
            super(KmsEnvelopeAeadKey.DEFAULT_INSTANCE);
        }
    }

    static {
        KmsEnvelopeAeadKey kmsEnvelopeAeadKey = new KmsEnvelopeAeadKey();
        DEFAULT_INSTANCE = kmsEnvelopeAeadKey;
        GeneratedMessageLite.m25890S(KmsEnvelopeAeadKey.class, kmsEnvelopeAeadKey);
    }

    /* JADX INFO: renamed from: a0 */
    public static b m36466a0() {
        return DEFAULT_INSTANCE.m25908t();
    }

    /* JADX INFO: renamed from: b0 */
    public static KmsEnvelopeAeadKey m36467b0(ByteString3 byteString3, ExtensionRegistryLite extensionRegistryLite) {
        return (KmsEnvelopeAeadKey) GeneratedMessageLite.m25884L(DEFAULT_INSTANCE, byteString3, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public void m36468d0(int i10) {
        this.version_ = i10;
    }

    /* JADX INFO: renamed from: Y */
    public KmsEnvelopeAeadKeyFormat m36469Y() {
        KmsEnvelopeAeadKeyFormat kmsEnvelopeAeadKeyFormat = this.params_;
        return kmsEnvelopeAeadKeyFormat == null ? KmsEnvelopeAeadKeyFormat.m36475W() : kmsEnvelopeAeadKeyFormat;
    }

    /* JADX INFO: renamed from: Z */
    public int m36470Z() {
        return this.version_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ MessageLite mo25068a() {
        return super.mo25068a();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ MessageLite.a mo25058b() {
        return super.mo25058b();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m36471c0(KmsEnvelopeAeadKeyFormat kmsEnvelopeAeadKeyFormat) {
        kmsEnvelopeAeadKeyFormat.getClass();
        this.params_ = kmsEnvelopeAeadKeyFormat;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ MessageLite.a mo25060d() {
        return super.mo25060d();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    /* JADX INFO: renamed from: w */
    public final Object mo25911w(GeneratedMessageLite.f fVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.f38808a[fVar.ordinal()]) {
            case 1:
                return new KmsEnvelopeAeadKey();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m25883J(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"version_", "params_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC7789a0<KmsEnvelopeAeadKey> bVar = PARSER;
                if (bVar == null) {
                    synchronized (KmsEnvelopeAeadKey.class) {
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

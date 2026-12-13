package p432o6;

import com.google.crypto.tink.shaded.protobuf.AbstractMessageLite;
import com.google.crypto.tink.shaded.protobuf.ByteString3;
import com.google.crypto.tink.shaded.protobuf.CodedInputStream;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.InterfaceC7789a0;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder;

/* JADX INFO: renamed from: o6.f, reason: use source file name */
/* JADX INFO: compiled from: AesCtrHmacStreamingKey.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesCtrHmacStreamingKey extends GeneratedMessageLite<AesCtrHmacStreamingKey, b> implements MessageLiteOrBuilder {
    private static final AesCtrHmacStreamingKey DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC7789a0<AesCtrHmacStreamingKey> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private ByteString3 keyValue_ = ByteString3.f26202i;
    private AesCtrHmacStreamingParams params_;
    private int version_;

    /* JADX INFO: renamed from: o6.f$a */
    /* JADX INFO: compiled from: AesCtrHmacStreamingKey.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38819a;

        static {
            int[] iArr = new int[GeneratedMessageLite.f.values().length];
            f38819a = iArr;
            try {
                iArr[GeneratedMessageLite.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38819a[GeneratedMessageLite.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38819a[GeneratedMessageLite.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f38819a[GeneratedMessageLite.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f38819a[GeneratedMessageLite.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f38819a[GeneratedMessageLite.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f38819a[GeneratedMessageLite.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: o6.f$b */
    /* JADX INFO: compiled from: AesCtrHmacStreamingKey.java */
    public static final class b extends GeneratedMessageLite.a<AesCtrHmacStreamingKey, b> implements MessageLiteOrBuilder {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* JADX INFO: renamed from: A */
        public b m36568A(int i10) {
            m25918q();
            ((AesCtrHmacStreamingKey) this.f26351i).m36563h0(i10);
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
        public b m36569y(ByteString3 byteString3) {
            m25918q();
            ((AesCtrHmacStreamingKey) this.f26351i).m36562e0(byteString3);
            return this;
        }

        /* JADX INFO: renamed from: z */
        public b m36570z(AesCtrHmacStreamingParams aesCtrHmacStreamingParams) {
            m25918q();
            ((AesCtrHmacStreamingKey) this.f26351i).m36567g0(aesCtrHmacStreamingParams);
            return this;
        }

        public b() {
            super(AesCtrHmacStreamingKey.DEFAULT_INSTANCE);
        }
    }

    static {
        AesCtrHmacStreamingKey aesCtrHmacStreamingKey = new AesCtrHmacStreamingKey();
        DEFAULT_INSTANCE = aesCtrHmacStreamingKey;
        GeneratedMessageLite.m25890S(AesCtrHmacStreamingKey.class, aesCtrHmacStreamingKey);
    }

    /* JADX INFO: renamed from: c0 */
    public static b m36560c0() {
        return DEFAULT_INSTANCE.m25908t();
    }

    /* JADX INFO: renamed from: d0 */
    public static AesCtrHmacStreamingKey m36561d0(ByteString3 byteString3, ExtensionRegistryLite extensionRegistryLite) {
        return (AesCtrHmacStreamingKey) GeneratedMessageLite.m25884L(DEFAULT_INSTANCE, byteString3, extensionRegistryLite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public void m36562e0(ByteString3 byteString3) {
        byteString3.getClass();
        this.keyValue_ = byteString3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public void m36563h0(int i10) {
        this.version_ = i10;
    }

    /* JADX INFO: renamed from: Z */
    public ByteString3 m36564Z() {
        return this.keyValue_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ MessageLite mo25068a() {
        return super.mo25068a();
    }

    /* JADX INFO: renamed from: a0 */
    public AesCtrHmacStreamingParams m36565a0() {
        AesCtrHmacStreamingParams aesCtrHmacStreamingParams = this.params_;
        return aesCtrHmacStreamingParams == null ? AesCtrHmacStreamingParams.m36587b0() : aesCtrHmacStreamingParams;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ MessageLite.a mo25058b() {
        return super.mo25058b();
    }

    /* JADX INFO: renamed from: b0 */
    public int m36566b0() {
        return this.version_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ MessageLite.a mo25060d() {
        return super.mo25060d();
    }

    /* JADX INFO: renamed from: g0 */
    public final void m36567g0(AesCtrHmacStreamingParams aesCtrHmacStreamingParams) {
        aesCtrHmacStreamingParams.getClass();
        this.params_ = aesCtrHmacStreamingParams;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    /* JADX INFO: renamed from: w */
    public final Object mo25911w(GeneratedMessageLite.f fVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.f38819a[fVar.ordinal()]) {
            case 1:
                return new AesCtrHmacStreamingKey();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m25883J(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"version_", "params_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC7789a0<AesCtrHmacStreamingKey> bVar = PARSER;
                if (bVar == null) {
                    synchronized (AesCtrHmacStreamingKey.class) {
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

package p432o6;

import com.google.crypto.tink.shaded.protobuf.AbstractMessageLite;
import com.google.crypto.tink.shaded.protobuf.ByteString3;
import com.google.crypto.tink.shaded.protobuf.CodedInputStream;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.InterfaceC7789a0;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder;
import java.io.InputStream;

/* JADX INFO: renamed from: o6.z, reason: use source file name */
/* JADX INFO: compiled from: EncryptedKeyset.java */
/* JADX INFO: loaded from: classes3.dex */
public final class EncryptedKeyset extends GeneratedMessageLite<EncryptedKeyset, b> implements MessageLiteOrBuilder {
    private static final EncryptedKeyset DEFAULT_INSTANCE;
    public static final int ENCRYPTED_KEYSET_FIELD_NUMBER = 2;
    public static final int KEYSET_INFO_FIELD_NUMBER = 3;
    private static volatile InterfaceC7789a0<EncryptedKeyset> PARSER;
    private ByteString3 encryptedKeyset_ = ByteString3.f26202i;
    private KeysetInfo keysetInfo_;

    /* JADX INFO: renamed from: o6.z$a */
    /* JADX INFO: compiled from: EncryptedKeyset.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38839a;

        static {
            int[] iArr = new int[GeneratedMessageLite.f.values().length];
            f38839a = iArr;
            try {
                iArr[GeneratedMessageLite.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38839a[GeneratedMessageLite.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38839a[GeneratedMessageLite.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f38839a[GeneratedMessageLite.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f38839a[GeneratedMessageLite.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f38839a[GeneratedMessageLite.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f38839a[GeneratedMessageLite.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: o6.z$b */
    /* JADX INFO: compiled from: EncryptedKeyset.java */
    public static final class b extends GeneratedMessageLite.a<EncryptedKeyset, b> implements MessageLiteOrBuilder {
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
        public b m36786y(ByteString3 byteString3) {
            m25918q();
            ((EncryptedKeyset) this.f26351i).m36784b0(byteString3);
            return this;
        }

        /* JADX INFO: renamed from: z */
        public b m36787z(KeysetInfo keysetInfo) {
            m25918q();
            ((EncryptedKeyset) this.f26351i).m36785c0(keysetInfo);
            return this;
        }

        public b() {
            super(EncryptedKeyset.DEFAULT_INSTANCE);
        }
    }

    static {
        EncryptedKeyset encryptedKeyset = new EncryptedKeyset();
        DEFAULT_INSTANCE = encryptedKeyset;
        GeneratedMessageLite.m25890S(EncryptedKeyset.class, encryptedKeyset);
    }

    /* JADX INFO: renamed from: Z */
    public static b m36781Z() {
        return DEFAULT_INSTANCE.m25908t();
    }

    /* JADX INFO: renamed from: a0 */
    public static EncryptedKeyset m36782a0(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (EncryptedKeyset) GeneratedMessageLite.m25885M(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: renamed from: Y */
    public ByteString3 m36783Y() {
        return this.encryptedKeyset_;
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

    /* JADX INFO: renamed from: b0 */
    public final void m36784b0(ByteString3 byteString3) {
        byteString3.getClass();
        this.encryptedKeyset_ = byteString3;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m36785c0(KeysetInfo keysetInfo) {
        keysetInfo.getClass();
        this.keysetInfo_ = keysetInfo;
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
        switch (a.f38839a[fVar.ordinal()]) {
            case 1:
                return new EncryptedKeyset();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m25883J(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003\t", new Object[]{"encryptedKeyset_", "keysetInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC7789a0<EncryptedKeyset> bVar = PARSER;
                if (bVar == null) {
                    synchronized (EncryptedKeyset.class) {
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

package p355k5;

import com.google.crypto.tink.shaded.protobuf.AbstractMessageLite;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.CodedInputStream;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder;
import com.google.crypto.tink.shaded.protobuf.Parser2;

/* JADX INFO: renamed from: k5.S, reason: use source file name */
/* JADX INFO: compiled from: XChaCha20Poly1305KeyFormat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class XChaCha20Poly1305KeyFormat extends GeneratedMessageLite<XChaCha20Poly1305KeyFormat, b> implements MessageLiteOrBuilder {
    private static final XChaCha20Poly1305KeyFormat DEFAULT_INSTANCE;
    private static volatile Parser2<XChaCha20Poly1305KeyFormat> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int version_;

    /* JADX INFO: renamed from: k5.S$a */
    /* JADX INFO: compiled from: XChaCha20Poly1305KeyFormat.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16676a;

        static {
            int[] iArr = new int[GeneratedMessageLite.f.values().length];
            f16676a = iArr;
            try {
                iArr[GeneratedMessageLite.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16676a[GeneratedMessageLite.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16676a[GeneratedMessageLite.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16676a[GeneratedMessageLite.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16676a[GeneratedMessageLite.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f16676a[GeneratedMessageLite.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f16676a[GeneratedMessageLite.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: k5.S$b */
    /* JADX INFO: compiled from: XChaCha20Poly1305KeyFormat.java */
    public static final class b extends GeneratedMessageLite.a<XChaCha20Poly1305KeyFormat, b> implements MessageLiteOrBuilder {
        public /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a, com.google.crypto.tink.shaded.protobuf.MessageLite.a
        /* JADX INFO: renamed from: N */
        public /* bridge */ /* synthetic */ MessageLite.a mo13195k(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return super.mo13086N(codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ MessageLite mo13089a() {
            return super.mo13089a();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.MessageLite.a
        public /* bridge */ /* synthetic */ MessageLite build() {
            return super.build();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ Object mo13193i() {
            return super.clone();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a, com.google.crypto.tink.shaded.protobuf.MessageLite.a
        /* JADX INFO: renamed from: g0 */
        public /* bridge */ /* synthetic */ MessageLite.a mo13087g0(MessageLite messageLite) {
            return super.mo13087g0(messageLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a
        /* JADX INFO: renamed from: i */
        public /* bridge */ /* synthetic */ AbstractMessageLite.a mo13193i() {
            return super.clone();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a
        /* JADX INFO: renamed from: j */
        public /* bridge */ /* synthetic */ AbstractMessageLite.a mo13194j(AbstractMessageLite abstractMessageLite) {
            return super.mo13194j((GeneratedMessageLite) abstractMessageLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a
        /* JADX INFO: renamed from: k */
        public /* bridge */ /* synthetic */ AbstractMessageLite.a mo13195k(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return super.mo13086N(codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a, com.google.crypto.tink.shaded.protobuf.MessageLite.a
        /* JADX INFO: renamed from: o0 */
        public /* bridge */ /* synthetic */ MessageLite mo13088o0() {
            return super.mo13088o0();
        }

        public b() {
            super(XChaCha20Poly1305KeyFormat.DEFAULT_INSTANCE);
        }
    }

    static {
        XChaCha20Poly1305KeyFormat xChaCha20Poly1305KeyFormat = new XChaCha20Poly1305KeyFormat();
        DEFAULT_INSTANCE = xChaCha20Poly1305KeyFormat;
        GeneratedMessageLite.m13911S(XChaCha20Poly1305KeyFormat.class, xChaCha20Poly1305KeyFormat);
    }

    /* JADX INFO: renamed from: W */
    public static XChaCha20Poly1305KeyFormat m19461W() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: X */
    public static XChaCha20Poly1305KeyFormat m19462X(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (XChaCha20Poly1305KeyFormat) GeneratedMessageLite.m13905L(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ MessageLite mo13089a() {
        return super.mo13089a();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ MessageLite.a mo13079b() {
        return super.mo13079b();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ MessageLite.a mo13081d() {
        return super.mo13081d();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    /* JADX INFO: renamed from: w */
    public final Object mo13932w(GeneratedMessageLite.f fVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.f16676a[fVar.ordinal()]) {
            case 1:
                return new XChaCha20Poly1305KeyFormat();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m13904J(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"version_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser2<XChaCha20Poly1305KeyFormat> bVar = PARSER;
                if (bVar == null) {
                    synchronized (XChaCha20Poly1305KeyFormat.class) {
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

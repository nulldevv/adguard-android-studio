package p432o6;

import com.google.crypto.tink.shaded.protobuf.AbstractMessageLite;
import com.google.crypto.tink.shaded.protobuf.CodedInputStream;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.InterfaceC7789a0;
import com.google.crypto.tink.shaded.protobuf.Internal2;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: o6.I, reason: use source file name */
/* JADX INFO: compiled from: Keyset.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Keyset extends GeneratedMessageLite<Keyset, b> implements MessageLiteOrBuilder {
    private static final Keyset DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile InterfaceC7789a0<Keyset> PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private Internal2.i<c> key_ = GeneratedMessageLite.m25892x();
    private int primaryKeyId_;

    /* JADX INFO: renamed from: o6.I$a */
    /* JADX INFO: compiled from: Keyset.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38804a;

        static {
            int[] iArr = new int[GeneratedMessageLite.f.values().length];
            f38804a = iArr;
            try {
                iArr[GeneratedMessageLite.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38804a[GeneratedMessageLite.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38804a[GeneratedMessageLite.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f38804a[GeneratedMessageLite.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f38804a[GeneratedMessageLite.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f38804a[GeneratedMessageLite.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f38804a[GeneratedMessageLite.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: o6.I$b */
    /* JADX INFO: compiled from: Keyset.java */
    public static final class b extends GeneratedMessageLite.a<Keyset, b> implements MessageLiteOrBuilder {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* JADX INFO: renamed from: A */
        public int m36399A() {
            return ((Keyset) this.f26351i).m36395b0();
        }

        /* JADX INFO: renamed from: B */
        public List<c> m36400B() {
            return Collections.unmodifiableList(((Keyset) this.f26351i).m36396c0());
        }

        /* JADX INFO: renamed from: C */
        public b m36401C(int i10) {
            m25918q();
            ((Keyset) this.f26351i).m36398i0(i10);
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
        public b m36402y(c cVar) {
            m25918q();
            ((Keyset) this.f26351i).m36392Y(cVar);
            return this;
        }

        /* JADX INFO: renamed from: z */
        public c m36403z(int i10) {
            return ((Keyset) this.f26351i).m36394a0(i10);
        }

        public b() {
            super(Keyset.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: o6.I$c */
    /* JADX INFO: compiled from: Keyset.java */
    public static final class c extends GeneratedMessageLite<c, a> implements MessageLiteOrBuilder {
        private static final c DEFAULT_INSTANCE;
        public static final int KEY_DATA_FIELD_NUMBER = 1;
        public static final int KEY_ID_FIELD_NUMBER = 3;
        public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
        private static volatile InterfaceC7789a0<c> PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        private KeyData keyData_;
        private int keyId_;
        private int outputPrefixType_;
        private int status_;

        /* JADX INFO: renamed from: o6.I$c$a */
        /* JADX INFO: compiled from: Keyset.java */
        public static final class a extends GeneratedMessageLite.a<c, a> implements MessageLiteOrBuilder {
            public /* synthetic */ a(a aVar) {
                this();
            }

            /* JADX INFO: renamed from: A */
            public a m36419A(OutputPrefixType outputPrefixType) {
                m25918q();
                ((c) this.f26351i).m36410j0(outputPrefixType);
                return this;
            }

            /* JADX INFO: renamed from: B */
            public a m36420B(KeyStatusType keyStatusType) {
                m25918q();
                ((c) this.f26351i).m36418k0(keyStatusType);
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
            public a m36421y(KeyData keyData) {
                m25918q();
                ((c) this.f26351i).m36416h0(keyData);
                return this;
            }

            /* JADX INFO: renamed from: z */
            public a m36422z(int i10) {
                m25918q();
                ((c) this.f26351i).m36417i0(i10);
                return this;
            }

            public a() {
                super(c.DEFAULT_INSTANCE);
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            GeneratedMessageLite.m25890S(c.class, cVar);
        }

        /* JADX INFO: renamed from: g0 */
        public static a m36409g0() {
            return DEFAULT_INSTANCE.m25908t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j0 */
        public void m36410j0(OutputPrefixType outputPrefixType) {
            this.outputPrefixType_ = outputPrefixType.getNumber();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ MessageLite mo25068a() {
            return super.mo25068a();
        }

        /* JADX INFO: renamed from: a0 */
        public KeyData m36411a0() {
            KeyData keyData = this.keyData_;
            return keyData == null ? KeyData.m36357Z() : keyData;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
        /* JADX INFO: renamed from: b */
        public /* bridge */ /* synthetic */ MessageLite.a mo25058b() {
            return super.mo25058b();
        }

        /* JADX INFO: renamed from: b0 */
        public int m36412b0() {
            return this.keyId_;
        }

        /* JADX INFO: renamed from: c0 */
        public OutputPrefixType m36413c0() {
            OutputPrefixType outputPrefixTypeForNumber = OutputPrefixType.forNumber(this.outputPrefixType_);
            return outputPrefixTypeForNumber == null ? OutputPrefixType.UNRECOGNIZED : outputPrefixTypeForNumber;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
        /* JADX INFO: renamed from: d */
        public /* bridge */ /* synthetic */ MessageLite.a mo25060d() {
            return super.mo25060d();
        }

        /* JADX INFO: renamed from: d0 */
        public KeyStatusType m36414d0() {
            KeyStatusType keyStatusTypeForNumber = KeyStatusType.forNumber(this.status_);
            return keyStatusTypeForNumber == null ? KeyStatusType.UNRECOGNIZED : keyStatusTypeForNumber;
        }

        /* JADX INFO: renamed from: e0 */
        public boolean m36415e0() {
            return this.keyData_ != null;
        }

        /* JADX INFO: renamed from: h0 */
        public final void m36416h0(KeyData keyData) {
            keyData.getClass();
            this.keyData_ = keyData;
        }

        /* JADX INFO: renamed from: i0 */
        public final void m36417i0(int i10) {
            this.keyId_ = i10;
        }

        /* JADX INFO: renamed from: k0 */
        public final void m36418k0(KeyStatusType keyStatusType) {
            this.status_ = keyStatusType.getNumber();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
        /* JADX INFO: renamed from: w */
        public final Object mo25911w(GeneratedMessageLite.f fVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.f38804a[fVar.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a(aVar);
                case 3:
                    return GeneratedMessageLite.m25883J(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", new Object[]{"keyData_", "status_", "keyId_", "outputPrefixType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    InterfaceC7789a0<c> bVar = PARSER;
                    if (bVar == null) {
                        synchronized (c.class) {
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

    static {
        Keyset keyset = new Keyset();
        DEFAULT_INSTANCE = keyset;
        GeneratedMessageLite.m25890S(Keyset.class, keyset);
    }

    /* JADX INFO: renamed from: e0 */
    public static b m36389e0() {
        return DEFAULT_INSTANCE.m25908t();
    }

    /* JADX INFO: renamed from: g0 */
    public static Keyset m36390g0(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Keyset) GeneratedMessageLite.m25885M(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: renamed from: h0 */
    public static Keyset m36391h0(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Keyset) GeneratedMessageLite.m25886O(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    /* JADX INFO: renamed from: Y */
    public final void m36392Y(c cVar) {
        cVar.getClass();
        m36393Z();
        this.key_.add(cVar);
    }

    /* JADX INFO: renamed from: Z */
    public final void m36393Z() {
        Internal2.i<c> iVar = this.key_;
        if (iVar.mo24967P0()) {
            return;
        }
        this.key_ = GeneratedMessageLite.m25882H(iVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ MessageLite mo25068a() {
        return super.mo25068a();
    }

    /* JADX INFO: renamed from: a0 */
    public c m36394a0(int i10) {
        return this.key_.get(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ MessageLite.a mo25058b() {
        return super.mo25058b();
    }

    /* JADX INFO: renamed from: b0 */
    public int m36395b0() {
        return this.key_.size();
    }

    /* JADX INFO: renamed from: c0 */
    public List<c> m36396c0() {
        return this.key_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ MessageLite.a mo25060d() {
        return super.mo25060d();
    }

    /* JADX INFO: renamed from: d0 */
    public int m36397d0() {
        return this.primaryKeyId_;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m36398i0(int i10) {
        this.primaryKeyId_ = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    /* JADX INFO: renamed from: w */
    public final Object mo25911w(GeneratedMessageLite.f fVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.f38804a[fVar.ordinal()]) {
            case 1:
                return new Keyset();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m25883J(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "key_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC7789a0<Keyset> bVar = PARSER;
                if (bVar == null) {
                    synchronized (Keyset.class) {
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

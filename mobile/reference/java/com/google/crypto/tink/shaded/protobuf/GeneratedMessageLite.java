package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.a;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y, reason: use source file name */
/* JADX INFO: compiled from: GeneratedMessageLite.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class GeneratedMessageLite<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractMessageLite<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, GeneratedMessageLite<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected UnknownFieldSetLite unknownFields = UnknownFieldSetLite.m25673c();

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$a */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class a<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractMessageLite.a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: e */
        public final MessageType f26350e;

        /* JADX INFO: renamed from: i */
        public MessageType f26351i;

        public a(MessageType messagetype) {
            this.f26350e = messagetype;
            if (messagetype.m25896E()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f26351i = (MessageType) m25914x();
        }

        /* JADX INFO: renamed from: w */
        public static <MessageType> void m25913w(MessageType messagetype, MessageType messagetype2) {
            Protobuf.m25186a().m25189d(messagetype).mo25116a(messagetype, messagetype2);
        }

        /* JADX INFO: renamed from: x */
        private MessageType m25914x() {
            return (MessageType) this.f26350e.m25900K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return GeneratedMessageLite.m25881D(this.f26351i, false);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public final MessageType build() {
            MessageType messagetype = (MessageType) mo25067p0();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw AbstractMessageLite.a.m25171m(messagetype);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public MessageType mo25067p0() {
            if (!this.f26351i.m25896E()) {
                return this.f26351i;
            }
            this.f26351i.m25897F();
            return this.f26351i;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType mo25172i() {
            BuilderType buildertype = (BuilderType) mo25068a().mo25060d();
            buildertype.f26351i = (MessageType) mo25067p0();
            return buildertype;
        }

        /* JADX INFO: renamed from: q */
        public final void m25918q() {
            if (this.f26351i.m25896E()) {
                return;
            }
            m25919r();
        }

        /* JADX INFO: renamed from: r */
        public void m25919r() {
            MessageType messagetype = (MessageType) m25914x();
            m25913w(messagetype, this.f26351i);
            this.f26351i = messagetype;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public MessageType mo25068a() {
            return this.f26350e;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public BuilderType mo25173j(MessageType messagetype) {
            return (BuilderType) m25923v(messagetype);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType mo25174k(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            m25918q();
            try {
                Protobuf.m25186a().m25189d(this.f26351i).mo25122f(this.f26351i, CodedInputStreamReader.m25391P(codedInputStream), extensionRegistryLite);
                return this;
            } catch (RuntimeException e10) {
                if (e10.getCause() instanceof IOException) {
                    throw ((IOException) e10.getCause());
                }
                throw e10;
            }
        }

        /* JADX INFO: renamed from: v */
        public BuilderType m25923v(MessageType messagetype) {
            if (mo25068a().equals(messagetype)) {
                return this;
            }
            m25918q();
            m25913w(this.f26351i, messagetype);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$b */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static class b<T extends GeneratedMessageLite<T, ?>> extends AbstractParser<T> {

        /* JADX INFO: renamed from: b */
        public final T f26352b;

        public b(T t10) {
            this.f26352b = t10;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC7789a0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public T mo25177b(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (T) GeneratedMessageLite.m25888Q(this.f26352b, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$c */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends GeneratedMessageLite<MessageType, BuilderType> implements MessageLiteOrBuilder {
        protected FieldSet<d> extensions = FieldSet.m25839h();

        /* JADX INFO: renamed from: V */
        public FieldSet<d> m25925V() {
            if (this.extensions.m25852n()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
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

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
        /* JADX INFO: renamed from: d */
        public /* bridge */ /* synthetic */ MessageLite.a mo25060d() {
            return super.mo25060d();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$d */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static final class d implements FieldSet.b<d> {

        /* JADX INFO: renamed from: e */
        public final Internal2.d<?> f26353e;

        /* JADX INFO: renamed from: i */
        public final int f26354i;

        /* JADX INFO: renamed from: j */
        public final WireFormat.b f26355j;

        /* JADX INFO: renamed from: k */
        public final boolean f26356k;

        /* JADX INFO: renamed from: l */
        public final boolean f26357l;

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.b
        /* JADX INFO: renamed from: a */
        public WireFormat.b mo25860a() {
            return this.f26355j;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.b
        /* JADX INFO: renamed from: b */
        public WireFormat.c mo25861b() {
            return this.f26355j.getJavaType();
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.f26354i - dVar.f26354i;
        }

        /* JADX INFO: renamed from: d */
        public Internal2.d<?> m25927d() {
            return this.f26353e;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.b
        public int getNumber() {
            return this.f26354i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.b
        /* JADX INFO: renamed from: h */
        public MessageLite.a mo25862h(MessageLite.a aVar, MessageLite messageLite) {
            return ((a) aVar).m25923v((GeneratedMessageLite) messageLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.b
        public boolean isPacked() {
            return this.f26357l;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.b
        public boolean isRepeated() {
            return this.f26356k;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$e */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static class e<ContainingType extends MessageLite, Type> extends ExtensionLite<ContainingType, Type> {

        /* JADX INFO: renamed from: a */
        public final MessageLite f26358a;

        /* JADX INFO: renamed from: b */
        public final d f26359b;

        /* JADX INFO: renamed from: a */
        public WireFormat.b m25928a() {
            return this.f26359b.mo25860a();
        }

        /* JADX INFO: renamed from: b */
        public MessageLite m25929b() {
            return this.f26358a;
        }

        /* JADX INFO: renamed from: c */
        public int m25930c() {
            return this.f26359b.getNumber();
        }

        /* JADX INFO: renamed from: d */
        public boolean m25931d() {
            return this.f26359b.f26356k;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$f */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public enum f {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    /* JADX INFO: renamed from: C */
    public static Object m25880C(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: renamed from: D */
    public static final <T extends GeneratedMessageLite<T, ?>> boolean m25881D(T t10, boolean z9) {
        byte bByteValue = ((Byte) t10.m25909u(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo25118c = Protobuf.m25186a().m25189d(t10).mo25118c(t10);
        if (z9) {
            t10.m25910v(f.SET_MEMOIZED_IS_INITIALIZED, zMo25118c ? t10 : null);
        }
        return zMo25118c;
    }

    /* JADX INFO: renamed from: H */
    public static <E> Internal2.i<E> m25882H(Internal2.i<E> iVar) {
        int size = iVar.size();
        return iVar.mo24966D(size == 0 ? 10 : size * 2);
    }

    /* JADX INFO: renamed from: J */
    public static Object m25883J(MessageLite messageLite, String str, Object[] objArr) {
        return new RawMessageInfo(messageLite, str, objArr);
    }

    /* JADX INFO: renamed from: L */
    public static <T extends GeneratedMessageLite<T, ?>> T m25884L(T t10, ByteString3 byteString3, ExtensionRegistryLite extensionRegistryLite) {
        return (T) m25891o(m25887P(t10, byteString3, extensionRegistryLite));
    }

    /* JADX INFO: renamed from: M */
    public static <T extends GeneratedMessageLite<T, ?>> T m25885M(T t10, InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (T) m25891o(m25888Q(t10, CodedInputStream.m25327f(inputStream), extensionRegistryLite));
    }

    /* JADX INFO: renamed from: O */
    public static <T extends GeneratedMessageLite<T, ?>> T m25886O(T t10, byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (T) m25891o(m25889R(t10, bArr, 0, bArr.length, extensionRegistryLite));
    }

    /* JADX INFO: renamed from: P */
    public static <T extends GeneratedMessageLite<T, ?>> T m25887P(T t10, ByteString3 byteString3, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        CodedInputStream codedInputStreamMo25311q = byteString3.mo25311q();
        T t11 = (T) m25888Q(t10, codedInputStreamMo25311q, extensionRegistryLite);
        try {
            codedInputStreamMo25311q.mo25337a(0);
            return t11;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.m24981k(t11);
        }
    }

    /* JADX INFO: renamed from: Q */
    public static <T extends GeneratedMessageLite<T, ?>> T m25888Q(T t10, CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        T t11 = (T) t10.m25900K();
        try {
            Schema schemaM25189d = Protobuf.m25186a().m25189d(t11);
            schemaM25189d.mo25122f(t11, CodedInputStreamReader.m25391P(codedInputStream), extensionRegistryLite);
            schemaM25189d.mo25117b(t11);
            return t11;
        } catch (InvalidProtocolBufferException e10) {
            e = e10;
            if (e.m24979a()) {
                e = new InvalidProtocolBufferException(e);
            }
            throw e.m24981k(t11);
        } catch (UninitializedMessageException e11) {
            throw e11.m25647a().m24981k(t11);
        } catch (IOException e12) {
            if (e12.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e12.getCause());
            }
            throw new InvalidProtocolBufferException(e12).m24981k(t11);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e13.getCause());
            }
            throw e13;
        }
    }

    /* JADX INFO: renamed from: R */
    public static <T extends GeneratedMessageLite<T, ?>> T m25889R(T t10, byte[] bArr, int i10, int i11, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        T t11 = (T) t10.m25900K();
        try {
            Schema schemaM25189d = Protobuf.m25186a().m25189d(t11);
            schemaM25189d.mo25119d(t11, bArr, i10, i10 + i11, new ArrayDecoders.b(extensionRegistryLite));
            schemaM25189d.mo25117b(t11);
            return t11;
        } catch (InvalidProtocolBufferException e10) {
            e = e10;
            if (e.m24979a()) {
                e = new InvalidProtocolBufferException(e);
            }
            throw e.m24981k(t11);
        } catch (UninitializedMessageException e11) {
            throw e11.m25647a().m24981k(t11);
        } catch (IOException e12) {
            if (e12.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e12.getCause());
            }
            throw new InvalidProtocolBufferException(e12).m24981k(t11);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.m24978m().m24981k(t11);
        }
    }

    /* JADX INFO: renamed from: S */
    public static <T extends GeneratedMessageLite<?, ?>> void m25890S(Class<T> cls, T t10) {
        t10.m25898G();
        defaultInstanceMap.put(cls, t10);
    }

    /* JADX INFO: renamed from: o */
    public static <T extends GeneratedMessageLite<T, ?>> T m25891o(T t10) throws InvalidProtocolBufferException {
        if (t10 == null || t10.isInitialized()) {
            return t10;
        }
        throw t10.m25169l().m25647a().m24981k(t10);
    }

    /* JADX INFO: renamed from: x */
    public static <E> Internal2.i<E> m25892x() {
        return ProtobufArrayList.m25233c();
    }

    /* JADX INFO: renamed from: y */
    public static <T extends GeneratedMessageLite<?, ?>> T m25893y(Class<T> cls) {
        GeneratedMessageLite<?, ?> generatedMessageLite = defaultInstanceMap.get(cls);
        if (generatedMessageLite == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                generatedMessageLite = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (generatedMessageLite == null) {
            generatedMessageLite = (T) ((GeneratedMessageLite) UnsafeUtil.m25757k(cls)).mo25068a();
            if (generatedMessageLite == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, generatedMessageLite);
        }
        return (T) generatedMessageLite;
    }

    /* JADX INFO: renamed from: A */
    public int m25894A() {
        return this.memoizedHashCode;
    }

    /* JADX INFO: renamed from: B */
    public boolean m25895B() {
        return m25894A() == 0;
    }

    /* JADX INFO: renamed from: E */
    public boolean m25896E() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: F */
    public void m25897F() {
        Protobuf.m25186a().m25189d(this).mo25117b(this);
        m25898G();
    }

    /* JADX INFO: renamed from: G */
    public void m25898G() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public final BuilderType mo25060d() {
        return (BuilderType) m25909u(f.NEW_BUILDER);
    }

    /* JADX INFO: renamed from: K */
    public MessageType m25900K() {
        return (MessageType) m25909u(f.NEW_MUTABLE_INSTANCE);
    }

    /* JADX INFO: renamed from: T */
    public void m25901T(int i10) {
        this.memoizedHashCode = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final BuilderType mo25058b() {
        return (BuilderType) ((a) m25909u(f.NEW_BUILDER)).m25923v(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: c */
    public int mo25059c() {
        return mo25167j(null);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: e */
    public final InterfaceC7789a0<MessageType> mo25061e() {
        return (InterfaceC7789a0) m25909u(f.GET_PARSER);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return Protobuf.m25186a().m25189d(this).mo25124g(this, (GeneratedMessageLite) obj);
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: f */
    public void mo25062f(CodedOutputStream codedOutputStream) {
        Protobuf.m25186a().m25189d(this).mo25120e(this, CodedOutputStreamWriter.m25585P(codedOutputStream));
    }

    public int hashCode() {
        if (m25896E()) {
            return m25906r();
        }
        if (m25895B()) {
            m25901T(m25906r());
        }
        return m25894A();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite
    /* JADX INFO: renamed from: i */
    public int mo25166i() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return m25881D(this, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite
    /* JADX INFO: renamed from: j */
    public int mo25167j(Schema schema) {
        if (!m25896E()) {
            if (mo25166i() != Integer.MAX_VALUE) {
                return mo25166i();
            }
            int iM25907s = m25907s(schema);
            mo25170m(iM25907s);
            return iM25907s;
        }
        int iM25907s2 = m25907s(schema);
        if (iM25907s2 >= 0) {
            return iM25907s2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iM25907s2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite
    /* JADX INFO: renamed from: m */
    public void mo25170m(int i10) {
        if (i10 >= 0) {
            this.memoizedSerializedSize = (i10 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i10);
        }
    }

    /* JADX INFO: renamed from: n */
    public Object m25903n() {
        return m25909u(f.BUILD_MESSAGE_INFO);
    }

    /* JADX INFO: renamed from: p */
    public void m25904p() {
        this.memoizedHashCode = 0;
    }

    /* JADX INFO: renamed from: q */
    public void m25905q() {
        mo25170m(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: r */
    public int m25906r() {
        return Protobuf.m25186a().m25189d(this).mo25130j(this);
    }

    /* JADX INFO: renamed from: s */
    public final int m25907s(Schema<?> schema) {
        return schema == null ? Protobuf.m25186a().m25189d(this).mo25126h(this) : schema.mo25126h(this);
    }

    /* JADX INFO: renamed from: t */
    public final <MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType m25908t() {
        return (BuilderType) m25909u(f.NEW_BUILDER);
    }

    public String toString() {
        return MessageLiteToString.m25074f(this, super.toString());
    }

    /* JADX INFO: renamed from: u */
    public Object m25909u(f fVar) {
        return mo25911w(fVar, null, null);
    }

    /* JADX INFO: renamed from: v */
    public Object m25910v(f fVar, Object obj) {
        return mo25911w(fVar, obj, null);
    }

    /* JADX INFO: renamed from: w */
    public abstract Object mo25911w(f fVar, Object obj, Object obj2);

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final MessageType mo25068a() {
        return (MessageType) m25909u(f.GET_DEFAULT_INSTANCE);
    }
}

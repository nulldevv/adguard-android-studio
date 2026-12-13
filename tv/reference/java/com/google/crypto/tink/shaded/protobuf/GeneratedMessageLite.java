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
/* JADX INFO: loaded from: classes2.dex */
public abstract class GeneratedMessageLite<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractMessageLite<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, GeneratedMessageLite<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected UnknownFieldSetLite unknownFields = UnknownFieldSetLite.m13694c();

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$a */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class a<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractMessageLite.a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: e */
        public final MessageType f11963e;

        /* JADX INFO: renamed from: i */
        public MessageType f11964i;

        public a(MessageType messagetype) {
            this.f11963e = messagetype;
            if (messagetype.m13917E()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f11964i = (MessageType) m13935x();
        }

        /* JADX INFO: renamed from: w */
        public static <MessageType> void m13934w(MessageType messagetype, MessageType messagetype2) {
            Protobuf.m13207a().m13210d(messagetype).mo13137a(messagetype, messagetype2);
        }

        /* JADX INFO: renamed from: x */
        private MessageType m13935x() {
            return (MessageType) this.f11963e.m13921K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return GeneratedMessageLite.m13902D(this.f11964i, false);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public final MessageType build() {
            MessageType messagetype = (MessageType) mo13088o0();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw AbstractMessageLite.a.m13192m(messagetype);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public MessageType mo13088o0() {
            if (!this.f11964i.m13917E()) {
                return this.f11964i;
            }
            this.f11964i.m13918F();
            return this.f11964i;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType mo13193i() {
            BuilderType buildertype = (BuilderType) mo13089a().mo13081d();
            buildertype.f11964i = (MessageType) mo13088o0();
            return buildertype;
        }

        /* JADX INFO: renamed from: q */
        public final void m13939q() {
            if (this.f11964i.m13917E()) {
                return;
            }
            m13940r();
        }

        /* JADX INFO: renamed from: r */
        public void m13940r() {
            MessageType messagetype = (MessageType) m13935x();
            m13934w(messagetype, this.f11964i);
            this.f11964i = messagetype;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public MessageType mo13089a() {
            return this.f11963e;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public BuilderType mo13194j(MessageType messagetype) {
            return (BuilderType) m13944v(messagetype);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType mo13195k(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            m13939q();
            try {
                Protobuf.m13207a().m13210d(this.f11964i).mo13143f(this.f11964i, CodedInputStreamReader.m13412P(codedInputStream), extensionRegistryLite);
                return this;
            } catch (RuntimeException e9) {
                if (e9.getCause() instanceof IOException) {
                    throw ((IOException) e9.getCause());
                }
                throw e9;
            }
        }

        /* JADX INFO: renamed from: v */
        public BuilderType m13944v(MessageType messagetype) {
            if (mo13089a().equals(messagetype)) {
                return this;
            }
            m13939q();
            m13934w(this.f11964i, messagetype);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$b */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static class b<T extends GeneratedMessageLite<T, ?>> extends AbstractParser<T> {

        /* JADX INFO: renamed from: b */
        public final T f11965b;

        public b(T t9) {
            this.f11965b = t9;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Parser2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public T mo13198b(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (T) GeneratedMessageLite.m13909Q(this.f11965b, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$c */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends GeneratedMessageLite<MessageType, BuilderType> implements MessageLiteOrBuilder {
        protected FieldSet<d> extensions = FieldSet.m13860h();

        /* JADX INFO: renamed from: V */
        public FieldSet<d> m13946V() {
            if (this.extensions.m13873n()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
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
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$d */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static final class d implements FieldSet.b<d> {

        /* JADX INFO: renamed from: e */
        public final Internal2.d<?> f11966e;

        /* JADX INFO: renamed from: i */
        public final int f11967i;

        /* JADX INFO: renamed from: j */
        public final WireFormat.b f11968j;

        /* JADX INFO: renamed from: k */
        public final boolean f11969k;

        /* JADX INFO: renamed from: l */
        public final boolean f11970l;

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.b
        /* JADX INFO: renamed from: a */
        public WireFormat.b mo13881a() {
            return this.f11968j;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.b
        /* JADX INFO: renamed from: b */
        public WireFormat.c mo13882b() {
            return this.f11968j.getJavaType();
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.f11967i - dVar.f11967i;
        }

        /* JADX INFO: renamed from: e */
        public Internal2.d<?> m13948e() {
            return this.f11966e;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.b
        public int getNumber() {
            return this.f11967i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.b
        /* JADX INFO: renamed from: h */
        public MessageLite.a mo13883h(MessageLite.a aVar, MessageLite messageLite) {
            return ((a) aVar).m13944v((GeneratedMessageLite) messageLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.b
        public boolean isPacked() {
            return this.f11970l;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.b
        public boolean isRepeated() {
            return this.f11969k;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$e */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static class e<ContainingType extends MessageLite, Type> extends ExtensionLite<ContainingType, Type> {

        /* JADX INFO: renamed from: a */
        public final MessageLite f11971a;

        /* JADX INFO: renamed from: b */
        public final d f11972b;

        /* JADX INFO: renamed from: a */
        public WireFormat.b m13949a() {
            return this.f11972b.mo13881a();
        }

        /* JADX INFO: renamed from: b */
        public MessageLite m13950b() {
            return this.f11971a;
        }

        /* JADX INFO: renamed from: c */
        public int m13951c() {
            return this.f11972b.getNumber();
        }

        /* JADX INFO: renamed from: d */
        public boolean m13952d() {
            return this.f11972b.f11969k;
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
    public static Object m13901C(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e9) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e9);
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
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
    public static final <T extends GeneratedMessageLite<T, ?>> boolean m13902D(T t9, boolean z9) {
        byte bByteValue = ((Byte) t9.m13930u(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo13139c = Protobuf.m13207a().m13210d(t9).mo13139c(t9);
        if (z9) {
            t9.m13931v(f.SET_MEMOIZED_IS_INITIALIZED, zMo13139c ? t9 : null);
        }
        return zMo13139c;
    }

    /* JADX INFO: renamed from: H */
    public static <E> Internal2.i<E> m13903H(Internal2.i<E> iVar) {
        int size = iVar.size();
        return iVar.mo12987B(size == 0 ? 10 : size * 2);
    }

    /* JADX INFO: renamed from: J */
    public static Object m13904J(MessageLite messageLite, String str, Object[] objArr) {
        return new RawMessageInfo(messageLite, str, objArr);
    }

    /* JADX INFO: renamed from: L */
    public static <T extends GeneratedMessageLite<T, ?>> T m13905L(T t9, ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (T) m13912o(m13908P(t9, byteString, extensionRegistryLite));
    }

    /* JADX INFO: renamed from: M */
    public static <T extends GeneratedMessageLite<T, ?>> T m13906M(T t9, InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (T) m13912o(m13909Q(t9, CodedInputStream.m13348f(inputStream), extensionRegistryLite));
    }

    /* JADX INFO: renamed from: O */
    public static <T extends GeneratedMessageLite<T, ?>> T m13907O(T t9, byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (T) m13912o(m13910R(t9, bArr, 0, bArr.length, extensionRegistryLite));
    }

    /* JADX INFO: renamed from: P */
    public static <T extends GeneratedMessageLite<T, ?>> T m13908P(T t9, ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        CodedInputStream codedInputStreamMo13332r = byteString.mo13332r();
        T t10 = (T) m13909Q(t9, codedInputStreamMo13332r, extensionRegistryLite);
        try {
            codedInputStreamMo13332r.mo13358a(0);
            return t10;
        } catch (InvalidProtocolBufferException e9) {
            throw e9.m13002k(t10);
        }
    }

    /* JADX INFO: renamed from: Q */
    public static <T extends GeneratedMessageLite<T, ?>> T m13909Q(T t9, CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        T t10 = (T) t9.m13921K();
        try {
            Schema schemaM13210d = Protobuf.m13207a().m13210d(t10);
            schemaM13210d.mo13143f(t10, CodedInputStreamReader.m13412P(codedInputStream), extensionRegistryLite);
            schemaM13210d.mo13138b(t10);
            return t10;
        } catch (InvalidProtocolBufferException e9) {
            e = e9;
            if (e.m13000a()) {
                e = new InvalidProtocolBufferException(e);
            }
            throw e.m13002k(t10);
        } catch (UninitializedMessageException e10) {
            throw e10.m13668a().m13002k(t10);
        } catch (IOException e11) {
            if (e11.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e11.getCause());
            }
            throw new InvalidProtocolBufferException(e11).m13002k(t10);
        } catch (RuntimeException e12) {
            if (e12.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e12.getCause());
            }
            throw e12;
        }
    }

    /* JADX INFO: renamed from: R */
    public static <T extends GeneratedMessageLite<T, ?>> T m13910R(T t9, byte[] bArr, int i9, int i10, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        T t10 = (T) t9.m13921K();
        try {
            Schema schemaM13210d = Protobuf.m13207a().m13210d(t10);
            schemaM13210d.mo13140d(t10, bArr, i9, i9 + i10, new ArrayDecoders.b(extensionRegistryLite));
            schemaM13210d.mo13138b(t10);
            return t10;
        } catch (InvalidProtocolBufferException e9) {
            e = e9;
            if (e.m13000a()) {
                e = new InvalidProtocolBufferException(e);
            }
            throw e.m13002k(t10);
        } catch (UninitializedMessageException e10) {
            throw e10.m13668a().m13002k(t10);
        } catch (IOException e11) {
            if (e11.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e11.getCause());
            }
            throw new InvalidProtocolBufferException(e11).m13002k(t10);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.m12999m().m13002k(t10);
        }
    }

    /* JADX INFO: renamed from: S */
    public static <T extends GeneratedMessageLite<?, ?>> void m13911S(Class<T> cls, T t9) {
        t9.m13919G();
        defaultInstanceMap.put(cls, t9);
    }

    /* JADX INFO: renamed from: o */
    public static <T extends GeneratedMessageLite<T, ?>> T m13912o(T t9) throws InvalidProtocolBufferException {
        if (t9 == null || t9.isInitialized()) {
            return t9;
        }
        throw t9.m13190l().m13668a().m13002k(t9);
    }

    /* JADX INFO: renamed from: x */
    public static <E> Internal2.i<E> m13913x() {
        return ProtobufArrayList.m13254c();
    }

    /* JADX INFO: renamed from: y */
    public static <T extends GeneratedMessageLite<?, ?>> T m13914y(Class<T> cls) {
        GeneratedMessageLite<?, ?> generatedMessageLite = defaultInstanceMap.get(cls);
        if (generatedMessageLite == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                generatedMessageLite = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e9) {
                throw new IllegalStateException("Class initialization cannot fail.", e9);
            }
        }
        if (generatedMessageLite == null) {
            generatedMessageLite = (T) ((GeneratedMessageLite) UnsafeUtil.m13778k(cls)).mo13089a();
            if (generatedMessageLite == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, generatedMessageLite);
        }
        return (T) generatedMessageLite;
    }

    /* JADX INFO: renamed from: A */
    public int m13915A() {
        return this.memoizedHashCode;
    }

    /* JADX INFO: renamed from: B */
    public boolean m13916B() {
        return m13915A() == 0;
    }

    /* JADX INFO: renamed from: E */
    public boolean m13917E() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: F */
    public void m13918F() {
        Protobuf.m13207a().m13210d(this).mo13138b(this);
        m13919G();
    }

    /* JADX INFO: renamed from: G */
    public void m13919G() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public final BuilderType mo13081d() {
        return (BuilderType) m13930u(f.NEW_BUILDER);
    }

    /* JADX INFO: renamed from: K */
    public MessageType m13921K() {
        return (MessageType) m13930u(f.NEW_MUTABLE_INSTANCE);
    }

    /* JADX INFO: renamed from: T */
    public void m13922T(int i9) {
        this.memoizedHashCode = i9;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final BuilderType mo13079b() {
        return (BuilderType) ((a) m13930u(f.NEW_BUILDER)).m13944v(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: c */
    public int mo13080c() {
        return mo13188j(null);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: e */
    public final Parser2<MessageType> mo13082e() {
        return (Parser2) m13930u(f.GET_PARSER);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return Protobuf.m13207a().m13210d(this).mo13145g(this, (GeneratedMessageLite) obj);
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    /* JADX INFO: renamed from: f */
    public void mo13083f(CodedOutputStream codedOutputStream) {
        Protobuf.m13207a().m13210d(this).mo13141e(this, CodedOutputStreamWriter.m13606P(codedOutputStream));
    }

    public int hashCode() {
        if (m13917E()) {
            return m13927r();
        }
        if (m13916B()) {
            m13922T(m13927r());
        }
        return m13915A();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite
    /* JADX INFO: renamed from: i */
    public int mo13187i() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return m13902D(this, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite
    /* JADX INFO: renamed from: j */
    public int mo13188j(Schema schema) {
        if (!m13917E()) {
            if (mo13187i() != Integer.MAX_VALUE) {
                return mo13187i();
            }
            int iM13928s = m13928s(schema);
            mo13191m(iM13928s);
            return iM13928s;
        }
        int iM13928s2 = m13928s(schema);
        if (iM13928s2 >= 0) {
            return iM13928s2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iM13928s2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite
    /* JADX INFO: renamed from: m */
    public void mo13191m(int i9) {
        if (i9 >= 0) {
            this.memoizedSerializedSize = (i9 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i9);
        }
    }

    /* JADX INFO: renamed from: n */
    public Object m13924n() {
        return m13930u(f.BUILD_MESSAGE_INFO);
    }

    /* JADX INFO: renamed from: p */
    public void m13925p() {
        this.memoizedHashCode = 0;
    }

    /* JADX INFO: renamed from: q */
    public void m13926q() {
        mo13191m(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: r */
    public int m13927r() {
        return Protobuf.m13207a().m13210d(this).mo13151j(this);
    }

    /* JADX INFO: renamed from: s */
    public final int m13928s(Schema<?> schema) {
        return schema == null ? Protobuf.m13207a().m13210d(this).mo13147h(this) : schema.mo13147h(this);
    }

    /* JADX INFO: renamed from: t */
    public final <MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType m13929t() {
        return (BuilderType) m13930u(f.NEW_BUILDER);
    }

    public String toString() {
        return MessageLiteToString.m13095f(this, super.toString());
    }

    /* JADX INFO: renamed from: u */
    public Object m13930u(f fVar) {
        return mo13932w(fVar, null, null);
    }

    /* JADX INFO: renamed from: v */
    public Object m13931v(f fVar, Object obj) {
        return mo13932w(fVar, obj, null);
    }

    /* JADX INFO: renamed from: w */
    public abstract Object mo13932w(f fVar, Object obj, Object obj2);

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final MessageType mo13089a() {
        return (MessageType) m13930u(f.GET_DEFAULT_INSTANCE);
    }
}

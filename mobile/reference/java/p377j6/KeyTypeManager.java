package p377j6;

import com.google.crypto.tink.shaded.protobuf.ByteString3;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import p282b6.KeyTemplate;
import p344g6.TinkFipsUtil;
import p432o6.KeyData;

/* JADX INFO: renamed from: j6.d, reason: use source file name */
/* JADX INFO: compiled from: KeyTypeManager.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KeyTypeManager<KeyProtoT extends MessageLite> {

    /* JADX INFO: renamed from: a */
    public final Class<KeyProtoT> f36045a;

    /* JADX INFO: renamed from: b */
    public final Map<Class<?>, PrimitiveFactory<?, KeyProtoT>> f36046b;

    /* JADX INFO: renamed from: c */
    public final Class<?> f36047c;

    /* JADX INFO: renamed from: j6.d$a */
    /* JADX INFO: compiled from: KeyTypeManager.java */
    public static abstract class a<KeyFormatProtoT extends MessageLite, KeyProtoT extends MessageLite> {

        /* JADX INFO: renamed from: a */
        public final Class<KeyFormatProtoT> f36048a;

        /* JADX INFO: renamed from: j6.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KeyTypeManager.java */
        public static final class C11596a<KeyFormatProtoT> {

            /* JADX INFO: renamed from: a */
            public KeyFormatProtoT f36049a;

            /* JADX INFO: renamed from: b */
            public KeyTemplate.b f36050b;

            public C11596a(KeyFormatProtoT keyformatprotot, KeyTemplate.b bVar) {
                this.f36049a = keyformatprotot;
                this.f36050b = bVar;
            }
        }

        public a(Class<KeyFormatProtoT> cls) {
            this.f36048a = cls;
        }

        /* JADX INFO: renamed from: a */
        public abstract KeyProtoT mo16222a(KeyFormatProtoT keyformatprotot);

        /* JADX INFO: renamed from: b */
        public final Class<KeyFormatProtoT> m33081b() {
            return this.f36048a;
        }

        /* JADX INFO: renamed from: c */
        public Map<String, C11596a<KeyFormatProtoT>> mo16244c() {
            return Collections.emptyMap();
        }

        /* JADX INFO: renamed from: d */
        public abstract KeyFormatProtoT mo16223d(ByteString3 byteString3);

        /* JADX INFO: renamed from: e */
        public abstract void mo16224e(KeyFormatProtoT keyformatprotot);
    }

    @SafeVarargs
    public KeyTypeManager(Class<KeyProtoT> cls, PrimitiveFactory<?, KeyProtoT>... primitiveFactoryArr) {
        this.f36045a = cls;
        HashMap map = new HashMap();
        for (PrimitiveFactory<?, KeyProtoT> primitiveFactory : primitiveFactoryArr) {
            if (map.containsKey(primitiveFactory.m33116b())) {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + primitiveFactory.m33116b().getCanonicalName());
            }
            map.put(primitiveFactory.m33116b(), primitiveFactory);
        }
        if (primitiveFactoryArr.length > 0) {
            this.f36047c = primitiveFactoryArr[0].m33116b();
        } else {
            this.f36047c = Void.class;
        }
        this.f36046b = Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: a */
    public TinkFipsUtil.b mo16264a() {
        return TinkFipsUtil.b.ALGORITHM_NOT_FIPS;
    }

    /* JADX INFO: renamed from: b */
    public final Class<?> m33077b() {
        return this.f36047c;
    }

    /* JADX INFO: renamed from: c */
    public final Class<KeyProtoT> m33078c() {
        return this.f36045a;
    }

    /* JADX INFO: renamed from: d */
    public abstract String mo16212d();

    /* JADX INFO: renamed from: e */
    public final <P> P m33079e(KeyProtoT keyprotot, Class<P> cls) {
        PrimitiveFactory<?, KeyProtoT> primitiveFactory = this.f36046b.get(cls);
        if (primitiveFactory != null) {
            return (P) primitiveFactory.mo16220a(keyprotot);
        }
        throw new IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }

    /* JADX INFO: renamed from: f */
    public abstract a<?, KeyProtoT> mo16213f();

    /* JADX INFO: renamed from: g */
    public abstract KeyData.c mo16214g();

    /* JADX INFO: renamed from: h */
    public abstract KeyProtoT mo16215h(ByteString3 byteString3);

    /* JADX INFO: renamed from: i */
    public final Set<Class<?>> m33080i() {
        return this.f36046b.keySet();
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo16216j(KeyProtoT keyprotot);
}

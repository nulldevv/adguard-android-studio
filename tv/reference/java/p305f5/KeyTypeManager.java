package p305f5;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import p212X4.KeyTemplate;
import p264c5.TinkFipsUtil;
import p355k5.KeyData;

/* JADX INFO: renamed from: f5.d, reason: use source file name */
/* JADX INFO: compiled from: KeyTypeManager.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class KeyTypeManager<KeyProtoT extends MessageLite> {

    /* JADX INFO: renamed from: a */
    public final Class<KeyProtoT> f13173a;

    /* JADX INFO: renamed from: b */
    public final Map<Class<?>, PrimitiveFactory<?, KeyProtoT>> f13174b;

    /* JADX INFO: renamed from: c */
    public final Class<?> f13175c;

    /* JADX INFO: renamed from: f5.d$a */
    /* JADX INFO: compiled from: KeyTypeManager.java */
    public static abstract class a<KeyFormatProtoT extends MessageLite, KeyProtoT extends MessageLite> {

        /* JADX INFO: renamed from: a */
        public final Class<KeyFormatProtoT> f13176a;

        /* JADX INFO: renamed from: f5.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KeyTypeManager.java */
        public static final class C7799a<KeyFormatProtoT> {

            /* JADX INFO: renamed from: a */
            public KeyFormatProtoT f13177a;

            /* JADX INFO: renamed from: b */
            public KeyTemplate.b f13178b;

            public C7799a(KeyFormatProtoT keyformatprotot, KeyTemplate.b bVar) {
                this.f13177a = keyformatprotot;
                this.f13178b = bVar;
            }
        }

        public a(Class<KeyFormatProtoT> cls) {
            this.f13176a = cls;
        }

        /* JADX INFO: renamed from: a */
        public abstract KeyProtoT mo8126a(KeyFormatProtoT keyformatprotot);

        /* JADX INFO: renamed from: b */
        public final Class<KeyFormatProtoT> m14851b() {
            return this.f13176a;
        }

        /* JADX INFO: renamed from: c */
        public Map<String, C7799a<KeyFormatProtoT>> mo8148c() {
            return Collections.emptyMap();
        }

        /* JADX INFO: renamed from: d */
        public abstract KeyFormatProtoT mo8127d(ByteString byteString);

        /* JADX INFO: renamed from: e */
        public abstract void mo8128e(KeyFormatProtoT keyformatprotot);
    }

    @SafeVarargs
    public KeyTypeManager(Class<KeyProtoT> cls, PrimitiveFactory<?, KeyProtoT>... primitiveFactoryArr) {
        this.f13173a = cls;
        HashMap map = new HashMap();
        for (PrimitiveFactory<?, KeyProtoT> primitiveFactory : primitiveFactoryArr) {
            if (map.containsKey(primitiveFactory.m14886b())) {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + primitiveFactory.m14886b().getCanonicalName());
            }
            map.put(primitiveFactory.m14886b(), primitiveFactory);
        }
        if (primitiveFactoryArr.length > 0) {
            this.f13175c = primitiveFactoryArr[0].m14886b();
        } else {
            this.f13175c = Void.class;
        }
        this.f13174b = Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: a */
    public TinkFipsUtil.b mo8168a() {
        return TinkFipsUtil.b.ALGORITHM_NOT_FIPS;
    }

    /* JADX INFO: renamed from: b */
    public final Class<?> m14847b() {
        return this.f13175c;
    }

    /* JADX INFO: renamed from: c */
    public final Class<KeyProtoT> m14848c() {
        return this.f13173a;
    }

    /* JADX INFO: renamed from: d */
    public abstract String mo8116d();

    /* JADX INFO: renamed from: e */
    public final <P> P m14849e(KeyProtoT keyprotot, Class<P> cls) {
        PrimitiveFactory<?, KeyProtoT> primitiveFactory = this.f13174b.get(cls);
        if (primitiveFactory != null) {
            return (P) primitiveFactory.mo8124a(keyprotot);
        }
        throw new IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }

    /* JADX INFO: renamed from: f */
    public abstract a<?, KeyProtoT> mo8117f();

    /* JADX INFO: renamed from: g */
    public abstract KeyData.c mo8118g();

    /* JADX INFO: renamed from: h */
    public abstract KeyProtoT mo8119h(ByteString byteString);

    /* JADX INFO: renamed from: i */
    public final Set<Class<?>> m14850i() {
        return this.f13174b.keySet();
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo8120j(KeyProtoT keyprotot);
}

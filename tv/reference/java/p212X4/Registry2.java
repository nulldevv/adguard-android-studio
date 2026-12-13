package p212X4;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import p305f5.KeyTypeManager;
import p305f5.MutablePrimitiveRegistry;
import p355k5.KeyData;
import p355k5.KeyTemplate2;

/* JADX INFO: renamed from: X4.x, reason: use source file name */
/* JADX INFO: compiled from: Registry.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Registry2 {

    /* JADX INFO: renamed from: a */
    public static final Logger f6333a = Logger.getLogger(Registry2.class.getName());

    /* JADX INFO: renamed from: b */
    public static final AtomicReference<KeyManagerRegistry> f6334b = new AtomicReference<>(new KeyManagerRegistry());

    /* JADX INFO: renamed from: c */
    public static final ConcurrentMap<String, b> f6335c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d */
    public static final ConcurrentMap<String, Boolean> f6336d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    public static final ConcurrentMap<String, Object> f6337e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f */
    public static final ConcurrentMap<String, KeyTemplate> f6338f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: X4.x$a */
    /* JADX INFO: compiled from: Registry.java */
    public class a implements b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ KeyTypeManager f6339a;

        public a(KeyTypeManager keyTypeManager) {
            this.f6339a = keyTypeManager;
        }
    }

    /* JADX INFO: renamed from: X4.x$b */
    /* JADX INFO: compiled from: Registry.java */
    public interface b {
    }

    /* JADX INFO: renamed from: a */
    public static <KeyProtoT extends MessageLite> b m7649a(KeyTypeManager<KeyProtoT> keyTypeManager) {
        return new a(keyTypeManager);
    }

    /* JADX INFO: renamed from: b */
    public static synchronized <KeyProtoT extends MessageLite, KeyFormatProtoT extends MessageLite> void m7650b(String str, Map<String, KeyTypeManager.a.C7799a<KeyFormatProtoT>> map, boolean z9) {
        if (z9) {
            try {
                ConcurrentMap<String, Boolean> concurrentMap = f6336d;
                if (concurrentMap.containsKey(str) && !concurrentMap.get(str).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type " + str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z9) {
            if (f6334b.get().m7576j(str)) {
                for (Map.Entry<String, KeyTypeManager.a.C7799a<KeyFormatProtoT>> entry : map.entrySet()) {
                    if (!f6338f.containsKey(entry.getKey())) {
                        throw new GeneralSecurityException("Attempted to register a new key template " + entry.getKey() + " from an existing key manager of type " + str);
                    }
                }
            } else {
                for (Map.Entry<String, KeyTypeManager.a.C7799a<KeyFormatProtoT>> entry2 : map.entrySet()) {
                    if (f6338f.containsKey(entry2.getKey())) {
                        throw new GeneralSecurityException("Attempted overwrite of a registered key template " + entry2.getKey());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static <KeyT extends Key2, P> P m7651c(KeyT keyt, Class<P> cls) {
        return (P) MutablePrimitiveRegistry.m14861c().m14863b(keyt, cls);
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public static Class<?> m7652d(Class<?> cls) {
        try {
            return MutablePrimitiveRegistry.m14861c().m14862a(cls);
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static <P> P m7653e(String str, ByteString byteString, Class<P> cls) {
        return f6334b.get().m7570c(str, cls).mo7562d(byteString);
    }

    /* JADX INFO: renamed from: f */
    public static <P> P m7654f(String str, byte[] bArr, Class<P> cls) {
        return (P) m7653e(str, ByteString.m13319e(bArr), cls);
    }

    /* JADX INFO: renamed from: g */
    public static <P> P m7655g(KeyData keyData, Class<P> cls) {
        return (P) m7653e(keyData.m19326b0(), keyData.m19327c0(), cls);
    }

    /* JADX INFO: renamed from: h */
    public static KeyManager<?> m7656h(String str) {
        return f6334b.get().m7573f(str);
    }

    /* JADX INFO: renamed from: i */
    public static synchronized Map<String, KeyTemplate> m7657i() {
        return Collections.unmodifiableMap(f6338f);
    }

    /* JADX INFO: renamed from: j */
    public static synchronized MessageLite m7658j(KeyTemplate2 keyTemplate2) {
        KeyManager<?> keyManagerM7656h;
        keyManagerM7656h = m7656h(keyTemplate2.m19345b0());
        if (!f6336d.get(keyTemplate2.m19345b0()).booleanValue()) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + keyTemplate2.m19345b0());
        }
        return keyManagerM7656h.mo7559a(keyTemplate2.m19346c0());
    }

    /* JADX INFO: renamed from: k */
    public static synchronized KeyData m7659k(KeyTemplate2 keyTemplate2) {
        KeyManager<?> keyManagerM7656h;
        keyManagerM7656h = m7656h(keyTemplate2.m19345b0());
        if (!f6336d.get(keyTemplate2.m19345b0()).booleanValue()) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + keyTemplate2.m19345b0());
        }
        return keyManagerM7656h.mo7560b(keyTemplate2.m19346c0());
    }

    /* JADX INFO: renamed from: l */
    public static synchronized <KeyProtoT extends MessageLite> void m7660l(KeyTypeManager<KeyProtoT> keyTypeManager, boolean z9) {
        try {
            if (keyTypeManager == null) {
                throw new IllegalArgumentException("key manager must be non-null.");
            }
            AtomicReference<KeyManagerRegistry> atomicReference = f6334b;
            KeyManagerRegistry keyManagerRegistry = new KeyManagerRegistry(atomicReference.get());
            keyManagerRegistry.m7574g(keyTypeManager);
            String strMo8116d = keyTypeManager.mo8116d();
            m7650b(strMo8116d, z9 ? keyTypeManager.mo8117f().mo8148c() : Collections.emptyMap(), z9);
            if (!atomicReference.get().m7576j(strMo8116d)) {
                f6335c.put(strMo8116d, m7649a(keyTypeManager));
                if (z9) {
                    m7661m(strMo8116d, keyTypeManager.mo8117f().mo8148c());
                }
            }
            f6336d.put(strMo8116d, Boolean.valueOf(z9));
            atomicReference.set(keyManagerRegistry);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: m */
    public static <KeyFormatProtoT extends MessageLite> void m7661m(String str, Map<String, KeyTypeManager.a.C7799a<KeyFormatProtoT>> map) {
        for (Map.Entry<String, KeyTypeManager.a.C7799a<KeyFormatProtoT>> entry : map.entrySet()) {
            f6338f.put(entry.getKey(), KeyTemplate.m7581a(str, entry.getValue().f13177a.mo13085h(), entry.getValue().f13178b));
        }
    }

    /* JADX INFO: renamed from: n */
    public static synchronized <B, P> void m7662n(PrimitiveWrapper<B, P> primitiveWrapper) {
        MutablePrimitiveRegistry.m14861c().m14865e(primitiveWrapper);
    }

    /* JADX INFO: renamed from: o */
    public static <B, P> P m7663o(PrimitiveSet<B> primitiveSet, Class<P> cls) {
        return (P) MutablePrimitiveRegistry.m14861c().m14866f(primitiveSet, cls);
    }
}

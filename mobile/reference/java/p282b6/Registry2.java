package p282b6;

import com.google.crypto.tink.shaded.protobuf.ByteString3;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import p377j6.KeyTypeManager;
import p377j6.MutablePrimitiveRegistry;
import p432o6.KeyData;
import p432o6.KeyTemplate2;

/* JADX INFO: renamed from: b6.x, reason: use source file name */
/* JADX INFO: compiled from: Registry.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Registry2 {

    /* JADX INFO: renamed from: a */
    public static final Logger f14306a = Logger.getLogger(Registry2.class.getName());

    /* JADX INFO: renamed from: b */
    public static final AtomicReference<KeyManagerRegistry> f14307b = new AtomicReference<>(new KeyManagerRegistry());

    /* JADX INFO: renamed from: c */
    public static final ConcurrentMap<String, b> f14308c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d */
    public static final ConcurrentMap<String, Boolean> f14309d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    public static final ConcurrentMap<String, Object> f14310e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f */
    public static final ConcurrentMap<String, KeyTemplate> f14311f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b6.x$a */
    /* JADX INFO: compiled from: Registry.java */
    public class a implements b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ KeyTypeManager f14312a;

        public a(KeyTypeManager keyTypeManager) {
            this.f14312a = keyTypeManager;
        }
    }

    /* JADX INFO: renamed from: b6.x$b */
    /* JADX INFO: compiled from: Registry.java */
    public interface b {
    }

    /* JADX INFO: renamed from: a */
    public static <KeyProtoT extends MessageLite> b m15657a(KeyTypeManager<KeyProtoT> keyTypeManager) {
        return new a(keyTypeManager);
    }

    /* JADX INFO: renamed from: b */
    public static synchronized <KeyProtoT extends MessageLite, KeyFormatProtoT extends MessageLite> void m15658b(String str, Map<String, KeyTypeManager.a.C11596a<KeyFormatProtoT>> map, boolean z9) {
        if (z9) {
            try {
                ConcurrentMap<String, Boolean> concurrentMap = f14309d;
                if (concurrentMap.containsKey(str) && !concurrentMap.get(str).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type " + str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z9) {
            if (f14307b.get().m15584j(str)) {
                for (Map.Entry<String, KeyTypeManager.a.C11596a<KeyFormatProtoT>> entry : map.entrySet()) {
                    if (!f14311f.containsKey(entry.getKey())) {
                        throw new GeneralSecurityException("Attempted to register a new key template " + entry.getKey() + " from an existing key manager of type " + str);
                    }
                }
            } else {
                for (Map.Entry<String, KeyTypeManager.a.C11596a<KeyFormatProtoT>> entry2 : map.entrySet()) {
                    if (f14311f.containsKey(entry2.getKey())) {
                        throw new GeneralSecurityException("Attempted overwrite of a registered key template " + entry2.getKey());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static <KeyT extends Key2, P> P m15659c(KeyT keyt, Class<P> cls) {
        return (P) MutablePrimitiveRegistry.m33091c().m33093b(keyt, cls);
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public static Class<?> m15660d(Class<?> cls) {
        try {
            return MutablePrimitiveRegistry.m33091c().m33092a(cls);
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static <P> P m15661e(String str, ByteString3 byteString3, Class<P> cls) {
        return f14307b.get().m15578c(str, cls).mo15570d(byteString3);
    }

    /* JADX INFO: renamed from: f */
    public static <P> P m15662f(String str, byte[] bArr, Class<P> cls) {
        return (P) m15661e(str, ByteString3.m25298e(bArr), cls);
    }

    /* JADX INFO: renamed from: g */
    public static <P> P m15663g(KeyData keyData, Class<P> cls) {
        return (P) m15661e(keyData.m36360b0(), keyData.m36361c0(), cls);
    }

    /* JADX INFO: renamed from: h */
    public static KeyManager<?> m15664h(String str) {
        return f14307b.get().m15581f(str);
    }

    /* JADX INFO: renamed from: i */
    public static synchronized Map<String, KeyTemplate> m15665i() {
        return Collections.unmodifiableMap(f14311f);
    }

    /* JADX INFO: renamed from: j */
    public static synchronized MessageLite m15666j(KeyTemplate2 keyTemplate2) {
        KeyManager<?> keyManagerM15664h;
        keyManagerM15664h = m15664h(keyTemplate2.m36379b0());
        if (!f14309d.get(keyTemplate2.m36379b0()).booleanValue()) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + keyTemplate2.m36379b0());
        }
        return keyManagerM15664h.mo15567a(keyTemplate2.m36380c0());
    }

    /* JADX INFO: renamed from: k */
    public static synchronized KeyData m15667k(KeyTemplate2 keyTemplate2) {
        KeyManager<?> keyManagerM15664h;
        keyManagerM15664h = m15664h(keyTemplate2.m36379b0());
        if (!f14309d.get(keyTemplate2.m36379b0()).booleanValue()) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + keyTemplate2.m36379b0());
        }
        return keyManagerM15664h.mo15568b(keyTemplate2.m36380c0());
    }

    /* JADX INFO: renamed from: l */
    public static synchronized <KeyProtoT extends MessageLite> void m15668l(KeyTypeManager<KeyProtoT> keyTypeManager, boolean z9) {
        try {
            if (keyTypeManager == null) {
                throw new IllegalArgumentException("key manager must be non-null.");
            }
            AtomicReference<KeyManagerRegistry> atomicReference = f14307b;
            KeyManagerRegistry keyManagerRegistry = new KeyManagerRegistry(atomicReference.get());
            keyManagerRegistry.m15582g(keyTypeManager);
            String strMo16212d = keyTypeManager.mo16212d();
            m15658b(strMo16212d, z9 ? keyTypeManager.mo16213f().mo16244c() : Collections.emptyMap(), z9);
            if (!atomicReference.get().m15584j(strMo16212d)) {
                f14308c.put(strMo16212d, m15657a(keyTypeManager));
                if (z9) {
                    m15669m(strMo16212d, keyTypeManager.mo16213f().mo16244c());
                }
            }
            f14309d.put(strMo16212d, Boolean.valueOf(z9));
            atomicReference.set(keyManagerRegistry);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: m */
    public static <KeyFormatProtoT extends MessageLite> void m15669m(String str, Map<String, KeyTypeManager.a.C11596a<KeyFormatProtoT>> map) {
        for (Map.Entry<String, KeyTypeManager.a.C11596a<KeyFormatProtoT>> entry : map.entrySet()) {
            f14311f.put(entry.getKey(), KeyTemplate.m15589a(str, entry.getValue().f36049a.mo25064h(), entry.getValue().f36050b));
        }
    }

    /* JADX INFO: renamed from: n */
    public static synchronized <B, P> void m15670n(PrimitiveWrapper<B, P> primitiveWrapper) {
        MutablePrimitiveRegistry.m33091c().m33095e(primitiveWrapper);
    }

    /* JADX INFO: renamed from: o */
    public static <B, P> P m15671o(PrimitiveSet<B> primitiveSet, Class<P> cls) {
        return (P) MutablePrimitiveRegistry.m33091c().m33096f(primitiveSet, cls);
    }
}

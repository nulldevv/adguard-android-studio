package p282b6;

import com.google.crypto.tink.shaded.protobuf.MessageLite;
import java.security.GeneralSecurityException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;
import p377j6.KeyTypeManager;

/* JADX INFO: renamed from: b6.j, reason: use source file name */
/* JADX INFO: compiled from: KeyManagerRegistry.java */
/* JADX INFO: loaded from: classes3.dex */
public final class KeyManagerRegistry {

    /* JADX INFO: renamed from: b */
    public static final Logger f14268b = Logger.getLogger(KeyManagerRegistry.class.getName());

    /* JADX INFO: renamed from: a */
    public final ConcurrentMap<String, b> f14269a;

    /* JADX INFO: renamed from: b6.j$a */
    /* JADX INFO: compiled from: KeyManagerRegistry.java */
    public class a implements b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ KeyTypeManager f14270a;

        public a(KeyTypeManager keyTypeManager) {
            this.f14270a = keyTypeManager;
        }

        @Override // p282b6.KeyManagerRegistry.b
        /* JADX INFO: renamed from: a */
        public <Q> KeyManager<Q> mo15585a(Class<Q> cls) throws GeneralSecurityException {
            try {
                return new KeyManagerImpl(this.f14270a, cls);
            } catch (IllegalArgumentException e10) {
                throw new GeneralSecurityException("Primitive type not supported", e10);
            }
        }

        @Override // p282b6.KeyManagerRegistry.b
        /* JADX INFO: renamed from: b */
        public KeyManager<?> mo15586b() {
            KeyTypeManager keyTypeManager = this.f14270a;
            return new KeyManagerImpl(keyTypeManager, keyTypeManager.m33077b());
        }

        @Override // p282b6.KeyManagerRegistry.b
        /* JADX INFO: renamed from: c */
        public Class<?> mo15587c() {
            return this.f14270a.getClass();
        }

        @Override // p282b6.KeyManagerRegistry.b
        /* JADX INFO: renamed from: d */
        public Set<Class<?>> mo15588d() {
            return this.f14270a.m33080i();
        }
    }

    /* JADX INFO: renamed from: b6.j$b */
    /* JADX INFO: compiled from: KeyManagerRegistry.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        <P> KeyManager<P> mo15585a(Class<P> cls);

        /* JADX INFO: renamed from: b */
        KeyManager<?> mo15586b();

        /* JADX INFO: renamed from: c */
        Class<?> mo15587c();

        /* JADX INFO: renamed from: d */
        Set<Class<?>> mo15588d();
    }

    public KeyManagerRegistry(KeyManagerRegistry keyManagerRegistry) {
        this.f14269a = new ConcurrentHashMap(keyManagerRegistry.f14269a);
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m15575a(T t10) {
        t10.getClass();
        return t10;
    }

    /* JADX INFO: renamed from: b */
    public static <KeyProtoT extends MessageLite> b m15576b(KeyTypeManager<KeyProtoT> keyTypeManager) {
        return new a(keyTypeManager);
    }

    /* JADX INFO: renamed from: i */
    public static String m15577i(Set<Class<?>> set) {
        StringBuilder sb = new StringBuilder();
        boolean z9 = true;
        for (Class<?> cls : set) {
            if (!z9) {
                sb.append(", ");
            }
            sb.append(cls.getCanonicalName());
            z9 = false;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public <P> KeyManager<P> m15578c(String str, Class<P> cls) {
        return m15580e(str, (Class) m15575a(cls));
    }

    /* JADX INFO: renamed from: d */
    public final synchronized b m15579d(String str) {
        if (!this.f14269a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return this.f14269a.get(str);
    }

    /* JADX INFO: renamed from: e */
    public final <P> KeyManager<P> m15580e(String str, Class<P> cls) throws GeneralSecurityException {
        b bVarM15579d = m15579d(str);
        if (cls == null) {
            return (KeyManager<P>) bVarM15579d.mo15586b();
        }
        if (bVarM15579d.mo15588d().contains(cls)) {
            return bVarM15579d.mo15585a(cls);
        }
        throw new GeneralSecurityException("Primitive type " + cls.getName() + " not supported by key manager of type " + bVarM15579d.mo15587c() + ", supported primitives: " + m15577i(bVarM15579d.mo15588d()));
    }

    /* JADX INFO: renamed from: f */
    public KeyManager<?> m15581f(String str) {
        return m15579d(str).mo15586b();
    }

    /* JADX INFO: renamed from: g */
    public synchronized <KeyProtoT extends MessageLite> void m15582g(KeyTypeManager<KeyProtoT> keyTypeManager) {
        if (!keyTypeManager.mo16264a().isCompatible()) {
            throw new GeneralSecurityException("failed to register key manager " + keyTypeManager.getClass() + " as it is not FIPS compatible.");
        }
        m15583h(m15576b(keyTypeManager), false);
    }

    /* JADX INFO: renamed from: h */
    public final synchronized <P> void m15583h(b bVar, boolean z9) {
        try {
            String strMo15569c = bVar.mo15586b().mo15569c();
            b bVar2 = this.f14269a.get(strMo15569c);
            if (bVar2 != null && !bVar2.mo15587c().equals(bVar.mo15587c())) {
                f14268b.warning("Attempted overwrite of a registered key manager for key type " + strMo15569c);
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", strMo15569c, bVar2.mo15587c().getName(), bVar.mo15587c().getName()));
            }
            if (z9) {
                this.f14269a.put(strMo15569c, bVar);
            } else {
                this.f14269a.putIfAbsent(strMo15569c, bVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m15584j(String str) {
        return this.f14269a.containsKey(str);
    }

    public KeyManagerRegistry() {
        this.f14269a = new ConcurrentHashMap();
    }
}

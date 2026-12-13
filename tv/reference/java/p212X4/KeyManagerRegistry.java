package p212X4;

import com.google.crypto.tink.shaded.protobuf.MessageLite;
import java.security.GeneralSecurityException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;
import p305f5.KeyTypeManager;

/* JADX INFO: renamed from: X4.j, reason: use source file name */
/* JADX INFO: compiled from: KeyManagerRegistry.java */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyManagerRegistry {

    /* JADX INFO: renamed from: b */
    public static final Logger f6295b = Logger.getLogger(KeyManagerRegistry.class.getName());

    /* JADX INFO: renamed from: a */
    public final ConcurrentMap<String, b> f6296a;

    /* JADX INFO: renamed from: X4.j$a */
    /* JADX INFO: compiled from: KeyManagerRegistry.java */
    public class a implements b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ KeyTypeManager f6297a;

        public a(KeyTypeManager keyTypeManager) {
            this.f6297a = keyTypeManager;
        }

        @Override // p212X4.KeyManagerRegistry.b
        /* JADX INFO: renamed from: a */
        public <Q> KeyManager<Q> mo7577a(Class<Q> cls) throws GeneralSecurityException {
            try {
                return new KeyManagerImpl(this.f6297a, cls);
            } catch (IllegalArgumentException e9) {
                throw new GeneralSecurityException("Primitive type not supported", e9);
            }
        }

        @Override // p212X4.KeyManagerRegistry.b
        /* JADX INFO: renamed from: b */
        public KeyManager<?> mo7578b() {
            KeyTypeManager keyTypeManager = this.f6297a;
            return new KeyManagerImpl(keyTypeManager, keyTypeManager.m14847b());
        }

        @Override // p212X4.KeyManagerRegistry.b
        /* JADX INFO: renamed from: c */
        public Class<?> mo7579c() {
            return this.f6297a.getClass();
        }

        @Override // p212X4.KeyManagerRegistry.b
        /* JADX INFO: renamed from: d */
        public Set<Class<?>> mo7580d() {
            return this.f6297a.m14850i();
        }
    }

    /* JADX INFO: renamed from: X4.j$b */
    /* JADX INFO: compiled from: KeyManagerRegistry.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        <P> KeyManager<P> mo7577a(Class<P> cls);

        /* JADX INFO: renamed from: b */
        KeyManager<?> mo7578b();

        /* JADX INFO: renamed from: c */
        Class<?> mo7579c();

        /* JADX INFO: renamed from: d */
        Set<Class<?>> mo7580d();
    }

    public KeyManagerRegistry(KeyManagerRegistry keyManagerRegistry) {
        this.f6296a = new ConcurrentHashMap(keyManagerRegistry.f6296a);
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m7567a(T t9) {
        t9.getClass();
        return t9;
    }

    /* JADX INFO: renamed from: b */
    public static <KeyProtoT extends MessageLite> b m7568b(KeyTypeManager<KeyProtoT> keyTypeManager) {
        return new a(keyTypeManager);
    }

    /* JADX INFO: renamed from: i */
    public static String m7569i(Set<Class<?>> set) {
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
    public <P> KeyManager<P> m7570c(String str, Class<P> cls) {
        return m7572e(str, (Class) m7567a(cls));
    }

    /* JADX INFO: renamed from: d */
    public final synchronized b m7571d(String str) {
        if (!this.f6296a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return this.f6296a.get(str);
    }

    /* JADX INFO: renamed from: e */
    public final <P> KeyManager<P> m7572e(String str, Class<P> cls) throws GeneralSecurityException {
        b bVarM7571d = m7571d(str);
        if (cls == null) {
            return (KeyManager<P>) bVarM7571d.mo7578b();
        }
        if (bVarM7571d.mo7580d().contains(cls)) {
            return bVarM7571d.mo7577a(cls);
        }
        throw new GeneralSecurityException("Primitive type " + cls.getName() + " not supported by key manager of type " + bVarM7571d.mo7579c() + ", supported primitives: " + m7569i(bVarM7571d.mo7580d()));
    }

    /* JADX INFO: renamed from: f */
    public KeyManager<?> m7573f(String str) {
        return m7571d(str).mo7578b();
    }

    /* JADX INFO: renamed from: g */
    public synchronized <KeyProtoT extends MessageLite> void m7574g(KeyTypeManager<KeyProtoT> keyTypeManager) {
        if (!keyTypeManager.mo8168a().isCompatible()) {
            throw new GeneralSecurityException("failed to register key manager " + keyTypeManager.getClass() + " as it is not FIPS compatible.");
        }
        m7575h(m7568b(keyTypeManager), false);
    }

    /* JADX INFO: renamed from: h */
    public final synchronized <P> void m7575h(b bVar, boolean z9) {
        try {
            String strMo7561c = bVar.mo7578b().mo7561c();
            b bVar2 = this.f6296a.get(strMo7561c);
            if (bVar2 != null && !bVar2.mo7579c().equals(bVar.mo7579c())) {
                f6295b.warning("Attempted overwrite of a registered key manager for key type " + strMo7561c);
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", strMo7561c, bVar2.mo7579c().getName(), bVar.mo7579c().getName()));
            }
            if (z9) {
                this.f6296a.put(strMo7561c, bVar);
            } else {
                this.f6296a.putIfAbsent(strMo7561c, bVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m7576j(String str) {
        return this.f6296a.containsKey(str);
    }

    public KeyManagerRegistry() {
        this.f6296a = new ConcurrentHashMap();
    }
}

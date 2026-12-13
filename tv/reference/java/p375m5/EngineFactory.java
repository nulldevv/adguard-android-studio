package p375m5;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Security;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import p264c5.TinkFipsUtil;
import p375m5.EngineWrapper;

/* JADX INFO: renamed from: m5.k, reason: use source file name */
/* JADX INFO: compiled from: EngineFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class EngineFactory<T_WRAPPER extends EngineWrapper<JcePrimitiveT>, JcePrimitiveT> {

    /* JADX INFO: renamed from: b */
    public static final EngineFactory<EngineWrapper.a, Cipher> f18502b = new EngineFactory<>(new EngineWrapper.a());

    /* JADX INFO: renamed from: c */
    public static final EngineFactory<EngineWrapper.e, Mac> f18503c = new EngineFactory<>(new EngineWrapper.e());

    /* JADX INFO: renamed from: d */
    public static final EngineFactory<EngineWrapper.g, Signature> f18504d = new EngineFactory<>(new EngineWrapper.g());

    /* JADX INFO: renamed from: e */
    public static final EngineFactory<EngineWrapper.f, MessageDigest> f18505e = new EngineFactory<>(new EngineWrapper.f());

    /* JADX INFO: renamed from: f */
    public static final EngineFactory<EngineWrapper.b, KeyAgreement> f18506f = new EngineFactory<>(new EngineWrapper.b());

    /* JADX INFO: renamed from: g */
    public static final EngineFactory<EngineWrapper.d, KeyPairGenerator> f18507g = new EngineFactory<>(new EngineWrapper.d());

    /* JADX INFO: renamed from: h */
    public static final EngineFactory<EngineWrapper.c, KeyFactory> f18508h = new EngineFactory<>(new EngineWrapper.c());

    /* JADX INFO: renamed from: a */
    public final e<JcePrimitiveT> f18509a;

    /* JADX INFO: renamed from: m5.k$b */
    /* JADX INFO: compiled from: EngineFactory.java */
    public static class b<JcePrimitiveT> implements e<JcePrimitiveT> {

        /* JADX INFO: renamed from: a */
        public final EngineWrapper<JcePrimitiveT> f18510a;

        @Override // p375m5.EngineFactory.e
        /* JADX INFO: renamed from: a */
        public JcePrimitiveT mo21543a(String str) {
            Iterator<Provider> it = EngineFactory.m21541b("GmsCore_OpenSSL", "AndroidOpenSSL").iterator();
            Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.f18510a.mo21544a(str, it.next());
                } catch (Exception e9) {
                    if (exc == null) {
                        exc = e9;
                    }
                }
            }
            return this.f18510a.mo21544a(str, null);
        }

        public b(EngineWrapper<JcePrimitiveT> engineWrapper) {
            this.f18510a = engineWrapper;
        }
    }

    /* JADX INFO: renamed from: m5.k$c */
    /* JADX INFO: compiled from: EngineFactory.java */
    public static class c<JcePrimitiveT> implements e<JcePrimitiveT> {

        /* JADX INFO: renamed from: a */
        public final EngineWrapper<JcePrimitiveT> f18511a;

        @Override // p375m5.EngineFactory.e
        /* JADX INFO: renamed from: a */
        public JcePrimitiveT mo21543a(String str) {
            return this.f18511a.mo21544a(str, null);
        }

        public c(EngineWrapper<JcePrimitiveT> engineWrapper) {
            this.f18511a = engineWrapper;
        }
    }

    /* JADX INFO: renamed from: m5.k$d */
    /* JADX INFO: compiled from: EngineFactory.java */
    public static class d<JcePrimitiveT> implements e<JcePrimitiveT> {

        /* JADX INFO: renamed from: a */
        public final EngineWrapper<JcePrimitiveT> f18512a;

        @Override // p375m5.EngineFactory.e
        /* JADX INFO: renamed from: a */
        public JcePrimitiveT mo21543a(String str) throws GeneralSecurityException {
            Iterator<Provider> it = EngineFactory.m21541b("GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt").iterator();
            Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.f18512a.mo21544a(str, it.next());
                } catch (Exception e9) {
                    if (exc == null) {
                        exc = e9;
                    }
                }
            }
            throw new GeneralSecurityException("No good Provider found.", exc);
        }

        public d(EngineWrapper<JcePrimitiveT> engineWrapper) {
            this.f18512a = engineWrapper;
        }
    }

    /* JADX INFO: renamed from: m5.k$e */
    /* JADX INFO: compiled from: EngineFactory.java */
    public interface e<JcePrimitiveT> {
        /* JADX INFO: renamed from: a */
        JcePrimitiveT mo21543a(String str);
    }

    public EngineFactory(T_WRAPPER t_wrapper) {
        if (TinkFipsUtil.m10286c()) {
            this.f18509a = new d(t_wrapper);
        } else if (SubtleUtil.m21568b()) {
            this.f18509a = new b(t_wrapper);
        } else {
            this.f18509a = new c(t_wrapper);
        }
    }

    /* JADX INFO: renamed from: b */
    public static List<Provider> m21541b(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Provider provider = Security.getProvider(str);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public JcePrimitiveT m21542a(String str) {
        return this.f18509a.mo21543a(str);
    }
}

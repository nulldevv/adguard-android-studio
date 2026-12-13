package p454q6;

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
import p344g6.TinkFipsUtil;
import p454q6.EngineWrapper;

/* JADX INFO: renamed from: q6.k, reason: use source file name */
/* JADX INFO: compiled from: EngineFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class EngineFactory<T_WRAPPER extends EngineWrapper<JcePrimitiveT>, JcePrimitiveT> {

    /* JADX INFO: renamed from: b */
    public static final EngineFactory<EngineWrapper.a, Cipher> f39398b = new EngineFactory<>(new EngineWrapper.a());

    /* JADX INFO: renamed from: c */
    public static final EngineFactory<EngineWrapper.e, Mac> f39399c = new EngineFactory<>(new EngineWrapper.e());

    /* JADX INFO: renamed from: d */
    public static final EngineFactory<EngineWrapper.g, Signature> f39400d = new EngineFactory<>(new EngineWrapper.g());

    /* JADX INFO: renamed from: e */
    public static final EngineFactory<EngineWrapper.f, MessageDigest> f39401e = new EngineFactory<>(new EngineWrapper.f());

    /* JADX INFO: renamed from: f */
    public static final EngineFactory<EngineWrapper.b, KeyAgreement> f39402f = new EngineFactory<>(new EngineWrapper.b());

    /* JADX INFO: renamed from: g */
    public static final EngineFactory<EngineWrapper.d, KeyPairGenerator> f39403g = new EngineFactory<>(new EngineWrapper.d());

    /* JADX INFO: renamed from: h */
    public static final EngineFactory<EngineWrapper.c, KeyFactory> f39404h = new EngineFactory<>(new EngineWrapper.c());

    /* JADX INFO: renamed from: a */
    public final e<JcePrimitiveT> f39405a;

    /* JADX INFO: renamed from: q6.k$b */
    /* JADX INFO: compiled from: EngineFactory.java */
    public static class b<JcePrimitiveT> implements e<JcePrimitiveT> {

        /* JADX INFO: renamed from: a */
        public final EngineWrapper<JcePrimitiveT> f39406a;

        @Override // p454q6.EngineFactory.e
        /* JADX INFO: renamed from: a */
        public JcePrimitiveT mo37548a(String str) {
            Iterator<Provider> it = EngineFactory.m37546b("GmsCore_OpenSSL", "AndroidOpenSSL").iterator();
            Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.f39406a.mo37549a(str, it.next());
                } catch (Exception e10) {
                    if (exc == null) {
                        exc = e10;
                    }
                }
            }
            return this.f39406a.mo37549a(str, null);
        }

        public b(EngineWrapper<JcePrimitiveT> engineWrapper) {
            this.f39406a = engineWrapper;
        }
    }

    /* JADX INFO: renamed from: q6.k$c */
    /* JADX INFO: compiled from: EngineFactory.java */
    public static class c<JcePrimitiveT> implements e<JcePrimitiveT> {

        /* JADX INFO: renamed from: a */
        public final EngineWrapper<JcePrimitiveT> f39407a;

        @Override // p454q6.EngineFactory.e
        /* JADX INFO: renamed from: a */
        public JcePrimitiveT mo37548a(String str) {
            return this.f39407a.mo37549a(str, null);
        }

        public c(EngineWrapper<JcePrimitiveT> engineWrapper) {
            this.f39407a = engineWrapper;
        }
    }

    /* JADX INFO: renamed from: q6.k$d */
    /* JADX INFO: compiled from: EngineFactory.java */
    public static class d<JcePrimitiveT> implements e<JcePrimitiveT> {

        /* JADX INFO: renamed from: a */
        public final EngineWrapper<JcePrimitiveT> f39408a;

        @Override // p454q6.EngineFactory.e
        /* JADX INFO: renamed from: a */
        public JcePrimitiveT mo37548a(String str) throws GeneralSecurityException {
            Iterator<Provider> it = EngineFactory.m37546b("GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt").iterator();
            Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.f39408a.mo37549a(str, it.next());
                } catch (Exception e10) {
                    if (exc == null) {
                        exc = e10;
                    }
                }
            }
            throw new GeneralSecurityException("No good Provider found.", exc);
        }

        public d(EngineWrapper<JcePrimitiveT> engineWrapper) {
            this.f39408a = engineWrapper;
        }
    }

    /* JADX INFO: renamed from: q6.k$e */
    /* JADX INFO: compiled from: EngineFactory.java */
    public interface e<JcePrimitiveT> {
        /* JADX INFO: renamed from: a */
        JcePrimitiveT mo37548a(String str);
    }

    public EngineFactory(T_WRAPPER t_wrapper) {
        if (TinkFipsUtil.m29098c()) {
            this.f39405a = new d(t_wrapper);
        } else if (SubtleUtil.m37573b()) {
            this.f39405a = new b(t_wrapper);
        } else {
            this.f39405a = new c(t_wrapper);
        }
    }

    /* JADX INFO: renamed from: b */
    public static List<Provider> m37546b(String... strArr) {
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
    public JcePrimitiveT m37547a(String str) {
        return this.f39405a.mo37548a(str);
    }
}

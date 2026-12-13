package p454q6;

import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/* JADX INFO: renamed from: q6.l, reason: use source file name */
/* JADX INFO: compiled from: EngineWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
public interface EngineWrapper<T> {

    /* JADX INFO: renamed from: q6.l$a */
    /* JADX INFO: compiled from: EngineWrapper.java */
    public static class a implements EngineWrapper<Cipher> {
        @Override // p454q6.EngineWrapper
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Cipher mo37549a(String str, Provider provider) {
            return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
        }
    }

    /* JADX INFO: renamed from: q6.l$b */
    /* JADX INFO: compiled from: EngineWrapper.java */
    public static class b implements EngineWrapper<KeyAgreement> {
        @Override // p454q6.EngineWrapper
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public KeyAgreement mo37549a(String str, Provider provider) {
            return provider == null ? KeyAgreement.getInstance(str) : KeyAgreement.getInstance(str, provider);
        }
    }

    /* JADX INFO: renamed from: q6.l$c */
    /* JADX INFO: compiled from: EngineWrapper.java */
    public static class c implements EngineWrapper<KeyFactory> {
        @Override // p454q6.EngineWrapper
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public KeyFactory mo37549a(String str, Provider provider) {
            return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
        }
    }

    /* JADX INFO: renamed from: q6.l$d */
    /* JADX INFO: compiled from: EngineWrapper.java */
    public static class d implements EngineWrapper<KeyPairGenerator> {
        @Override // p454q6.EngineWrapper
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public KeyPairGenerator mo37549a(String str, Provider provider) {
            return provider == null ? KeyPairGenerator.getInstance(str) : KeyPairGenerator.getInstance(str, provider);
        }
    }

    /* JADX INFO: renamed from: q6.l$e */
    /* JADX INFO: compiled from: EngineWrapper.java */
    public static class e implements EngineWrapper<Mac> {
        @Override // p454q6.EngineWrapper
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Mac mo37549a(String str, Provider provider) {
            return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
        }
    }

    /* JADX INFO: renamed from: q6.l$f */
    /* JADX INFO: compiled from: EngineWrapper.java */
    public static class f implements EngineWrapper<MessageDigest> {
        @Override // p454q6.EngineWrapper
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MessageDigest mo37549a(String str, Provider provider) {
            return provider == null ? MessageDigest.getInstance(str) : MessageDigest.getInstance(str, provider);
        }
    }

    /* JADX INFO: renamed from: q6.l$g */
    /* JADX INFO: compiled from: EngineWrapper.java */
    public static class g implements EngineWrapper<Signature> {
        @Override // p454q6.EngineWrapper
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Signature mo37549a(String str, Provider provider) {
            return provider == null ? Signature.getInstance(str) : Signature.getInstance(str, provider);
        }
    }

    /* JADX INFO: renamed from: a */
    T mo37549a(String str, Provider provider);
}

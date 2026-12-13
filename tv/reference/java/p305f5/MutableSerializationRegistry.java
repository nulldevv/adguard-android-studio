package p305f5;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;
import p212X4.Key2;
import p212X4.Parameters;
import p212X4.SecretKeyAccess;

/* JADX INFO: renamed from: f5.i, reason: use source file name */
/* JADX INFO: compiled from: MutableSerializationRegistry.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MutableSerializationRegistry {

    /* JADX INFO: renamed from: b */
    public static final MutableSerializationRegistry f13189b = new MutableSerializationRegistry();

    /* JADX INFO: renamed from: a */
    public final AtomicReference<SerializationRegistry> f13190a = new AtomicReference<>(new SerializationRegistry.b().m14914e());

    /* JADX INFO: renamed from: a */
    public static MutableSerializationRegistry m14867a() {
        return f13189b;
    }

    /* JADX INFO: renamed from: b */
    public <SerializationT extends Serialization2> boolean m14868b(SerializationT serializationt) {
        return this.f13190a.get().m14908e(serializationt);
    }

    /* JADX INFO: renamed from: c */
    public <SerializationT extends Serialization2> Key2 m14869c(SerializationT serializationt, @Nullable SecretKeyAccess secretKeyAccess) {
        return this.f13190a.get().m14909f(serializationt, secretKeyAccess);
    }

    /* JADX INFO: renamed from: d */
    public Key2 m14870d(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) {
        if (secretKeyAccess == null) {
            throw new NullPointerException("access cannot be null");
        }
        if (m14868b(protoKeySerialization)) {
            return m14869c(protoKeySerialization, secretKeyAccess);
        }
        try {
            return new LegacyProtoKey(protoKeySerialization, secretKeyAccess);
        } catch (GeneralSecurityException e9) {
            throw new TinkBugException("Creating a LegacyProtoKey failed", e9);
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized <SerializationT extends Serialization2> void m14871e(KeyParser2<SerializationT> keyParser2) {
        this.f13190a.set(new SerializationRegistry.b(this.f13190a.get()).m14915f(keyParser2).m14914e());
    }

    /* JADX INFO: renamed from: f */
    public synchronized <KeyT extends Key2, SerializationT extends Serialization2> void m14872f(KeySerializer<KeyT, SerializationT> keySerializer) {
        this.f13190a.set(new SerializationRegistry.b(this.f13190a.get()).m14916g(keySerializer).m14914e());
    }

    /* JADX INFO: renamed from: g */
    public synchronized <SerializationT extends Serialization2> void m14873g(ParametersParser<SerializationT> parametersParser) {
        this.f13190a.set(new SerializationRegistry.b(this.f13190a.get()).m14917h(parametersParser).m14914e());
    }

    /* JADX INFO: renamed from: h */
    public synchronized <ParametersT extends Parameters, SerializationT extends Serialization2> void m14874h(ParametersSerializer<ParametersT, SerializationT> parametersSerializer) {
        this.f13190a.set(new SerializationRegistry.b(this.f13190a.get()).m14918i(parametersSerializer).m14914e());
    }
}

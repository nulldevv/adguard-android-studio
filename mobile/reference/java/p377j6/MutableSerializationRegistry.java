package p377j6;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;
import p282b6.Key2;
import p282b6.Parameters;
import p282b6.SecretKeyAccess;

/* JADX INFO: renamed from: j6.i, reason: use source file name */
/* JADX INFO: compiled from: MutableSerializationRegistry.java */
/* JADX INFO: loaded from: classes3.dex */
public final class MutableSerializationRegistry {

    /* JADX INFO: renamed from: b */
    public static final MutableSerializationRegistry f36061b = new MutableSerializationRegistry();

    /* JADX INFO: renamed from: a */
    public final AtomicReference<SerializationRegistry> f36062a = new AtomicReference<>(new SerializationRegistry.b().m33144e());

    /* JADX INFO: renamed from: a */
    public static MutableSerializationRegistry m33097a() {
        return f36061b;
    }

    /* JADX INFO: renamed from: b */
    public <SerializationT extends Serialization2> boolean m33098b(SerializationT serializationt) {
        return this.f36062a.get().m33138e(serializationt);
    }

    /* JADX INFO: renamed from: c */
    public <SerializationT extends Serialization2> Key2 m33099c(SerializationT serializationt, @Nullable SecretKeyAccess secretKeyAccess) {
        return this.f36062a.get().m33139f(serializationt, secretKeyAccess);
    }

    /* JADX INFO: renamed from: d */
    public Key2 m33100d(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) {
        if (secretKeyAccess == null) {
            throw new NullPointerException("access cannot be null");
        }
        if (m33098b(protoKeySerialization)) {
            return m33099c(protoKeySerialization, secretKeyAccess);
        }
        try {
            return new LegacyProtoKey(protoKeySerialization, secretKeyAccess);
        } catch (GeneralSecurityException e10) {
            throw new TinkBugException("Creating a LegacyProtoKey failed", e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized <SerializationT extends Serialization2> void m33101e(KeyParser2<SerializationT> keyParser2) {
        this.f36062a.set(new SerializationRegistry.b(this.f36062a.get()).m33145f(keyParser2).m33144e());
    }

    /* JADX INFO: renamed from: f */
    public synchronized <KeyT extends Key2, SerializationT extends Serialization2> void m33102f(KeySerializer<KeyT, SerializationT> keySerializer) {
        this.f36062a.set(new SerializationRegistry.b(this.f36062a.get()).m33146g(keySerializer).m33144e());
    }

    /* JADX INFO: renamed from: g */
    public synchronized <SerializationT extends Serialization2> void m33103g(ParametersParser<SerializationT> parametersParser) {
        this.f36062a.set(new SerializationRegistry.b(this.f36062a.get()).m33147h(parametersParser).m33144e());
    }

    /* JADX INFO: renamed from: h */
    public synchronized <ParametersT extends Parameters, SerializationT extends Serialization2> void m33104h(ParametersSerializer<ParametersT, SerializationT> parametersSerializer) {
        this.f36062a.set(new SerializationRegistry.b(this.f36062a.get()).m33148i(parametersSerializer).m33144e());
    }
}

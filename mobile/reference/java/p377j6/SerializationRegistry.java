package p377j6;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import p282b6.Key2;
import p282b6.Parameters;
import p282b6.SecretKeyAccess;
import p465r6.Bytes2;

/* JADX INFO: renamed from: j6.r, reason: use source file name */
/* JADX INFO: compiled from: SerializationRegistry.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SerializationRegistry {

    /* JADX INFO: renamed from: a */
    public final Map<d, KeySerializer<?, ?>> f36086a;

    /* JADX INFO: renamed from: b */
    public final Map<c, KeyParser2<?>> f36087b;

    /* JADX INFO: renamed from: c */
    public final Map<d, ParametersSerializer<?, ?>> f36088c;

    /* JADX INFO: renamed from: d */
    public final Map<c, ParametersParser<?>> f36089d;

    /* JADX INFO: renamed from: j6.r$c */
    /* JADX INFO: compiled from: SerializationRegistry.java */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final Class<? extends Serialization2> f36094a;

        /* JADX INFO: renamed from: b */
        public final Bytes2 f36095b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f36094a.equals(this.f36094a) && cVar.f36095b.equals(this.f36095b);
        }

        public int hashCode() {
            return Objects.hash(this.f36094a, this.f36095b);
        }

        public String toString() {
            return this.f36094a.getSimpleName() + ", object identifier: " + this.f36095b;
        }

        public c(Class<? extends Serialization2> cls, Bytes2 bytes2) {
            this.f36094a = cls;
            this.f36095b = bytes2;
        }
    }

    /* JADX INFO: renamed from: j6.r$d */
    /* JADX INFO: compiled from: SerializationRegistry.java */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final Class<?> f36096a;

        /* JADX INFO: renamed from: b */
        public final Class<? extends Serialization2> f36097b;

        public boolean equals(Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return dVar.f36096a.equals(this.f36096a) && dVar.f36097b.equals(this.f36097b);
        }

        public int hashCode() {
            return Objects.hash(this.f36096a, this.f36097b);
        }

        public String toString() {
            return this.f36096a.getSimpleName() + " with serialization type: " + this.f36097b.getSimpleName();
        }

        public d(Class<?> cls, Class<? extends Serialization2> cls2) {
            this.f36096a = cls;
            this.f36097b = cls2;
        }
    }

    /* JADX INFO: renamed from: e */
    public <SerializationT extends Serialization2> boolean m33138e(SerializationT serializationt) {
        return this.f36087b.containsKey(new c(serializationt.getClass(), serializationt.mo33128a()));
    }

    /* JADX INFO: renamed from: f */
    public <SerializationT extends Serialization2> Key2 m33139f(SerializationT serializationt, @Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        c cVar = new c(serializationt.getClass(), serializationt.mo33128a());
        if (this.f36087b.containsKey(cVar)) {
            return this.f36087b.get(cVar).mo33073d(serializationt, secretKeyAccess);
        }
        throw new GeneralSecurityException("No Key Parser for requested key type " + cVar + " available");
    }

    public SerializationRegistry(b bVar) {
        this.f36086a = new HashMap(bVar.f36090a);
        this.f36087b = new HashMap(bVar.f36091b);
        this.f36088c = new HashMap(bVar.f36092c);
        this.f36089d = new HashMap(bVar.f36093d);
    }

    /* JADX INFO: renamed from: j6.r$b */
    /* JADX INFO: compiled from: SerializationRegistry.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Map<d, KeySerializer<?, ?>> f36090a;

        /* JADX INFO: renamed from: b */
        public final Map<c, KeyParser2<?>> f36091b;

        /* JADX INFO: renamed from: c */
        public final Map<d, ParametersSerializer<?, ?>> f36092c;

        /* JADX INFO: renamed from: d */
        public final Map<c, ParametersParser<?>> f36093d;

        public b() {
            this.f36090a = new HashMap();
            this.f36091b = new HashMap();
            this.f36092c = new HashMap();
            this.f36093d = new HashMap();
        }

        /* JADX INFO: renamed from: e */
        public SerializationRegistry m33144e() {
            return new SerializationRegistry(this);
        }

        /* JADX INFO: renamed from: f */
        public <SerializationT extends Serialization2> b m33145f(KeyParser2<SerializationT> keyParser2) throws GeneralSecurityException {
            c cVar = new c(keyParser2.m33072c(), keyParser2.m33071b());
            if (this.f36091b.containsKey(cVar)) {
                KeyParser2<?> keyParser3 = this.f36091b.get(cVar);
                if (!keyParser3.equals(keyParser2) || !keyParser2.equals(keyParser3)) {
                    throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
                }
            } else {
                this.f36091b.put(cVar, keyParser2);
            }
            return this;
        }

        /* JADX INFO: renamed from: g */
        public <KeyT extends Key2, SerializationT extends Serialization2> b m33146g(KeySerializer<KeyT, SerializationT> keySerializer) throws GeneralSecurityException {
            d dVar = new d(keySerializer.m33075b(), keySerializer.m33076c());
            if (this.f36090a.containsKey(dVar)) {
                KeySerializer<?, ?> keySerializer2 = this.f36090a.get(dVar);
                if (!keySerializer2.equals(keySerializer) || !keySerializer.equals(keySerializer2)) {
                    throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
                }
            } else {
                this.f36090a.put(dVar, keySerializer);
            }
            return this;
        }

        /* JADX INFO: renamed from: h */
        public <SerializationT extends Serialization2> b m33147h(ParametersParser<SerializationT> parametersParser) throws GeneralSecurityException {
            c cVar = new c(parametersParser.m33107c(), parametersParser.m33106b());
            if (this.f36093d.containsKey(cVar)) {
                ParametersParser<?> parametersParser2 = this.f36093d.get(cVar);
                if (!parametersParser2.equals(parametersParser) || !parametersParser.equals(parametersParser2)) {
                    throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
                }
            } else {
                this.f36093d.put(cVar, parametersParser);
            }
            return this;
        }

        /* JADX INFO: renamed from: i */
        public <ParametersT extends Parameters, SerializationT extends Serialization2> b m33148i(ParametersSerializer<ParametersT, SerializationT> parametersSerializer) throws GeneralSecurityException {
            d dVar = new d(parametersSerializer.m33109b(), parametersSerializer.m33110c());
            if (this.f36092c.containsKey(dVar)) {
                ParametersSerializer<?, ?> parametersSerializer2 = this.f36092c.get(dVar);
                if (!parametersSerializer2.equals(parametersSerializer) || !parametersSerializer.equals(parametersSerializer2)) {
                    throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
                }
            } else {
                this.f36092c.put(dVar, parametersSerializer);
            }
            return this;
        }

        public b(SerializationRegistry serializationRegistry) {
            this.f36090a = new HashMap(serializationRegistry.f36086a);
            this.f36091b = new HashMap(serializationRegistry.f36087b);
            this.f36092c = new HashMap(serializationRegistry.f36088c);
            this.f36093d = new HashMap(serializationRegistry.f36089d);
        }
    }
}

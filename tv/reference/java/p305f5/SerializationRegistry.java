package p305f5;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import p212X4.Key2;
import p212X4.Parameters;
import p212X4.SecretKeyAccess;
import p385n5.Bytes2;

/* JADX INFO: renamed from: f5.r, reason: use source file name */
/* JADX INFO: compiled from: SerializationRegistry.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SerializationRegistry {

    /* JADX INFO: renamed from: a */
    public final Map<d, KeySerializer<?, ?>> f13214a;

    /* JADX INFO: renamed from: b */
    public final Map<c, KeyParser2<?>> f13215b;

    /* JADX INFO: renamed from: c */
    public final Map<d, ParametersSerializer<?, ?>> f13216c;

    /* JADX INFO: renamed from: d */
    public final Map<c, ParametersParser<?>> f13217d;

    /* JADX INFO: renamed from: f5.r$c */
    /* JADX INFO: compiled from: SerializationRegistry.java */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final Class<? extends Serialization2> f13222a;

        /* JADX INFO: renamed from: b */
        public final Bytes2 f13223b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f13222a.equals(this.f13222a) && cVar.f13223b.equals(this.f13223b);
        }

        public int hashCode() {
            return Objects.hash(this.f13222a, this.f13223b);
        }

        public String toString() {
            return this.f13222a.getSimpleName() + ", object identifier: " + this.f13223b;
        }

        public c(Class<? extends Serialization2> cls, Bytes2 bytes2) {
            this.f13222a = cls;
            this.f13223b = bytes2;
        }
    }

    /* JADX INFO: renamed from: f5.r$d */
    /* JADX INFO: compiled from: SerializationRegistry.java */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final Class<?> f13224a;

        /* JADX INFO: renamed from: b */
        public final Class<? extends Serialization2> f13225b;

        public boolean equals(Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return dVar.f13224a.equals(this.f13224a) && dVar.f13225b.equals(this.f13225b);
        }

        public int hashCode() {
            return Objects.hash(this.f13224a, this.f13225b);
        }

        public String toString() {
            return this.f13224a.getSimpleName() + " with serialization type: " + this.f13225b.getSimpleName();
        }

        public d(Class<?> cls, Class<? extends Serialization2> cls2) {
            this.f13224a = cls;
            this.f13225b = cls2;
        }
    }

    /* JADX INFO: renamed from: e */
    public <SerializationT extends Serialization2> boolean m14908e(SerializationT serializationt) {
        return this.f13215b.containsKey(new c(serializationt.getClass(), serializationt.mo14898a()));
    }

    /* JADX INFO: renamed from: f */
    public <SerializationT extends Serialization2> Key2 m14909f(SerializationT serializationt, @Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        c cVar = new c(serializationt.getClass(), serializationt.mo14898a());
        if (this.f13215b.containsKey(cVar)) {
            return this.f13215b.get(cVar).mo14843d(serializationt, secretKeyAccess);
        }
        throw new GeneralSecurityException("No Key Parser for requested key type " + cVar + " available");
    }

    public SerializationRegistry(b bVar) {
        this.f13214a = new HashMap(bVar.f13218a);
        this.f13215b = new HashMap(bVar.f13219b);
        this.f13216c = new HashMap(bVar.f13220c);
        this.f13217d = new HashMap(bVar.f13221d);
    }

    /* JADX INFO: renamed from: f5.r$b */
    /* JADX INFO: compiled from: SerializationRegistry.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Map<d, KeySerializer<?, ?>> f13218a;

        /* JADX INFO: renamed from: b */
        public final Map<c, KeyParser2<?>> f13219b;

        /* JADX INFO: renamed from: c */
        public final Map<d, ParametersSerializer<?, ?>> f13220c;

        /* JADX INFO: renamed from: d */
        public final Map<c, ParametersParser<?>> f13221d;

        public b() {
            this.f13218a = new HashMap();
            this.f13219b = new HashMap();
            this.f13220c = new HashMap();
            this.f13221d = new HashMap();
        }

        /* JADX INFO: renamed from: e */
        public SerializationRegistry m14914e() {
            return new SerializationRegistry(this);
        }

        /* JADX INFO: renamed from: f */
        public <SerializationT extends Serialization2> b m14915f(KeyParser2<SerializationT> keyParser2) throws GeneralSecurityException {
            c cVar = new c(keyParser2.m14842c(), keyParser2.m14841b());
            if (this.f13219b.containsKey(cVar)) {
                KeyParser2<?> keyParser3 = this.f13219b.get(cVar);
                if (!keyParser3.equals(keyParser2) || !keyParser2.equals(keyParser3)) {
                    throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
                }
            } else {
                this.f13219b.put(cVar, keyParser2);
            }
            return this;
        }

        /* JADX INFO: renamed from: g */
        public <KeyT extends Key2, SerializationT extends Serialization2> b m14916g(KeySerializer<KeyT, SerializationT> keySerializer) throws GeneralSecurityException {
            d dVar = new d(keySerializer.m14845b(), keySerializer.m14846c());
            if (this.f13218a.containsKey(dVar)) {
                KeySerializer<?, ?> keySerializer2 = this.f13218a.get(dVar);
                if (!keySerializer2.equals(keySerializer) || !keySerializer.equals(keySerializer2)) {
                    throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
                }
            } else {
                this.f13218a.put(dVar, keySerializer);
            }
            return this;
        }

        /* JADX INFO: renamed from: h */
        public <SerializationT extends Serialization2> b m14917h(ParametersParser<SerializationT> parametersParser) throws GeneralSecurityException {
            c cVar = new c(parametersParser.m14877c(), parametersParser.m14876b());
            if (this.f13221d.containsKey(cVar)) {
                ParametersParser<?> parametersParser2 = this.f13221d.get(cVar);
                if (!parametersParser2.equals(parametersParser) || !parametersParser.equals(parametersParser2)) {
                    throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
                }
            } else {
                this.f13221d.put(cVar, parametersParser);
            }
            return this;
        }

        /* JADX INFO: renamed from: i */
        public <ParametersT extends Parameters, SerializationT extends Serialization2> b m14918i(ParametersSerializer<ParametersT, SerializationT> parametersSerializer) throws GeneralSecurityException {
            d dVar = new d(parametersSerializer.m14879b(), parametersSerializer.m14880c());
            if (this.f13220c.containsKey(dVar)) {
                ParametersSerializer<?, ?> parametersSerializer2 = this.f13220c.get(dVar);
                if (!parametersSerializer2.equals(parametersSerializer) || !parametersSerializer.equals(parametersSerializer2)) {
                    throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
                }
            } else {
                this.f13220c.put(dVar, parametersSerializer);
            }
            return this;
        }

        public b(SerializationRegistry serializationRegistry) {
            this.f13218a = new HashMap(serializationRegistry.f13214a);
            this.f13219b = new HashMap(serializationRegistry.f13215b);
            this.f13220c = new HashMap(serializationRegistry.f13216c);
            this.f13221d = new HashMap(serializationRegistry.f13217d);
        }
    }
}

package p377j6;

import javax.annotation.Nullable;
import p282b6.Key2;
import p282b6.SecretKeyAccess;
import p377j6.Serialization2;
import p465r6.Bytes2;

/* JADX INFO: renamed from: j6.b, reason: use source file name */
/* JADX INFO: compiled from: KeyParser.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KeyParser2<SerializationT extends Serialization2> {

    /* JADX INFO: renamed from: a */
    public final Bytes2 f36039a;

    /* JADX INFO: renamed from: b */
    public final Class<SerializationT> f36040b;

    /* JADX INFO: renamed from: j6.b$a */
    /* JADX INFO: compiled from: KeyParser.java */
    public class a extends KeyParser2<SerializationT> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ b f36041c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bytes2 bytes2, Class cls, b bVar) {
            super(bytes2, cls, null);
            this.f36041c = bVar;
        }

        @Override // p377j6.KeyParser2
        /* JADX INFO: renamed from: d */
        public Key2 mo33073d(SerializationT serializationt, @Nullable SecretKeyAccess secretKeyAccess) {
            return this.f36041c.mo16205a(serializationt, secretKeyAccess);
        }
    }

    /* JADX INFO: renamed from: j6.b$b */
    /* JADX INFO: compiled from: KeyParser.java */
    public interface b<SerializationT extends Serialization2> {
        /* JADX INFO: renamed from: a */
        Key2 mo16205a(SerializationT serializationt, @Nullable SecretKeyAccess secretKeyAccess);
    }

    public /* synthetic */ KeyParser2(Bytes2 bytes2, Class cls, a aVar) {
        this(bytes2, cls);
    }

    /* JADX INFO: renamed from: a */
    public static <SerializationT extends Serialization2> KeyParser2<SerializationT> m33070a(b<SerializationT> bVar, Bytes2 bytes2, Class<SerializationT> cls) {
        return new a(bytes2, cls, bVar);
    }

    /* JADX INFO: renamed from: b */
    public final Bytes2 m33071b() {
        return this.f36039a;
    }

    /* JADX INFO: renamed from: c */
    public final Class<SerializationT> m33072c() {
        return this.f36040b;
    }

    /* JADX INFO: renamed from: d */
    public abstract Key2 mo33073d(SerializationT serializationt, @Nullable SecretKeyAccess secretKeyAccess);

    public KeyParser2(Bytes2 bytes2, Class<SerializationT> cls) {
        this.f36039a = bytes2;
        this.f36040b = cls;
    }
}

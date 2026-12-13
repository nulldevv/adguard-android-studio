package p305f5;

import javax.annotation.Nullable;
import p212X4.Key2;
import p212X4.SecretKeyAccess;
import p305f5.Serialization2;
import p385n5.Bytes2;

/* JADX INFO: renamed from: f5.b, reason: use source file name */
/* JADX INFO: compiled from: KeyParser.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class KeyParser2<SerializationT extends Serialization2> {

    /* JADX INFO: renamed from: a */
    public final Bytes2 f13167a;

    /* JADX INFO: renamed from: b */
    public final Class<SerializationT> f13168b;

    /* JADX INFO: renamed from: f5.b$a */
    /* JADX INFO: compiled from: KeyParser.java */
    public class a extends KeyParser2<SerializationT> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ b f13169c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bytes2 bytes2, Class cls, b bVar) {
            super(bytes2, cls, null);
            this.f13169c = bVar;
        }

        @Override // p305f5.KeyParser2
        /* JADX INFO: renamed from: d */
        public Key2 mo14843d(SerializationT serializationt, @Nullable SecretKeyAccess secretKeyAccess) {
            return this.f13169c.mo8109a(serializationt, secretKeyAccess);
        }
    }

    /* JADX INFO: renamed from: f5.b$b */
    /* JADX INFO: compiled from: KeyParser.java */
    public interface b<SerializationT extends Serialization2> {
        /* JADX INFO: renamed from: a */
        Key2 mo8109a(SerializationT serializationt, @Nullable SecretKeyAccess secretKeyAccess);
    }

    public /* synthetic */ KeyParser2(Bytes2 bytes2, Class cls, a aVar) {
        this(bytes2, cls);
    }

    /* JADX INFO: renamed from: a */
    public static <SerializationT extends Serialization2> KeyParser2<SerializationT> m14840a(b<SerializationT> bVar, Bytes2 bytes2, Class<SerializationT> cls) {
        return new a(bytes2, cls, bVar);
    }

    /* JADX INFO: renamed from: b */
    public final Bytes2 m14841b() {
        return this.f13167a;
    }

    /* JADX INFO: renamed from: c */
    public final Class<SerializationT> m14842c() {
        return this.f13168b;
    }

    /* JADX INFO: renamed from: d */
    public abstract Key2 mo14843d(SerializationT serializationt, @Nullable SecretKeyAccess secretKeyAccess);

    public KeyParser2(Bytes2 bytes2, Class<SerializationT> cls) {
        this.f13167a = bytes2;
        this.f13168b = cls;
    }
}

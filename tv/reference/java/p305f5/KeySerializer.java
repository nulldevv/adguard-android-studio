package p305f5;

import p212X4.Key2;
import p305f5.Serialization2;

/* JADX INFO: renamed from: f5.c, reason: use source file name */
/* JADX INFO: compiled from: KeySerializer.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class KeySerializer<KeyT extends Key2, SerializationT extends Serialization2> {

    /* JADX INFO: renamed from: a */
    public final Class<KeyT> f13170a;

    /* JADX INFO: renamed from: b */
    public final Class<SerializationT> f13171b;

    /* JADX INFO: renamed from: f5.c$a */
    /* JADX INFO: compiled from: KeySerializer.java */
    public class a extends KeySerializer<KeyT, SerializationT> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ b f13172c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.f13172c = bVar;
        }
    }

    /* JADX INFO: renamed from: f5.c$b */
    /* JADX INFO: compiled from: KeySerializer.java */
    public interface b<KeyT extends Key2, SerializationT extends Serialization2> {
    }

    public /* synthetic */ KeySerializer(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    /* JADX INFO: renamed from: a */
    public static <KeyT extends Key2, SerializationT extends Serialization2> KeySerializer<KeyT, SerializationT> m14844a(b<KeyT, SerializationT> bVar, Class<KeyT> cls, Class<SerializationT> cls2) {
        return new a(cls, cls2, bVar);
    }

    /* JADX INFO: renamed from: b */
    public Class<KeyT> m14845b() {
        return this.f13170a;
    }

    /* JADX INFO: renamed from: c */
    public Class<SerializationT> m14846c() {
        return this.f13171b;
    }

    public KeySerializer(Class<KeyT> cls, Class<SerializationT> cls2) {
        this.f13170a = cls;
        this.f13171b = cls2;
    }
}

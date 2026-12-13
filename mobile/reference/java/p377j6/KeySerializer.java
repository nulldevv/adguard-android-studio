package p377j6;

import p282b6.Key2;
import p377j6.Serialization2;

/* JADX INFO: renamed from: j6.c, reason: use source file name */
/* JADX INFO: compiled from: KeySerializer.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KeySerializer<KeyT extends Key2, SerializationT extends Serialization2> {

    /* JADX INFO: renamed from: a */
    public final Class<KeyT> f36042a;

    /* JADX INFO: renamed from: b */
    public final Class<SerializationT> f36043b;

    /* JADX INFO: renamed from: j6.c$a */
    /* JADX INFO: compiled from: KeySerializer.java */
    public class a extends KeySerializer<KeyT, SerializationT> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ b f36044c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.f36044c = bVar;
        }
    }

    /* JADX INFO: renamed from: j6.c$b */
    /* JADX INFO: compiled from: KeySerializer.java */
    public interface b<KeyT extends Key2, SerializationT extends Serialization2> {
    }

    public /* synthetic */ KeySerializer(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    /* JADX INFO: renamed from: a */
    public static <KeyT extends Key2, SerializationT extends Serialization2> KeySerializer<KeyT, SerializationT> m33074a(b<KeyT, SerializationT> bVar, Class<KeyT> cls, Class<SerializationT> cls2) {
        return new a(cls, cls2, bVar);
    }

    /* JADX INFO: renamed from: b */
    public Class<KeyT> m33075b() {
        return this.f36042a;
    }

    /* JADX INFO: renamed from: c */
    public Class<SerializationT> m33076c() {
        return this.f36043b;
    }

    public KeySerializer(Class<KeyT> cls, Class<SerializationT> cls2) {
        this.f36042a = cls;
        this.f36043b = cls2;
    }
}

package p305f5;

import p305f5.Serialization2;
import p385n5.Bytes2;

/* JADX INFO: renamed from: f5.j, reason: use source file name */
/* JADX INFO: compiled from: ParametersParser.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ParametersParser<SerializationT extends Serialization2> {

    /* JADX INFO: renamed from: a */
    public final Bytes2 f13191a;

    /* JADX INFO: renamed from: b */
    public final Class<SerializationT> f13192b;

    /* JADX INFO: renamed from: f5.j$a */
    /* JADX INFO: compiled from: ParametersParser.java */
    public class a extends ParametersParser<SerializationT> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ b f13193c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bytes2 bytes2, Class cls, b bVar) {
            super(bytes2, cls, null);
            this.f13193c = bVar;
        }
    }

    /* JADX INFO: renamed from: f5.j$b */
    /* JADX INFO: compiled from: ParametersParser.java */
    public interface b<SerializationT extends Serialization2> {
    }

    public /* synthetic */ ParametersParser(Bytes2 bytes2, Class cls, a aVar) {
        this(bytes2, cls);
    }

    /* JADX INFO: renamed from: a */
    public static <SerializationT extends Serialization2> ParametersParser<SerializationT> m14875a(b<SerializationT> bVar, Bytes2 bytes2, Class<SerializationT> cls) {
        return new a(bytes2, cls, bVar);
    }

    /* JADX INFO: renamed from: b */
    public final Bytes2 m14876b() {
        return this.f13191a;
    }

    /* JADX INFO: renamed from: c */
    public final Class<SerializationT> m14877c() {
        return this.f13192b;
    }

    public ParametersParser(Bytes2 bytes2, Class<SerializationT> cls) {
        this.f13191a = bytes2;
        this.f13192b = cls;
    }
}

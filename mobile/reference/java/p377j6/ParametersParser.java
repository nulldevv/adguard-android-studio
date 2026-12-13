package p377j6;

import p377j6.Serialization2;
import p465r6.Bytes2;

/* JADX INFO: renamed from: j6.j, reason: use source file name */
/* JADX INFO: compiled from: ParametersParser.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ParametersParser<SerializationT extends Serialization2> {

    /* JADX INFO: renamed from: a */
    public final Bytes2 f36063a;

    /* JADX INFO: renamed from: b */
    public final Class<SerializationT> f36064b;

    /* JADX INFO: renamed from: j6.j$a */
    /* JADX INFO: compiled from: ParametersParser.java */
    public class a extends ParametersParser<SerializationT> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ b f36065c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bytes2 bytes2, Class cls, b bVar) {
            super(bytes2, cls, null);
            this.f36065c = bVar;
        }
    }

    /* JADX INFO: renamed from: j6.j$b */
    /* JADX INFO: compiled from: ParametersParser.java */
    public interface b<SerializationT extends Serialization2> {
    }

    public /* synthetic */ ParametersParser(Bytes2 bytes2, Class cls, a aVar) {
        this(bytes2, cls);
    }

    /* JADX INFO: renamed from: a */
    public static <SerializationT extends Serialization2> ParametersParser<SerializationT> m33105a(b<SerializationT> bVar, Bytes2 bytes2, Class<SerializationT> cls) {
        return new a(bytes2, cls, bVar);
    }

    /* JADX INFO: renamed from: b */
    public final Bytes2 m33106b() {
        return this.f36063a;
    }

    /* JADX INFO: renamed from: c */
    public final Class<SerializationT> m33107c() {
        return this.f36064b;
    }

    public ParametersParser(Bytes2 bytes2, Class<SerializationT> cls) {
        this.f36063a = bytes2;
        this.f36064b = cls;
    }
}

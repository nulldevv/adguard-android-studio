package p377j6;

import p282b6.Parameters;
import p377j6.Serialization2;

/* JADX INFO: renamed from: j6.k, reason: use source file name */
/* JADX INFO: compiled from: ParametersSerializer.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ParametersSerializer<ParametersT extends Parameters, SerializationT extends Serialization2> {

    /* JADX INFO: renamed from: a */
    public final Class<ParametersT> f36066a;

    /* JADX INFO: renamed from: b */
    public final Class<SerializationT> f36067b;

    /* JADX INFO: renamed from: j6.k$a */
    /* JADX INFO: compiled from: ParametersSerializer.java */
    public class a extends ParametersSerializer<ParametersT, SerializationT> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ b f36068c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.f36068c = bVar;
        }
    }

    /* JADX INFO: renamed from: j6.k$b */
    /* JADX INFO: compiled from: ParametersSerializer.java */
    public interface b<ParametersT extends Parameters, SerializationT extends Serialization2> {
    }

    public /* synthetic */ ParametersSerializer(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    /* JADX INFO: renamed from: a */
    public static <ParametersT extends Parameters, SerializationT extends Serialization2> ParametersSerializer<ParametersT, SerializationT> m33108a(b<ParametersT, SerializationT> bVar, Class<ParametersT> cls, Class<SerializationT> cls2) {
        return new a(cls, cls2, bVar);
    }

    /* JADX INFO: renamed from: b */
    public Class<ParametersT> m33109b() {
        return this.f36066a;
    }

    /* JADX INFO: renamed from: c */
    public Class<SerializationT> m33110c() {
        return this.f36067b;
    }

    public ParametersSerializer(Class<ParametersT> cls, Class<SerializationT> cls2) {
        this.f36066a = cls;
        this.f36067b = cls2;
    }
}

package p305f5;

import p212X4.Parameters;
import p305f5.Serialization2;

/* JADX INFO: renamed from: f5.k, reason: use source file name */
/* JADX INFO: compiled from: ParametersSerializer.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ParametersSerializer<ParametersT extends Parameters, SerializationT extends Serialization2> {

    /* JADX INFO: renamed from: a */
    public final Class<ParametersT> f13194a;

    /* JADX INFO: renamed from: b */
    public final Class<SerializationT> f13195b;

    /* JADX INFO: renamed from: f5.k$a */
    /* JADX INFO: compiled from: ParametersSerializer.java */
    public class a extends ParametersSerializer<ParametersT, SerializationT> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ b f13196c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.f13196c = bVar;
        }
    }

    /* JADX INFO: renamed from: f5.k$b */
    /* JADX INFO: compiled from: ParametersSerializer.java */
    public interface b<ParametersT extends Parameters, SerializationT extends Serialization2> {
    }

    public /* synthetic */ ParametersSerializer(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    /* JADX INFO: renamed from: a */
    public static <ParametersT extends Parameters, SerializationT extends Serialization2> ParametersSerializer<ParametersT, SerializationT> m14878a(b<ParametersT, SerializationT> bVar, Class<ParametersT> cls, Class<SerializationT> cls2) {
        return new a(cls, cls2, bVar);
    }

    /* JADX INFO: renamed from: b */
    public Class<ParametersT> m14879b() {
        return this.f13194a;
    }

    /* JADX INFO: renamed from: c */
    public Class<SerializationT> m14880c() {
        return this.f13195b;
    }

    public ParametersSerializer(Class<ParametersT> cls, Class<SerializationT> cls2) {
        this.f13194a = cls;
        this.f13195b = cls2;
    }
}

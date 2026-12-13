package p454u4;

import java.util.Iterator;
import java.util.List;
import p003A2.C0019j;
import p444t4.Tuple2;
import p454u4.DataUnit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u4.b, reason: use source file name */
/* JADX INFO: compiled from: DataConverter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0017\u0018\u0000 \u0015*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u0010B#\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0007\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m19802d2 = {"Lu4/b;", "Lu4/c;", "D", "", "", "Lu4/a;", "convertSchemas", "defaultDataUnit", "<init>", "(Ljava/util/List;Lu4/c;)V", "", "value", "", "digitsCount", "Lt4/v;", "", "a", "(JI)Lt4/v;", "Ljava/util/List;", "b", "Lu4/c;", "c", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class DataConverter<D extends DataUnit> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List<ConvertSchema<D>> convertSchemas;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final D defaultDataUnit;

    /* JADX WARN: Multi-variable type inference failed */
    public DataConverter(List<? extends ConvertSchema<D>> convertSchemas, D defaultDataUnit) {
        Intrinsics.m19859f(convertSchemas, "convertSchemas");
        Intrinsics.m19859f(defaultDataUnit, "defaultDataUnit");
        this.convertSchemas = convertSchemas;
        this.defaultDataUnit = defaultDataUnit;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Tuple2 m25125b(DataConverter dataConverter, long j9, int i9, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: convert");
        }
        if ((i10 & 2) != 0) {
            i9 = 2;
        }
        return dataConverter.m25126a(j9, i9);
    }

    /* JADX INFO: renamed from: a */
    public final Tuple2<Double, D> m25126a(long value, int digitsCount) {
        Object next;
        Iterator<T> it = this.convertSchemas.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ConvertSchema) next).mo25122a(value));
        ConvertSchema convertSchema = (ConvertSchema) next;
        return convertSchema != null ? new Tuple2<>(Double.valueOf(C0019j.m90a(convertSchema.mo25124c(value), digitsCount)), convertSchema.mo25123b()) : new Tuple2<>(Double.valueOf(value), this.defaultDataUnit);
    }
}

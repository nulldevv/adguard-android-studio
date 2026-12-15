package androidx.work;

import androidx.work.Data$Builder;
import e7.n;
import kotlin.jvm.internal.p;

/** Data.kt */
@kotlin.Metadata(
    d1 = {"\u0000\"\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a@\u0010\u0006\u001a\u00020\u00052.\u0010\u0004\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u0000\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\u0086\b\u00a2\u0006\u0004\b\u0006\u0010\u0007\u001a(\u0010\u000b\u001a\u00020\n\"\n\b\u0000\u0010\b\u0018\u0001*\u00020\u0003*\u00020\u00052\u0006\u0010\t\u001a\u00020\u0002H\u0086\b\u00a2\u0006\u0004\b\u000b\u0010\f\u00a8\u0006\r"},
    d2 = {"", "Le7/n;", "", "", "pairs", "Landroidx/work/Data;", "workDataOf", "([Le7/n;)Landroidx/work/Data;", "T", "key", "", "hasKeyWithValueOfType", "(Landroidx/work/Data;Ljava/lang/String;)Z", "work-runtime_release"},
    k = 2,
    mv = {1, 8, 0}
)
public final class DataKt {
    private DataKt() {}

    public static final boolean hasKeyWithValueOfType(Data data, String key) {
        p.g(data, "<this>");
        p.g(key, "key");
        p.m(4, "T");
        return data.hasKeyWithValueOfType(key, Object.class);
    }

    public static final Data workDataOf(n... pairs) {
        p.g(pairs, "pairs");
        Data$Builder builder = new Data$Builder();

        for (Object elementOfvar3 : pairs) {
            n value = (n) elementOfvar3;
            builder.put((String)value.c(), value.d());
        }

        Data data = builder.build();
        p.f(data, "dataBuilder.build()");
        return data;
    }
}

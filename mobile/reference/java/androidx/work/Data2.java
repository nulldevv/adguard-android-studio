package androidx.work;

import ch.qos.logback.core.joran.action.Action;
import p323e7.Tuples;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.work.DataKt, reason: use source file name */
/* JADX INFO: compiled from: Data.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a@\u0010\u0006\u001a\u00020\u00052.\u0010\u0004\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u0000\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\u0086\b¢\u0006\u0004\b\u0006\u0010\u0007\u001a(\u0010\u000b\u001a\u00020\n\"\n\b\u0000\u0010\b\u0018\u0001*\u00020\u0003*\u00020\u00052\u0006\u0010\t\u001a\u00020\u0002H\u0086\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"", "Le7/n;", "", "", "pairs", "Landroidx/work/Data;", "workDataOf", "([Le7/n;)Landroidx/work/Data;", "T", Action.KEY_ATTRIBUTE, "", "hasKeyWithValueOfType", "(Landroidx/work/Data;Ljava/lang/String;)Z", "work-runtime_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Data2 {
    public static final /* synthetic */ <T> boolean hasKeyWithValueOfType(Data data, String key) {
        Intrinsics3.m34267g(data, "<this>");
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34273m(4, "T");
        return data.hasKeyWithValueOfType(key, Object.class);
    }

    public static final Data workDataOf(Tuples<String, ? extends Object>... pairs) throws Throwable {
        Intrinsics3.m34267g(pairs, "pairs");
        Data.Builder builder = new Data.Builder();
        for (Tuples<String, ? extends Object> tuples : pairs) {
            builder.put(tuples.m27666c(), tuples.m27667d());
        }
        Data dataBuild = builder.build();
        Intrinsics3.m34266f(dataBuild, "dataBuilder.build()");
        return dataBuild;
    }
}

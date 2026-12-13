package p165S2;

import p165S2.Methods6;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializer2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: S2.t, reason: use source file name */
/* JADX INFO: compiled from: Methods.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0016\b\u0001\u0010\u0002 \u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00000\u0003B3\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"LS2/t;", "T", "B", "LS2/a;", "Ljava/lang/Class;", "clazz", "La3/a;", "deserializable", "La3/c;", "jsonSerializer", "<init>", "(Ljava/lang/Class;La3/a;La3/c;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class Methods6<T, B extends Methods6<T, ? extends B>> extends HttpBuilder<T, Methods6<T, ? extends B>> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Methods6(Class<T> clazz, JsonDeserializable<T> jsonDeserializable, JsonSerializer2 jsonSerializer2) {
        super(clazz, jsonDeserializable, jsonSerializer2);
        Intrinsics.m19859f(clazz, "clazz");
    }
}

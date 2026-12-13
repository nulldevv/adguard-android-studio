package p506v3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.HashMap;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: v3.e, reason: use source file name */
/* JADX INFO: compiled from: DIDependencyBundle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0004*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nJ+\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\u0004*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eRB\u0010\u0015\u001a*\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00060\u000fj\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0006`\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m34209d2 = {"Lv3/e;", "", "<init>", "()V", "T", "type", "Lkotlin/Function0;", "block", "Le7/E;", "a", "(Ljava/lang/Object;Lt7/a;)V", "", "scopeName", "b", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/HashMap;", "_providers", "di_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DIDependencyBundle {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HashMap<Integer, InterfaceC10177a<Object>> _providers = new HashMap<>();

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m39280c(DIDependencyBundle dIDependencyBundle, Object obj, String str, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return dIDependencyBundle.m39282b(obj, str);
    }

    /* JADX INFO: renamed from: a */
    public final <T> void m39281a(Object type, InterfaceC10177a<? extends T> block) {
        Intrinsics3.m34267g(type, "type");
        Intrinsics3.m34267g(block, "block");
        this._providers.put(Integer.valueOf(DI.f41138a.m39274d().m39287b().invoke(type).intValue()), block);
    }

    /* JADX INFO: renamed from: b */
    public final <T> T m39282b(Object type, String scopeName) {
        Intrinsics3.m34267g(type, "type");
        return (T) DI.f41138a.m39276f(type, scopeName);
    }

    /* JADX INFO: renamed from: d */
    public final HashMap<Integer, InterfaceC10177a<Object>> m39283d() {
        return this._providers;
    }
}

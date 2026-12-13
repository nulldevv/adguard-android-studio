package p280b4;

import java.util.Map;
import p234X3.JsonSerializable2;
import p291c4.SerializedJsonView;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b4.c, reason: use source file name */
/* JADX INFO: compiled from: ObjectValueMapSerializer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0002B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lb4/c;", "K", "LX3/b;", "V", "", "map", "<init>", "(Ljava/util/Map;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "e", "Ljava/util/Map;", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ObjectValueMapSerializer<K, V extends JsonSerializable2> implements JsonSerializable2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Map<K, V> map;

    /* JADX INFO: renamed from: b4.c$a */
    /* JADX INFO: compiled from: ObjectValueMapSerializer.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"K", "LX3/b;", "V", "Lc4/b;", "child", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ V f14244e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(V v10) {
            super(1);
            this.f14244e = v10;
        }

        /* JADX INFO: renamed from: a */
        public final void m15533a(SerializedJsonView child) {
            Intrinsics3.m34267g(child, "child");
            this.f14244e.serialize(child);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m15533a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ObjectValueMapSerializer(Map<K, ? extends V> map) {
        Intrinsics3.m34267g(map, "map");
        this.map = map;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        for (Map.Entry<K, V> entry : this.map.entrySet()) {
            view.mo13994b(String.valueOf(entry.getKey()), new a(entry.getValue()));
        }
    }
}

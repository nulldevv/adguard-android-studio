package p293e3;

import java.util.Map;
import p238a3.JsonSerializable2;
import p303f3.SerializedJsonView;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: e3.c, reason: use source file name */
/* JADX INFO: compiled from: ObjectValueMapSerializer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0002B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Le3/c;", "K", "La3/b;", "V", "", "map", "<init>", "(Ljava/util/Map;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "e", "Ljava/util/Map;", "jsoner_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ObjectValueMapSerializer<K, V extends JsonSerializable2> implements JsonSerializable2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Map<K, V> map;

    /* JADX INFO: renamed from: e3.c$a */
    /* JADX INFO: compiled from: ObjectValueMapSerializer.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"K", "La3/b;", "V", "Lf3/b;", "child", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ V f12873e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(V v9) {
            super(1);
            this.f12873e = v9;
        }

        /* JADX INFO: renamed from: a */
        public final void m14487a(SerializedJsonView child) {
            Intrinsics.m19859f(child, "child");
            this.f12873e.serialize(child);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m14487a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ObjectValueMapSerializer(Map<K, ? extends V> map) {
        Intrinsics.m19859f(map, "map");
        this.map = map;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        for (Map.Entry<K, V> entry : this.map.entrySet()) {
            view.mo10235a(String.valueOf(entry.getKey()), new a(entry.getValue()));
        }
    }
}

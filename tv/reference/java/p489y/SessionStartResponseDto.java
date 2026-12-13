package p489y;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p120N2.SessionStartResponse;
import p120N2.SessionStartVersionInfo;
import p238a3.JsonDeserializable;
import p303f3.DeserializedJsonView;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.Maps2;
import p386n6.MapsJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: y.i, reason: use source file name */
/* JADX INFO: compiled from: SessionStartResponseDto.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\tB\u001d\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m19802d2 = {"Ly/i;", "", "", "", "Ly/j;", "versions", "<init>", "(Ljava/util/Map;)V", "LN2/i;", "a", "()LN2/i;", "Ljava/util/Map;", "getVersions", "()Ljava/util/Map;", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SessionStartResponseDto {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Map<String, VersionInfoDto> versions;

    /* JADX INFO: renamed from: y.i$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SessionStartResponseDto.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Ly/i$a;", "La3/a;", "Ly/i;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)Ly/i;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<SessionStartResponseDto> {

        /* JADX INFO: renamed from: y.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SessionStartResponseDto.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "versionsView", "Lm6/E;", "a", "(Lf3/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7910a extends Lambda implements Function1<DeserializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Map<String, VersionInfoDto> f21758e;

            /* JADX INFO: renamed from: y.i$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SessionStartResponseDto.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "slotView", "Lm6/E;", "a", "(Lf3/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7911a extends Lambda implements Function1<DeserializedJsonView, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Map<String, VersionInfoDto> f21759e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f21760i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7911a(Map<String, VersionInfoDto> map, String str) {
                    super(1);
                    this.f21759e = map;
                    this.f21760i = str;
                }

                /* JADX INFO: renamed from: a */
                public final void m26138a(DeserializedJsonView slotView) {
                    Intrinsics.m19859f(slotView, "slotView");
                    String strMo10221o = slotView.mo10221o("experiment_name");
                    String strMo10221o2 = slotView.mo10221o("version_name");
                    if (strMo10221o == null || strMo10221o2 == null) {
                        return;
                    }
                    this.f21759e.put(this.f21760i, new VersionInfoDto(strMo10221o, strMo10221o2));
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DeserializedJsonView deserializedJsonView) {
                    m26138a(deserializedJsonView);
                    return Unit.f18551a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7910a(Map<String, VersionInfoDto> map) {
                super(1);
                this.f21758e = map;
            }

            /* JADX INFO: renamed from: a */
            public final void m26137a(DeserializedJsonView versionsView) {
                Intrinsics.m19859f(versionsView, "versionsView");
                for (String str : Collections5.m22328p("experiment_1", "experiment_2", "experiment_3")) {
                    versionsView.mo10217k(str, new C7911a(this.f21758e, str));
                }
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeserializedJsonView deserializedJsonView) {
                m26137a(deserializedJsonView);
                return Unit.f18551a;
            }
        }

        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SessionStartResponseDto mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            view.mo10217k("versions", new C7910a(linkedHashMap));
            return new SessionStartResponseDto(linkedHashMap);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SessionStartResponseDto() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a */
    public final SessionStartResponse m26135a() {
        Map<String, VersionInfoDto> map = this.versions;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m21982d(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            VersionInfoDto versionInfoDto = (VersionInfoDto) entry.getValue();
            linkedHashMap.put(key, new SessionStartVersionInfo(versionInfoDto.getExperimentName(), versionInfoDto.getVersionName()));
        }
        return new SessionStartResponse(linkedHashMap);
    }

    public SessionStartResponseDto(Map<String, VersionInfoDto> versions) {
        Intrinsics.m19859f(versions, "versions");
        this.versions = versions;
    }

    public /* synthetic */ SessionStartResponseDto(Map map, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? Maps2.m21986h() : map);
    }
}

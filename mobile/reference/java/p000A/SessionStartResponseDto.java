package p000A;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p104K3.SessionStartResponse;
import p104K3.SessionStartVersionInfo;
import p234X3.JsonDeserializable;
import p291c4.DeserializedJsonView;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: A.i, reason: use source file name */
/* JADX INFO: compiled from: SessionStartResponseDto.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\tB\u001d\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m34209d2 = {"LA/i;", "", "", "", "LA/j;", "versions", "<init>", "(Ljava/util/Map;)V", "LK3/i;", "a", "()LK3/i;", "Ljava/util/Map;", "getVersions", "()Ljava/util/Map;", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SessionStartResponseDto {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Map<String, VersionInfoDto> versions;

    /* JADX INFO: renamed from: A.i$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SessionStartResponseDto.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LA/i$a;", "LX3/a;", "LA/i;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LA/i;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<SessionStartResponseDto> {

        /* JADX INFO: renamed from: A.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SessionStartResponseDto.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "versionsView", "Le7/E;", "a", "(Lc4/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10817a extends Lambda implements Function1<DeserializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Map<String, VersionInfoDto> f43e;

            /* JADX INFO: renamed from: A.i$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SessionStartResponseDto.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "slotView", "Le7/E;", "a", "(Lc4/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10818a extends Lambda implements Function1<DeserializedJsonView, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Map<String, VersionInfoDto> f44e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f45i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C10818a(Map<String, VersionInfoDto> map, String str) {
                    super(1);
                    this.f44e = map;
                    this.f45i = str;
                }

                /* JADX INFO: renamed from: a */
                public final void m13a(DeserializedJsonView slotView) {
                    Intrinsics3.m34267g(slotView, "slotView");
                    String strMo13978p = slotView.mo13978p("experiment_name");
                    String strMo13978p2 = slotView.mo13978p("version_name");
                    if (strMo13978p == null || strMo13978p2 == null) {
                        return;
                    }
                    this.f44e.put(this.f45i, new VersionInfoDto(strMo13978p, strMo13978p2));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DeserializedJsonView deserializedJsonView) {
                    m13a(deserializedJsonView);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10817a(Map<String, VersionInfoDto> map) {
                super(1);
                this.f43e = map;
            }

            /* JADX INFO: renamed from: a */
            public final void m12a(DeserializedJsonView versionsView) {
                Intrinsics3.m34267g(versionsView, "versionsView");
                for (String str : Collections4.m28627p("experiment_1", "experiment_2", "experiment_3")) {
                    versionsView.mo13973k(str, new C10818a(this.f43e, str));
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeserializedJsonView deserializedJsonView) {
                m12a(deserializedJsonView);
                return Unit.f31232a;
            }
        }

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SessionStartResponseDto mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            view.mo13973k("versions", new C10817a(linkedHashMap));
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
    public final SessionStartResponse m10a() {
        Map<String, VersionInfoDto> map = this.versions;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m28274d(map.size()));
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
        Intrinsics3.m34267g(versions, "versions");
        this.versions = versions;
    }

    public /* synthetic */ SessionStartResponseDto(Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Maps2.m28278h() : map);
    }
}

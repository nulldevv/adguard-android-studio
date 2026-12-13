package p001A0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Iterator;
import java.util.List;
import p197V7.StringsJVM;
import p238a3.JsonSerializer2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p323h3.StorageKeyImpl;
import p370m0.AppMigrationAdapterFactory;
import p376m6.Unit;
import p386n6._Collections;
import p413q3.Adaptation;
import p413q3.AdaptationResult;
import p423r3.PreferencesAdapter;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: A0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N99.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m19802d2 = {"LA0/a;", "Lq3/a;", "Lm0/a;", "appAdapterFactory", "La3/c;", "jsonSerializer", "<init>", "(Lm0/a;La3/c;)V", "Lq3/b;", "a", "()Lq3/b;", DateTokenConverter.CONVERTER_KEY, "Lm0/a;", "e", "La3/c;", "f", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Adaptation_N99 extends Adaptation {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f70g = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Adaptation_N99.class));

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final AppMigrationAdapterFactory appAdapterFactory;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: A0.a$b */
    /* JADX INFO: compiled from: Adaptation_N99.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<SerializedJsonView, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<String> f73e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<String> list) {
            super(1);
            this.f73e = list;
        }

        /* JADX INFO: renamed from: a */
        public final void m61a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            Iterator<T> it = this.f73e.iterator();
            while (it.hasNext()) {
                view.mo10238d((String) it.next());
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m61a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: A0.a$c */
    /* JADX INFO: compiled from: Adaptation_N99.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "view", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public static final c f74e = new c();

        /* JADX INFO: renamed from: A0.a$c$a */
        /* JADX INFO: compiled from: Adaptation_N99.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "item", "", "a", "(Lf3/a;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final a f75e = new a();

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView item) {
                Intrinsics.m19859f(item, "item");
                return item.mo10211e();
            }
        }

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            List listMo10214h = view.mo10214h(a.f75e);
            if (listMo10214h != null) {
                return _Collections.m21920j0(listMo10214h);
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N99(AppMigrationAdapterFactory appAdapterFactory, JsonSerializer2 jsonSerializer) {
        super(appAdapterFactory);
        Intrinsics.m19859f(appAdapterFactory, "appAdapterFactory");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.appAdapterFactory = appAdapterFactory;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p413q3.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo60a() {
        PreferencesAdapter preferencesAdapterMo21163b = this.appAdapterFactory.mo21163b("base");
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl("https_allow_list");
        String strMo18782c = preferencesAdapterMo21163b.mo18782c(storageKeyImpl, null);
        if (strMo18782c == null || StringsJVM.m7143y(strMo18782c)) {
            return AdaptationResult.a.f19660a;
        }
        List list = (List) this.jsonSerializer.mo8707b(strMo18782c, c.f74e);
        if (list == null) {
            f70g.warn("Leaving the HTTPS allow list as it is: the value is not a JSON array of strings");
            return AdaptationResult.a.f19660a;
        }
        List listM21907c0 = _Collections.m21907c0(list);
        if (listM21907c0.size() == list.size()) {
            f70g.info("The HTTPS allow list has no duplicates (" + list.size() + " entries)");
            return AdaptationResult.a.f19660a;
        }
        String strMo8709d = this.jsonSerializer.mo8709d(new b(listM21907c0));
        if (strMo8709d == null) {
            f70g.warn("Leaving the HTTPS allow list as it is: the cleaned list could not be serialized");
            return AdaptationResult.a.f19660a;
        }
        f70g.info("Removing " + (list.size() - listM21907c0.size()) + " duplicate entries from the HTTPS allow list (" + list.size() + " -> " + listM21907c0.size() + ")");
        preferencesAdapterMo21163b.mo18797r(storageKeyImpl, strMo8709d);
        return AdaptationResult.a.f19660a;
    }
}

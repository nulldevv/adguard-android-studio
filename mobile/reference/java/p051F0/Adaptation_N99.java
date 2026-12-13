package p051F0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.StringsJVM;
import p234X3.JsonSerializer2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p320e4.StorageKeyImpl;
import p323e7.Unit;
import p334f7._Collections;
import p419n4.Adaptation;
import p419n4.AdaptationResult;
import p430o4.PreferencesAdapter;
import p459r0.AppMigrationAdapterFactory;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: F0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N99.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m34209d2 = {"LF0/a;", "Ln4/a;", "Lr0/a;", "appAdapterFactory", "LX3/c;", "jsonSerializer", "<init>", "(Lr0/a;LX3/c;)V", "Ln4/b;", "a", "()Ln4/b;", DateTokenConverter.CONVERTER_KEY, "Lr0/a;", "e", "LX3/c;", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Adaptation_N99 extends Adaptation {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f2006g = LoggerFactory.f756a.m1215b(Reflection.m34216b(Adaptation_N99.class));

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final AppMigrationAdapterFactory appAdapterFactory;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: F0.a$b */
    /* JADX INFO: compiled from: Adaptation_N99.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<SerializedJsonView, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<String> f2009e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<String> list) {
            super(1);
            this.f2009e = list;
        }

        /* JADX INFO: renamed from: a */
        public final void m3108a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            Iterator<T> it = this.f2009e.iterator();
            while (it.hasNext()) {
                view.mo13999g((String) it.next());
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m3108a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: F0.a$c */
    /* JADX INFO: compiled from: Adaptation_N99.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "view", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public static final c f2010e = new c();

        /* JADX INFO: renamed from: F0.a$c$a */
        /* JADX INFO: compiled from: Adaptation_N99.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "item", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final a f2011e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView item) {
                Intrinsics3.m34267g(item, "item");
                return item.mo13967e();
            }
        }

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            List listMo13970h = view.mo13970h(a.f2011e);
            if (listMo13970h != null) {
                return _Collections.m28211i0(listMo13970h);
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N99(AppMigrationAdapterFactory appAdapterFactory, JsonSerializer2 jsonSerializer) {
        super(appAdapterFactory);
        Intrinsics3.m34267g(appAdapterFactory, "appAdapterFactory");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.appAdapterFactory = appAdapterFactory;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p419n4.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo16a() {
        PreferencesAdapter preferencesAdapterMo9077b = this.appAdapterFactory.mo9077b("base");
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl("https_allow_list");
        String strMo9392n = preferencesAdapterMo9077b.mo9392n(storageKeyImpl, null);
        if (strMo9392n == null || StringsJVM.m8997y(strMo9392n)) {
            return AdaptationResult.a.f37562a;
        }
        List list = (List) this.jsonSerializer.mo13516a(strMo9392n, c.f2010e);
        if (list == null) {
            f2006g.warn("Leaving the HTTPS allow list as it is: the value is not a JSON array of strings");
            return AdaptationResult.a.f37562a;
        }
        List listM28199c0 = _Collections.m28199c0(list);
        if (listM28199c0.size() == list.size()) {
            f2006g.info("The HTTPS allow list has no duplicates (" + list.size() + " entries)");
            return AdaptationResult.a.f37562a;
        }
        String strMo13519d = this.jsonSerializer.mo13519d(new b(listM28199c0));
        if (strMo13519d == null) {
            f2006g.warn("Leaving the HTTPS allow list as it is: the cleaned list could not be serialized");
            return AdaptationResult.a.f37562a;
        }
        f2006g.info("Removing " + (list.size() - listM28199c0.size()) + " duplicate entries from the HTTPS allow list (" + list.size() + " -> " + listM28199c0.size() + ")");
        preferencesAdapterMo9077b.mo9388j(storageKeyImpl, strMo13519d);
        return AdaptationResult.a.f37562a;
    }
}

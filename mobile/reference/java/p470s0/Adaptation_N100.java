package p470s0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p234X3.JsonSerializer2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p320e4.StorageKeyImpl;
import p323e7.Unit;
import p334f7._Collections;
import p419n4.Adaptation;
import p419n4.AdaptationResult;
import p419n4.InterfaceC9676g;
import p430o4.AbstractC9808c;
import p430o4.PreferencesAdapter;
import p528x3.CollectionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: s0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N100.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u000bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"Ls0/a;", "Ln4/a;", "Ln4/g;", "adapterFactory", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LX3/c;", "jsonSerializer", "<init>", "(Ln4/g;Landroid/content/Context;LX3/c;)V", "Ln4/b;", "a", "()Ln4/b;", DateTokenConverter.CONVERTER_KEY, "Landroid/content/Context;", "e", "LX3/c;", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Adaptation_N100 extends Adaptation {

    /* JADX INFO: renamed from: g */
    public static final StorageKeyImpl f39659g = new StorageKeyImpl("hidden_home_cards");

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: s0.a$b */
    /* JADX INFO: compiled from: Adaptation_N100.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "cards", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<List<? extends Integer>, String> {

        /* JADX INFO: renamed from: s0.a$b$a */
        /* JADX INFO: compiled from: Adaptation_N100.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<Integer> f39663e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<Integer> list) {
                super(1);
                this.f39663e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m37864a(SerializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                Iterator<T> it = this.f39663e.iterator();
                while (it.hasNext()) {
                    view.mo14001i(Integer.valueOf(((Number) it.next()).intValue()));
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m37864a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<Integer> cards) {
            Intrinsics3.m34267g(cards, "cards");
            return Adaptation_N100.this.jsonSerializer.mo13519d(new a(cards));
        }
    }

    /* JADX INFO: renamed from: s0.a$c */
    /* JADX INFO: compiled from: Adaptation_N100.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "view", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<DeserializedJsonView, List<? extends Integer>> {

        /* JADX INFO: renamed from: e */
        public static final c f39664e = new c();

        /* JADX INFO: renamed from: s0.a$c$a */
        /* JADX INFO: compiled from: Adaptation_N100.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, Integer> {

            /* JADX INFO: renamed from: e */
            public static final a f39665e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(DeserializedJsonView it) {
                Intrinsics3.m34267g(it, "it");
                return it.mo13966d();
            }
        }

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Integer> invoke(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            List listMo13970h = view.mo13970h(a.f39665e);
            if (listMo13970h != null) {
                return _Collections.m28211i0(listMo13970h);
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N100(InterfaceC9676g adapterFactory, Context context, JsonSerializer2 jsonSerializer) {
        super(adapterFactory);
        Intrinsics3.m34267g(adapterFactory, "adapterFactory");
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.context = context;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p419n4.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo16a() {
        PreferencesAdapter preferencesAdapterMo9080e = getAdapterFactory().mo9080e(new AbstractC9808c.a("base", this.context));
        String strMo9392n = preferencesAdapterMo9080e.mo9392n(f39659g, null);
        if (strMo9392n == null) {
            return AdaptationResult.a.f37562a;
        }
        List list = (List) this.jsonSerializer.mo13516a(strMo9392n, c.f39664e);
        if (list == null) {
            return new AdaptationResult.c("The stored hidden home cards cannot be read");
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Number) obj).intValue() != 5) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() == list.size()) {
            return AdaptationResult.a.f37562a;
        }
        preferencesAdapterMo9080e.mo9387i(f39659g, CollectionExtensions.m39815b(arrayList), new b());
        return AdaptationResult.a.f37562a;
    }
}

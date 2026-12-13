package p380n0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p003A2.CollectionExtensions;
import p238a3.JsonSerializer2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p323h3.StorageKeyImpl;
import p376m6.Unit;
import p386n6._Collections;
import p413q3.Adaptation;
import p413q3.AdaptationResult;
import p413q3.InterfaceC6946g;
import p423r3.AbstractC7007c;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: n0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N100.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u000bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m19802d2 = {"Ln0/a;", "Lq3/a;", "Lq3/g;", "adapterFactory", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "La3/c;", "jsonSerializer", "<init>", "(Lq3/g;Landroid/content/Context;La3/c;)V", "Lq3/b;", "a", "()Lq3/b;", DateTokenConverter.CONVERTER_KEY, "Landroid/content/Context;", "e", "La3/c;", "f", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Adaptation_N100 extends Adaptation {

    /* JADX INFO: renamed from: g */
    public static final StorageKeyImpl f18672g = new StorageKeyImpl("hidden_home_cards");

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: n0.a$b */
    /* JADX INFO: compiled from: Adaptation_N100.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "", "cards", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<List<? extends Integer>, String> {

        /* JADX INFO: renamed from: n0.a$b$a */
        /* JADX INFO: compiled from: Adaptation_N100.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<Integer> f18676e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<Integer> list) {
                super(1);
                this.f18676e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m21760a(SerializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                Iterator<T> it = this.f18676e.iterator();
                while (it.hasNext()) {
                    view.mo10240f(Integer.valueOf(((Number) it.next()).intValue()));
                }
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m21760a(serializedJsonView);
                return Unit.f18551a;
            }
        }

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<Integer> cards) {
            Intrinsics.m19859f(cards, "cards");
            return Adaptation_N100.this.jsonSerializer.mo8709d(new a(cards));
        }
    }

    /* JADX INFO: renamed from: n0.a$c */
    /* JADX INFO: compiled from: Adaptation_N100.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lf3/a;", "view", "", "", "a", "(Lf3/a;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<DeserializedJsonView, List<? extends Integer>> {

        /* JADX INFO: renamed from: e */
        public static final c f18677e = new c();

        /* JADX INFO: renamed from: n0.a$c$a */
        /* JADX INFO: compiled from: Adaptation_N100.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "it", "", "a", "(Lf3/a;)Ljava/lang/Integer;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, Integer> {

            /* JADX INFO: renamed from: e */
            public static final a f18678e = new a();

            public a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(DeserializedJsonView it) {
                Intrinsics.m19859f(it, "it");
                return it.mo10210d();
            }
        }

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Integer> invoke(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            List listMo10214h = view.mo10214h(a.f18678e);
            if (listMo10214h != null) {
                return _Collections.m21920j0(listMo10214h);
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N100(InterfaceC6946g adapterFactory, Context context, JsonSerializer2 jsonSerializer) {
        super(adapterFactory);
        Intrinsics.m19859f(adapterFactory, "adapterFactory");
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.context = context;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p413q3.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo60a() {
        PreferencesAdapter preferencesAdapterMo21177a = getAdapterFactory().mo21177a(new AbstractC7007c.a("base", this.context));
        String strMo18782c = preferencesAdapterMo21177a.mo18782c(f18672g, null);
        if (strMo18782c == null) {
            return AdaptationResult.a.f19660a;
        }
        List list = (List) this.jsonSerializer.mo8707b(strMo18782c, c.f18677e);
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
            return AdaptationResult.a.f19660a;
        }
        preferencesAdapterMo21177a.mo18798s(f18672g, CollectionExtensions.m86b(arrayList), new b());
        return AdaptationResult.a.f19660a;
    }
}

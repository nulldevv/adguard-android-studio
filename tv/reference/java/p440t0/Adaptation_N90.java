package p440t0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p016B6.InterfaceC0107a;
import p070H6.PrimitiveRanges2;
import p070H6._Ranges;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.PrimitiveIterators;
import p386n6.Sets2;
import p393o3.InterfaceC6790a;
import p393o3.InterfaceC6792c;
import p413q3.Adaptation;
import p413q3.AdaptationResult;
import p413q3.InterfaceC6946g;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: t0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N90.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00142\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0013\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012¨\u0006\u0015"}, m19802d2 = {"Lt0/a;", "Lq3/a;", "Lq3/g;", "adapterFactory", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Lq3/g;Landroid/content/Context;)V", "Lq3/b;", "a", "()Lq3/b;", DateTokenConverter.CONVERTER_KEY, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lo3/a;", "e", "Lm6/g;", "()Lo3/a;", "fsAdapter", "f", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Adaptation_N90 extends Adaptation {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f20391g = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Adaptation_N90.class));

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 fsAdapter;

    /* JADX INFO: renamed from: t0.a$b */
    /* JADX INFO: compiled from: Adaptation_N90.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lo3/a;", "a", "()Lo3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<InterfaceC6790a> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC6946g f20394e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC6946g interfaceC6946g) {
            super(0);
            this.f20394e = interfaceC6946g;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC6790a invoke() {
            return this.f20394e.getFsAdapter();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N90(InterfaceC6946g adapterFactory, Context context) {
        super(adapterFactory);
        Intrinsics.m19859f(adapterFactory, "adapterFactory");
        Intrinsics.m19859f(context, "context");
        this.context = context;
        this.fsAdapter = LazyJVM.m21605a(new b(adapterFactory));
    }

    /* JADX INFO: renamed from: d */
    private final InterfaceC6790a m24265d() {
        return (InterfaceC6790a) this.fsAdapter.getValue();
    }

    @Override // p413q3.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo60a() throws JSONException {
        Collection collectionM22325m;
        boolean z9;
        InterfaceC6792c interfaceC6792cMo22546b = m24265d().mo18832q().mo22546b("files").mo22546b("userscripts");
        if (!m24265d().mo18833r(interfaceC6792cMo22546b)) {
            f20391g.info("Userscripts directory doesn't exist, skipping adaptation");
            return new AdaptationResult.c("Userscripts directory doesn't exist");
        }
        Set setM22034i = Sets2.m22034i("AdGuard Extra.meta", "Disable AMP.meta");
        List<InterfaceC6792c> listMo18808c = m24265d().mo18808c(interfaceC6792cMo22546b);
        ArrayList<InterfaceC6792c> arrayList = new ArrayList();
        for (Object obj : listMo18808c) {
            InterfaceC6792c interfaceC6792c = (InterfaceC6792c) obj;
            if (StringsJVM.m7141w(interfaceC6792c.mo22547c(), ".meta", false, 2, null) && !setM22034i.contains(interfaceC6792c.mo22547c())) {
                arrayList.add(obj);
            }
        }
        for (InterfaceC6792c interfaceC6792c2 : arrayList) {
            String strMo18824g = m24265d().mo18824g(interfaceC6792c2);
            if (strMo18824g != null) {
                JSONObject jSONObject = new JSONObject(strMo18824g);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("grant");
                if (jSONArrayOptJSONArray != null) {
                    PrimitiveRanges2 primitiveRanges2M2291o = _Ranges.m2291o(0, jSONArrayOptJSONArray.length());
                    ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(primitiveRanges2M2291o, 10));
                    Iterator<Integer> it = primitiveRanges2M2291o.iterator();
                    while (it.hasNext()) {
                        String strOptString = jSONArrayOptJSONArray.optString(((PrimitiveIterators) it).nextInt());
                        Intrinsics.m19858e(strOptString, "optString(...)");
                        arrayList2.add(Strings2.m7191c1(strOptString).toString());
                    }
                    collectionM22325m = new ArrayList();
                    for (Object obj2 : arrayList2) {
                        if (((String) obj2).length() > 0) {
                            collectionM22325m.add(obj2);
                        }
                    }
                } else {
                    collectionM22325m = Collections5.m22325m();
                }
                if ((collectionM22325m instanceof Collection) && collectionM22325m.isEmpty()) {
                    z9 = false;
                } else {
                    Iterator it2 = collectionM22325m.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            String str = (String) it2.next();
                            if (Intrinsics.m19854a(str, "GM_addElement") || Intrinsics.m19854a(str, "GM.addElement")) {
                                z9 = true;
                            }
                        } else {
                            z9 = false;
                        }
                    }
                }
                jSONObject.put("unsafe_csp_required", z9);
                InterfaceC6790a interfaceC6790aM24265d = m24265d();
                String string = jSONObject.toString();
                Intrinsics.m19858e(string, "toString(...)");
                interfaceC6790aM24265d.mo18827l(interfaceC6792c2, string);
            }
        }
        return AdaptationResult.a.f19660a;
    }
}

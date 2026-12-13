package p535y0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.PrimitiveIterators;
import p334f7.Sets2;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p419n4.Adaptation;
import p419n4.AdaptationResult;
import p419n4.InterfaceC9676g;
import p488t7.InterfaceC10177a;
import p552z7.PrimitiveRanges2;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: y0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N90.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00142\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0013\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012¨\u0006\u0015"}, m34209d2 = {"Ly0/a;", "Ln4/a;", "Ln4/g;", "adapterFactory", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Ln4/g;Landroid/content/Context;)V", "Ln4/b;", "a", "()Ln4/b;", DateTokenConverter.CONVERTER_KEY, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ll4/c;", "e", "Le7/g;", "()Ll4/c;", "fsAdapter", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Adaptation_N90 extends Adaptation {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f41963g = LoggerFactory.f756a.m1215b(Reflection.m34216b(Adaptation_N90.class));

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 fsAdapter;

    /* JADX INFO: renamed from: y0.a$b */
    /* JADX INFO: compiled from: Adaptation_N90.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ll4/c;", "a", "()Ll4/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<InterfaceC9494c> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC9676g f41966e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC9676g interfaceC9676g) {
            super(0);
            this.f41966e = interfaceC9676g;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC9494c invoke() {
            return this.f41966e.getFsAdapter();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N90(InterfaceC9676g adapterFactory, Context context) {
        super(adapterFactory);
        Intrinsics3.m34267g(adapterFactory, "adapterFactory");
        Intrinsics3.m34267g(context, "context");
        this.context = context;
        this.fsAdapter = LazyJVM.m27662b(new b(adapterFactory));
    }

    /* JADX INFO: renamed from: d */
    private final InterfaceC9494c m40276d() {
        return (InterfaceC9494c) this.fsAdapter.getValue();
    }

    @Override // p419n4.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo16a() throws JSONException {
        Collection collectionM28624m;
        boolean z9;
        InterfaceC9496e interfaceC9496eMo34367b = m40276d().getVirtualRootDir().mo34367b("files").mo34367b("userscripts");
        if (!m40276d().mo9418o(interfaceC9496eMo34367b)) {
            f41963g.info("Userscripts directory doesn't exist, skipping adaptation");
            return new AdaptationResult.c("Userscripts directory doesn't exist");
        }
        Set setM28326i = Sets2.m28326i("AdGuard Extra.meta", "Disable AMP.meta");
        List<InterfaceC9496e> listMo9421r = m40276d().mo9421r(interfaceC9496eMo34367b);
        ArrayList<InterfaceC9496e> arrayList = new ArrayList();
        for (Object obj : listMo9421r) {
            InterfaceC9496e interfaceC9496e = (InterfaceC9496e) obj;
            if (StringsJVM.m8995w(interfaceC9496e.mo34368c(), ".meta", false, 2, null) && !setM28326i.contains(interfaceC9496e.mo34368c())) {
                arrayList.add(obj);
            }
        }
        for (InterfaceC9496e interfaceC9496e2 : arrayList) {
            String strMo9419p = m40276d().mo9419p(interfaceC9496e2);
            if (strMo9419p != null) {
                JSONObject jSONObject = new JSONObject(strMo9419p);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("grant");
                if (jSONArrayOptJSONArray != null) {
                    PrimitiveRanges2 primitiveRanges2M40833q = _Ranges.m40833q(0, jSONArrayOptJSONArray.length());
                    ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(primitiveRanges2M40833q, 10));
                    Iterator<Integer> it = primitiveRanges2M40833q.iterator();
                    while (it.hasNext()) {
                        String strOptString = jSONArrayOptJSONArray.optString(((PrimitiveIterators) it).nextInt());
                        Intrinsics3.m34266f(strOptString, "optString(...)");
                        arrayList2.add(Strings2.m9045c1(strOptString).toString());
                    }
                    collectionM28624m = new ArrayList();
                    for (Object obj2 : arrayList2) {
                        if (((String) obj2).length() > 0) {
                            collectionM28624m.add(obj2);
                        }
                    }
                } else {
                    collectionM28624m = Collections4.m28624m();
                }
                if ((collectionM28624m instanceof Collection) && collectionM28624m.isEmpty()) {
                    z9 = false;
                } else {
                    Iterator it2 = collectionM28624m.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            String str = (String) it2.next();
                            if (Intrinsics3.m34262b(str, "GM_addElement") || Intrinsics3.m34262b(str, "GM.addElement")) {
                                z9 = true;
                            }
                        } else {
                            z9 = false;
                        }
                    }
                }
                jSONObject.put("unsafe_csp_required", z9);
                InterfaceC9494c interfaceC9494cM40276d = m40276d();
                String string = jSONObject.toString();
                Intrinsics3.m34266f(string, "toString(...)");
                interfaceC9494cM40276d.mo9413j(interfaceC9496e2, string);
            }
        }
        return AdaptationResult.a.f37562a;
    }
}

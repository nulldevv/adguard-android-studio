package p528x3;

import android.os.Bundle;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Serializable;
import java.util.Set;
import p094J3.EventRefPage;
import p323e7.Unit;
import p334f7._Collections;
import p488t7.InterfaceC10191o;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: x3.c, reason: use source file name */
/* JADX INFO: compiled from: BundleExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000b\u001aC\u0010\u0011\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012&\b\u0002\u0010\u0010\u001a \u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u00060\rj\u0002`\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0011\u0010\u0013\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010\u001e\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m34209d2 = {"Landroid/os/Bundle;", "", Action.KEY_ATTRIBUTE, "", "b", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Boolean;", "", "e", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Long;", "", "c", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Integer;", "Lkotlin/Function3;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Le7/E;", "onError", "g", "(Landroid/os/Bundle;Ljava/lang/String;Lt7/o;)Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "(Landroid/os/Bundle;)Ljava/lang/String;", "LJ3/k;", "f", "(Landroid/os/Bundle;)LJ3/k;", "page", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/os/Bundle;LJ3/k;)Landroid/os/Bundle;", "id", "h", "(Landroid/os/Bundle;I)Landroid/os/Bundle;", "a", "(Landroid/os/Bundle;)Ljava/lang/Integer;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class BundleExtensions {
    /* JADX INFO: renamed from: a */
    public static final Integer m39795a(Bundle bundle) {
        if (bundle != null) {
            return m39797c(bundle, "back_destination_id");
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final Boolean m39796b(Bundle bundle, String key) {
        Intrinsics3.m34267g(bundle, "<this>");
        Intrinsics3.m34267g(key, "key");
        if (bundle.containsKey(key)) {
            return Boolean.valueOf(bundle.getBoolean(key));
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final Integer m39797c(Bundle bundle, String key) {
        Intrinsics3.m34267g(bundle, "<this>");
        Intrinsics3.m34267g(key, "key");
        if (bundle.containsKey(key)) {
            return Integer.valueOf(bundle.getInt(key));
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final String m39798d(Bundle bundle) {
        Intrinsics3.m34267g(bundle, "<this>");
        Set<String> setKeySet = bundle.keySet();
        Intrinsics3.m34266f(setKeySet, "keySet(...)");
        return "{" + _Collections.m28223u0(setKeySet, " :: ", null, null, 0, null, null, 62, null) + "}";
    }

    /* JADX INFO: renamed from: e */
    public static final Long m39799e(Bundle bundle, String key) {
        Intrinsics3.m34267g(bundle, "<this>");
        Intrinsics3.m34267g(key, "key");
        if (bundle.containsKey(key)) {
            return Long.valueOf(bundle.getLong(key));
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final EventRefPage m39800f(Bundle bundle) {
        Intrinsics3.m34267g(bundle, "<this>");
        Serializable serializable = bundle.getSerializable("referrer_page");
        if (serializable instanceof EventRefPage) {
            return (EventRefPage) serializable;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final String m39801g(Bundle bundle, String key, InterfaceC10191o<? super String, ? super String, ? super RuntimeException, Unit> interfaceC10191o) {
        Intrinsics3.m34267g(bundle, "<this>");
        Intrinsics3.m34267g(key, "key");
        try {
            return bundle.getString(key);
        } catch (RuntimeException e10) {
            String strMo2019o = Reflection.m34216b(String.class).mo2019o();
            if (strMo2019o == null) {
                strMo2019o = "UnknownType";
            }
            if (interfaceC10191o != null) {
                interfaceC10191o.invoke(key, strMo2019o, e10);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final Bundle m39802h(Bundle bundle, int i10) {
        Intrinsics3.m34267g(bundle, "<this>");
        bundle.putInt("back_destination_id", i10);
        return bundle;
    }

    /* JADX INFO: renamed from: i */
    public static final Bundle m39803i(Bundle bundle, EventRefPage page) {
        Intrinsics3.m34267g(bundle, "<this>");
        Intrinsics3.m34267g(page, "page");
        if (page instanceof Serializable) {
            bundle.putSerializable("referrer_page", (Serializable) page);
        }
        return bundle;
    }
}

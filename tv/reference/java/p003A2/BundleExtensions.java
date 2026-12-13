package p003A2;

import android.os.Bundle;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Set;
import p016B6.InterfaceC0121o;
import p376m6.Unit;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: A2.c, reason: use source file name */
/* JADX INFO: compiled from: BundleExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000b\u001aC\u0010\u0011\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012&\b\u0002\u0010\u0010\u001a \u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u00060\rj\u0002`\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0011\u0010\u0013\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m19802d2 = {"Landroid/os/Bundle;", "", Action.KEY_ATTRIBUTE, "", "b", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Boolean;", "", "e", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Long;", "", "c", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Integer;", "Lkotlin/Function3;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Lm6/E;", "onError", "f", "(Landroid/os/Bundle;Ljava/lang/String;LB6/o;)Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "(Landroid/os/Bundle;)Ljava/lang/String;", "a", "(Landroid/os/Bundle;)Ljava/lang/Integer;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class BundleExtensions {
    /* JADX INFO: renamed from: a */
    public static final Integer m69a(Bundle bundle) {
        if (bundle != null) {
            return m71c(bundle, "back_destination_id");
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final Boolean m70b(Bundle bundle, String key) {
        Intrinsics.m19859f(bundle, "<this>");
        Intrinsics.m19859f(key, "key");
        if (bundle.containsKey(key)) {
            return Boolean.valueOf(bundle.getBoolean(key));
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final Integer m71c(Bundle bundle, String key) {
        Intrinsics.m19859f(bundle, "<this>");
        Intrinsics.m19859f(key, "key");
        if (bundle.containsKey(key)) {
            return Integer.valueOf(bundle.getInt(key));
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final String m72d(Bundle bundle) {
        Intrinsics.m19859f(bundle, "<this>");
        Set<String> setKeySet = bundle.keySet();
        Intrinsics.m19858e(setKeySet, "keySet(...)");
        return "{" + _Collections.m21932v0(setKeySet, " :: ", null, null, 0, null, null, 62, null) + "}";
    }

    /* JADX INFO: renamed from: e */
    public static final Long m73e(Bundle bundle, String key) {
        Intrinsics.m19859f(bundle, "<this>");
        Intrinsics.m19859f(key, "key");
        if (bundle.containsKey(key)) {
            return Long.valueOf(bundle.getLong(key));
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final String m74f(Bundle bundle, String key, InterfaceC0121o<? super String, ? super String, ? super RuntimeException, Unit> interfaceC0121o) {
        Intrinsics.m19859f(bundle, "<this>");
        Intrinsics.m19859f(key, "key");
        try {
            return bundle.getString(key);
        } catch (RuntimeException e9) {
            String strMo3863o = Reflection.m19809b(String.class).mo3863o();
            if (strMo3863o == null) {
                strMo3863o = "UnknownType";
            }
            if (interfaceC0121o != null) {
                interfaceC0121o.invoke(key, strMo3863o, e9);
            }
            return null;
        }
    }
}

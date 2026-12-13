package p044E3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.provider.Settings;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.security.SecureRandom;
import p139N8.StringsJVM;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E3.b, reason: use source file name */
/* JADX INFO: compiled from: ResolveApplicationIdImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0016\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0013B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ4\u0010\u000e\u001a\u00020\u00032\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019¨\u0006\u001c"}, m34209d2 = {"LE3/b;", "LE3/a;", "Lkotlin/Function0;", "", "readSystemId", "<init>", "(Lt7/a;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "(Landroid/content/Context;)V", "getFallbackId", "Lkotlin/Function1;", "Le7/E;", "setFallbackId", "a", "(Lt7/a;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "systemId", "c", "(Ljava/lang/String;)Ljava/lang/String;", "b", "()Ljava/lang/String;", "Lt7/a;", "", "Ljava/lang/Object;", "sync", "Ljava/lang/String;", "cached", DateTokenConverter.CONVERTER_KEY, "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class ResolveApplicationIdImpl implements ResolveApplicationId {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e */
    public static final char[] f1809e;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC10177a<String> readSystemId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public volatile String cached;

    /* JADX INFO: renamed from: E3.b$a */
    /* JADX INFO: compiled from: ResolveApplicationIdImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f1813e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.f1813e = context;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return ResolveApplicationIdImpl.INSTANCE.m2870b(this.f1813e);
        }
    }

    /* JADX INFO: renamed from: E3.b$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ResolveApplicationIdImpl.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0019\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"LE3/b$b;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "b", "(Landroid/content/Context;)Ljava/lang/String;", "", "ANDROID_ID_HEX_LENGTH", "I", "GENERATED_ID_PREFIX", "Ljava/lang/String;", "", "HEX_DIGITS", "[C", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        @SuppressLint({"HardwareIds"})
        /* JADX INFO: renamed from: b */
        public final String m2870b(Context context) {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        char[] charArray = "0123456789abcdef".toCharArray();
        Intrinsics3.m34266f(charArray, "toCharArray(...)");
        f1809e = charArray;
    }

    public ResolveApplicationIdImpl(InterfaceC10177a<String> readSystemId) {
        Intrinsics3.m34267g(readSystemId, "readSystemId");
        this.readSystemId = readSystemId;
        this.sync = new Object();
    }

    @Override // p044E3.ResolveApplicationId
    /* JADX INFO: renamed from: a */
    public String mo2866a(InterfaceC10177a<String> getFallbackId, Function1<? super String, Unit> setFallbackId) {
        String strM2868c;
        Intrinsics3.m34267g(getFallbackId, "getFallbackId");
        Intrinsics3.m34267g(setFallbackId, "setFallbackId");
        String str = this.cached;
        if (str != null) {
            return str;
        }
        synchronized (this.sync) {
            try {
                strM2868c = this.cached;
                if (strM2868c == null) {
                    strM2868c = m2868c(this.readSystemId.invoke());
                    if (strM2868c == null) {
                        String strInvoke = getFallbackId.invoke();
                        if (strInvoke == null) {
                            strInvoke = m2867b();
                            setFallbackId.invoke(strInvoke);
                        }
                        strM2868c = strInvoke;
                    }
                    this.cached = strM2868c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return strM2868c;
    }

    /* JADX INFO: renamed from: b */
    public final String m2867b() {
        SecureRandom secureRandom = new SecureRandom();
        StringBuilder sb = new StringBuilder(18);
        sb.append("mi");
        for (int i10 = 0; i10 < 16; i10++) {
            char[] cArr = f1809e;
            sb.append(cArr[secureRandom.nextInt(cArr.length)]);
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: c */
    public String m2868c(String systemId) {
        if (systemId != null && (!StringsJVM.m8997y(systemId))) {
            for (int i10 = 0; i10 < systemId.length(); i10++) {
                if (systemId.charAt(i10) != '0') {
                    return systemId;
                }
            }
        }
        return null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ResolveApplicationIdImpl(Context context) {
        this(new a(context));
        Intrinsics3.m34267g(context, "context");
    }
}

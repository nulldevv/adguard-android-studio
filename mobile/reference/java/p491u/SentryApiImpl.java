package p491u;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import io.sentry.Hint;
import io.sentry.IScope;
import io.sentry.ScopeCallback;
import io.sentry.Sentry;
import io.sentry.SentryEvent;
import io.sentry.SentryOptions;
import io.sentry.android.core.SentryAndroid;
import io.sentry.android.core.SentryAndroidOptions;
import java.util.Map;
import p323e7.Unit;
import p484t3.BeforeSendData;
import p484t3.SentryApi;
import p484t3.SentryStartOptionsConfig;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: u.f, reason: use source file name */
/* JADX INFO: compiled from: SentryApiImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\r\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0018\u001a\u00020\b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m34209d2 = {"Lu/f;", "Lt3/e;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "Lt3/f;", "Le7/E;", "configure", "Lkotlin/Function0;", "Lt3/a;", "beforeSendCallback", "b", "(Lkotlin/jvm/functions/Function1;Lt7/a;)V", "close", "()V", "", "isEnabled", "()Z", "", "", "tags", "extras", "a", "(Ljava/util/Map;Ljava/util/Map;)V", "Landroid/content/Context;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SentryApiImpl implements SentryApi {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public SentryApiImpl(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
    }

    /* JADX INFO: renamed from: f */
    public static final void m38252f(Map tags, Map extras, IScope scope) {
        Intrinsics3.m34267g(tags, "$tags");
        Intrinsics3.m34267g(extras, "$extras");
        Intrinsics3.m34267g(scope, "scope");
        for (Map.Entry entry : tags.entrySet()) {
            scope.mo30388b((String) entry.getKey(), (String) entry.getValue());
        }
        for (Map.Entry entry2 : extras.entrySet()) {
            scope.mo30387a((String) entry2.getKey(), (String) entry2.getValue());
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m38253g(Function1 configure, final InterfaceC10177a beforeSendCallback, SentryAndroidOptions options) {
        Intrinsics3.m34267g(configure, "$configure");
        Intrinsics3.m34267g(beforeSendCallback, "$beforeSendCallback");
        Intrinsics3.m34267g(options, "options");
        configure.invoke(new SentryStartOptionsConfigImpl(options));
        options.setBeforeSend(new SentryOptions.d() { // from class: u.e
            @Override // io.sentry.SentryOptions.d
            /* JADX INFO: renamed from: a */
            public final SentryEvent mo32303a(SentryEvent sentryEvent, Hint hint) {
                return SentryApiImpl.m38254h(beforeSendCallback, sentryEvent, hint);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public static final SentryEvent m38254h(InterfaceC10177a beforeSendCallback, SentryEvent event, Hint hint) {
        Intrinsics3.m34267g(beforeSendCallback, "$beforeSendCallback");
        Intrinsics3.m34267g(event, "event");
        Intrinsics3.m34267g(hint, "<anonymous parameter 1>");
        BeforeSendData beforeSendData = (BeforeSendData) beforeSendCallback.invoke();
        for (Map.Entry<String, String> entry : beforeSendData.m38052b().entrySet()) {
            event.m32697d0(entry.getKey(), entry.getValue());
        }
        for (Map.Entry<String, String> entry2 : beforeSendData.m38051a().entrySet()) {
            event.m32690W(entry2.getKey(), entry2.getValue());
        }
        return event;
    }

    @Override // p484t3.SentryApi
    /* JADX INFO: renamed from: a */
    public void mo38084a(final Map<String, String> tags, final Map<String, String> extras) {
        Intrinsics3.m34267g(tags, "tags");
        Intrinsics3.m34267g(extras, "extras");
        Sentry.m32338l(new ScopeCallback() { // from class: u.c
            @Override // io.sentry.ScopeCallback
            /* JADX INFO: renamed from: a */
            public final void mo30047a(IScope iScope) {
                SentryApiImpl.m38252f(tags, extras, iScope);
            }
        });
    }

    @Override // p484t3.SentryApi
    /* JADX INFO: renamed from: b */
    public void mo38085b(final Function1<? super SentryStartOptionsConfig, Unit> configure, final InterfaceC10177a<BeforeSendData> beforeSendCallback) {
        Intrinsics3.m34267g(configure, "configure");
        Intrinsics3.m34267g(beforeSendCallback, "beforeSendCallback");
        SentryAndroid.m31110g(this.context, new Sentry.a() { // from class: u.d
            @Override // io.sentry.Sentry.a
            /* JADX INFO: renamed from: a */
            public final void mo31101a(SentryOptions sentryOptions) {
                SentryApiImpl.m38253g(configure, beforeSendCallback, (SentryAndroidOptions) sentryOptions);
            }
        });
    }

    @Override // p484t3.SentryApi
    public void close() {
        Sentry.m32337k();
    }

    @Override // p484t3.SentryApi
    public boolean isEnabled() {
        return Sentry.m32348v();
    }
}

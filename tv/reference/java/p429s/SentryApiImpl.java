package p429s;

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
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p472w2.BeforeSendData;
import p472w2.SentryApi;
import p472w2.SentryStartOptionsConfig;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s.f, reason: use source file name */
/* JADX INFO: compiled from: SentryApiImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\r\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0018\u001a\u00020\b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m19802d2 = {"Ls/f;", "Lw2/e;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "Lw2/f;", "Lm6/E;", "configure", "Lkotlin/Function0;", "Lw2/a;", "beforeSendCallback", "b", "(Lkotlin/jvm/functions/Function1;LB6/a;)V", "close", "()V", "", "isEnabled", "()Z", "", "", "tags", "extras", "a", "(Ljava/util/Map;Ljava/util/Map;)V", "Landroid/content/Context;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SentryApiImpl implements SentryApi {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public SentryApiImpl(Context context) {
        Intrinsics.m19859f(context, "context");
        this.context = context;
    }

    /* JADX INFO: renamed from: f */
    public static final void m23841f(Map tags, Map extras, IScope scope) {
        Intrinsics.m19859f(tags, "$tags");
        Intrinsics.m19859f(extras, "$extras");
        Intrinsics.m19859f(scope, "scope");
        for (Map.Entry entry : tags.entrySet()) {
            scope.mo16208b((String) entry.getKey(), (String) entry.getValue());
        }
        for (Map.Entry entry2 : extras.entrySet()) {
            scope.mo16207a((String) entry2.getKey(), (String) entry2.getValue());
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m23842g(Function1 configure, final InterfaceC0107a beforeSendCallback, SentryAndroidOptions options) {
        Intrinsics.m19859f(configure, "$configure");
        Intrinsics.m19859f(beforeSendCallback, "$beforeSendCallback");
        Intrinsics.m19859f(options, "options");
        configure.invoke(new SentryStartOptionsConfigImpl(options));
        options.setBeforeSend(new SentryOptions.d() { // from class: s.e
            @Override // io.sentry.SentryOptions.d
            /* JADX INFO: renamed from: a */
            public final SentryEvent mo18123a(SentryEvent sentryEvent, Hint hint) {
                return SentryApiImpl.m23843h(beforeSendCallback, sentryEvent, hint);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public static final SentryEvent m23843h(InterfaceC0107a beforeSendCallback, SentryEvent event, Hint hint) {
        Intrinsics.m19859f(beforeSendCallback, "$beforeSendCallback");
        Intrinsics.m19859f(event, "event");
        Intrinsics.m19859f(hint, "<anonymous parameter 1>");
        BeforeSendData beforeSendData = (BeforeSendData) beforeSendCallback.invoke();
        for (Map.Entry<String, String> entry : beforeSendData.m25623b().entrySet()) {
            event.m18517d0(entry.getKey(), entry.getValue());
        }
        for (Map.Entry<String, String> entry2 : beforeSendData.m25622a().entrySet()) {
            event.m18510W(entry2.getKey(), entry2.getValue());
        }
        return event;
    }

    @Override // p472w2.SentryApi
    /* JADX INFO: renamed from: a */
    public void mo23844a(final Map<String, String> tags, final Map<String, String> extras) {
        Intrinsics.m19859f(tags, "tags");
        Intrinsics.m19859f(extras, "extras");
        Sentry.m18158l(new ScopeCallback() { // from class: s.c
            @Override // io.sentry.ScopeCallback
            /* JADX INFO: renamed from: a */
            public final void mo15867a(IScope iScope) {
                SentryApiImpl.m23841f(tags, extras, iScope);
            }
        });
    }

    @Override // p472w2.SentryApi
    /* JADX INFO: renamed from: b */
    public void mo23845b(final Function1<? super SentryStartOptionsConfig, Unit> configure, final InterfaceC0107a<BeforeSendData> beforeSendCallback) {
        Intrinsics.m19859f(configure, "configure");
        Intrinsics.m19859f(beforeSendCallback, "beforeSendCallback");
        SentryAndroid.m16931g(this.context, new Sentry.a() { // from class: s.d
            @Override // io.sentry.Sentry.a
            /* JADX INFO: renamed from: a */
            public final void mo16922a(SentryOptions sentryOptions) {
                SentryApiImpl.m23842g(configure, beforeSendCallback, (SentryAndroidOptions) sentryOptions);
            }
        });
    }

    @Override // p472w2.SentryApi
    public void close() {
        Sentry.m18157k();
    }

    @Override // p472w2.SentryApi
    public boolean isEnabled() {
        return Sentry.m18168v();
    }
}

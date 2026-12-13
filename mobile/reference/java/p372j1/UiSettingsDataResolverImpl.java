package p372j1;

import ch.qos.logback.core.joran.action.Action;
import com.adguard.android.model.Card;
import java.util.Iterator;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: j1.b, reason: use source file name */
/* JADX INFO: compiled from: UiSettingsDataResolverImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lj1/b;", "Lj1/a;", "<init>", "()V", "", Action.NAME_ATTRIBUTE, "Lcom/adguard/android/model/Card;", "a", "(Ljava/lang/String;)Lcom/adguard/android/model/Card;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UiSettingsDataResolverImpl implements UiSettingsDataResolver {

    /* JADX INFO: renamed from: j1.b$a */
    /* JADX INFO: compiled from: UiSettingsDataResolverImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m34209d2 = {"Lj1/b$a;", "", "<init>", "()V", "Lcom/adguard/android/model/Card;", "b", "Lcom/adguard/android/model/Card;", "a", "()Lcom/adguard/android/model/Card;", "UNDECODABLE_HIDDEN_HOME_CARD", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f35994a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Card UNDECODABLE_HIDDEN_HOME_CARD = Card.ShowHidden;

        /* JADX INFO: renamed from: a */
        public final Card m32955a() {
            return UNDECODABLE_HIDDEN_HOME_CARD;
        }
    }

    @Override // p372j1.UiSettingsDataResolver
    /* JADX INFO: renamed from: a */
    public Card mo32954a(String name) {
        Card next;
        Iterator<Card> it = Card.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics3.m34262b(next.name(), name));
        Card card = next;
        return card == null ? a.f35994a.m32955a() : card;
    }
}

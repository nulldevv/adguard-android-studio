package p080I;

import com.adguard.android.model.Card;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p042E1.HomeStoryCardsStorage;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: I.b, reason: use source file name */
/* JADX INFO: compiled from: HomeStoryCardsManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0011¨\u0006\u0013"}, m34209d2 = {"LI/b;", "LI/a;", "LE1/z;", "storage", "<init>", "(LE1/z;)V", "Lcom/adguard/android/model/Card;", "card", "Le7/E;", "a", "(Lcom/adguard/android/model/Card;)V", "LE1/z;", "", "b", "Ljava/lang/Object;", "lock", "", "()Ljava/util/List;", "shownCards", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HomeStoryCardsManagerImpl implements HomeStoryCardsManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HomeStoryCardsStorage storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Object lock;

    public HomeStoryCardsManagerImpl(HomeStoryCardsStorage storage) {
        Intrinsics3.m34267g(storage, "storage");
        this.storage = storage;
        this.lock = new Object();
    }

    @Override // p080I.HomeStoryCardsManager
    /* JADX INFO: renamed from: a */
    public void mo4505a(Card card) {
        Intrinsics3.m34267g(card, "card");
        synchronized (this.lock) {
            try {
                List<Card> listMo4506b = mo4506b();
                if (!listMo4506b.contains(card)) {
                    HomeStoryCardsStorage homeStoryCardsStorage = this.storage;
                    List listM28175I0 = _Collections.m28175I0(listMo4506b, card);
                    ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28175I0, 10));
                    Iterator it = listM28175I0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((Card) it.next()).getCode()));
                    }
                    homeStoryCardsStorage.mo2189b(arrayList);
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p080I.HomeStoryCardsManager
    /* JADX INFO: renamed from: b */
    public List<Card> mo4506b() {
        List<Card> listM28624m;
        synchronized (this.lock) {
            try {
                List<Integer> listMo2188a = this.storage.mo2188a();
                if (listMo2188a != null) {
                    listM28624m = new ArrayList<>();
                    Iterator<T> it = listMo2188a.iterator();
                    while (it.hasNext()) {
                        Card card = (Card) Countable.a.ofOrNull$default(Card.INSTANCE, ((Number) it.next()).intValue(), null, 2, null);
                        if (card != null) {
                            listM28624m.add(card);
                        }
                    }
                } else {
                    listM28624m = Collections4.m28624m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listM28624m;
    }
}

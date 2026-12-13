package p413q3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p353k3.DatabaseAdapter;
import p353k3.DatabaseInfo;
import p393o3.InterfaceC6790a;
import p423r3.AbstractC7007c;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: q3.g */
/* JADX INFO: compiled from: AdapterFactory.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"Lq3/g;", "", "Lr3/c;", "info", "Lr3/b;", "a", "(Lr3/c;)Lr3/b;", "Lk3/c;", "Lk3/a;", "c", "(Lk3/c;)Lk3/a;", "Lo3/a;", DateTokenConverter.CONVERTER_KEY, "()Lo3/a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface InterfaceC6946g {
    /* JADX INFO: renamed from: a */
    PreferencesAdapter mo21177a(AbstractC7007c info);

    /* JADX INFO: renamed from: c */
    DatabaseAdapter mo21178c(DatabaseInfo info);

    /* JADX INFO: renamed from: d */
    InterfaceC6790a mo21179d();
}

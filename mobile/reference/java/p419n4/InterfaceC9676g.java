package p419n4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p353h4.DatabaseAdapter;
import p353h4.DatabaseInfo;
import p397l4.InterfaceC9494c;
import p430o4.AbstractC9808c;
import p430o4.PreferencesAdapter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: n4.g */
/* JADX INFO: compiled from: AdapterFactory.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"Ln4/g;", "", "Lo4/c;", "info", "Lo4/b;", "e", "(Lo4/c;)Lo4/b;", "Lh4/c;", "Lh4/a;", "a", "(Lh4/c;)Lh4/a;", "Ll4/c;", DateTokenConverter.CONVERTER_KEY, "()Ll4/c;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface InterfaceC9676g {
    /* JADX INFO: renamed from: a */
    DatabaseAdapter mo9076a(DatabaseInfo info);

    /* JADX INFO: renamed from: d */
    InterfaceC9494c mo9079d();

    /* JADX INFO: renamed from: e */
    PreferencesAdapter mo9080e(AbstractC9808c info);
}

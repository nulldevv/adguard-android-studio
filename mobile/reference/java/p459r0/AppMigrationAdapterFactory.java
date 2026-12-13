package p459r0;

import ch.qos.logback.core.joran.action.Action;
import p330f3.FlmAdapters;
import p419n4.InterfaceC9676g;
import p430o4.PreferencesAdapter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: r0.a, reason: use source file name */
/* JADX INFO: compiled from: AppMigrationAdapterFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lr0/a;", "Ln4/g;", "", Action.NAME_ATTRIBUTE, "Lo4/b;", "b", "(Ljava/lang/String;)Lo4/b;", "Lr0/f;", "preset", "Lf3/d;", "c", "(Lr0/f;)Lf3/d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface AppMigrationAdapterFactory extends InterfaceC9676g {
    /* JADX INFO: renamed from: b */
    PreferencesAdapter mo9077b(String name);

    /* JADX INFO: renamed from: c */
    FlmAdapters mo9078c(FlmMigrationPreset preset);
}

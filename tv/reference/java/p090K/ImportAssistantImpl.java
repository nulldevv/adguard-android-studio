package p090K;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p009B.FilteringDataResolver;
import p108M.ImpExDataConverter;
import p238a3.JsonSerializer2;
import p281d1.UiSettingsDataResolver;
import p423r3.PreferencesInfoFactory;
import p441t1.StorageFactory;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: K.f, reason: use source file name */
/* JADX INFO: compiled from: ImportAssistantImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0010B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m19802d2 = {"LK/f;", "LK/e;", "Lr3/d;", "preferencesInfoFactory", "LM/b;", "converter", "Lt1/U;", "storageFactory", "LB/a;", "filteringDataResolver", "Ld1/a;", "uiSettingsDataResolver", "La3/c;", "jsonSerializer", "<init>", "(Lr3/d;LM/b;Lt1/U;LB/a;Ld1/a;La3/c;)V", "a", "Lr3/d;", "b", "LM/b;", "c", "Lt1/U;", DateTokenConverter.CONVERTER_KEY, "LB/a;", "e", "Ld1/a;", "f", "La3/c;", "g", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ImportAssistantImpl implements ImportAssistant {

    /* JADX INFO: renamed from: h */
    public static final Logger2 f2514h = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ImportAssistant.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesInfoFactory preferencesInfoFactory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ImpExDataConverter converter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final StorageFactory storageFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final FilteringDataResolver filteringDataResolver;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final UiSettingsDataResolver uiSettingsDataResolver;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    public ImportAssistantImpl(PreferencesInfoFactory preferencesInfoFactory, ImpExDataConverter converter, StorageFactory storageFactory, FilteringDataResolver filteringDataResolver, UiSettingsDataResolver uiSettingsDataResolver, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(preferencesInfoFactory, "preferencesInfoFactory");
        Intrinsics.m19859f(converter, "converter");
        Intrinsics.m19859f(storageFactory, "storageFactory");
        Intrinsics.m19859f(filteringDataResolver, "filteringDataResolver");
        Intrinsics.m19859f(uiSettingsDataResolver, "uiSettingsDataResolver");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.preferencesInfoFactory = preferencesInfoFactory;
        this.converter = converter;
        this.storageFactory = storageFactory;
        this.filteringDataResolver = filteringDataResolver;
        this.uiSettingsDataResolver = uiSettingsDataResolver;
        this.jsonSerializer = jsonSerializer;
    }
}

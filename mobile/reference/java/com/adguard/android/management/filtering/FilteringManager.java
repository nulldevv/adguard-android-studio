package com.adguard.android.management.filtering;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.model.filter.FilterGroup;
import com.adguard.android.storage.FilteringQuality;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p030D.FilterInfo;
import p030D.FilterRemovalResult;
import p030D.FilteringSettings;
import p030D.FilteringSettingsFromLink;
import p032D1.FilteringExclusion;
import p050F.FilteringPermissionsBundle;
import p124M3.UpdatableModule;
import p124M3.UpdateState;
import p210V.FilteringSettingsImpexParamsApplier;
import p210V.FilteringSettingsImpexParamsProvider;
import p323e7.Tuples;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Maps2;
import p407m3.Future;
import p438p1.FilterWithMeta;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.android.management.filtering.a, reason: use source file name */
/* JADX INFO: compiled from: FilteringManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\bv\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 g2\u00020\u00012\u00020\u00022\u00020\u0003:\u000bô\u0001gö\u0001ñ\u0001\u0094\u0002\u0095\u0002J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u000e\u0010\bJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u000f\u0010\bJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0010\u0010\bJ\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0016H&¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b \u0010\u001fJ\u001d\u0010#\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040!H&¢\u0006\u0004\b#\u0010$J%\u0010%\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140!2\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\nH&¢\u0006\u0004\b(\u0010\fJ\u0019\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010'\u001a\u00020\nH&¢\u0006\u0004\b*\u0010+J\u001b\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020-0,H&¢\u0006\u0004\b.\u0010/J!\u00101\u001a\u0004\u0018\u00010\u00142\u0006\u00100\u001a\u00020)2\u0006\u0010\u001a\u001a\u00020\u0016H&¢\u0006\u0004\b1\u00102J)\u00105\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u00042\u0006\u00104\u001a\u00020\nH&¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u0002072\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0006H&¢\u0006\u0004\b:\u0010;J#\u0010?\u001a\u0006\u0012\u0002\b\u00030>2\u0006\u0010<\u001a\u00020\u00042\u0006\u0010=\u001a\u00020\u0016H&¢\u0006\u0004\b?\u0010@J)\u0010B\u001a\u0006\u0012\u0002\b\u00030>2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00040!2\u0006\u0010=\u001a\u00020\u0016H&¢\u0006\u0004\bB\u0010CJ\u0013\u0010D\u001a\u0006\u0012\u0002\b\u00030>H&¢\u0006\u0004\bD\u0010EJ\u001b\u0010F\u001a\u0006\u0012\u0002\b\u00030>2\u0006\u0010<\u001a\u00020\u0004H&¢\u0006\u0004\bF\u0010GJ#\u0010I\u001a\u0006\u0012\u0002\b\u00030>2\u0006\u0010<\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u0016H&¢\u0006\u0004\bI\u0010@J)\u0010J\u001a\u0006\u0012\u0002\b\u00030>2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00040!2\u0006\u0010H\u001a\u00020\u0016H&¢\u0006\u0004\bJ\u0010CJ\u001b\u0010K\u001a\u0006\u0012\u0002\b\u00030>2\u0006\u0010<\u001a\u00020\u0004H&¢\u0006\u0004\bK\u0010GJ\u0013\u0010L\u001a\u0006\u0012\u0002\b\u00030>H&¢\u0006\u0004\bL\u0010EJ\u000f\u0010M\u001a\u00020\u0006H&¢\u0006\u0004\bM\u0010;J\u000f\u0010N\u001a\u00020\u0006H&¢\u0006\u0004\bN\u0010;J\u000f\u0010O\u001a\u00020\u0006H&¢\u0006\u0004\bO\u0010;J\u000f\u0010P\u001a\u00020\u0006H&¢\u0006\u0004\bP\u0010;J\u000f\u0010Q\u001a\u00020\u0006H&¢\u0006\u0004\bQ\u0010;J\u0019\u0010T\u001a\u0004\u0018\u00010S2\u0006\u0010R\u001a\u00020\nH&¢\u0006\u0004\bT\u0010UJ\u0019\u0010V\u001a\u0004\u0018\u00010S2\u0006\u0010R\u001a\u00020\nH&¢\u0006\u0004\bV\u0010UJ\u0019\u0010X\u001a\u0004\u0018\u00010\u00142\u0006\u0010W\u001a\u00020\u0004H&¢\u0006\u0004\bX\u0010YJ\u0019\u0010Z\u001a\u0004\u0018\u00010\u00042\u0006\u0010W\u001a\u00020\u0004H&¢\u0006\u0004\bZ\u0010[J\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00140!2\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\\\u0010]J#\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040^2\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\u0016H&¢\u0006\u0004\ba\u0010bJ\u0015\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00040!H&¢\u0006\u0004\bc\u0010dJ\u0017\u0010g\u001a\u00020f2\u0006\u0010e\u001a\u00020\u0016H&¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020f2\u0006\u0010e\u001a\u00020\u0016H&¢\u0006\u0004\bi\u0010hJ\u001d\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00140j2\u0006\u0010e\u001a\u00020\u0016H&¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\u0006H&¢\u0006\u0004\bm\u0010;J\u0017\u0010p\u001a\u00020\u00062\u0006\u0010o\u001a\u00020nH&¢\u0006\u0004\bp\u0010qJ\u0017\u0010s\u001a\u00020\u00062\u0006\u0010o\u001a\u00020rH&¢\u0006\u0004\bs\u0010tJ\u0017\u0010v\u001a\u00020\u00062\u0006\u0010u\u001a\u00020\nH&¢\u0006\u0004\bv\u0010\fJ\u0017\u0010w\u001a\u00020\u00062\u0006\u0010u\u001a\u00020\nH&¢\u0006\u0004\bw\u0010\fJ\u0017\u0010x\u001a\u00020\u00062\u0006\u0010u\u001a\u00020\nH&¢\u0006\u0004\bx\u0010\fJ\u0017\u0010y\u001a\u00020\u00062\u0006\u0010u\u001a\u00020\nH&¢\u0006\u0004\by\u0010\fJ\u000f\u0010z\u001a\u00020\u0016H&¢\u0006\u0004\bz\u0010bJ\u000f\u0010{\u001a\u00020\u0006H&¢\u0006\u0004\b{\u0010;J\u000f\u0010|\u001a\u00020\u0006H&¢\u0006\u0004\b|\u0010;J\u000f\u0010}\u001a\u00020\u0016H&¢\u0006\u0004\b}\u0010bJ\u000f\u0010~\u001a\u00020\u0016H&¢\u0006\u0004\b~\u0010bJ/\u0010\u0081\u0001\u001a\u00020\u00062\f\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\n0!2\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\n0!H&¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001R \u0010\u0086\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\b\u0083\u0001\u0010b\"\u0006\b\u0084\u0001\u0010\u0085\u0001R \u0010\u0089\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\b\u0087\u0001\u0010b\"\u0006\b\u0088\u0001\u0010\u0085\u0001R \u0010\u008c\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\b\u008a\u0001\u0010b\"\u0006\b\u008b\u0001\u0010\u0085\u0001R\"\u0010\u0092\u0001\u001a\u00030\u008d\u00018&@&X¦\u000e¢\u0006\u0010\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R \u0010\u0095\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\b\u0093\u0001\u0010b\"\u0006\b\u0094\u0001\u0010\u0085\u0001R \u0010\u0098\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\b\u0096\u0001\u0010b\"\u0006\b\u0097\u0001\u0010\u0085\u0001R\"\u0010\u009e\u0001\u001a\u00030\u0099\u00018&@&X¦\u000e¢\u0006\u0010\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R \u0010¡\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\b\u009f\u0001\u0010b\"\u0006\b \u0001\u0010\u0085\u0001R\u0017\u0010¤\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\b\u001a\u0006\b¢\u0001\u0010£\u0001R \u0010§\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\b¥\u0001\u0010b\"\u0006\b¦\u0001\u0010\u0085\u0001R\u0017\u0010©\u0001\u001a\u00020\u00048&X¦\u0004¢\u0006\b\u001a\u0006\b¨\u0001\u0010£\u0001R \u0010¬\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bª\u0001\u0010b\"\u0006\b«\u0001\u0010\u0085\u0001R\u0017\u0010¯\u0001\u001a\u00020\n8&X¦\u0004¢\u0006\b\u001a\u0006\b\u00ad\u0001\u0010®\u0001R \u0010²\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\b°\u0001\u0010b\"\u0006\b±\u0001\u0010\u0085\u0001R \u0010µ\u0001\u001a\u00020\n8&@&X¦\u000e¢\u0006\u000f\u001a\u0006\b³\u0001\u0010®\u0001\"\u0005\b´\u0001\u0010\fR \u0010¸\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\b¶\u0001\u0010b\"\u0006\b·\u0001\u0010\u0085\u0001R \u0010»\u0001\u001a\u00020\n8&@&X¦\u000e¢\u0006\u000f\u001a\u0006\b¹\u0001\u0010®\u0001\"\u0005\bº\u0001\u0010\fR \u0010¾\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\b¼\u0001\u0010b\"\u0006\b½\u0001\u0010\u0085\u0001R \u0010Á\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\b¿\u0001\u0010b\"\u0006\bÀ\u0001\u0010\u0085\u0001R \u0010Ä\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bÂ\u0001\u0010b\"\u0006\bÃ\u0001\u0010\u0085\u0001R \u0010Ç\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bÅ\u0001\u0010b\"\u0006\bÆ\u0001\u0010\u0085\u0001R \u0010Ê\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bÈ\u0001\u0010b\"\u0006\bÉ\u0001\u0010\u0085\u0001R \u0010Í\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bË\u0001\u0010b\"\u0006\bÌ\u0001\u0010\u0085\u0001R \u0010Ð\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bÎ\u0001\u0010b\"\u0006\bÏ\u0001\u0010\u0085\u0001R \u0010Ó\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bÑ\u0001\u0010b\"\u0006\bÒ\u0001\u0010\u0085\u0001R!\u0010×\u0001\u001a\u00020\u00048&@&X¦\u000e¢\u0006\u0010\u001a\u0006\bÔ\u0001\u0010£\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R \u0010Û\u0001\u001a\u00020\u00118&@&X¦\u000e¢\u0006\u000f\u001a\u0006\bØ\u0001\u0010Ù\u0001\"\u0005\bÚ\u0001\u0010\u0013R \u0010Þ\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bÜ\u0001\u0010b\"\u0006\bÝ\u0001\u0010\u0085\u0001R!\u0010á\u0001\u001a\u00020\u00048&@&X¦\u000e¢\u0006\u0010\u001a\u0006\bß\u0001\u0010£\u0001\"\u0006\bà\u0001\u0010Ö\u0001R!\u0010ä\u0001\u001a\u00020\u00048&@&X¦\u000e¢\u0006\u0010\u001a\u0006\bâ\u0001\u0010£\u0001\"\u0006\bã\u0001\u0010Ö\u0001R \u0010ç\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bå\u0001\u0010b\"\u0006\bæ\u0001\u0010\u0085\u0001R \u0010ê\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bè\u0001\u0010b\"\u0006\bé\u0001\u0010\u0085\u0001R \u0010í\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bë\u0001\u0010b\"\u0006\bì\u0001\u0010\u0085\u0001R \u0010ð\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bî\u0001\u0010b\"\u0006\bï\u0001\u0010\u0085\u0001R \u0010ó\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bñ\u0001\u0010b\"\u0006\bò\u0001\u0010\u0085\u0001R\u001c\u0010õ\u0001\u001a\b\u0012\u0004\u0012\u00020\n0!8&X¦\u0004¢\u0006\u0007\u001a\u0005\bô\u0001\u0010dR\u001c\u0010÷\u0001\u001a\b\u0012\u0004\u0012\u00020\n0!8&X¦\u0004¢\u0006\u0007\u001a\u0005\bö\u0001\u0010dR \u0010ú\u0001\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bø\u0001\u0010b\"\u0006\bù\u0001\u0010\u0085\u0001R \u0010ý\u0001\u001a\u00020\n8&@&X¦\u000e¢\u0006\u000f\u001a\u0006\bû\u0001\u0010®\u0001\"\u0005\bü\u0001\u0010\fR \u0010\u0080\u0002\u001a\u00020\n8&@&X¦\u000e¢\u0006\u000f\u001a\u0006\bþ\u0001\u0010®\u0001\"\u0005\bÿ\u0001\u0010\fR'\u0010\u0085\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040j8&@&X¦\u000e¢\u0006\u0010\u001a\u0006\b\u0081\u0002\u0010\u0082\u0002\"\u0006\b\u0083\u0002\u0010\u0084\u0002R \u0010\u0088\u0002\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\b\u0086\u0002\u0010b\"\u0006\b\u0087\u0002\u0010\u0085\u0001R\u001c\u0010\u008a\u0002\u001a\b\u0012\u0004\u0012\u00020\n0!8&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0002\u0010dR\u001c\u0010\u008c\u0002\u001a\b\u0012\u0004\u0012\u00020\n0!8&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0002\u0010dR \u0010\u008f\u0002\u001a\u00020\u00168&@&X¦\u000e¢\u0006\u000f\u001a\u0005\b\u008d\u0002\u0010b\"\u0006\b\u008e\u0002\u0010\u0085\u0001R\u0018\u0010\u0093\u0002\u001a\u00030\u0090\u00028&X¦\u0004¢\u0006\b\u001a\u0006\b\u0091\u0002\u0010\u0092\u0002¨\u0006\u0096\u0002"}, m34209d2 = {"Lcom/adguard/android/management/filtering/a;", "LM3/b;", "LV/e;", "LV/d;", "", "value", "Le7/E;", "b7", "(Ljava/lang/Integer;)V", "c5", "", "x5", "(Ljava/lang/String;)V", "b4", "Qa", "qa", "i8", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "Da", "(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V", "Lp1/d;", "filterWithMeta", "", "enabled", "Y9", "(Lp1/d;Z)V", "trusted", "A6", "Lcom/adguard/android/model/filter/FilterGroup;", "group", "Q4", "(Lcom/adguard/android/model/filter/FilterGroup;)V", "ja", "", "filterIds", "L9", "(Ljava/util/List;)V", "k4", "(Ljava/util/List;Z)V", "url", "o3", "LD/a;", "g7", "(Ljava/lang/String;)LD/a;", "", "LF/a;", "C1", "()Ljava/util/Map;", "filterInfo", "r5", "(LD/a;Z)Lp1/d;", "position", "filterBody", "c4", "(Lp1/d;ILjava/lang/String;)Lp1/d;", "LD/c;", "qb", "(Lp1/d;)LD/c;", "V3", "()V", "uid", "blockAds", "Lm3/s;", "t6", "(IZ)Lm3/s;", "uids", "p5", "(Ljava/util/List;Z)Lm3/s;", "s9", "()Lm3/s;", "Q6", "(I)Lm3/s;", "filterTraffic", "O5", "w7", "d7", "X4", "rb", "u9", "pb", "R9", "f5", "packageName", "LD1/g;", "Sa", "(Ljava/lang/String;)LD1/g;", "L8", "id", "L3", "(I)Lp1/d;", "t0", "(I)Ljava/lang/Integer;", "X5", "(Lcom/adguard/android/model/filter/FilterGroup;)Ljava/util/List;", "Le7/n;", "I8", "(Lcom/adguard/android/model/filter/FilterGroup;)Le7/n;", "f8", "()Z", "G6", "()Ljava/util/List;", "fullFunctionalityAvailable", "Lcom/adguard/android/management/filtering/a$c;", "b", "(Z)Lcom/adguard/android/management/filtering/a$c;", "a9", "", "va", "(Z)Ljava/util/Set;", "B5", "LD/g;", "filteringSettings", "j6", "(LD/g;)V", "LD/h;", "Fa", "(LD/h;)V", "rule", "h0", "g3", "j1", "E1", "D0", "q5", "O8", "m", "C0", "rules", "disabledRules", "b1", "(Ljava/util/List;Ljava/util/List;)V", "p0", "c6", "(Z)V", "adBlockingEnabled", "u", "H7", "annoyancesBlockingEnabled", "j3", "i5", "browsingSecurityEnabled", "", "Z2", "()J", "setBrowsingSecurityRecommendedUpdateTime", "(J)V", "browsingSecurityRecommendedUpdateTime", "T0", "e9", "languageSpecificAdBlockingEnabled", "I2", "ub", "stealthModeEnabled", "Lcom/adguard/android/management/filtering/StealthModeLevel;", "J5", "()Lcom/adguard/android/management/filtering/StealthModeLevel;", "m6", "(Lcom/adguard/android/management/filtering/StealthModeLevel;)V", "stealthModeLevel", "O0", "E6", "selfDestructingFirstPartyCookie", "X0", "()I", "firstPartyCookieValue", "C", "A4", "selfDestructingThirdPartyCookie", "H", "thirdPartyCookieValue", "V2", "ba", "hideUserAgent", "t3", "()Ljava/lang/String;", "customUserAgent", "h", "w9", "hideIpAddress", "t2", "setCustomIpAddress", "customIpAddress", "A3", "j7", "hideRefererFromThirdParties", "k0", "a3", "customReferer", "y1", "B7", "blockLocation", "m2", "W5", "blockPushApi", "A", "Q3", "blockWebRtc", "i0", "s5", "disableThirdPartyRequestsAuthorization", "G3", "l6", "disableCacheForThirdPartyRequests", "B2", "N8", "removeXClientDataHeader", "g1", "c9", "protectFromDpi", "b0", "sa", "clientHelloSplitFragmentEnabled", "p1", "setClientHelloSplitFragmentSize", "(I)V", "clientHelloSplitFragmentSize", "m1", "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "setClientHelloSplitStrategy", "clientHelloSplitStrategy", "S0", "Q5", "httpSplitFragmentEnabled", "Q0", "setHttpSplitFragmentSize", "httpSplitFragmentSize", "n1", "setSplitDelayMs", "splitDelayMs", "x0", "h6", "httpSpaceJuggling", "H2", "f9", "increaseFirstPacketSize", "H1", "l9", "sendDoNotTrackSignals", "o", "r4", "hideSearchQuery", DateTokenConverter.CONVERTER_KEY, "j2", "userFiltersEnabled", "a", "allUserRules", "c", "disabledUserRules", "j", "G5", "allowListEnabled", "D8", "v9", "allowListRules", "x3", "R1", "disabledAllowListRules", "p7", "()Ljava/util/Set;", "setAnnoyanceFilterIdsWithConsentReceived", "(Ljava/util/Set;)V", "annoyanceFilterIdsWithConsentReceived", "getUsefulAdsEnabled", "F5", "usefulAdsEnabled", "bb", "filterTrafficDefaultExclusions", "g9", "blockAdsDefaultExclusions", "k1", "P8", "writeHar", "Lcom/adguard/android/storage/FilteringQuality;", "G0", "()Lcom/adguard/android/storage/FilteringQuality;", "filteringQuality", "e", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface FilteringManager extends UpdatableModule, FilteringSettingsImpexParamsProvider, FilteringSettingsImpexParamsApplier {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f15542a;

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$a */
    /* JADX INFO: compiled from: FilteringManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/management/filtering/a$a;", "", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f15541a = new a();
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilteringManager.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\tR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\tR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0010\u0010\tR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u0006\u0010\tR\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0007\u001a\u0004\b\r\u0010\t¨\u0006\u0018"}, m34209d2 = {"Lcom/adguard/android/management/filtering/a$b;", "", "<init>", "()V", "", "Lcom/adguard/android/model/filter/FilterGroup;", "b", "Ljava/util/List;", "a", "()Ljava/util/List;", "AD_BLOCKING_FILTERS_GROUPS", "c", "BLOCK_ANNOYANCES_FILTERS_GROUPS", DateTokenConverter.CONVERTER_KEY, "g", "TRACKING_PROTECTION_FILTERS_GROUPS", "e", "f", "PREMIUM_FILTERS_GROUPS", "", "DEFAULT_SOCIAL_FILTERS_IDS", "BASE_PROTECTION_FILTERS_IDS", "h", "DEFAULT_ANNOYANCES_FILTERS_IDS", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f15542a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final List<FilterGroup> AD_BLOCKING_FILTERS_GROUPS;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final List<FilterGroup> BLOCK_ANNOYANCES_FILTERS_GROUPS;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final List<FilterGroup> TRACKING_PROTECTION_FILTERS_GROUPS;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final List<FilterGroup> PREMIUM_FILTERS_GROUPS;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public static final List<Integer> DEFAULT_SOCIAL_FILTERS_IDS;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public static final List<Integer> BASE_PROTECTION_FILTERS_IDS;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public static final List<Integer> DEFAULT_ANNOYANCES_FILTERS_IDS;

        static {
            FilterGroup filterGroup = FilterGroup.Ads;
            FilterGroup filterGroup2 = FilterGroup.Language;
            FilterGroup filterGroup3 = FilterGroup.Other;
            FilterGroup filterGroup4 = FilterGroup.Custom;
            AD_BLOCKING_FILTERS_GROUPS = Collections4.m28627p(filterGroup, filterGroup2, filterGroup3, filterGroup4);
            BLOCK_ANNOYANCES_FILTERS_GROUPS = Collections4.m28627p(FilterGroup.Annoyances, FilterGroup.Social);
            FilterGroup filterGroup5 = FilterGroup.Privacy;
            TRACKING_PROTECTION_FILTERS_GROUPS = CollectionsJVM.m28616e(filterGroup5);
            PREMIUM_FILTERS_GROUPS = Collections4.m28627p(filterGroup4, filterGroup5);
            DEFAULT_SOCIAL_FILTERS_IDS = CollectionsJVM.m28616e(4);
            BASE_PROTECTION_FILTERS_IDS = Collections4.m28627p(2, 11);
            DEFAULT_ANNOYANCES_FILTERS_IDS = Collections4.m28627p(18, 19, 20, 21, 22);
        }

        /* JADX INFO: renamed from: a */
        public final List<FilterGroup> m16594a() {
            return AD_BLOCKING_FILTERS_GROUPS;
        }

        /* JADX INFO: renamed from: b */
        public final List<Integer> m16595b() {
            return BASE_PROTECTION_FILTERS_IDS;
        }

        /* JADX INFO: renamed from: c */
        public final List<FilterGroup> m16596c() {
            return BLOCK_ANNOYANCES_FILTERS_GROUPS;
        }

        /* JADX INFO: renamed from: d */
        public final List<Integer> m16597d() {
            return DEFAULT_ANNOYANCES_FILTERS_IDS;
        }

        /* JADX INFO: renamed from: e */
        public final List<Integer> m16598e() {
            return DEFAULT_SOCIAL_FILTERS_IDS;
        }

        /* JADX INFO: renamed from: f */
        public final List<FilterGroup> m16599f() {
            return PREMIUM_FILTERS_GROUPS;
        }

        /* JADX INFO: renamed from: g */
        public final List<FilterGroup> m16600g() {
            return TRACKING_PROTECTION_FILTERS_GROUPS;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$c, reason: from toString */
    /* JADX INFO: compiled from: FilteringManager.kt */
    @Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0007\u0016\u001a\u0018\u001e \u001d(B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001d\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b\u001e\u0010#R.\u0010*\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\r0$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010&\u001a\u0004\b\u0016\u0010'\"\u0004\b(\u0010)¨\u0006+"}, m34209d2 = {"Lcom/adguard/android/management/filtering/a$c;", "", "Lcom/adguard/android/storage/FilteringQuality;", "filteringQuality", "", "browsingSecurityEnabled", "writeHar", "Lcom/adguard/android/management/filtering/a$c$f;", "stealthModeParams", "Lcom/adguard/android/management/filtering/a$d;", "rulesSnapshot", "<init>", "(Lcom/adguard/android/storage/FilteringQuality;ZZLcom/adguard/android/management/filtering/a$c$f;Lcom/adguard/android/management/filtering/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adguard/android/storage/FilteringQuality;", "c", "()Lcom/adguard/android/storage/FilteringQuality;", "b", "Z", "()Z", "f", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/management/filtering/a$c$f;", "e", "()Lcom/adguard/android/management/filtering/a$c$f;", "Lcom/adguard/android/management/filtering/a$d;", "()Lcom/adguard/android/management/filtering/a$d;", "", "Lp1/d;", "Ljava/util/Map;", "()Ljava/util/Map;", "g", "(Ljava/util/Map;)V", "availableRules", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ParamsForProtection {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final FilteringQuality filteringQuality;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean browsingSecurityEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean writeHar;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final StealthModeParams stealthModeParams;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final RulesSnapshot rulesSnapshot;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public Map<FilterWithMeta, String> availableRules;

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$c$a, reason: from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0010\u0010\t¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/management/filtering/a$c$a;", "", "", "hideIpAddress", "", "customIpAddress", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class CustomIPAddressParams {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean hideIpAddress;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final String customIpAddress;

            public CustomIPAddressParams(boolean z9, String customIpAddress) {
                Intrinsics3.m34267g(customIpAddress, "customIpAddress");
                this.hideIpAddress = z9;
                this.customIpAddress = customIpAddress;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getCustomIpAddress() {
                return this.customIpAddress;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getHideIpAddress() {
                return this.hideIpAddress;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CustomIPAddressParams)) {
                    return false;
                }
                CustomIPAddressParams customIPAddressParams = (CustomIPAddressParams) other;
                return this.hideIpAddress == customIPAddressParams.hideIpAddress && Intrinsics3.m34262b(this.customIpAddress, customIPAddressParams.customIpAddress);
            }

            public int hashCode() {
                return (Boolean.hashCode(this.hideIpAddress) * 31) + this.customIpAddress.hashCode();
            }

            public String toString() {
                return "CustomIPAddressParams(hideIpAddress=" + this.hideIpAddress + ", customIpAddress=" + this.customIpAddress + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$c$b, reason: from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0010\u0010\t¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/management/filtering/a$c$b;", "", "", "hideRefererFromThirdParties", "", "customReferer", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class CustomRefererParams {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean hideRefererFromThirdParties;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final String customReferer;

            public CustomRefererParams(boolean z9, String customReferer) {
                Intrinsics3.m34267g(customReferer, "customReferer");
                this.hideRefererFromThirdParties = z9;
                this.customReferer = customReferer;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getCustomReferer() {
                return this.customReferer;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getHideRefererFromThirdParties() {
                return this.hideRefererFromThirdParties;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CustomRefererParams)) {
                    return false;
                }
                CustomRefererParams customRefererParams = (CustomRefererParams) other;
                return this.hideRefererFromThirdParties == customRefererParams.hideRefererFromThirdParties && Intrinsics3.m34262b(this.customReferer, customRefererParams.customReferer);
            }

            public int hashCode() {
                return (Boolean.hashCode(this.hideRefererFromThirdParties) * 31) + this.customReferer.hashCode();
            }

            public String toString() {
                return "CustomRefererParams(hideRefererFromThirdParties=" + this.hideRefererFromThirdParties + ", customReferer=" + this.customReferer + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$c$c, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0010\u0010\t¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/management/filtering/a$c$c;", "", "", "hideUserAgent", "", "customUserAgent", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class CustomUserAgentParams {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean hideUserAgent;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final String customUserAgent;

            public CustomUserAgentParams(boolean z9, String customUserAgent) {
                Intrinsics3.m34267g(customUserAgent, "customUserAgent");
                this.hideUserAgent = z9;
                this.customUserAgent = customUserAgent;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getCustomUserAgent() {
                return this.customUserAgent;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getHideUserAgent() {
                return this.hideUserAgent;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CustomUserAgentParams)) {
                    return false;
                }
                CustomUserAgentParams customUserAgentParams = (CustomUserAgentParams) other;
                return this.hideUserAgent == customUserAgentParams.hideUserAgent && Intrinsics3.m34262b(this.customUserAgent, customUserAgentParams.customUserAgent);
            }

            public int hashCode() {
                return (Boolean.hashCode(this.hideUserAgent) * 31) + this.customUserAgent.hashCode();
            }

            public String toString() {
                return "CustomUserAgentParams(hideUserAgent=" + this.hideUserAgent + ", customUserAgent=" + this.customUserAgent + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$c$d, reason: from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0010\u0010\f¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/management/filtering/a$c$d;", "", "", "selfDestructingFirstPartyCookie", "", "firstPartyCookieValue", "<init>", "(ZI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class FirstPartyCookieParams {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean selfDestructingFirstPartyCookie;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final int firstPartyCookieValue;

            public FirstPartyCookieParams(boolean z9, int i10) {
                this.selfDestructingFirstPartyCookie = z9;
                this.firstPartyCookieValue = i10;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getFirstPartyCookieValue() {
                return this.firstPartyCookieValue;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getSelfDestructingFirstPartyCookie() {
                return this.selfDestructingFirstPartyCookie;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FirstPartyCookieParams)) {
                    return false;
                }
                FirstPartyCookieParams firstPartyCookieParams = (FirstPartyCookieParams) other;
                return this.selfDestructingFirstPartyCookie == firstPartyCookieParams.selfDestructingFirstPartyCookie && this.firstPartyCookieValue == firstPartyCookieParams.firstPartyCookieValue;
            }

            public int hashCode() {
                return (Boolean.hashCode(this.selfDestructingFirstPartyCookie) * 31) + Integer.hashCode(this.firstPartyCookieValue);
            }

            public String toString() {
                return "FirstPartyCookieParams(selfDestructingFirstPartyCookie=" + this.selfDestructingFirstPartyCookie + ", firstPartyCookieValue=" + this.firstPartyCookieValue + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$c$e, reason: from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001e\u0010\u0011R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018¨\u0006 "}, m34209d2 = {"Lcom/adguard/android/management/filtering/a$c$e;", "", "", "protectFromDpi", "", "clientHelloSplitFragmentSize", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "clientHelloSplitStrategy", "httpSplitFragmentSize", "httpSpaceJuggling", "increaseFirstPacketSize", "<init>", "(ZILcom/adguard/android/management/filtering/ClientHelloSplitStrategy;IZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "f", "()Z", "b", "I", "c", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", DateTokenConverter.CONVERTER_KEY, "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class ProtectAgainstDPIParams {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean protectFromDpi;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final int clientHelloSplitFragmentSize;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            public final ClientHelloSplitStrategy clientHelloSplitStrategy;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            public final int httpSplitFragmentSize;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            public final boolean httpSpaceJuggling;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            public final boolean increaseFirstPacketSize;

            public ProtectAgainstDPIParams(boolean z9, int i10, ClientHelloSplitStrategy clientHelloSplitStrategy, int i11, boolean z10, boolean z11) {
                Intrinsics3.m34267g(clientHelloSplitStrategy, "clientHelloSplitStrategy");
                this.protectFromDpi = z9;
                this.clientHelloSplitFragmentSize = i10;
                this.clientHelloSplitStrategy = clientHelloSplitStrategy;
                this.httpSplitFragmentSize = i11;
                this.httpSpaceJuggling = z10;
                this.increaseFirstPacketSize = z11;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getClientHelloSplitFragmentSize() {
                return this.clientHelloSplitFragmentSize;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final ClientHelloSplitStrategy getClientHelloSplitStrategy() {
                return this.clientHelloSplitStrategy;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final boolean getHttpSpaceJuggling() {
                return this.httpSpaceJuggling;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final int getHttpSplitFragmentSize() {
                return this.httpSplitFragmentSize;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final boolean getIncreaseFirstPacketSize() {
                return this.increaseFirstPacketSize;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProtectAgainstDPIParams)) {
                    return false;
                }
                ProtectAgainstDPIParams protectAgainstDPIParams = (ProtectAgainstDPIParams) other;
                return this.protectFromDpi == protectAgainstDPIParams.protectFromDpi && this.clientHelloSplitFragmentSize == protectAgainstDPIParams.clientHelloSplitFragmentSize && this.clientHelloSplitStrategy == protectAgainstDPIParams.clientHelloSplitStrategy && this.httpSplitFragmentSize == protectAgainstDPIParams.httpSplitFragmentSize && this.httpSpaceJuggling == protectAgainstDPIParams.httpSpaceJuggling && this.increaseFirstPacketSize == protectAgainstDPIParams.increaseFirstPacketSize;
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final boolean getProtectFromDpi() {
                return this.protectFromDpi;
            }

            public int hashCode() {
                return (((((((((Boolean.hashCode(this.protectFromDpi) * 31) + Integer.hashCode(this.clientHelloSplitFragmentSize)) * 31) + this.clientHelloSplitStrategy.hashCode()) * 31) + Integer.hashCode(this.httpSplitFragmentSize)) * 31) + Boolean.hashCode(this.httpSpaceJuggling)) * 31) + Boolean.hashCode(this.increaseFirstPacketSize);
            }

            public String toString() {
                return "ProtectAgainstDPIParams(protectFromDpi=" + this.protectFromDpi + ", clientHelloSplitFragmentSize=" + this.clientHelloSplitFragmentSize + ", clientHelloSplitStrategy=" + this.clientHelloSplitStrategy + ", httpSplitFragmentSize=" + this.httpSplitFragmentSize + ", httpSpaceJuggling=" + this.httpSpaceJuggling + ", increaseFirstPacketSize=" + this.increaseFirstPacketSize + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$c$f, reason: from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\f\u0012\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b-\u00105\u001a\u0004\b#\u00106R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b7\u00105\u001a\u0004\b'\u00106R\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b8\u00105\u001a\u0004\b+\u00106R\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b%\u00105\u001a\u0004\b8\u00106R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b9\u00105\u001a\u0004\b7\u00106R\u0017\u0010\u0012\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b;\u00106R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b:\u0010=R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010\u001fR\u0017\u0010\u0017\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b@\u00105\u001a\u0004\b>\u00106R\u0017\u0010\u0018\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b)\u00105\u001a\u0004\b9\u00106¨\u0006A"}, m34209d2 = {"Lcom/adguard/android/management/filtering/a$c$f;", "", "Lcom/adguard/android/management/filtering/a$c$d;", "firstPartyCookieParams", "Lcom/adguard/android/management/filtering/a$c$g;", "thirdPartyCookieParams", "Lcom/adguard/android/management/filtering/a$c$c;", "customUserAgentParams", "Lcom/adguard/android/management/filtering/a$c$a;", "customIPAddressParams", "Lcom/adguard/android/management/filtering/a$c$b;", "customRefererParams", "", "blockLocation", "blockPushApi", "blockWebRtc", "disableThirdPartyRequestsAuthorization", "disableCacheForThirdPartyRequests", "removeXClientDataHeader", "Lcom/adguard/android/management/filtering/a$c$e;", "protectFromDpiParams", "", "splitDelayMs", "sendDoNotTrackSignals", "hideSearchQuery", "<init>", "(Lcom/adguard/android/management/filtering/a$c$d;Lcom/adguard/android/management/filtering/a$c$g;Lcom/adguard/android/management/filtering/a$c$c;Lcom/adguard/android/management/filtering/a$c$a;Lcom/adguard/android/management/filtering/a$c$b;ZZZZZZLcom/adguard/android/management/filtering/a$c$e;IZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adguard/android/management/filtering/a$c$d;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/management/filtering/a$c$d;", "b", "Lcom/adguard/android/management/filtering/a$c$g;", "o", "()Lcom/adguard/android/management/filtering/a$c$g;", "c", "Lcom/adguard/android/management/filtering/a$c$c;", "f", "()Lcom/adguard/android/management/filtering/a$c$c;", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/management/filtering/a$c$a;", "()Lcom/adguard/android/management/filtering/a$c$a;", "e", "Lcom/adguard/android/management/filtering/a$c$b;", "()Lcom/adguard/android/management/filtering/a$c$b;", "Z", "()Z", "g", "h", "j", "k", "l", "Lcom/adguard/android/management/filtering/a$c$e;", "()Lcom/adguard/android/management/filtering/a$c$e;", "m", "I", "n", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class StealthModeParams {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final FirstPartyCookieParams firstPartyCookieParams;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final ThirdPartyCookieParams thirdPartyCookieParams;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            public final CustomUserAgentParams customUserAgentParams;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            public final CustomIPAddressParams customIPAddressParams;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            public final CustomRefererParams customRefererParams;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            public final boolean blockLocation;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            public final boolean blockPushApi;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
            public final boolean blockWebRtc;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
            public final boolean disableThirdPartyRequestsAuthorization;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
            public final boolean disableCacheForThirdPartyRequests;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
            public final boolean removeXClientDataHeader;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
            public final ProtectAgainstDPIParams protectFromDpiParams;

            /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
            public final int splitDelayMs;

            /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
            public final boolean sendDoNotTrackSignals;

            /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
            public final boolean hideSearchQuery;

            public StealthModeParams(FirstPartyCookieParams firstPartyCookieParams, ThirdPartyCookieParams thirdPartyCookieParams, CustomUserAgentParams customUserAgentParams, CustomIPAddressParams customIPAddressParams, CustomRefererParams customRefererParams, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, ProtectAgainstDPIParams protectFromDpiParams, int i10, boolean z15, boolean z16) {
                Intrinsics3.m34267g(firstPartyCookieParams, "firstPartyCookieParams");
                Intrinsics3.m34267g(thirdPartyCookieParams, "thirdPartyCookieParams");
                Intrinsics3.m34267g(customUserAgentParams, "customUserAgentParams");
                Intrinsics3.m34267g(customIPAddressParams, "customIPAddressParams");
                Intrinsics3.m34267g(customRefererParams, "customRefererParams");
                Intrinsics3.m34267g(protectFromDpiParams, "protectFromDpiParams");
                this.firstPartyCookieParams = firstPartyCookieParams;
                this.thirdPartyCookieParams = thirdPartyCookieParams;
                this.customUserAgentParams = customUserAgentParams;
                this.customIPAddressParams = customIPAddressParams;
                this.customRefererParams = customRefererParams;
                this.blockLocation = z9;
                this.blockPushApi = z10;
                this.blockWebRtc = z11;
                this.disableThirdPartyRequestsAuthorization = z12;
                this.disableCacheForThirdPartyRequests = z13;
                this.removeXClientDataHeader = z14;
                this.protectFromDpiParams = protectFromDpiParams;
                this.splitDelayMs = i10;
                this.sendDoNotTrackSignals = z15;
                this.hideSearchQuery = z16;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getBlockLocation() {
                return this.blockLocation;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getBlockPushApi() {
                return this.blockPushApi;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final boolean getBlockWebRtc() {
                return this.blockWebRtc;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final CustomIPAddressParams getCustomIPAddressParams() {
                return this.customIPAddressParams;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final CustomRefererParams getCustomRefererParams() {
                return this.customRefererParams;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof StealthModeParams)) {
                    return false;
                }
                StealthModeParams stealthModeParams = (StealthModeParams) other;
                return Intrinsics3.m34262b(this.firstPartyCookieParams, stealthModeParams.firstPartyCookieParams) && Intrinsics3.m34262b(this.thirdPartyCookieParams, stealthModeParams.thirdPartyCookieParams) && Intrinsics3.m34262b(this.customUserAgentParams, stealthModeParams.customUserAgentParams) && Intrinsics3.m34262b(this.customIPAddressParams, stealthModeParams.customIPAddressParams) && Intrinsics3.m34262b(this.customRefererParams, stealthModeParams.customRefererParams) && this.blockLocation == stealthModeParams.blockLocation && this.blockPushApi == stealthModeParams.blockPushApi && this.blockWebRtc == stealthModeParams.blockWebRtc && this.disableThirdPartyRequestsAuthorization == stealthModeParams.disableThirdPartyRequestsAuthorization && this.disableCacheForThirdPartyRequests == stealthModeParams.disableCacheForThirdPartyRequests && this.removeXClientDataHeader == stealthModeParams.removeXClientDataHeader && Intrinsics3.m34262b(this.protectFromDpiParams, stealthModeParams.protectFromDpiParams) && this.splitDelayMs == stealthModeParams.splitDelayMs && this.sendDoNotTrackSignals == stealthModeParams.sendDoNotTrackSignals && this.hideSearchQuery == stealthModeParams.hideSearchQuery;
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final CustomUserAgentParams getCustomUserAgentParams() {
                return this.customUserAgentParams;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final boolean getDisableCacheForThirdPartyRequests() {
                return this.disableCacheForThirdPartyRequests;
            }

            /* JADX INFO: renamed from: h, reason: from getter */
            public final boolean getDisableThirdPartyRequestsAuthorization() {
                return this.disableThirdPartyRequestsAuthorization;
            }

            public int hashCode() {
                return (((((((((((((((((((((((((((this.firstPartyCookieParams.hashCode() * 31) + this.thirdPartyCookieParams.hashCode()) * 31) + this.customUserAgentParams.hashCode()) * 31) + this.customIPAddressParams.hashCode()) * 31) + this.customRefererParams.hashCode()) * 31) + Boolean.hashCode(this.blockLocation)) * 31) + Boolean.hashCode(this.blockPushApi)) * 31) + Boolean.hashCode(this.blockWebRtc)) * 31) + Boolean.hashCode(this.disableThirdPartyRequestsAuthorization)) * 31) + Boolean.hashCode(this.disableCacheForThirdPartyRequests)) * 31) + Boolean.hashCode(this.removeXClientDataHeader)) * 31) + this.protectFromDpiParams.hashCode()) * 31) + Integer.hashCode(this.splitDelayMs)) * 31) + Boolean.hashCode(this.sendDoNotTrackSignals)) * 31) + Boolean.hashCode(this.hideSearchQuery);
            }

            /* JADX INFO: renamed from: i, reason: from getter */
            public final FirstPartyCookieParams getFirstPartyCookieParams() {
                return this.firstPartyCookieParams;
            }

            /* JADX INFO: renamed from: j, reason: from getter */
            public final boolean getHideSearchQuery() {
                return this.hideSearchQuery;
            }

            /* JADX INFO: renamed from: k, reason: from getter */
            public final ProtectAgainstDPIParams getProtectFromDpiParams() {
                return this.protectFromDpiParams;
            }

            /* JADX INFO: renamed from: l, reason: from getter */
            public final boolean getRemoveXClientDataHeader() {
                return this.removeXClientDataHeader;
            }

            /* JADX INFO: renamed from: m, reason: from getter */
            public final boolean getSendDoNotTrackSignals() {
                return this.sendDoNotTrackSignals;
            }

            /* JADX INFO: renamed from: n, reason: from getter */
            public final int getSplitDelayMs() {
                return this.splitDelayMs;
            }

            /* JADX INFO: renamed from: o, reason: from getter */
            public final ThirdPartyCookieParams getThirdPartyCookieParams() {
                return this.thirdPartyCookieParams;
            }

            public String toString() {
                return "StealthModeParams(firstPartyCookieParams=" + this.firstPartyCookieParams + ", thirdPartyCookieParams=" + this.thirdPartyCookieParams + ", customUserAgentParams=" + this.customUserAgentParams + ", customIPAddressParams=" + this.customIPAddressParams + ", customRefererParams=" + this.customRefererParams + ", blockLocation=" + this.blockLocation + ", blockPushApi=" + this.blockPushApi + ", blockWebRtc=" + this.blockWebRtc + ", disableThirdPartyRequestsAuthorization=" + this.disableThirdPartyRequestsAuthorization + ", disableCacheForThirdPartyRequests=" + this.disableCacheForThirdPartyRequests + ", removeXClientDataHeader=" + this.removeXClientDataHeader + ", protectFromDpiParams=" + this.protectFromDpiParams + ", splitDelayMs=" + this.splitDelayMs + ", sendDoNotTrackSignals=" + this.sendDoNotTrackSignals + ", hideSearchQuery=" + this.hideSearchQuery + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$c$g, reason: from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\f¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/management/filtering/a$c$g;", "", "", "selfDestructingThirdPartyCookie", "", "thirdPartyCookieValue", "<init>", "(ZI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class ThirdPartyCookieParams {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean selfDestructingThirdPartyCookie;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final int thirdPartyCookieValue;

            public ThirdPartyCookieParams(boolean z9, int i10) {
                this.selfDestructingThirdPartyCookie = z9;
                this.thirdPartyCookieValue = i10;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getSelfDestructingThirdPartyCookie() {
                return this.selfDestructingThirdPartyCookie;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getThirdPartyCookieValue() {
                return this.thirdPartyCookieValue;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ThirdPartyCookieParams)) {
                    return false;
                }
                ThirdPartyCookieParams thirdPartyCookieParams = (ThirdPartyCookieParams) other;
                return this.selfDestructingThirdPartyCookie == thirdPartyCookieParams.selfDestructingThirdPartyCookie && this.thirdPartyCookieValue == thirdPartyCookieParams.thirdPartyCookieValue;
            }

            public int hashCode() {
                return (Boolean.hashCode(this.selfDestructingThirdPartyCookie) * 31) + Integer.hashCode(this.thirdPartyCookieValue);
            }

            public String toString() {
                return "ThirdPartyCookieParams(selfDestructingThirdPartyCookie=" + this.selfDestructingThirdPartyCookie + ", thirdPartyCookieValue=" + this.thirdPartyCookieValue + ")";
            }
        }

        public ParamsForProtection(FilteringQuality filteringQuality, boolean z9, boolean z10, StealthModeParams stealthModeParams, RulesSnapshot rulesSnapshot) {
            Intrinsics3.m34267g(filteringQuality, "filteringQuality");
            Intrinsics3.m34267g(rulesSnapshot, "rulesSnapshot");
            this.filteringQuality = filteringQuality;
            this.browsingSecurityEnabled = z9;
            this.writeHar = z10;
            this.stealthModeParams = stealthModeParams;
            this.rulesSnapshot = rulesSnapshot;
            this.availableRules = Maps2.m28278h();
        }

        /* JADX INFO: renamed from: a */
        public final Map<FilterWithMeta, String> m16601a() {
            return this.availableRules;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getBrowsingSecurityEnabled() {
            return this.browsingSecurityEnabled;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final FilteringQuality getFilteringQuality() {
            return this.filteringQuality;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final RulesSnapshot getRulesSnapshot() {
            return this.rulesSnapshot;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final StealthModeParams getStealthModeParams() {
            return this.stealthModeParams;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParamsForProtection)) {
                return false;
            }
            ParamsForProtection paramsForProtection = (ParamsForProtection) other;
            return this.filteringQuality == paramsForProtection.filteringQuality && this.browsingSecurityEnabled == paramsForProtection.browsingSecurityEnabled && this.writeHar == paramsForProtection.writeHar && Intrinsics3.m34262b(this.stealthModeParams, paramsForProtection.stealthModeParams) && Intrinsics3.m34262b(this.rulesSnapshot, paramsForProtection.rulesSnapshot);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getWriteHar() {
            return this.writeHar;
        }

        /* JADX INFO: renamed from: g */
        public final void m16607g(Map<FilterWithMeta, String> map) {
            Intrinsics3.m34267g(map, "<set-?>");
            this.availableRules = map;
        }

        public int hashCode() {
            int iHashCode = ((((this.filteringQuality.hashCode() * 31) + Boolean.hashCode(this.browsingSecurityEnabled)) * 31) + Boolean.hashCode(this.writeHar)) * 31;
            StealthModeParams stealthModeParams = this.stealthModeParams;
            return ((iHashCode + (stealthModeParams == null ? 0 : stealthModeParams.hashCode())) * 31) + this.rulesSnapshot.hashCode();
        }

        public String toString() {
            return "ParamsForProtection(filteringQuality=" + this.filteringQuality + ", browsingSecurityEnabled=" + this.browsingSecurityEnabled + ", writeHar=" + this.writeHar + ", stealthModeParams=" + this.stealthModeParams + ", rulesSnapshot=" + this.rulesSnapshot + ")";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$d, reason: from toString */
    /* JADX INFO: compiled from: FilteringManager.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001bR\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u000e¨\u0006#"}, m34209d2 = {"Lcom/adguard/android/management/filtering/a$d;", "", "", "Lp1/d;", "filters", "", "userFiltersEnabled", "", "userRules", "allowListEnabled", "allowListRules", "<init>", "(Ljava/util/Set;ZLjava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Set;", "()Ljava/util/Set;", "b", "Z", "getUserFiltersEnabled", "()Z", "c", "Ljava/lang/String;", "getUserRules", DateTokenConverter.CONVERTER_KEY, "getAllowListEnabled", "e", "getAllowListRules", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class RulesSnapshot {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Set<FilterWithMeta> filters;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean userFiltersEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String userRules;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean allowListEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String allowListRules;

        /* JADX WARN: Multi-variable type inference failed */
        public RulesSnapshot(Set<? extends FilterWithMeta> filters, boolean z9, String userRules, boolean z10, String allowListRules) {
            Intrinsics3.m34267g(filters, "filters");
            Intrinsics3.m34267g(userRules, "userRules");
            Intrinsics3.m34267g(allowListRules, "allowListRules");
            this.filters = filters;
            this.userFiltersEnabled = z9;
            this.userRules = userRules;
            this.allowListEnabled = z10;
            this.allowListRules = allowListRules;
        }

        /* JADX INFO: renamed from: a */
        public final Set<FilterWithMeta> m16639a() {
            return this.filters;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RulesSnapshot)) {
                return false;
            }
            RulesSnapshot rulesSnapshot = (RulesSnapshot) other;
            return Intrinsics3.m34262b(this.filters, rulesSnapshot.filters) && this.userFiltersEnabled == rulesSnapshot.userFiltersEnabled && Intrinsics3.m34262b(this.userRules, rulesSnapshot.userRules) && this.allowListEnabled == rulesSnapshot.allowListEnabled && Intrinsics3.m34262b(this.allowListRules, rulesSnapshot.allowListRules);
        }

        public int hashCode() {
            return (((((((this.filters.hashCode() * 31) + Boolean.hashCode(this.userFiltersEnabled)) * 31) + this.userRules.hashCode()) * 31) + Boolean.hashCode(this.allowListEnabled)) * 31) + this.allowListRules.hashCode();
        }

        public String toString() {
            return "RulesSnapshot(filters=" + this.filters + ", userFiltersEnabled=" + this.userFiltersEnabled + ", userRules=" + this.userRules + ", allowListEnabled=" + this.allowListEnabled + ", allowListRules=" + this.allowListRules + ")";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$e */
    /* JADX INFO: compiled from: FilteringManager.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m34209d2 = {"Lcom/adguard/android/management/filtering/a$e;", "", "a", "b", "c", "Lcom/adguard/android/management/filtering/a$e$a;", "Lcom/adguard/android/management/filtering/a$e$b;", "Lcom/adguard/android/management/filtering/a$e$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface e {

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$e$a */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/management/filtering/a$e$a;", "Lcom/adguard/android/management/filtering/a$e;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class a implements e {

            /* JADX INFO: renamed from: a */
            public static final a f15592a = new a();

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -1994337237;
            }

            public String toString() {
                return "Failure";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$e$b, reason: from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/android/management/filtering/a$e$b;", "Lcom/adguard/android/management/filtering/a$e;", "", "millis", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Success implements e {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final long millis;

            public Success(long j10) {
                this.millis = j10;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final long getMillis() {
                return this.millis;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && this.millis == ((Success) other).millis;
            }

            public int hashCode() {
                return Long.hashCode(this.millis);
            }

            public String toString() {
                return "Success(millis=" + this.millis + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$e$c, reason: from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/android/management/filtering/a$e$c;", "Lcom/adguard/android/management/filtering/a$e;", "", "millis", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class UpToDate implements e {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final long millis;

            public UpToDate(long j10) {
                this.millis = j10;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final long getMillis() {
                return this.millis;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UpToDate) && this.millis == ((UpToDate) other).millis;
            }

            public int hashCode() {
                return Long.hashCode(this.millis);
            }

            public String toString() {
                return "UpToDate(millis=" + this.millis + ")";
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$f */
    /* JADX INFO: compiled from: FilteringManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/management/filtering/a$f;", "", "a", "b", "Lcom/adguard/android/management/filtering/a$f$a;", "Lcom/adguard/android/management/filtering/a$f$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface f {

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$f$a, reason: from toString */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/management/filtering/a$f$a;", "LM3/d$a;", "Lcom/adguard/android/management/filtering/a$f;", "Lcom/adguard/android/management/filtering/a$e;", "safebrowsingDBUpdate", "<init>", "(Lcom/adguard/android/management/filtering/a$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adguard/android/management/filtering/a$e;", "()Lcom/adguard/android/management/filtering/a$e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Finished implements UpdateState.a, f {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final e safebrowsingDBUpdate;

            public Finished(e safebrowsingDBUpdate) {
                Intrinsics3.m34267g(safebrowsingDBUpdate, "safebrowsingDBUpdate");
                this.safebrowsingDBUpdate = safebrowsingDBUpdate;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final e getSafebrowsingDBUpdate() {
                return this.safebrowsingDBUpdate;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Finished) && Intrinsics3.m34262b(this.safebrowsingDBUpdate, ((Finished) other).safebrowsingDBUpdate);
            }

            public int hashCode() {
                return this.safebrowsingDBUpdate.hashCode();
            }

            public String toString() {
                return "Finished(safebrowsingDBUpdate=" + this.safebrowsingDBUpdate + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.a$f$b */
        /* JADX INFO: compiled from: FilteringManager.kt */
        @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/management/filtering/a$f$b;", "", "Lcom/adguard/android/management/filtering/a$f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class b implements UpdateState, f {

            /* JADX INFO: renamed from: a */
            public static final b f15596a = new b();

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 210000864;
            }

            public String toString() {
                return "InProgress";
            }
        }
    }

    /* JADX INFO: renamed from: A */
    boolean mo16460A();

    /* JADX INFO: renamed from: A3 */
    boolean mo16461A3();

    /* JADX INFO: renamed from: A4 */
    void mo16462A4(boolean z9);

    /* JADX INFO: renamed from: A6 */
    void mo16463A6(FilterWithMeta filterWithMeta, boolean trusted);

    /* JADX INFO: renamed from: B2 */
    boolean mo16464B2();

    /* JADX INFO: renamed from: B5 */
    void mo16465B5();

    /* JADX INFO: renamed from: B7 */
    void mo16466B7(boolean z9);

    /* JADX INFO: renamed from: C */
    boolean mo16467C();

    /* JADX INFO: renamed from: C0 */
    boolean mo16468C0();

    /* JADX INFO: renamed from: C1 */
    Map<Integer, FilteringPermissionsBundle> mo16469C1();

    /* JADX INFO: renamed from: D0 */
    boolean mo16470D0();

    /* JADX INFO: renamed from: D8 */
    String mo16471D8();

    /* JADX INFO: renamed from: Da */
    void mo16472Da(ClientHelloSplitStrategy value);

    /* JADX INFO: renamed from: E1 */
    void mo16473E1(String rule);

    /* JADX INFO: renamed from: E6 */
    void mo16474E6(boolean z9);

    /* JADX INFO: renamed from: F5 */
    void mo16475F5(boolean z9);

    /* JADX INFO: renamed from: Fa */
    void mo16476Fa(FilteringSettingsFromLink filteringSettings);

    /* JADX INFO: renamed from: G0 */
    FilteringQuality mo16477G0();

    /* JADX INFO: renamed from: G3 */
    boolean mo16478G3();

    /* JADX INFO: renamed from: G5 */
    void mo16479G5(boolean z9);

    /* JADX INFO: renamed from: G6 */
    List<Integer> mo16480G6();

    /* JADX INFO: renamed from: H */
    int mo16481H();

    /* JADX INFO: renamed from: H1 */
    boolean mo16482H1();

    /* JADX INFO: renamed from: H2 */
    boolean mo16483H2();

    /* JADX INFO: renamed from: H7 */
    void mo16484H7(boolean z9);

    /* JADX INFO: renamed from: I2 */
    boolean mo16485I2();

    /* JADX INFO: renamed from: I8 */
    Tuples<Integer, Integer> mo16486I8(FilterGroup group);

    /* JADX INFO: renamed from: J5 */
    StealthModeLevel mo16487J5();

    /* JADX INFO: renamed from: L3 */
    FilterWithMeta mo16488L3(int id);

    /* JADX INFO: renamed from: L8 */
    FilteringExclusion mo16489L8(String packageName);

    /* JADX INFO: renamed from: L9 */
    void mo16490L9(List<Integer> filterIds);

    /* JADX INFO: renamed from: N8 */
    void mo16491N8(boolean z9);

    /* JADX INFO: renamed from: O0 */
    boolean mo16492O0();

    /* JADX INFO: renamed from: O5 */
    Future<?> mo16493O5(int uid, boolean filterTraffic);

    /* JADX INFO: renamed from: O8 */
    void mo16494O8();

    /* JADX INFO: renamed from: P8 */
    void mo16495P8(boolean z9);

    /* JADX INFO: renamed from: Q0 */
    int mo16496Q0();

    /* JADX INFO: renamed from: Q3 */
    void mo16497Q3(boolean z9);

    /* JADX INFO: renamed from: Q4 */
    void mo16498Q4(FilterGroup group);

    /* JADX INFO: renamed from: Q5 */
    void mo16499Q5(boolean z9);

    /* JADX INFO: renamed from: Q6 */
    Future<?> mo16500Q6(int uid);

    /* JADX INFO: renamed from: Qa */
    void mo16501Qa(Integer value);

    /* JADX INFO: renamed from: R1 */
    void mo16502R1(String str);

    /* JADX INFO: renamed from: R9 */
    void mo16503R9();

    /* JADX INFO: renamed from: S0 */
    boolean mo16504S0();

    /* JADX INFO: renamed from: Sa */
    FilteringExclusion mo16505Sa(String packageName);

    /* JADX INFO: renamed from: T0 */
    boolean mo16506T0();

    /* JADX INFO: renamed from: V2 */
    boolean mo16507V2();

    /* JADX INFO: renamed from: V3 */
    void mo16508V3();

    /* JADX INFO: renamed from: W5 */
    void mo16509W5(boolean z9);

    /* JADX INFO: renamed from: X0 */
    int mo16510X0();

    /* JADX INFO: renamed from: X4 */
    Future<?> mo16511X4();

    /* JADX INFO: renamed from: X5 */
    List<FilterWithMeta> mo16512X5(FilterGroup group);

    /* JADX INFO: renamed from: Y9 */
    void mo16513Y9(FilterWithMeta filterWithMeta, boolean enabled);

    /* JADX INFO: renamed from: Z2 */
    long mo16514Z2();

    /* JADX INFO: renamed from: a */
    List<String> mo16515a();

    /* JADX INFO: renamed from: a3 */
    void mo16516a3(String str);

    /* JADX INFO: renamed from: a9 */
    ParamsForProtection mo16517a9(boolean fullFunctionalityAvailable);

    /* JADX INFO: renamed from: b */
    ParamsForProtection mo16518b(boolean fullFunctionalityAvailable);

    /* JADX INFO: renamed from: b0 */
    boolean mo16519b0();

    /* JADX INFO: renamed from: b1 */
    void mo16520b1(List<String> rules, List<String> disabledRules);

    /* JADX INFO: renamed from: b4 */
    void mo16521b4(String value);

    /* JADX INFO: renamed from: b7 */
    void mo16522b7(Integer value);

    /* JADX INFO: renamed from: ba */
    void mo16523ba(boolean z9);

    /* JADX INFO: renamed from: bb */
    List<String> mo16524bb();

    /* JADX INFO: renamed from: c */
    List<String> mo16525c();

    /* JADX INFO: renamed from: c4 */
    FilterWithMeta mo16526c4(FilterWithMeta filterWithMeta, int position, String filterBody);

    /* JADX INFO: renamed from: c5 */
    void mo16527c5(Integer value);

    /* JADX INFO: renamed from: c6 */
    void mo16528c6(boolean z9);

    /* JADX INFO: renamed from: c9 */
    void mo16529c9(boolean z9);

    /* JADX INFO: renamed from: d */
    boolean mo16530d();

    /* JADX INFO: renamed from: d7 */
    Future<?> mo16531d7(int uid);

    /* JADX INFO: renamed from: e9 */
    void mo16532e9(boolean z9);

    /* JADX INFO: renamed from: f5 */
    void mo16533f5();

    /* JADX INFO: renamed from: f8 */
    boolean mo16534f8();

    /* JADX INFO: renamed from: f9 */
    void mo16535f9(boolean z9);

    /* JADX INFO: renamed from: g1 */
    boolean mo16536g1();

    /* JADX INFO: renamed from: g3 */
    void mo16537g3(String rule);

    /* JADX INFO: renamed from: g7 */
    FilterInfo mo16538g7(String url);

    /* JADX INFO: renamed from: g9 */
    List<String> mo16539g9();

    /* JADX INFO: renamed from: h */
    boolean mo16540h();

    /* JADX INFO: renamed from: h0 */
    void mo16541h0(String rule);

    /* JADX INFO: renamed from: h6 */
    void mo16542h6(boolean z9);

    /* JADX INFO: renamed from: i0 */
    boolean mo16543i0();

    /* JADX INFO: renamed from: i5 */
    void mo16544i5(boolean z9);

    /* JADX INFO: renamed from: i8 */
    void mo16545i8(Integer value);

    /* JADX INFO: renamed from: j */
    boolean mo16546j();

    /* JADX INFO: renamed from: j1 */
    void mo16547j1(String rule);

    /* JADX INFO: renamed from: j2 */
    void mo16548j2(boolean z9);

    /* JADX INFO: renamed from: j3 */
    boolean mo16549j3();

    /* JADX INFO: renamed from: j6 */
    void mo16550j6(FilteringSettings filteringSettings);

    /* JADX INFO: renamed from: j7 */
    void mo16551j7(boolean z9);

    /* JADX INFO: renamed from: ja */
    void mo16552ja(FilterGroup group);

    /* JADX INFO: renamed from: k0 */
    String mo16553k0();

    /* JADX INFO: renamed from: k1 */
    boolean mo16554k1();

    /* JADX INFO: renamed from: k4 */
    void mo16555k4(List<? extends FilterWithMeta> filterWithMeta, boolean enabled);

    /* JADX INFO: renamed from: l6 */
    void mo16556l6(boolean z9);

    /* JADX INFO: renamed from: l9 */
    void mo16557l9(boolean z9);

    /* JADX INFO: renamed from: m */
    boolean mo16558m();

    /* JADX INFO: renamed from: m1 */
    ClientHelloSplitStrategy mo16559m1();

    /* JADX INFO: renamed from: m2 */
    boolean mo16560m2();

    /* JADX INFO: renamed from: m6 */
    void mo16561m6(StealthModeLevel stealthModeLevel);

    /* JADX INFO: renamed from: n1 */
    int mo16562n1();

    /* JADX INFO: renamed from: o */
    boolean mo16563o();

    /* JADX INFO: renamed from: o3 */
    void mo16564o3(String url);

    /* JADX INFO: renamed from: p0 */
    boolean mo16565p0();

    /* JADX INFO: renamed from: p1 */
    int mo16566p1();

    /* JADX INFO: renamed from: p5 */
    Future<?> mo16567p5(List<Integer> uids, boolean blockAds);

    /* JADX INFO: renamed from: p7 */
    Set<Integer> mo16568p7();

    /* JADX INFO: renamed from: pb */
    void mo16569pb();

    /* JADX INFO: renamed from: q5 */
    void mo16570q5();

    /* JADX INFO: renamed from: qa */
    void mo16571qa(Integer value);

    /* JADX INFO: renamed from: qb */
    FilterRemovalResult mo16572qb(FilterWithMeta filterWithMeta);

    /* JADX INFO: renamed from: r4 */
    void mo16573r4(boolean z9);

    /* JADX INFO: renamed from: r5 */
    FilterWithMeta mo16574r5(FilterInfo filterInfo, boolean trusted);

    /* JADX INFO: renamed from: rb */
    void mo16575rb();

    /* JADX INFO: renamed from: s5 */
    void mo16576s5(boolean z9);

    /* JADX INFO: renamed from: s9 */
    Future<?> mo16577s9();

    /* JADX INFO: renamed from: sa */
    void mo16578sa(boolean z9);

    /* JADX INFO: renamed from: t0 */
    Integer mo16579t0(int id);

    /* JADX INFO: renamed from: t2 */
    String mo16580t2();

    /* JADX INFO: renamed from: t3 */
    String mo16581t3();

    /* JADX INFO: renamed from: t6 */
    Future<?> mo16582t6(int uid, boolean blockAds);

    /* JADX INFO: renamed from: u */
    boolean mo16583u();

    /* JADX INFO: renamed from: u9 */
    void mo16584u9();

    /* JADX INFO: renamed from: ub */
    void mo16585ub(boolean z9);

    /* JADX INFO: renamed from: v9 */
    void mo16586v9(String str);

    /* JADX INFO: renamed from: va */
    Set<FilterWithMeta> mo16587va(boolean fullFunctionalityAvailable);

    /* JADX INFO: renamed from: w7 */
    Future<?> mo16588w7(List<Integer> uids, boolean filterTraffic);

    /* JADX INFO: renamed from: w9 */
    void mo16589w9(boolean z9);

    /* JADX INFO: renamed from: x0 */
    boolean mo16590x0();

    /* JADX INFO: renamed from: x3 */
    String mo16591x3();

    /* JADX INFO: renamed from: x5 */
    void mo16592x5(String value);

    /* JADX INFO: renamed from: y1 */
    boolean mo16593y1();
}

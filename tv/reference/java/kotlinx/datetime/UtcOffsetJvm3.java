package kotlinx.datetime;

import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: kotlinx.datetime.UtcOffsetJvmKt$fourDigitsFormat$2, reason: use source file name */
/* JADX INFO: compiled from: UtcOffsetJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class UtcOffsetJvm3 extends Lambda implements InterfaceC0107a<DateTimeFormatter> {
    public static final UtcOffsetJvm3 INSTANCE = new UtcOffsetJvm3();

    public UtcOffsetJvm3() {
        super(0);
    }

    @Override // p016B6.InterfaceC0107a
    public final DateTimeFormatter invoke() {
        return new DateTimeFormatterBuilder().parseCaseInsensitive().appendOffset("+HHMM", "+0000").toFormatter();
    }
}

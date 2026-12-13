package p171R0;

import java.util.Date;
import p139N8.StringsJVM;
import p181S0.PromotionCtaResponse;
import p181S0.PromotionResponse;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: R0.b, reason: use source file name */
/* JADX INFO: compiled from: PromotionCampaignFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LR0/b;", "", "<init>", "()V", "LS0/b;", "response", "Ljava/util/Date;", "now", "LR0/a;", "b", "(LS0/b;Ljava/util/Date;)LR0/a;", "LS0/b$c;", "", "a", "(LS0/b$c;)Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PromotionCampaignFactory {
    /* JADX INFO: renamed from: a */
    public final String m10266a(PromotionResponse.Success response) {
        String buttonText;
        String buttonUrl;
        PromotionCtaResponse cta = response.getCta();
        if (cta == null || (buttonText = cta.getButtonText()) == null || buttonText.length() == 0 || (buttonUrl = cta.getButtonUrl()) == null || !StringsJVM.m8986I(buttonUrl, "https://", true)) {
            return null;
        }
        return buttonUrl;
    }

    /* JADX INFO: renamed from: b */
    public final PromotionCampaign m10267b(PromotionResponse response, Date now) {
        PromotionResponse.Success success;
        Long startTimeMillis;
        String title;
        String description;
        PromotionCtaResponse cta;
        Intrinsics3.m34267g(now, "now");
        String buttonText = null;
        if ((response instanceof PromotionResponse.Success) && (startTimeMillis = (success = (PromotionResponse.Success) response).getStartTimeMillis()) != null) {
            Date date = new Date(startTimeMillis.longValue());
            Long endTimeMillis = success.getEndTimeMillis();
            if (endTimeMillis != null) {
                Date date2 = new Date(endTimeMillis.longValue());
                if (!now.before(date) && now.before(date2) && (title = success.getTitle()) != null) {
                    if (title.length() == 0) {
                        title = null;
                    }
                    if (title != null && (description = success.getDescription()) != null) {
                        if (description.length() == 0) {
                            description = null;
                        }
                        if (description != null) {
                            String strM10266a = m10266a(success);
                            if (strM10266a != null && (cta = success.getCta()) != null) {
                                buttonText = cta.getButtonText();
                            }
                            return new PromotionCampaign(title, description, buttonText, strM10266a);
                        }
                    }
                }
            }
        }
        return null;
    }
}

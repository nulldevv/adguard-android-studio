package com.adguard.corelibs.proxy;

import androidx.annotation.NonNull;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FilteringLogAction implements AutoCloseable {
    private final EnumSet<RuleTemplate.Option> allowedOptions;
    private final Code code;
    private final EnumSet<RuleTemplate.Option> requiredOptions;
    private final EnumSet<RuleTemplate.Option> suggestedOptions;
    private final List<RuleTemplate> templates;

    public enum Code {
        BLOCK,
        UNBLOCK
    }

    public static class RuleTemplate {
        private final RequestProcessedEvent event;
        private long nativePtr;
        private final String string;

        public enum Option {
            ALL_DOMAINS(1),
            IMPORTANT(2),
            THIRDPARTY(4),
            APPNAME(8),
            REMOVEPARAM(16);

            final int value;

            Option(int i10) {
                this.value = i10;
            }

            public static EnumSet<Option> fromValues(int i10) {
                EnumSet<Option> enumSetNoneOf = EnumSet.noneOf(Option.class);
                for (Option option : values()) {
                    if ((option.value & i10) != 0) {
                        enumSetNoneOf.add(option);
                    }
                }
                return enumSetNoneOf;
            }
        }

        private RuleTemplate(long j10, String str, RequestProcessedEvent requestProcessedEvent) {
            this.nativePtr = j10;
            this.string = str;
            this.event = requestProcessedEvent;
        }

        private static native void free(long j10);

        public void destroy() {
            free(this.nativePtr);
            this.nativePtr = 0L;
        }

        public String generateRuleWithOptions(EnumSet<Option> enumSet) {
            Iterator<Option> it = enumSet.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                i10 |= it.next().value;
            }
            return FilteringLogAction.generateRuleFromTemplate0(this.nativePtr, this.event, i10);
        }

        @NonNull
        public String toString() {
            return this.string;
        }
    }

    public FilteringLogAction(List<RuleTemplate> list, int i10, int i11, int i12, Code code) {
        this.templates = list;
        this.allowedOptions = RuleTemplate.Option.fromValues(i10);
        this.requiredOptions = RuleTemplate.Option.fromValues(i11);
        this.suggestedOptions = RuleTemplate.Option.fromValues(i12);
        this.code = code;
    }

    public static native FilteringLogAction actionFromCookieEvent(CookieModifiedEvent cookieModifiedEvent, RequestProcessedEvent requestProcessedEvent);

    public static FilteringLogAction actionFromEvent(RequestProcessedEvent requestProcessedEvent) {
        return actionFromEventAndRule(requestProcessedEvent, null);
    }

    public static native FilteringLogAction actionFromEventAndRule(RequestProcessedEvent requestProcessedEvent, String str);

    public static native FilteringLogAction actionFromHtmlEvent(HtmlElementRemovedEvent htmlElementRemovedEvent, RequestProcessedEvent requestProcessedEvent);

    /* JADX INFO: Access modifiers changed from: private */
    public static native String generateRuleFromTemplate0(long j10, RequestProcessedEvent requestProcessedEvent, int i10);

    @Override // java.lang.AutoCloseable
    public void close() {
        Iterator<RuleTemplate> it = this.templates.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        this.templates.clear();
    }

    public EnumSet<RuleTemplate.Option> getAllowedOptions() {
        return EnumSet.copyOf((EnumSet) this.allowedOptions);
    }

    public Code getCode() {
        return this.code;
    }

    public EnumSet<RuleTemplate.Option> getRequiredOptions() {
        return EnumSet.copyOf((EnumSet) this.requiredOptions);
    }

    public EnumSet<RuleTemplate.Option> getSuggestedOptions() {
        return this.suggestedOptions;
    }

    public List<RuleTemplate> getTemplates() {
        return this.templates;
    }
}

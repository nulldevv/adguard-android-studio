package com.adguard.corelibs.proxy;

import androidx.annotation.NonNull;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;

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

            Option(int i) {
                this.value = i;
            }

            public static EnumSet<Option> fromValues(int i) {
                EnumSet<Option> enumSetNoneOf = EnumSet.noneOf(Option.class);
                for (Option option : values()) {
                    if ((option.value & i) != 0) {
                        enumSetNoneOf.add(option);
                    }
                }
                return enumSetNoneOf;
            }
        }

        private RuleTemplate(long nativePtr, String string, RequestProcessedEvent event) {
            this.nativePtr = nativePtr;
            this.string = string;
            this.event = event;
        }

        private static native void free(long j);

        public void destroy() {
            free(this.nativePtr);
            this.nativePtr = 0L;
        }

        public String generateRuleWithOptions(EnumSet<Option> enumSet) {
            Iterator<Option> it = enumSet.iterator();
            int i = 0;
            while (it.hasNext()) {
                i |= it.next().value;
            }
            return FilteringLogAction.generateRuleFromTemplate0(this.nativePtr, this.event, i);
        }

        @NonNull
        public String toString() {
            return this.string;
        }
    }

    public FilteringLogAction(List<RuleTemplate> templates, int i, int i2, int i3, Code code) {
        this.templates = templates;
        this.allowedOptions = RuleTemplate.Option.fromValues(i);
        this.requiredOptions = RuleTemplate.Option.fromValues(i2);
        this.suggestedOptions = RuleTemplate.Option.fromValues(i3);
        this.code = code;
    }

    public static native FilteringLogAction actionFromCookieEvent(CookieModifiedEvent cookieModifiedEvent, RequestProcessedEvent requestProcessedEvent);

    public static FilteringLogAction actionFromEvent(RequestProcessedEvent requestProcessedEvent) {
        return actionFromEventAndRule(requestProcessedEvent, null);
    }

    public static native FilteringLogAction actionFromEventAndRule(RequestProcessedEvent requestProcessedEvent, String str);

    public static native FilteringLogAction actionFromHtmlEvent(HtmlElementRemovedEvent htmlElementRemovedEvent, RequestProcessedEvent requestProcessedEvent);

    public static native String generateRuleFromTemplate0(long j, RequestProcessedEvent requestProcessedEvent, int i);

    @Override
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

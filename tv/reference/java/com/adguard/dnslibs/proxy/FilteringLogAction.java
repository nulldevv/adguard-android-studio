package com.adguard.dnslibs.proxy;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FilteringLogAction {
    private final EnumSet<Option> allowedOptions;
    private final boolean blocking;
    private final EnumSet<Option> requiredOptions;
    private final List<RuleTemplate> templates;

    public enum Option {
        IMPORTANT(1),
        DNSTYPE(2);

        final int value;

        Option(int i9) {
            this.value = i9;
        }

        public static EnumSet<Option> fromValues(int i9) {
            EnumSet<Option> enumSetNoneOf = EnumSet.noneOf(Option.class);
            for (Option option : values()) {
                if ((option.value & i9) != 0) {
                    enumSetNoneOf.add(option);
                }
            }
            return enumSetNoneOf;
        }
    }

    public static class RuleTemplate {
        private final String text;

        public RuleTemplate(String str) {
            this.text = str;
        }

        public String toString() {
            return this.text;
        }
    }

    public FilteringLogAction(List<RuleTemplate> list, int i9, int i10, boolean z9) {
        this.templates = list;
        this.allowedOptions = Option.fromValues(i9);
        this.requiredOptions = Option.fromValues(i10);
        this.blocking = z9;
    }

    public EnumSet<Option> getAllowedOptions() {
        return EnumSet.copyOf((EnumSet) this.allowedOptions);
    }

    public EnumSet<Option> getRequiredOptions() {
        return EnumSet.copyOf((EnumSet) this.requiredOptions);
    }

    public List<RuleTemplate> getTemplates() {
        return new ArrayList(this.templates);
    }

    public boolean isBlocking() {
        return this.blocking;
    }
}

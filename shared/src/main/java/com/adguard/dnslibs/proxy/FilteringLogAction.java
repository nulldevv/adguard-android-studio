package com.adguard.dnslibs.proxy;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

public class FilteringLogAction {
    private final EnumSet<Option> allowedOptions;
    private final boolean blocking;
    private final EnumSet<Option> requiredOptions;
    private final List<RuleTemplate> templates;

    public enum Option {
        IMPORTANT(1),
        DNSTYPE(2);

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

    public static class RuleTemplate {
        private final String text;

        public RuleTemplate(String text) {
            this.text = text;
        }

        public String toString() {
            return this.text;
        }
    }

    public FilteringLogAction(List<RuleTemplate> templates, int i, int i2, boolean blocking) {
        this.templates = templates;
        this.allowedOptions = Option.fromValues(i);
        this.requiredOptions = Option.fromValues(i2);
        this.blocking = blocking;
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

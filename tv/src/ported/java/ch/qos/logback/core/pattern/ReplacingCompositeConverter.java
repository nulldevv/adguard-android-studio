package ch.qos.logback.core.pattern;

public class ReplacingCompositeConverter extends ch.qos.logback.core.pattern.CompositeConverter {
    java.util.regex.Pattern pattern;
    String regex;
    String replacement;

    public ReplacingCompositeConverter() {
        super();
    }

    public void start() {
        java.util.List list = this.getOptionList();
        if (list != null) {
            int value = list.size();
            if (value >= 2) {
                Object object = list.get(0);
                String text = (String) object;
                this.regex = text;
                java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(text);
                this.pattern = pattern;
                Object object2 = list.get(1);
                String text2 = (String) object2;
                this.replacement = text2;
                super.start();
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("at least two options are expected whereas you have declared only ");
            stringBuilder.append(value);
            stringBuilder.append("as [");
            stringBuilder.append((Object) list);
            stringBuilder.append("]");
            String text3 = stringBuilder.toString();
            this.addError(text3);
            return;
        }
        this.addError("at least two options are expected whereas you have declared none");
    }

    public String transform(Object object, String text) {
        boolean flag = this.started;
        if (flag) {
            java.util.regex.Pattern pattern2 = this.pattern;
            java.util.regex.Matcher matcher = pattern2.matcher((CharSequence) text);
            String text2 = this.replacement;
            return matcher.replaceAll(text2);
        }
        return text;
    }
}

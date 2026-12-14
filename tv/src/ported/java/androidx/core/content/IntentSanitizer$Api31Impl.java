package androidx.core.content;

/** IntentSanitizer.java */
class IntentSanitizer$Api31Impl {
    private IntentSanitizer$Api31Impl() {}

    public static void checkOtherMembers(int value, android.content.ClipData.Item item, androidx.core.util.Consumer consumer) {
        String text = item.getHtmlText();
        if (text != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ClipData item at position ");
            stringBuilder.append(value);
            stringBuilder.append(" contains htmlText, textLinks or intent: ");
            stringBuilder.append((Object) item);
            String text2 = stringBuilder.toString();
            consumer.accept((Object) text2);
            return;
        }
        android.content.Intent intent = item.getIntent();
        if (intent != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ClipData item at position ");
            stringBuilder2.append(value);
            stringBuilder2.append(" contains htmlText, textLinks or intent: ");
            stringBuilder2.append((Object) item);
            String text3 = stringBuilder2.toString();
            consumer.accept((Object) text3);
            return;
        }
        android.view.textclassifier.TextLinks textLinks = item.getTextLinks();
        if (textLinks == null) {
            return;
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("ClipData item at position ");
        stringBuilder3.append(value);
        stringBuilder3.append(" contains htmlText, textLinks or intent: ");
        stringBuilder3.append((Object) item);
        String text4 = stringBuilder3.toString();
        consumer.accept((Object) text4);
    }
}

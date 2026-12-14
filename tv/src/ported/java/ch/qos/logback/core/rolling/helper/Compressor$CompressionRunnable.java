package ch.qos.logback.core.rolling.helper;

class Compressor$CompressionRunnable implements Runnable {
    final String innerEntryName;
    final String nameOfCompressedFile;
    final String nameOfFile2Compress;
    final ch.qos.logback.core.rolling.helper.Compressor this$0;

    public Compressor$CompressionRunnable(ch.qos.logback.core.rolling.helper.Compressor compressor, String text, String text2, String text3) {
        this.this$0 = compressor;
        this.nameOfFile2Compress = text;
        this.nameOfCompressedFile = text2;
        this.innerEntryName = text3;
    }

    public void run() {
        ch.qos.logback.core.rolling.helper.Compressor compressor = this.this$0;
        String text = this.nameOfFile2Compress;
        String text2 = this.nameOfCompressedFile;
        String text3 = this.innerEntryName;
        compressor.compress(text, text2, text3);
    }
}

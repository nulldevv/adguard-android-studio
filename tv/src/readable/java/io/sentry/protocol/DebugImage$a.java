package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.vendor.gson.stream.b;
import java.util.HashMap;

/** DebugImage.java */
public final class DebugImage$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public DebugImage b(M0 value, ILogger iLogger) {
        DebugImage debugImage = new DebugImage();
        value.l();
        HashMap hashMap = null;

        while (value.peek() == b.NAME) {
            String text = value.Z();
            text.hashCode();
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case -1840639000:
                    if (text.equals("debug_file")) {
                        octet = 0;
                    }
                    break;
                case -1443345323:
                    if (text.equals("image_addr")) {
                        octet = 1;
                    }
                    break;
                case -1442803611:
                    if (text.equals("image_size")) {
                        octet = 2;
                    }
                    break;
                case -1127437170:
                    if (text.equals("code_file")) {
                        octet = 3;
                    }
                    break;
                case 3002454:
                    if (text.equals("arch")) {
                        octet = 4;
                    }
                    break;
                case 3575610:
                    if (text.equals("type")) {
                        octet = 5;
                    }
                    break;
                case 3601339:
                    if (text.equals("uuid")) {
                        octet = 6;
                    }
                    break;
                case 547804807:
                    if (text.equals("debug_id")) {
                        octet = 7;
                    }
                    break;
                case 941842605:
                    if (text.equals("code_id")) {
                        octet = 8;
                    }
            }

            switch (octet) {
                case 0:
                    DebugImage.access$302(debugImage, value.P());
                    break;
                case 1:
                    DebugImage.access$602(debugImage, value.P());
                    break;
                case 2:
                    DebugImage.access$702(debugImage, value.D());
                    break;
                case 3:
                    DebugImage.access$502(debugImage, value.P());
                    break;
                case 4:
                    DebugImage.access$802(debugImage, value.P());
                    break;
                case 5:
                    DebugImage.access$102(debugImage, value.P());
                    break;
                case 6:
                    DebugImage.access$002(debugImage, value.P());
                    break;
                case 7:
                    DebugImage.access$202(debugImage, value.P());
                    break;
                case 8:
                    DebugImage.access$402(debugImage, value.P());
                    break;
                default:
                    HashMap hashMap2 = hashMap;
                    if (hashMap == null) {
                        hashMap2 = new HashMap();
                    }

                    value.V(iLogger, hashMap2, text);
                    hashMap = hashMap2;
            }
        }

        value.j();
        debugImage.setUnknown(hashMap);
        return debugImage;
    }
}

package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class DebugImage implements JsonSerializable3 {
    public static final String JVM = "jvm";
    public static final String PROGUARD = "proguard";
    private String arch;
    private String codeFile;
    private String codeId;
    private String debugFile;
    private String debugId;
    private String imageAddr;
    private Long imageSize;
    private String type;
    private Map<String, Object> unknown;
    private String uuid;

    /* JADX INFO: renamed from: io.sentry.protocol.DebugImage$a */
    public static final class C9032a implements JsonDeserializer2<DebugImage> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DebugImage mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            DebugImage debugImage = new DebugImage();
            objectReader2.mo30292m();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "debug_file":
                        debugImage.debugFile = objectReader2.mo30282P();
                        break;
                    case "image_addr":
                        debugImage.imageAddr = objectReader2.mo30282P();
                        break;
                    case "image_size":
                        debugImage.imageSize = objectReader2.mo30277F();
                        break;
                    case "code_file":
                        debugImage.codeFile = objectReader2.mo30282P();
                        break;
                    case "arch":
                        debugImage.arch = objectReader2.mo30282P();
                        break;
                    case "type":
                        debugImage.type = objectReader2.mo30282P();
                        break;
                    case "uuid":
                        debugImage.uuid = objectReader2.mo30282P();
                        break;
                    case "debug_id":
                        debugImage.debugId = objectReader2.mo30282P();
                        break;
                    case "code_id":
                        debugImage.codeId = objectReader2.mo30282P();
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        objectReader2.mo30284T(iLogger, map, strMo30286a0);
                        break;
                }
            }
            objectReader2.mo30291k();
            debugImage.setUnknown(map);
            return debugImage;
        }
    }

    public String getArch() {
        return this.arch;
    }

    public String getCodeFile() {
        return this.codeFile;
    }

    public String getCodeId() {
        return this.codeId;
    }

    public String getDebugFile() {
        return this.debugFile;
    }

    public String getDebugId() {
        return this.debugId;
    }

    public String getImageAddr() {
        return this.imageAddr;
    }

    public Long getImageSize() {
        return this.imageSize;
    }

    public String getType() {
        return this.type;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    public String getUuid() {
        return this.uuid;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.uuid != null) {
            objectWriter2.mo30313n("uuid").mo30302c(this.uuid);
        }
        if (this.type != null) {
            objectWriter2.mo30313n("type").mo30302c(this.type);
        }
        if (this.debugId != null) {
            objectWriter2.mo30313n("debug_id").mo30302c(this.debugId);
        }
        if (this.debugFile != null) {
            objectWriter2.mo30313n("debug_file").mo30302c(this.debugFile);
        }
        if (this.codeId != null) {
            objectWriter2.mo30313n("code_id").mo30302c(this.codeId);
        }
        if (this.codeFile != null) {
            objectWriter2.mo30313n("code_file").mo30302c(this.codeFile);
        }
        if (this.imageAddr != null) {
            objectWriter2.mo30313n("image_addr").mo30302c(this.imageAddr);
        }
        if (this.imageSize != null) {
            objectWriter2.mo30313n("image_size").mo30305f(this.imageSize);
        }
        if (this.arch != null) {
            objectWriter2.mo30313n("arch").mo30302c(this.arch);
        }
        Map<String, Object> map = this.unknown;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo30313n(str).mo30306g(iLogger, this.unknown.get(str));
            }
        }
        objectWriter2.mo30310k();
    }

    public void setArch(String str) {
        this.arch = str;
    }

    public void setCodeFile(String str) {
        this.codeFile = str;
    }

    public void setCodeId(String str) {
        this.codeId = str;
    }

    public void setDebugFile(String str) {
        this.debugFile = str;
    }

    public void setDebugId(String str) {
        this.debugId = str;
    }

    public void setImageAddr(String str) {
        this.imageAddr = str;
    }

    public void setImageSize(Long l10) {
        this.imageSize = l10;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public void setImageSize(long j10) {
        this.imageSize = Long.valueOf(j10);
    }
}

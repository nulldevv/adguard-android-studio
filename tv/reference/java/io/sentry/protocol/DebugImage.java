package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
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
    public static final class C6118a implements JsonDeserializer2<DebugImage> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DebugImage mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            DebugImage debugImage = new DebugImage();
            objectReader2.mo16110l();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "debug_file":
                        debugImage.debugFile = objectReader2.mo16100P();
                        break;
                    case "image_addr":
                        debugImage.imageAddr = objectReader2.mo16100P();
                        break;
                    case "image_size":
                        debugImage.imageSize = objectReader2.mo16096D();
                        break;
                    case "code_file":
                        debugImage.codeFile = objectReader2.mo16100P();
                        break;
                    case "arch":
                        debugImage.arch = objectReader2.mo16100P();
                        break;
                    case "type":
                        debugImage.type = objectReader2.mo16100P();
                        break;
                    case "uuid":
                        debugImage.uuid = objectReader2.mo16100P();
                        break;
                    case "debug_id":
                        debugImage.debugId = objectReader2.mo16100P();
                        break;
                    case "code_id":
                        debugImage.codeId = objectReader2.mo16100P();
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        objectReader2.mo16102V(iLogger, map, strMo16104Z);
                        break;
                }
            }
            objectReader2.mo16109j();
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
        objectWriter2.mo16131l();
        if (this.uuid != null) {
            objectWriter2.mo16133n("uuid").mo16122c(this.uuid);
        }
        if (this.type != null) {
            objectWriter2.mo16133n("type").mo16122c(this.type);
        }
        if (this.debugId != null) {
            objectWriter2.mo16133n("debug_id").mo16122c(this.debugId);
        }
        if (this.debugFile != null) {
            objectWriter2.mo16133n("debug_file").mo16122c(this.debugFile);
        }
        if (this.codeId != null) {
            objectWriter2.mo16133n("code_id").mo16122c(this.codeId);
        }
        if (this.codeFile != null) {
            objectWriter2.mo16133n("code_file").mo16122c(this.codeFile);
        }
        if (this.imageAddr != null) {
            objectWriter2.mo16133n("image_addr").mo16122c(this.imageAddr);
        }
        if (this.imageSize != null) {
            objectWriter2.mo16133n("image_size").mo16125f(this.imageSize);
        }
        if (this.arch != null) {
            objectWriter2.mo16133n("arch").mo16122c(this.arch);
        }
        Map<String, Object> map = this.unknown;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo16133n(str).mo16126g(iLogger, this.unknown.get(str));
            }
        }
        objectWriter2.mo16129j();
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

    public void setImageSize(Long l9) {
        this.imageSize = l9;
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

    public void setImageSize(long j9) {
        this.imageSize = Long.valueOf(j9);
    }
}

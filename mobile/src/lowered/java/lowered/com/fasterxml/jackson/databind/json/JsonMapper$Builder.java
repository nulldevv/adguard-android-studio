package lowered.com.fasterxml.jackson.databind.json;

/** com.fasterxml.jackson.databind.json.JsonMapper$Builder */
public final class JsonMapper$Builder {

    /** <init>(Lcom/fasterxml/jackson/databind/json/JsonMapper;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self).$init(arg1);
        return;
    }

    /** configure(Lcom/fasterxml/jackson/core/json/JsonReadFeature;Z)Lcom/fasterxml/jackson/databind/json/JsonMapper$Builder; */
    public static Object configure(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
                    oA2 = bridge.Runtime.cast(oA2, api.com.fasterxml.jackson.databind.json.JsonMapper.class);
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) arg1).mappedFeature();
                    arg1 = new api.com.fasterxml.jackson.core.JsonParser$Feature[] {(api.com.fasterxml.jackson.core.JsonParser$Feature) arg1};
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) oA2).enable$2(arg1);
                    block = 3; continue;
                case 2:
                    oA2 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
                    oA2 = bridge.Runtime.cast(oA2, api.com.fasterxml.jackson.databind.json.JsonMapper.class);
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) arg1).mappedFeature();
                    arg1 = new api.com.fasterxml.jackson.core.JsonParser$Feature[] {(api.com.fasterxml.jackson.core.JsonParser$Feature) arg1};
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) oA2).disable$2(arg1);
                case 3:
                    return self;
            }
        }
    }

    /** configure(Lcom/fasterxml/jackson/core/json/JsonWriteFeature;Z)Lcom/fasterxml/jackson/databind/json/JsonMapper$Builder; */
    public static Object configure$2(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
                    oA2 = bridge.Runtime.cast(oA2, api.com.fasterxml.jackson.databind.json.JsonMapper.class);
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) arg1).mappedFeature();
                    arg1 = new api.com.fasterxml.jackson.core.JsonGenerator$Feature[] {(api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1};
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) oA2).enable(arg1);
                    block = 3; continue;
                case 2:
                    oA2 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
                    oA2 = bridge.Runtime.cast(oA2, api.com.fasterxml.jackson.databind.json.JsonMapper.class);
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) arg1).mappedFeature();
                    arg1 = new api.com.fasterxml.jackson.core.JsonGenerator$Feature[] {(api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1};
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) oA2).disable(arg1);
                case 3:
                    return self;
            }
        }
    }

    /** disable([Lcom/fasterxml/jackson/core/json/JsonReadFeature;)Lcom/fasterxml/jackson/databind/json/JsonMapper$Builder; */
    public static Object disable(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.json.JsonMapper.class);
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o2).mappedFeature();
                    o2 = new api.com.fasterxml.jackson.core.JsonParser$Feature[] {(api.com.fasterxml.jackson.core.JsonParser$Feature) o2};
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) o3).disable$2(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** disable([Lcom/fasterxml/jackson/core/json/JsonWriteFeature;)Lcom/fasterxml/jackson/databind/json/JsonMapper$Builder; */
    public static Object disable$2(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.json.JsonMapper.class);
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) o2).mappedFeature();
                    o2 = new api.com.fasterxml.jackson.core.JsonGenerator$Feature[] {(api.com.fasterxml.jackson.core.JsonGenerator$Feature) o2};
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) o3).disable(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** enable([Lcom/fasterxml/jackson/core/json/JsonReadFeature;)Lcom/fasterxml/jackson/databind/json/JsonMapper$Builder; */
    public static Object enable(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.json.JsonMapper.class);
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o2).mappedFeature();
                    o2 = new api.com.fasterxml.jackson.core.JsonParser$Feature[] {(api.com.fasterxml.jackson.core.JsonParser$Feature) o2};
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) o3).enable$2(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** enable([Lcom/fasterxml/jackson/core/json/JsonWriteFeature;)Lcom/fasterxml/jackson/databind/json/JsonMapper$Builder; */
    public static Object enable$2(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.json.JsonMapper.class);
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) o2).mappedFeature();
                    o2 = new api.com.fasterxml.jackson.core.JsonGenerator$Feature[] {(api.com.fasterxml.jackson.core.JsonGenerator$Feature) o2};
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) o3).enable(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }
}

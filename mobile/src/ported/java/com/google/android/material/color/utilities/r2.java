package com.google.android.material.color.utilities;

/** R8$$SyntheticClass */
public final class r2 implements java.util.function.Function {
    public final com.google.android.material.color.utilities.TemperatureCache a;

    public r2(com.google.android.material.color.utilities.TemperatureCache temperatureCache) {
        this.a = temperatureCache;
    }

    public final Object apply(Object object) {
        com.google.android.material.color.utilities.TemperatureCache temperatureCache = this.a;
        com.google.android.material.color.utilities.Hct hct = (com.google.android.material.color.utilities.Hct) object;
        Double item = com.google.android.material.color.utilities.TemperatureCache.a(temperatureCache, hct);
        return item;
    }
}

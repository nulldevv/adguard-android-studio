package com.adguard.dnslibs.proxy;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class FilterParams {
    private String data;

    /* JADX INFO: renamed from: id */
    private int f24995id;
    private boolean inMemory;

    public FilterParams() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FilterParams filterParams = (FilterParams) obj;
        return this.f24995id == filterParams.f24995id && this.inMemory == filterParams.inMemory && Objects.equals(this.data, filterParams.data);
    }

    public String getData() {
        return this.data;
    }

    public int getId() {
        return this.f24995id;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f24995id), this.data, Boolean.valueOf(this.inMemory));
    }

    public boolean isInMemory() {
        return this.inMemory;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setId(int i10) {
        this.f24995id = i10;
    }

    public void setInMemory(boolean z9) {
        this.inMemory = z9;
    }

    public FilterParams(int i10, String str, boolean z9) {
        this.f24995id = i10;
        this.data = str;
        this.inMemory = z9;
    }
}

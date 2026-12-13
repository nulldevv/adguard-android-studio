package com.adguard.corelibs.proxy;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

public class HttpHeaders {
    private final String authority;
    private final List<HttpHeader> headers = new ArrayList<>();
    private final String method;
    private final String path;
    private final String scheme;
    private final int status;
    private final String statusString;

    public HttpHeaders(String method, String scheme, String authority, String path, int status, String statusString) {
        this.method = method;
        this.scheme = scheme;
        this.authority = authority;
        this.path = path;
        this.status = status;
        this.statusString = statusString;
    }

    public String getAuthority() {
        return this.authority;
    }

    public List<HttpHeader> getHeaders() {
        return this.headers;
    }

    public String getMethod() {
        return this.method;
    }

    public String getPath() {
        return this.path;
    }

    public String getScheme() {
        return this.scheme;
    }

    public int getStatus() {
        return this.status;
    }

    public String getStatusString() {
        return this.statusString;
    }

    public void putHeader(HttpHeader httpHeader) {
        this.headers.add(httpHeader);
    }

    public Uri toUri() {
        return new Uri.Builder().scheme(getScheme()).authority(getAuthority()).encodedPath(getPath()).build();
    }
}

.class public interface abstract Lcom/adguard/corelibs/HttpRequestHelper;
.super Ljava/lang/Object;
.source "HttpRequestHelper.java"


# virtual methods
.method public get(Ljava/lang/String;Ljava/io/OutputStream;)I
    .locals 0

    .line 1
    new-instance p1, Ljava/io/IOException;

    .line 2
    .line 3
    const-string p2, "GET not implemented"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public post(Ljava/lang/String;[BLjava/io/OutputStream;)I
    .locals 0

    .line 1
    new-instance p1, Ljava/io/IOException;

    .line 2
    .line 3
    const-string p2, "POST not implenented"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.class public abstract Lq6/p;
.super Ljava/lang/Object;
.source "NonceBasedStreamingAead.java"

# interfaces
.implements Lb6/z;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Ljava/io/OutputStream;[B)Ljava/io/OutputStream;
    .locals 1

    .line 1
    new-instance v0, Lq6/x;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lq6/x;-><init>(Lq6/p;Ljava/io/OutputStream;[B)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public b(Ljava/io/InputStream;[B)Ljava/io/InputStream;
    .locals 1

    .line 1
    new-instance v0, Lq6/w;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lq6/w;-><init>(Lq6/p;Ljava/io/InputStream;[B)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public abstract c()I
.end method

.method public abstract d()I
.end method

.method public abstract e()I
.end method

.method public abstract f()I
.end method

.method public abstract g()Lq6/u;
.end method

.method public abstract h([B)Lq6/v;
.end method

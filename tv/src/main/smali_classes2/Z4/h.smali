.class public final LZ4/h;
.super LZ4/f;
.source "InsecureNonceXChaCha20Poly1305.java"


# direct methods
.method public constructor <init>([B)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LZ4/f;-><init>([B)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/nio/ByteBuffer;[B[B)[B
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, LZ4/f;->a(Ljava/nio/ByteBuffer;[B[B)[B

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic b(Ljava/nio/ByteBuffer;[B[B[B)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, LZ4/f;->b(Ljava/nio/ByteBuffer;[B[B[B)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public e([BI)LZ4/d;
    .locals 1

    .line 1
    new-instance v0, LZ4/g;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LZ4/g;-><init>([BI)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

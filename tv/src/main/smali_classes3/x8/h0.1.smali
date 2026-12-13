.class public Lx8/h0;
.super Lx8/v0;
.source "NULLRecord.java"


# instance fields
.field public m:[B


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lx8/v0;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A(Lx8/u;Lx8/n;Z)V
    .locals 0

    .line 1
    iget-object p2, p0, Lx8/h0;->m:[B

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lx8/u;->f([B)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public p()Lx8/v0;
    .locals 1

    .line 1
    new-instance v0, Lx8/h0;

    .line 2
    .line 3
    invoke-direct {v0}, Lx8/h0;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public y(Lx8/s;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lx8/s;->e()[B

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lx8/h0;->m:[B

    .line 6
    .line 7
    return-void
.end method

.method public z()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lx8/h0;->m:[B

    .line 2
    .line 3
    invoke-static {v0}, Lx8/v0;->H([B)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

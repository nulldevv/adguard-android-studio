.class public Lx8/g1;
.super Lx8/v0;
.source "X25Record.java"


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
    iget-object p2, p0, Lx8/g1;->m:[B

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lx8/u;->h([B)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public p()Lx8/v0;
    .locals 1

    .line 1
    new-instance v0, Lx8/g1;

    .line 2
    .line 3
    invoke-direct {v0}, Lx8/g1;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public y(Lx8/s;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lx8/s;->g()[B

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lx8/g1;->m:[B

    .line 6
    .line 7
    return-void
.end method

.method public z()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lx8/g1;->m:[B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lx8/v0;->d([BZ)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

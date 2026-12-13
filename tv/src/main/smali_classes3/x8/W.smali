.class public Lx8/W;
.super Lx8/Z0;
.source "MXRecord.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lx8/Z0;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A(Lx8/u;Lx8/n;Z)V
    .locals 1

    .line 1
    iget v0, p0, Lx8/Z0;->m:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lx8/u;->i(I)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lx8/Z0;->n:Lx8/j0;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, p3}, Lx8/j0;->A(Lx8/u;Lx8/n;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public k()Lx8/j0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lx8/Z0;->I()Lx8/j0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public p()Lx8/v0;
    .locals 1

    .line 1
    new-instance v0, Lx8/W;

    .line 2
    .line 3
    invoke-direct {v0}, Lx8/W;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

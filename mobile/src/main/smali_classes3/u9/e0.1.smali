.class public Lu9/e0;
.super Lu9/v0;
.source "NSECRecord.java"


# instance fields
.field public m:Lu9/j0;

.field public n:Lu9/Y0;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lu9/v0;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A(Lu9/u;Lu9/n;Z)V
    .locals 1

    .line 1
    iget-object p2, p0, Lu9/e0;->m:Lu9/j0;

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p2, p1, p3, v0}, Lu9/j0;->A(Lu9/u;Lu9/n;Z)V

    .line 6
    .line 7
    .line 8
    iget-object p2, p0, Lu9/e0;->n:Lu9/Y0;

    .line 9
    .line 10
    invoke-virtual {p2, p1}, Lu9/Y0;->c(Lu9/u;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public o()Lu9/v0;
    .locals 1

    .line 1
    new-instance v0, Lu9/e0;

    .line 2
    .line 3
    invoke-direct {v0}, Lu9/e0;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public y(Lu9/s;)V
    .locals 1

    .line 1
    new-instance v0, Lu9/j0;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lu9/j0;-><init>(Lu9/s;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lu9/e0;->m:Lu9/j0;

    .line 7
    .line 8
    new-instance v0, Lu9/Y0;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lu9/Y0;-><init>(Lu9/s;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lu9/e0;->n:Lu9/Y0;

    .line 14
    .line 15
    return-void
.end method

.method public z()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lu9/e0;->m:Lu9/j0;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lu9/e0;->n:Lu9/Y0;

    .line 12
    .line 13
    invoke-virtual {v1}, Lu9/Y0;->a()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    const/16 v1, 0x20

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lu9/e0;->n:Lu9/Y0;

    .line 25
    .line 26
    invoke-virtual {v1}, Lu9/Y0;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 31
    .line 32
    .line 33
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method

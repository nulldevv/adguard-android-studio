.class public final LU6/a$h;
.super Ljava/lang/Object;
.source "Functions.java"

# interfaces
.implements LS6/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU6/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "h"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LS6/c<",
        "Ln9/b;",
        ">;"
    }
.end annotation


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
.method public a(Ln9/b;)V
    .locals 2

    .line 1
    const-wide v0, 0x7fffffffffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0, v1}, Ln9/b;->l(J)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ln9/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LU6/a$h;->a(Ln9/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

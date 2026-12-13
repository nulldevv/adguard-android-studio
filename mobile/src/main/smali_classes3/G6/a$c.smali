.class public LG6/a$c;
.super Ljava/lang/Object;
.source "CorePlugin.java"

# interfaces
.implements LF6/l$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG6/a;->C(LF6/l$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LF6/l$c<",
        "Le9/u;",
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
.method public bridge synthetic a(LF6/l;Le9/r;)V
    .locals 0
    .param p1    # LF6/l;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Le9/r;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    check-cast p2, Le9/u;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LG6/a$c;->b(LF6/l;Le9/u;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(LF6/l;Le9/u;)V
    .locals 0
    .param p1    # LF6/l;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Le9/u;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    invoke-interface {p1}, LF6/l;->builder()LF6/t;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/16 p2, 0x20

    .line 6
    .line 7
    invoke-virtual {p1, p2}, LF6/t;->a(C)LF6/t;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.class public LO5/a$m;
.super Ljava/lang/Object;
.source "CorePlugin.java"

# interfaces
.implements LN5/l$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO5/a;->v(LN5/l$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LN5/l$c<",
        "Lm8/m;",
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
.method public bridge synthetic a(LN5/l;Lm8/r;)V
    .locals 0
    .param p1    # LN5/l;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Lm8/r;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    check-cast p2, Lm8/m;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LO5/a$m;->b(LN5/l;Lm8/m;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(LN5/l;Lm8/m;)V
    .locals 2
    .param p1    # LN5/l;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Lm8/m;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p2}, Lm8/m;->n()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {p1, v1, v0, p2}, LO5/a;->G(LN5/l;Ljava/lang/String;Ljava/lang/String;Lm8/r;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.class public final Lu7/l$g;
.super Ljava/lang/Object;
.source "OverridingUtil.java"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu7/l;->p(LR6/b;Ljava/util/Queue;Lu7/k;)Ljava/util/Collection;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function1<",
        "LR6/b;",
        "Lm6/E;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lu7/k;

.field public final synthetic i:LR6/b;


# direct methods
.method public constructor <init>(Lu7/k;LR6/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu7/l$g;->e:Lu7/k;

    .line 2
    .line 3
    iput-object p2, p0, Lu7/l$g;->i:LR6/b;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LR6/b;)Lm6/E;
    .locals 2

    .line 1
    iget-object v0, p0, Lu7/l$g;->e:Lu7/k;

    .line 2
    .line 3
    iget-object v1, p0, Lu7/l$g;->i:LR6/b;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Lu7/k;->b(LR6/b;LR6/b;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 9
    .line 10
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LR6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lu7/l$g;->a(LR6/b;)Lm6/E;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

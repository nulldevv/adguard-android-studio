.class public final Lm8/l$g;
.super Ljava/lang/Object;
.source "OverridingUtil.java"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm8/l;->p(LJ7/b;Ljava/util/Queue;Lm8/k;)Ljava/util/Collection;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function1<",
        "LJ7/b;",
        "Le7/E;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lm8/k;

.field public final synthetic i:LJ7/b;


# direct methods
.method public constructor <init>(Lm8/k;LJ7/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm8/l$g;->e:Lm8/k;

    .line 2
    .line 3
    iput-object p2, p0, Lm8/l$g;->i:LJ7/b;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LJ7/b;)Le7/E;
    .locals 2

    .line 1
    iget-object v0, p0, Lm8/l$g;->e:Lm8/k;

    .line 2
    .line 3
    iget-object v1, p0, Lm8/l$g;->i:LJ7/b;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Lm8/k;->b(LJ7/b;LJ7/b;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Le7/E;->a:Le7/E;

    .line 9
    .line 10
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LJ7/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lm8/l$g;->a(LJ7/b;)Le7/E;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

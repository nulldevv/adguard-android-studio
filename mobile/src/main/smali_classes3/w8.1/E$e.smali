.class public final Lw8/E$e;
.super Lkotlin/jvm/internal/r;
.source "TypeDeserializer.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw8/E;->t(Lw8/E;Ld8/q;I)LJ7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ld8/q;",
        "Ld8/q;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lw8/E;


# direct methods
.method public constructor <init>(Lw8/E;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw8/E$e;->e:Lw8/E;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Ld8/q;)Ld8/q;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lw8/E$e;->e:Lw8/E;

    .line 7
    .line 8
    invoke-static {v0}, Lw8/E;->c(Lw8/E;)Lw8/m;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lw8/m;->j()Lf8/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {p1, v0}, Lf8/f;->j(Ld8/q;Lf8/g;)Ld8/q;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ld8/q;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw8/E$e;->a(Ld8/q;)Ld8/q;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

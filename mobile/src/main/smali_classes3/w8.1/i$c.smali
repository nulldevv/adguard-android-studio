.class public final Lw8/i$c;
.super Lkotlin/jvm/internal/r;
.source "ClassDeserializer.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw8/i;-><init>(Lw8/k;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lw8/i$a;",
        "LJ7/e;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lw8/i;


# direct methods
.method public constructor <init>(Lw8/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw8/i$c;->e:Lw8/i;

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
.method public final a(Lw8/i$a;)LJ7/e;
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lw8/i$c;->e:Lw8/i;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lw8/i;->a(Lw8/i;Lw8/i$a;)LJ7/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lw8/i$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw8/i$c;->a(Lw8/i$a;)LJ7/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

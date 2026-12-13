.class public final Lw8/E$c;
.super Lkotlin/jvm/internal/r;
.source "TypeDeserializer.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw8/E;-><init>(Lw8/m;Lw8/E;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Integer;",
        "LJ7/h;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lw8/E;


# direct methods
.method public constructor <init>(Lw8/E;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw8/E$c;->e:Lw8/E;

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
.method public final a(I)LJ7/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/E$c;->e:Lw8/E;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lw8/E;->b(Lw8/E;I)LJ7/h;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lw8/E$c;->a(I)LJ7/h;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

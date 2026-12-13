.class public final LE7/i$c;
.super Lkotlin/jvm/internal/r;
.source "ClassDeserializer.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE7/i;-><init>(LE7/k;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LE7/i$a;",
        "LR6/e;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LE7/i;


# direct methods
.method public constructor <init>(LE7/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE7/i$c;->e:LE7/i;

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
.method public final a(LE7/i$a;)LR6/e;
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE7/i$c;->e:LE7/i;

    .line 7
    .line 8
    invoke-static {v0, p1}, LE7/i;->a(LE7/i;LE7/i$a;)LR6/e;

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
    check-cast p1, LE7/i$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE7/i$c;->a(LE7/i$a;)LR6/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

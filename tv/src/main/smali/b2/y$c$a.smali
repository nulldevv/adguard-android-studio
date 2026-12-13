.class public final Lb2/y$c$a;
.super Lb2/y$c;
.source "TvLogInViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb2/y$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\n\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lb2/y$c$a;",
        "Lb2/y$c;",
        "LP1/a;",
        "strategy",
        "Lb2/y$d;",
        "links",
        "",
        "trialDays",
        "<init>",
        "(LP1/a;Lb2/y$d;I)V",
        "c",
        "LP1/a;",
        "()LP1/a;",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final c:LP1/a;


# direct methods
.method public constructor <init>(LP1/a;Lb2/y$d;I)V
    .locals 1

    .line 1
    const-string/jumbo v0, "strategy"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "links"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-direct {p0, p2, p3, v0}, Lb2/y$c;-><init>(Lb2/y$d;ILkotlin/jvm/internal/h;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lb2/y$c$a;->c:LP1/a;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final c()LP1/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lb2/y$c$a;->c:LP1/a;

    .line 2
    .line 3
    return-object v0
.end method

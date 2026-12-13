.class public abstract Lb2/y$c;
.super Ljava/lang/Object;
.source "TvLogInViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb2/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb2/y$c$a;,
        Lb2/y$c$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00086\u0018\u00002\u00020\u0001:\u0002\u0008\u000bB\u0019\u0008\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\u0008\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\u000b\u0010\r\u0082\u0001\u0002\u000e\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lb2/y$c;",
        "",
        "Lb2/y$d;",
        "links",
        "",
        "trialDays",
        "<init>",
        "(Lb2/y$d;I)V",
        "a",
        "Lb2/y$d;",
        "()Lb2/y$d;",
        "b",
        "I",
        "()I",
        "Lb2/y$c$a;",
        "Lb2/y$c$b;",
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
.field public final a:Lb2/y$d;

.field public final b:I


# direct methods
.method public constructor <init>(Lb2/y$d;I)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lb2/y$c;->a:Lb2/y$d;

    .line 4
    iput p2, p0, Lb2/y$c;->b:I

    return-void
.end method

.method public synthetic constructor <init>(Lb2/y$d;ILkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lb2/y$c;-><init>(Lb2/y$d;I)V

    return-void
.end method


# virtual methods
.method public final a()Lb2/y$d;
    .locals 1

    .line 1
    iget-object v0, p0, Lb2/y$c;->a:Lb2/y$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()I
    .locals 1

    .line 1
    iget v0, p0, Lb2/y$c;->b:I

    .line 2
    .line 3
    return v0
.end method

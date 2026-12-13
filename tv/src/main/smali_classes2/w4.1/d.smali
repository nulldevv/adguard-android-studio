.class public abstract Lw4/d;
.super Ljava/lang/Object;
.source "NumberDegreeSchema.kt"

# interfaces
.implements Lu4/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw4/d$a;,
        Lw4/d$b;,
        Lw4/d$c;,
        Lw4/d$d;,
        Lw4/d$e;,
        Lw4/d$f;,
        Lw4/d$g;,
        Lw4/d$h;,
        Lw4/d$i;,
        Lw4/d$j;,
        Lw4/d$k;,
        Lw4/d$l;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lu4/a<",
        "Lw4/e;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00086\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u000c\u0006\n\u000b\u0008\u000c\r\u000e\u000f\u0010\u0011\u0012\u0013B\u0011\u0008\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0008\u0010\t\u0082\u0001\u000c\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f\u00a8\u0006 "
    }
    d2 = {
        "Lw4/d;",
        "Lu4/a;",
        "Lw4/e;",
        "dataUnit",
        "<init>",
        "(Lw4/e;)V",
        "a",
        "Lw4/e;",
        "d",
        "()Lw4/e;",
        "b",
        "c",
        "e",
        "f",
        "g",
        "h",
        "i",
        "j",
        "k",
        "l",
        "Lw4/d$a;",
        "Lw4/d$b;",
        "Lw4/d$c;",
        "Lw4/d$d;",
        "Lw4/d$e;",
        "Lw4/d$f;",
        "Lw4/d$g;",
        "Lw4/d$h;",
        "Lw4/d$i;",
        "Lw4/d$j;",
        "Lw4/d$k;",
        "Lw4/d$l;",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lw4/e;


# direct methods
.method public constructor <init>(Lw4/e;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lw4/d;->a:Lw4/e;

    return-void
.end method

.method public synthetic constructor <init>(Lw4/e;Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lw4/d;-><init>(Lw4/e;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic b()Lu4/c;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw4/d;->d()Lw4/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d()Lw4/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lw4/d;->a:Lw4/e;

    .line 2
    .line 3
    return-object v0
.end method

.class public abstract Lv4/b;
.super Ljava/lang/Object;
.source "InformationQuantitySchema.kt"

# interfaces
.implements Lu4/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv4/b$a;,
        Lv4/b$b;,
        Lv4/b$c;,
        Lv4/b$d;,
        Lv4/b$e;,
        Lv4/b$f;,
        Lv4/b$g;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lu4/a<",
        "Lv4/c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00086\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0007\u0006\n\u000b\u0008\u000c\r\u000eB\u0011\u0008\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0008\u0010\t\u0082\u0001\u0007\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Lv4/b;",
        "Lu4/a;",
        "Lv4/c;",
        "dataUnit",
        "<init>",
        "(Lv4/c;)V",
        "a",
        "Lv4/c;",
        "d",
        "()Lv4/c;",
        "b",
        "c",
        "e",
        "f",
        "g",
        "Lv4/b$a;",
        "Lv4/b$b;",
        "Lv4/b$c;",
        "Lv4/b$d;",
        "Lv4/b$e;",
        "Lv4/b$f;",
        "Lv4/b$g;",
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
.field public final a:Lv4/c;


# direct methods
.method public constructor <init>(Lv4/c;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv4/b;->a:Lv4/c;

    return-void
.end method

.method public synthetic constructor <init>(Lv4/c;Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lv4/b;-><init>(Lv4/c;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic b()Lu4/c;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv4/b;->d()Lv4/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d()Lv4/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lv4/b;->a:Lv4/c;

    .line 2
    .line 3
    return-object v0
.end method

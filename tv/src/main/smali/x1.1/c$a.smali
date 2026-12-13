.class public final Lx1/c$a;
.super Ljava/lang/Object;
.source "OptionalHolder_N90_53d8b62d.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx1/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J1\u0010\t\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\u00080\u0006\"\u0008\u0008\u0001\u0010\u0005*\u00020\u00042\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0006\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lx1/c$a;",
        "",
        "<init>",
        "()V",
        "La3/b;",
        "T",
        "La3/a;",
        "valueDeserializer",
        "Lx1/c;",
        "a",
        "(La3/a;)La3/a;",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lx1/c$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(La3/a;)La3/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "La3/b;",
            ">(",
            "La3/a<",
            "TT;>;)",
            "La3/a<",
            "Lx1/c<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "valueDeserializer"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lx1/c$a$a;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Lx1/c$a$a;-><init>(La3/a;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.class public final LO5/a$b;
.super Ljava/lang/Object;
.source "BaseStrokeContent.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO5/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LO5/m;",
            ">;"
        }
    .end annotation
.end field

.field public final b:LO5/u;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LO5/u;)V
    .locals 1
    .param p1    # LO5/u;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LO5/a$b;->a:Ljava/util/List;

    .line 4
    iput-object p1, p0, LO5/a$b;->b:LO5/u;

    return-void
.end method

.method public synthetic constructor <init>(LO5/u;LO5/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LO5/a$b;-><init>(LO5/u;)V

    return-void
.end method

.method public static synthetic a(LO5/a$b;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LO5/a$b;->a:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(LO5/a$b;)LO5/u;
    .locals 0

    .line 1
    iget-object p0, p0, LO5/a$b;->b:LO5/u;

    .line 2
    .line 3
    return-object p0
.end method

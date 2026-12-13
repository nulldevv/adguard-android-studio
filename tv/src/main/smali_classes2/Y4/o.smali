.class public final LY4/o;
.super LY4/b;
.source "AesGcmKey.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LY4/o$b;
    }
.end annotation


# instance fields
.field public final a:LY4/q;

.field public final b:Ln5/b;

.field public final c:Ln5/a;

.field public final d:Ljava/lang/Integer;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LY4/q;Ln5/b;Ln5/a;Ljava/lang/Integer;)V
    .locals 0
    .param p4    # Ljava/lang/Integer;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, LY4/b;-><init>()V

    .line 3
    iput-object p1, p0, LY4/o;->a:LY4/q;

    .line 4
    iput-object p2, p0, LY4/o;->b:Ln5/b;

    .line 5
    iput-object p3, p0, LY4/o;->c:Ln5/a;

    .line 6
    iput-object p4, p0, LY4/o;->d:Ljava/lang/Integer;

    return-void
.end method

.method public synthetic constructor <init>(LY4/q;Ln5/b;Ln5/a;Ljava/lang/Integer;LY4/o$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, LY4/o;-><init>(LY4/q;Ln5/b;Ln5/a;Ljava/lang/Integer;)V

    return-void
.end method

.method public static a()LY4/o$b;
    .locals 2

    .line 1
    new-instance v0, LY4/o$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LY4/o$b;-><init>(LY4/o$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

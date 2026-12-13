.class public final Lc6/g;
.super Lc6/b;
.source "AesEaxKey.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc6/g$b;
    }
.end annotation


# instance fields
.field public final a:Lc6/i;

.field public final b:Lr6/b;

.field public final c:Lr6/a;

.field public final d:Ljava/lang/Integer;
    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc6/i;Lr6/b;Lr6/a;Ljava/lang/Integer;)V
    .locals 0
    .param p4    # Ljava/lang/Integer;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Lc6/b;-><init>()V

    .line 3
    iput-object p1, p0, Lc6/g;->a:Lc6/i;

    .line 4
    iput-object p2, p0, Lc6/g;->b:Lr6/b;

    .line 5
    iput-object p3, p0, Lc6/g;->c:Lr6/a;

    .line 6
    iput-object p4, p0, Lc6/g;->d:Ljava/lang/Integer;

    return-void
.end method

.method public synthetic constructor <init>(Lc6/i;Lr6/b;Lr6/a;Ljava/lang/Integer;Lc6/g$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lc6/g;-><init>(Lc6/i;Lr6/b;Lr6/a;Ljava/lang/Integer;)V

    return-void
.end method

.method public static a()Lc6/g$b;
    .locals 2

    .line 1
    new-instance v0, Lc6/g$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lc6/g$b;-><init>(Lc6/g$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

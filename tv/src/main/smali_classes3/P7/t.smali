.class public abstract LP7/t;
.super Ljava/lang/Object;
.source "modifierChecks.kt"

# interfaces
.implements LP7/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP7/t$a;,
        LP7/t$b;,
        LP7/t$c;,
        LP7/t$d;
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP7/t;->a:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LP7/t;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public b(LR6/y;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LP7/f$a;->a(LP7/f;LR6/y;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getDescription()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LP7/t;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

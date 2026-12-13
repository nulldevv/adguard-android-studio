.class public abstract Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;
.super Ljava/lang/Object;
.source "ProtectionFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$a;,
        Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$b;,
        Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$c;,
        Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$d;,
        Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00082\u0018\u00002\u00020\u0001:\u0005\u000c\u0010\u0011\u0012\u000eB?\u0008\u0004\u0012\u0008\u0008\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0008\u0001\u0010\u0005\u001a\u00020\u0002\u0012\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u0002\u0012\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\r\u001a\u0004\u0008\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\r\u001a\u0004\u0008\u0011\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\r\u001a\u0004\u0008\u000c\u0010\u000fR\u001d\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u0013\u001a\u0004\u0008\u0012\u0010\u0014\u0082\u0001\u0005\u0015\u0016\u0017\u0018\u0019\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;",
        "",
        "",
        "startIcon",
        "noteColor",
        "noteMessage",
        "endIcon",
        "Lkotlin/Function0;",
        "Le7/E;",
        "onClickListener",
        "<init>",
        "(IIIILt7/a;)V",
        "a",
        "I",
        "e",
        "()I",
        "b",
        "c",
        "d",
        "Lt7/a;",
        "()Lt7/a;",
        "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$a;",
        "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$b;",
        "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$c;",
        "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$d;",
        "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$e;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(IIIILt7/a;)V
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/DrawableRes;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/DrawableRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIII",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;->a:I

    .line 4
    iput p2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;->b:I

    .line 5
    iput p3, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;->c:I

    .line 6
    iput p4, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;->d:I

    .line 7
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;->e:Lt7/a;

    return-void
.end method

.method public synthetic constructor <init>(IIIILt7/a;Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;-><init>(IIIILt7/a;)V

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public final b()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public final c()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public final d()Lt7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;->e:Lt7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;->a:I

    .line 2
    .line 3
    return v0
.end method

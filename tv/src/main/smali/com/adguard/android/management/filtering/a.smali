.class public interface abstract Lcom/adguard/android/management/filtering/a;
.super Ljava/lang/Object;
.source "FilteringManager.kt"

# interfaces
.implements LP2/b;
.implements LR/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/management/filtering/a$a;,
        Lcom/adguard/android/management/filtering/a$b;,
        Lcom/adguard/android/management/filtering/a$c;,
        Lcom/adguard/android/management/filtering/a$d;,
        Lcom/adguard/android/management/filtering/a$e;,
        Lcom/adguard/android/management/filtering/a$f;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010 \n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\r\n\u0002\u0010\t\n\u0002\u0008\u001f\u0008f\u0018\u0000 \u001f2\u00020\u00012\u00020\u00022\u00020\u0003:\u0006<\u001f>9MNJ\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001b\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r0\u000bH&\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ#\u0010\u0013\u001a\u0006\u0012\u0002\u0008\u00030\u00122\u0006\u0010\u0010\u001a\u00020\u000c2\u0006\u0010\u0011\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u001aH&\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008!\u0010 J\u0017\u0010$\u001a\u00020\u00082\u0006\u0010#\u001a\u00020\"H&\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010&\u001a\u00020\u00082\u0006\u0010#\u001a\u00020\"H&\u00a2\u0006\u0004\u0008&\u0010%J\u0017\u0010\'\u001a\u00020\u00082\u0006\u0010#\u001a\u00020\"H&\u00a2\u0006\u0004\u0008\'\u0010%J\u0017\u0010(\u001a\u00020\u00082\u0006\u0010#\u001a\u00020\"H&\u00a2\u0006\u0004\u0008(\u0010%R\u001c\u0010,\u001a\u00020\u00068&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008)\u0010\u0019\"\u0004\u0008*\u0010+R\u001c\u0010/\u001a\u00020\u00068&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008-\u0010\u0019\"\u0004\u0008.\u0010+R\u001c\u00105\u001a\u0002008&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00081\u00102\"\u0004\u00083\u00104R\u001c\u00108\u001a\u00020\u00068&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00086\u0010\u0019\"\u0004\u00087\u0010+R\u001c\u0010;\u001a\u00020\u00068&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00089\u0010\u0019\"\u0004\u0008:\u0010+R\u001a\u0010=\u001a\u0008\u0012\u0004\u0012\u00020\"0\u001a8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008<\u0010\u001cR\u001a\u0010?\u001a\u0008\u0012\u0004\u0012\u00020\"0\u001a8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008>\u0010\u001cR\u001c\u0010B\u001a\u00020\u00068&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008@\u0010\u0019\"\u0004\u0008A\u0010+R\u001c\u0010F\u001a\u00020\"8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008C\u0010D\"\u0004\u0008E\u0010%R\u001c\u0010I\u001a\u00020\"8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008G\u0010D\"\u0004\u0008H\u0010%R\u001c\u0010L\u001a\u00020\u00068&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008J\u0010\u0019\"\u0004\u0008K\u0010+\u00a8\u0006O"
    }
    d2 = {
        "Lcom/adguard/android/management/filtering/a;",
        "LP2/b;",
        "LR/d;",
        "",
        "Lh1/d;",
        "filterWithMeta",
        "",
        "enabled",
        "Lm6/E;",
        "j1",
        "(Lh1/d;Z)V",
        "",
        "",
        "LD/a;",
        "h1",
        "()Ljava/util/Map;",
        "uid",
        "filterTraffic",
        "Lp2/r;",
        "L0",
        "(IZ)Lp2/r;",
        "id",
        "u0",
        "(I)Lh1/d;",
        "p1",
        "()Z",
        "",
        "U0",
        "()Ljava/util/List;",
        "fullFunctionalityAvailable",
        "Lcom/adguard/android/management/filtering/a$c;",
        "b",
        "(Z)Lcom/adguard/android/management/filtering/a$c;",
        "y1",
        "",
        "rule",
        "t",
        "(Ljava/lang/String;)V",
        "j0",
        "D",
        "H",
        "u",
        "N0",
        "(Z)V",
        "adBlockingEnabled",
        "m0",
        "F0",
        "browsingSecurityEnabled",
        "",
        "g0",
        "()J",
        "setBrowsingSecurityRecommendedUpdateTime",
        "(J)V",
        "browsingSecurityRecommendedUpdateTime",
        "b0",
        "Q1",
        "stealthModeEnabled",
        "d",
        "U",
        "userFiltersEnabled",
        "a",
        "allUserRules",
        "c",
        "disabledUserRules",
        "g",
        "K0",
        "allowListEnabled",
        "v1",
        "()Ljava/lang/String;",
        "C1",
        "allowListRules",
        "r0",
        "N",
        "disabledAllowListRules",
        "E",
        "w1",
        "writeHar",
        "e",
        "f",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final b:Lcom/adguard/android/management/filtering/a$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/management/filtering/a$b;->a:Lcom/adguard/android/management/filtering/a$b;

    .line 2
    .line 3
    sput-object v0, Lcom/adguard/android/management/filtering/a;->b:Lcom/adguard/android/management/filtering/a$b;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public abstract C1(Ljava/lang/String;)V
.end method

.method public abstract D(Ljava/lang/String;)V
.end method

.method public abstract E()Z
.end method

.method public abstract F0(Z)V
.end method

.method public abstract H(Ljava/lang/String;)V
.end method

.method public abstract K0(Z)V
.end method

.method public abstract L0(IZ)Lp2/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZ)",
            "Lp2/r<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract N(Ljava/lang/String;)V
.end method

.method public abstract N0(Z)V
.end method

.method public abstract Q1(Z)V
.end method

.method public abstract U(Z)V
.end method

.method public abstract U0()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end method

.method public abstract a()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract b(Z)Lcom/adguard/android/management/filtering/a$c;
.end method

.method public abstract b0()Z
.end method

.method public abstract c()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract d()Z
.end method

.method public abstract g()Z
.end method

.method public abstract g0()J
.end method

.method public abstract h1()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LD/a;",
            ">;"
        }
    .end annotation
.end method

.method public abstract j0(Ljava/lang/String;)V
.end method

.method public abstract j1(Lh1/d;Z)V
.end method

.method public abstract m0()Z
.end method

.method public abstract p1()Z
.end method

.method public abstract r0()Ljava/lang/String;
.end method

.method public abstract t(Ljava/lang/String;)V
.end method

.method public abstract u()Z
.end method

.method public abstract u0(I)Lh1/d;
.end method

.method public abstract v1()Ljava/lang/String;
.end method

.method public abstract w1(Z)V
.end method

.method public abstract y1(Z)Lcom/adguard/android/management/filtering/a$c;
.end method

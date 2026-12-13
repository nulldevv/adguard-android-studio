.class public interface abstract LJ/i;
.super Ljava/lang/Object;
.source "HttpsFilteringManager.kt"

# interfaces
.implements LY/b;
.implements LY/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ/i$a;,
        LJ/i$b;,
        LJ/i$c;,
        LJ/i$d;,
        LJ/i$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0008/\u0008f\u0018\u00002\u00020\u00012\u00020\u0002:\u0008\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH&\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH&\u00a2\u0006\u0004\u0008\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H&\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H&\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H&\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH&\u00a2\u0006\u0004\u0008\u001f\u0010 J/\u0010%\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#H&\u00a2\u0006\u0004\u0008%\u0010&J!\u0010)\u001a\u00020\t2\u0008\u0010(\u001a\u0004\u0018\u00010\'2\u0006\u0010\u001d\u001a\u00020\u001cH&\u00a2\u0006\u0004\u0008)\u0010*J\u0017\u0010+\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH&\u00a2\u0006\u0004\u0008+\u0010,J\u0019\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010-\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008/\u00100J\u0017\u00101\u001a\u00020#2\u0006\u0010-\u001a\u00020\u0005H&\u00a2\u0006\u0004\u00081\u00102J\u001f\u00103\u001a\u00020#2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&\u00a2\u0006\u0004\u00083\u00104J\u001f\u00105\u001a\u00020#2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&\u00a2\u0006\u0004\u00085\u00104J\u001f\u00106\u001a\u00020#2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&\u00a2\u0006\u0004\u00086\u00104J\u000f\u00108\u001a\u000207H&\u00a2\u0006\u0004\u00088\u00109J\u000f\u0010;\u001a\u00020:H&\u00a2\u0006\u0004\u0008;\u0010<J\u001b\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020>0=H&\u00a2\u0006\u0004\u0008?\u0010@J\u0017\u0010B\u001a\u00020A2\u0006\u0010\u001d\u001a\u00020\u001cH&\u00a2\u0006\u0004\u0008B\u0010CJ\u001f\u0010D\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008D\u0010EJ\u000f\u0010F\u001a\u00020\tH&\u00a2\u0006\u0004\u0008F\u0010\u0011J\u0017\u0010G\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008G\u0010HJ\u001b\u0010K\u001a\u0006\u0012\u0002\u0008\u00030J2\u0006\u0010I\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008K\u0010LJ\u000f\u0010M\u001a\u00020\tH&\u00a2\u0006\u0004\u0008M\u0010\u0011J\u000f\u0010N\u001a\u00020\tH&\u00a2\u0006\u0004\u0008N\u0010\u0011J\u000f\u0010O\u001a\u00020\tH&\u00a2\u0006\u0004\u0008O\u0010\u0011J\u000f\u0010P\u001a\u00020\tH&\u00a2\u0006\u0004\u0008P\u0010\u0011J\u0013\u0010Q\u001a\u0006\u0012\u0002\u0008\u00030JH&\u00a2\u0006\u0004\u0008Q\u0010RJ\u000f\u0010S\u001a\u00020\tH&\u00a2\u0006\u0004\u0008S\u0010\u0011J7\u0010W\u001a\u0006\u0012\u0002\u0008\u00030J2\u0006\u0010I\u001a\u00020\u00072\u001a\u0010V\u001a\u0016\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00050U\u0012\u0006\u0012\u0004\u0018\u00010#0TH&\u00a2\u0006\u0004\u0008W\u0010XJ=\u0010Z\u001a\u0006\u0012\u0002\u0008\u00030J2\u000c\u0010Y\u001a\u0008\u0012\u0004\u0012\u00020\u00070U2\u001a\u0010V\u001a\u0016\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00050U\u0012\u0006\u0012\u0004\u0018\u00010#0TH&\u00a2\u0006\u0004\u0008Z\u0010[J\u0017\u0010]\u001a\u00020\t2\u0006\u0010\\\u001a\u00020#H&\u00a2\u0006\u0004\u0008]\u0010^J\'\u0010`\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010_\u001a\u00020#H&\u00a2\u0006\u0004\u0008`\u0010aJ\'\u0010b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#H&\u00a2\u0006\u0004\u0008b\u0010aR\u001a\u0010e\u001a\u0008\u0012\u0004\u0012\u00020\u00050U8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008c\u0010dR\u001a\u0010g\u001a\u0008\u0012\u0004\u0012\u00020\u00050U8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008f\u0010dR\u001a\u0010i\u001a\u0008\u0012\u0004\u0012\u00020\u00050U8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008h\u0010dR\u001a\u0010k\u001a\u0008\u0012\u0004\u0012\u00020\u00050U8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008j\u0010dR\u001a\u0010m\u001a\u0008\u0012\u0004\u0012\u00020\u00050U8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008l\u0010dR\u001a\u0010o\u001a\u0008\u0012\u0004\u0012\u00020\u00050U8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008n\u0010dR\u001c\u0010s\u001a\u00020#8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008p\u0010q\"\u0004\u0008r\u0010^R\u001c\u0010v\u001a\u00020#8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008t\u0010q\"\u0004\u0008u\u0010^R\u001c\u0010y\u001a\u00020#8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008w\u0010q\"\u0004\u0008x\u0010^R\u001c\u0010\u0004\u001a\u00020\u00038&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008z\u0010{\"\u0004\u0008|\u0010HR\u001c\u0010\u007f\u001a\u00020#8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008}\u0010q\"\u0004\u0008~\u0010^\u00a8\u0006\u0084\u0001"
    }
    d2 = {
        "LJ/i;",
        "LY/b;",
        "LY/c;",
        "Lcom/adguard/android/management/https/HttpsFilteringMode;",
        "mode",
        "",
        "rule",
        "",
        "index",
        "Le7/E;",
        "J7",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;I)V",
        "LJ/k;",
        "httpsFilteringSettingsFromLink",
        "b6",
        "(LJ/k;)V",
        "s7",
        "()V",
        "ta",
        "LJ/i$d;",
        "G1",
        "()LJ/i$d;",
        "LJ/i$e;",
        "R2",
        "()LJ/i$e;",
        "LJ/f;",
        "J4",
        "()LJ/f;",
        "LJ/q;",
        "certificateType",
        "Landroid/content/Intent;",
        "V7",
        "(LJ/q;)Landroid/content/Intent;",
        "oldRule",
        "newRule",
        "",
        "excludeSubdomains",
        "w4",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Ljava/lang/String;Z)V",
        "Landroid/net/Uri;",
        "uri",
        "E8",
        "(Landroid/net/Uri;LJ/q;)V",
        "K5",
        "(LJ/q;)Ljava/lang/String;",
        "packageName",
        "LD1/g;",
        "B8",
        "(Ljava/lang/String;)LD1/g;",
        "y7",
        "(Ljava/lang/String;)Z",
        "H4",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z",
        "Ua",
        "aa",
        "LJ/h;",
        "m4",
        "()LJ/h;",
        "LJ/l;",
        "B4",
        "()LJ/l;",
        "",
        "LF/a;",
        "C1",
        "()Ljava/util/Map;",
        "LJ/g;",
        "k9",
        "(LJ/q;)LJ/g;",
        "c8",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)I",
        "Xa",
        "u7",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;)V",
        "uid",
        "Lm3/s;",
        "p8",
        "(I)Lm3/s;",
        "T4",
        "p9",
        "Y6",
        "j8",
        "i7",
        "()Lm3/s;",
        "u4",
        "Lkotlin/Function1;",
        "",
        "getFilterHttpsTraffic",
        "T6",
        "(ILkotlin/jvm/functions/Function1;)Lm3/s;",
        "uids",
        "B6",
        "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lm3/s;",
        "state",
        "R7",
        "(Z)V",
        "enabled",
        "W7",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V",
        "t4",
        "S8",
        "()Ljava/util/List;",
        "filterHttpsTrafficDefaultExclusions",
        "a4",
        "filterHttpsTrafficDefaultInclusions",
        "eb",
        "allowlist",
        "E",
        "allowlistCustomRules",
        "a8",
        "blocklist",
        "w2",
        "deletedAllowlistDefaultRules",
        "M1",
        "()Z",
        "Na",
        "enableEch",
        "F",
        "K4",
        "filterWithEvCertificate",
        "o2",
        "x6",
        "http3FilteringEnabled",
        "v1",
        "()Lcom/adguard/android/management/https/HttpsFilteringMode;",
        "A1",
        "D3",
        "t9",
        "ocspCheckEnabled",
        "a",
        "c",
        "d",
        "e",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# virtual methods
.method public abstract A1(Lcom/adguard/android/management/https/HttpsFilteringMode;)V
.end method

.method public abstract B4()LJ/l;
.end method

.method public abstract B6(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract B8(Ljava/lang/String;)LD1/g;
.end method

.method public abstract C1()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LF/a;",
            ">;"
        }
    .end annotation
.end method

.method public abstract D3()Z
.end method

.method public abstract E()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract E8(Landroid/net/Uri;LJ/q;)V
.end method

.method public abstract F()Z
.end method

.method public abstract G1()LJ/i$d;
.end method

.method public abstract H4(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z
.end method

.method public abstract J4()LJ/f;
.end method

.method public abstract J7(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;I)V
.end method

.method public abstract K4(Z)V
.end method

.method public abstract K5(LJ/q;)Ljava/lang/String;
.end method

.method public abstract M1()Z
.end method

.method public abstract Na(Z)V
.end method

.method public abstract R2()LJ/i$e;
.end method

.method public abstract R7(Z)V
.end method

.method public abstract S8()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract T4()V
.end method

.method public abstract T6(ILkotlin/jvm/functions/Function1;)Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract Ua(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z
.end method

.method public abstract V7(LJ/q;)Landroid/content/Intent;
.end method

.method public abstract W7(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V
.end method

.method public abstract Xa()V
.end method

.method public abstract Y6()V
.end method

.method public abstract a4()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract a8()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract aa(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z
.end method

.method public abstract b6(LJ/k;)V
.end method

.method public abstract c8(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)I
.end method

.method public abstract eb()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract i7()Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract j8()V
.end method

.method public abstract k9(LJ/q;)LJ/g;
.end method

.method public abstract m4()LJ/h;
.end method

.method public abstract o2()Z
.end method

.method public abstract p8(I)Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract p9()V
.end method

.method public abstract s7()V
.end method

.method public abstract t4(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V
.end method

.method public abstract t9(Z)V
.end method

.method public abstract ta()V
.end method

.method public abstract u4()V
.end method

.method public abstract u7(Lcom/adguard/android/management/https/HttpsFilteringMode;)V
.end method

.method public abstract v1()Lcom/adguard/android/management/https/HttpsFilteringMode;
.end method

.method public abstract w2()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract w4(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Ljava/lang/String;Z)V
.end method

.method public abstract x6(Z)V
.end method

.method public abstract y7(Ljava/lang/String;)Z
.end method

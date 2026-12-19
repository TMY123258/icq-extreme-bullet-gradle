package com.icq.wd.data;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* compiled from: Models.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004\"\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004\"\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0004¨\u0006\f"}, d2 = {"schemeList", "", "Lcom/icq/wd/data/SchemeItem;", "getSchemeList", "()Ljava/util/List;", "gongnengSchemeList", "getGongnengSchemeList", "meihuaSchemeList", "getMeihuaSchemeList", "modeList", "Lcom/icq/wd/data/ModeItem;", "getModeList", "app"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ModelsKt {
    // 三个直链方案
    private static final List<SchemeItem> schemeList = CollectionsKt.listOf((Object[]) new SchemeItem[]{
        new SchemeItem("icq1", "ICQ极限自瞄v1", "", false, "方案一", null, CollectionsKt.listOf(), false, false, "https://yuju.99kpk.top:81/pan/3556/ICQ1.zip", null, false, true, null, false, null, 61344, null),
        new SchemeItem("icq2", "ICQ极限弹道v2", "", false, "方案二", null, CollectionsKt.listOf(), false, false, "https://yuju.99kpk.top:81/pan/3556/ICQ2.zip", null, false, true, null, false, null, 61344, null),
        new SchemeItem("icq3", "ICQ极限整合V3", "", false, "方案三", null, CollectionsKt.listOf(), false, false, "https://yuju.99kpk.top:81/pan/3556/ICQ3.zip", null, false, true, null, false, null, 61344, null)
    });
    private static final List<ModeItem> modeList = CollectionsKt.listOf((Object[]) new ModeItem[]{
        new ModeItem("shushi", "舒适自瞄", "ICQ", "经过调校后的自瞄\n将腰射散布去除\n打人更加精准\n全模式 全枪通用", false, CollectionsKt.listOf((Object[]) new String[]{"独家制作", "稳定模式"}), null, 0, null, null, null, null, RendererCapabilities.DECODER_SUPPORT_MASK, null),
        new ModeItem("baoli", "暴力模式", "ICQ", "超级无敌强锁\n全枪有效果\n所有模式通用", true, CollectionsKt.listOf("暴力锁定"), null, 0, null, null, null, null, RendererCapabilities.DECODER_SUPPORT_MASK, null)
    });

    public static final List<SchemeItem> getSchemeList() {
        return schemeList;
    }

    public static final List<SchemeItem> getGongnengSchemeList() {
        List<SchemeItem> list = schemeList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((SchemeItem) obj).isGongneng()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final List<SchemeItem> getMeihuaSchemeList() {
        List<SchemeItem> list = schemeList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((SchemeItem) obj).isMeihua()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final List<ModeItem> getModeList() {
        return modeList;
    }
}

package com.cloudinject.feature.model;

import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class RemoteShareInfo implements Serializable {
    public static final int ACTION_BROWSER = 0;
    public static final int ACTION_COPY = 3;
    public static final int ACTION_QQ = 2;
    public static final int ACTION_QQ_GROUP = 1;
    public static final int ACTION_SHARE = 4;
    private Integer cancelActionType;
    private String cancelExt;
    private String cancelText;
    private String message;
    private Integer neutralActionType;
    private String neutralExt;
    private String neutralText;
    private String shareContent;
    private Integer shareCount;
    private Integer showType;
    private String themeColor;
    private String title;

    public static RemoteShareInfo parse(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        RemoteShareInfo remoteShareInfo = new RemoteShareInfo();
        remoteShareInfo.setMessage(jSONObject.optString("message"));
        remoteShareInfo.setTitle(jSONObject.optString("title"));
        remoteShareInfo.setNeutralText(jSONObject.optString("neutralText"));
        remoteShareInfo.setNeutralActionType(Integer.valueOf(jSONObject.optInt("neutralActionType")));
        remoteShareInfo.setNeutralExt(jSONObject.optString("neutralExt"));
        remoteShareInfo.setCancelText(jSONObject.optString("cancelText"));
        remoteShareInfo.setCancelActionType(Integer.valueOf(jSONObject.optInt("cancelActionType")));
        remoteShareInfo.setCancelExt(jSONObject.optString("cancelExt"));
        remoteShareInfo.setShareContent(jSONObject.optString("shareContent"));
        remoteShareInfo.setShareCount(Integer.valueOf(jSONObject.optInt("shareCount")));
        remoteShareInfo.setShowType(Integer.valueOf(jSONObject.optInt("showType")));
        remoteShareInfo.setThemeColor(jSONObject.optString("themeColor"));
        return remoteShareInfo;
    }

    public Integer getCancelActionType() {
        return this.cancelActionType;
    }

    public String getCancelExt() {
        return this.cancelExt;
    }

    public String getCancelText() {
        return this.cancelText;
    }

    public String getMessage() {
        return this.message;
    }

    public Integer getNeutralActionType() {
        return this.neutralActionType;
    }

    public String getNeutralExt() {
        return this.neutralExt;
    }

    public String getNeutralText() {
        return this.neutralText;
    }

    public String getShareContent() {
        return this.shareContent;
    }

    public Integer getShareCount() {
        return this.shareCount;
    }

    public Integer getShowType() {
        return this.showType;
    }

    public String getThemeColor() {
        return this.themeColor;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCancelActionType(Integer num) {
        this.cancelActionType = num;
    }

    public void setCancelExt(String str) {
        this.cancelExt = str;
    }

    public void setCancelText(String str) {
        this.cancelText = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setNeutralActionType(Integer num) {
        this.neutralActionType = num;
    }

    public void setNeutralExt(String str) {
        this.neutralExt = str;
    }

    public void setNeutralText(String str) {
        this.neutralText = str;
    }

    public void setShareContent(String str) {
        this.shareContent = str;
    }

    public void setShareCount(Integer num) {
        this.shareCount = num;
    }

    public void setShowType(Integer num) {
        this.showType = num;
    }

    public void setThemeColor(String str) {
        this.themeColor = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}

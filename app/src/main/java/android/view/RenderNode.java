package android.view;

import android.graphics.RenderEffect;
import android.graphics.Matrix;

public class RenderNode {
    public RenderNode(String name) {}
    public void setAlpha(float alpha) {}
    public float getAlpha() { return 1.0f; }
    public void setTranslationX(float x) {}
    public void setTranslationY(float y) {}
    public void setRotationZ(float deg) {}
    public void setScaleX(float sx) {}
    public void setScaleY(float sy) {}
    public void setCameraDistance(float d) {}
    public void setPivotX(float px) {}
    public void setPivotY(float py) {}
    public void setElevation(float z) {}
    public void setShadowRadius(float r) {}
    public void setShadowColor(int color) {}
    public void setAmbientShadowColor(int color) {}
    public void setSpotShadowColor(int color) {}
    public boolean setRenderEffect(RenderEffect effect) { return false; }
    public void getMatrix(Matrix matrix) {}
    public boolean hasDisplayList() { return false; }
    public int getAmbientShadowColor(RenderNode node) { return 0; }
}

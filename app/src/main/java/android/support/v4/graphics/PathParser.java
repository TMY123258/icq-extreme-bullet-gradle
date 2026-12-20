package android.support.v4.graphics;

import android.graphics.Path;

public class PathParser {
    public static interface PathDataNode {
        double x = 0;
        double y = 0;
        void nodesToPath(PathDataNode[] nodes, StringBuilder sb);
        static PathDataNode[] deepCopyNodes(PathDataNode[] nodes) { return null; }
        static boolean canMorph(PathDataNode[] nodes1, PathDataNode[] nodes2) { return false; }
        static void updateNodes(PathDataNode[] nodes1, PathDataNode[] nodes2) {}
    }
}

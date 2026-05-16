import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class GeneratePlayStoreIcon {
    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            throw new IllegalArgumentException("Usage: GeneratePlayStoreIcon <output.png>");
        }

        int size = 512;
        Color navy = Color.decode("#151C2E");
        Color gold = Color.decode("#F6C453");
        Color white = Color.WHITE;

        BufferedImage image = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = image.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        g.setColor(navy);
        g.fill(new RoundRectangle2D.Double(0, 0, size, size, 112, 112));

        g.setStroke(new BasicStroke(34, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(gold);
        g.draw(new Ellipse2D.Double(96, 96, 320, 320));

        Path2D route = new Path2D.Double();
        route.moveTo(160, 300);
        route.lineTo(224, 236);
        route.lineTo(270, 282);
        route.lineTo(358, 174);
        g.setStroke(new BasicStroke(28, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(white);
        g.draw(route);

        Path2D arrow = new Path2D.Double();
        arrow.moveTo(358, 174);
        arrow.lineTo(346, 245);
        arrow.lineTo(294, 196);
        arrow.closePath();
        g.setColor(gold);
        g.fill(arrow);

        g.setColor(white);
        g.fill(new RoundRectangle2D.Double(232, 94, 48, 54, 12, 12));

        Path2D tab = new Path2D.Double();
        tab.moveTo(188, 116);
        tab.lineTo(148, 142);
        tab.lineTo(173, 180);
        tab.lineTo(213, 154);
        tab.closePath();
        g.fill(tab);

        g.setColor(gold);
        g.fill(new Ellipse2D.Double(222, 222, 68, 68));
        g.setColor(navy);
        g.fill(new Ellipse2D.Double(244, 244, 24, 24));
        g.dispose();

        File output = new File(args[0]);
        File parent = output.getParentFile();
        if (parent != null) {
            parent.mkdirs();
        }
        ImageIO.write(image, "png", output);
    }
}

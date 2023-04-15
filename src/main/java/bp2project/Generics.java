package bp2project;

import java.awt.*;

class Generics<T> {


    final T obj;

    public Generics(T obj) {
        this.obj = obj;
    }

    public T getObject() {
        return this.obj;
    }

    public static void main(String[] args) {
        Generics<Integer> iObj = new Generics<>(15);
        System.out.println(iObj.getObject());

        Generics<Object> nameObj = new Generics<>("Yunus Emre");
        System.out.println(nameObj.getObject());

        int frameWidth = 300;
        int frameHeight = 300;
        Frame frame = new Frame();
        frame.add(new CustomPaintComponent());
        frame.setSize(frameWidth, frameHeight);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                System.exit(0);
            }
        });


    }


    static class CustomPaintComponent extends Component {
        public void paint(Graphics g) {


            Graphics2D g2d = (Graphics2D) g;

            int x = 0;
            int y = 0;
            int w = getSize().width - 1;
            int h = getSize().height - 1;


            g2d.drawLine(x, y, w, h);
            g2d.drawOval(x, y, w, h);
            g2d.drawRect(x, y, w, h);



            int startAngle = 45;
            int arcAngle = -60;

            g2d.drawArc(x, y, w / 2, h / 2, startAngle, arcAngle);
            g2d.drawRoundRect(x, y, w, h, w / 2, h / 2);

            Polygon polygon = new Polygon();

            polygon.addPoint(w / 4, h / 2);
            polygon.addPoint(0, h / 2);
            polygon.addPoint(w / 4, 3 * h / 4);
            polygon.addPoint(w / 2, 3 * h / 4);

            g2d.drawPolygon(polygon);

        }

    }

}

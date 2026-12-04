package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import static gui.PaintClone.Form.*;
public class MyMenuBar extends MenuBar {

    private final PaintClone paintClone;
    public MyMenuBar(final PaintClone paintClone) {

        this.paintClone = paintClone;

        Menu menu;
        MenuItem item;

        menu = new Menu("Datei");

        item = new MenuItem("beenden");
       /* item.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                paintClone.dispose();
            }
        });*/
        item.addActionListener(e->paintClone.dispose());


        menu.add(item);

        add(menu);

        menu = new Menu("Formen");

        item = new MenuItem("Linie");
        item.addActionListener(new FormenListener(LINIE));
        menu.add(item);

        item = new MenuItem("Rechteck");
        //item.addActionListener(new FormenListener(RECHTECK));
        item.addActionListener(e -> paintClone.setForm(RECHTECK));
        menu.add(item);

        item = new MenuItem("Oval");
        item.addActionListener(new FormenListener(OVAL));
        menu.add(item);

        menu.addSeparator();

        item = new MenuItem("Loeschen");
        item.addActionListener(new FormenListener(LOESCHEN));
        menu.add(item);

        add(menu);

        menu = new Menu("Farben");

        item = new MenuItem("weiss");
        item.addActionListener(new FarbenListener(Color.WHITE));
        menu.add(item);

        item = new MenuItem("rot");
        item.addActionListener(new FarbenListener(Color.RED));
        menu.add(item);

        item = new MenuItem("gruen");
        item.addActionListener(new FarbenListener(Color.GREEN));
        menu.add(item);

        item = new MenuItem("blau");
        item.addActionListener(new FarbenListener(Color.BLUE));
        menu.add(item);

        item = new MenuItem("pink");
        item.addActionListener(new FarbenListener(Color.PINK));
        menu.add(item);

        add(menu);

    }

    private class FormenListener implements ActionListener{

        private final PaintClone.Form form;

        public FormenListener(final PaintClone.Form form) {
            this.form = form;
        }

        @Override
        public void actionPerformed(final ActionEvent e) {
            paintClone.setForm(form);
        }
    }

    private class FarbenListener implements ActionListener {
        private final Color color;

        public FarbenListener(final Color color) {
            this.color = color;
        }

        @Override
        public void actionPerformed(final ActionEvent e) {
            paintClone.setFarbe(color);
        }
    }
}

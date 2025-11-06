package controller;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.ImageIcon;
import model.vetelkedoModell;
import view.vetelkedoView;

public class vetelkedoController {
    private vetelkedoView view;
    private vetelkedoModell modell;

    public vetelkedoController(vetelkedoView view, vetelkedoModell modell) {
        this.view = view;
        this.modell = modell;

        kezdetiAllapotBeallit();
        hozzaadEsemenyKezelok();
    }

    private void kezdetiAllapotBeallit() {
        view.getjLabel1().setIcon(new ImageIcon(modell.getAjtok()[0].getEleres()));
        view.getjLabel2().setIcon(new ImageIcon(modell.getAjtok()[1].getEleres()));
        view.getjLabel3().setIcon(new ImageIcon(modell.getAjtok()[2].getEleres()));
    }

    private void hozzaadEsemenyKezelok() {
        view.getjLabel1().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                ajtoKattintas(0);
            }
        });
        view.getjLabel2().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                ajtoKattintas(1);
            }
        });
        view.getjLabel3().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                ajtoKattintas(2);
            }
        });
    }

    private void ajtoKattintas(int index) {
        modell.ajtoKinyit(index);
        frissitKepet(index);
    }

    private void frissitKepet(int index) {
        String eleres = modell.getAjtok()[index].getEleres();
        switch (index) {
            case 0 -> view.getjLabel1().setIcon(new ImageIcon(eleres));
            case 1 -> view.getjLabel2().setIcon(new ImageIcon(eleres));
            case 2 -> view.getjLabel3().setIcon(new ImageIcon(eleres));
        }
    }
}

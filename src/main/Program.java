package main;

import controller.vetelkedoController;
import model.vetelkedoModell;
import view.vetelkedoView;

public class Program {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            vetelkedoView view = new vetelkedoView();
            vetelkedoModell modell = new vetelkedoModell();
            new vetelkedoController(view, modell);

            view.setVisible(true);
        });
    }
}


package main;

import view.vetelkedoView;

public class Program {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new vetelkedoView().setVisible(true);
            }
        });
    }
    
}

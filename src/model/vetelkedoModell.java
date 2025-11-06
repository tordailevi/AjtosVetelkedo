package model;

import java.util.Random;

public class vetelkedoModell {
    private Ajto[] ajtok;
    private int kincsesAjtoIndex;

    public vetelkedoModell() {
        ajtok = new Ajto[3];
        for (int i = 0; i < 3; i++) {
            ajtok[i] = new Ajto("kepek/zarvaAjto.png");
        }

        Random rand = new Random();
        kincsesAjtoIndex = rand.nextInt(3); // 0–2
    }

    public Ajto[] getAjtok() {
        return ajtok;
    }

    public int getKincsesAjtoIndex() {
        return kincsesAjtoIndex;
    }

    public void ajtoKinyit(int index) {
        if (index == kincsesAjtoIndex) {
            ajtok[index].setEleres("kepek/kincsesAjto.png");
        } else {
            ajtok[index].setEleres("kepek/uresAjto.png");
        }
    }
}

package vezerlo;

import javax.swing.JButton;
import modell.LampaValasztoModell;
import nezet.LampaGuiNezet;

public class LampaProgramVezerlo {

    private LampaValasztoModell modell;
    private LampaGuiNezet nezet;

    public LampaProgramVezerlo(LampaValasztoModell modell, LampaGuiNezet nezet) {
        this.modell = modell;
        this.nezet = nezet;

        btn = new JButton[LampaValasztoModell.LAMPA_DB];
        btn[0] = nezet.getBtnLampa1();

    }
}

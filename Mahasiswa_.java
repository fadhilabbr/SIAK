import java.util.ArrayList;
import java.util.List;

public class Mahasiswa_ {
    private String nama;
    private String nim;
    private Dosen pembimbing;

    public Mahasiswa_(String nama, String nim){
        this.nama = nama;
        this.nim = nim;
    }

    public void setPembimbing(Dosen dosen) {
        this.pembimbing = dosen;
    }

    public void lihatDosenPembimbing() {
        if (this.pembimbing != null) {
            System.out.println("INFO: Dosen pembimbing " + this.nama + " adalah " + this.pembimbing.getNama());
        } else {
            System.out.println("INFO: " + this.nama + " belum memiliki dosen pembimbing.");
        }
    }

    // Getter methods added so other classes can read nama and nim
    public String getNama() {
        return this.nama;
    }

    public String getNim() {
        return this.nim;
    }
}